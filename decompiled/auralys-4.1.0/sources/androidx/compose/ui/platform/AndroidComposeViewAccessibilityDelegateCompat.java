package androidx.compose.ui.platform;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.ClipDescription;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.view.menu.BaseMenuWrapper;
import androidx.collection.ArraySet;
import androidx.collection.ArraySetKt;
import androidx.collection.IntIntMapKt;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.collection.IntListKt;
import androidx.collection.IntObjectMap;
import androidx.collection.IntObjectMapKt;
import androidx.collection.IntSetKt;
import androidx.collection.MutableIntIntMap;
import androidx.collection.MutableIntList;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableIntSet;
import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ObjectIntMapKt;
import androidx.collection.ScatterSetKt;
import androidx.collection.SparseArrayCompat;
import androidx.collection.internal.ContainerHelpersKt;
import androidx.compose.material3.TextKt$$ExternalSyntheticLambda2;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.ComposedModifierKt$$ExternalSyntheticLambda0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexNode$$ExternalSyntheticLambda0;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Outline$Generic;
import androidx.compose.ui.graphics.Outline$Rectangle;
import androidx.compose.ui.graphics.Outline$Rounded;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.RulerKt;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.HitTestResultKt;
import androidx.compose.ui.node.InnerNodeCoordinator;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNode$$ExternalSyntheticLambda1;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.AdjustedSemanticsNode;
import androidx.compose.ui.semantics.LiveRegionMode;
import androidx.compose.ui.semantics.ProgressBarRangeInfo;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.ScrollAxisRange;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsNodeKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsSortKt;
import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.AnnotatedStringKt;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextLinkStyles;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.UrlAnnotation;
import androidx.compose.ui.text.VerbatimTtsAnnotation;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.platform.ComposeClickableSpan;
import androidx.compose.ui.text.style.ColorStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.ListUtilsKt;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import androidx.core.app.ActivityCompat$$ExternalSyntheticLambda0;
import androidx.core.os.BuildCompat;
import androidx.core.provider.CallbackWrapper;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat$Api34Impl;
import androidx.datastore.core.AtomicInt;
import androidx.emoji2.text.EmojiProcessor;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import coil3.ComponentRegistry$Builder$$ExternalSyntheticLambda2;
import coil3.Extras;
import coil3.size.SizeKt;
import com.google.common.math.IntMath;
import com.metrolist.music.db.DatabaseDao_Impl;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.view.CropImageView;
import dagger.hilt.EntryPoints;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import io.ktor.utils.io.ByteChannelKt;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Function;
import kotlin.ResultKt;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatRange;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class AndroidComposeViewAccessibilityDelegateCompat extends AccessibilityDelegateCompat implements View.OnAttachStateChangeListener, AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener {
    public static final MutableIntList AccessibilityActionsResourceIds = IntListKt.intListOf(R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31);
    public final String ExtraDataTestTraversalAfterVal;
    public final String ExtraDataTestTraversalBeforeVal;
    public int accessibilityCursorPosition;
    public int accessibilityFocusedVirtualViewId;
    public final SparseArrayCompat actionIdToLabel;
    public final BufferedChannel boundsUpdateChannel;
    public boolean checkingForSemanticsChanges;
    public MutableIntObjectMap currentSemanticsNodes;
    public boolean currentSemanticsNodesInvalidated;
    public AccessibilityNodeInfoCompat currentlyAccessibilityFocusedANI;
    public AccessibilityNodeInfoCompat currentlyFocusedANI;
    public final MutableIntIntMap drawingOrder;
    public int focusedVirtualViewId;
    public final MutableIntIntMap idToAfterMap;
    public final MutableIntIntMap idToBeforeMap;
    public final SparseArrayCompat labelToActionId;
    public final ComposeAccessibilityNodeProvider nodeProvider;
    public final MutableIntSet paneDisplayed;
    public final MutableIntObjectMap pendingHorizontalScrollEvents;
    public PendingTextTraversedEvent pendingTextTraversedEvent;
    public final MutableIntObjectMap pendingVerticalScrollEvents;
    public final MutableIntObjectMap previousSemanticsNodes;
    public SemanticsNodeCopy previousSemanticsRoot;
    public Integer previousTraversedNode;
    public final AndroidComposeViewAccessibilityDelegateCompat$$ExternalSyntheticLambda2 scheduleScrollEventIfNeededLambda;
    public final ArrayList scrollObservationScopes;
    public final ActivityCompat$$ExternalSyntheticLambda0 semanticsChangeChecker;
    public boolean sendingFocusAffectingEvent;
    public final ArraySet subtreeChangedLayoutNodes;
    public final EmojiProcessor urlSpanCache;
    public final AndroidComposeView view;
    public int hoveredVirtualViewId = Integer.MIN_VALUE;
    public final AndroidComposeViewAccessibilityDelegateCompat$$ExternalSyntheticLambda2 onSendAccessibilityEvent = new AndroidComposeViewAccessibilityDelegateCompat$$ExternalSyntheticLambda2(this, 0);
    public long SendRecurringAccessibilityEventsIntervalMillis = 100;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public abstract class Api37Impl {
        /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static final void setExtraRenderingInfo(SemanticsNode semanticsNode, AccessibilityNodeInfo accessibilityNodeInfo) {
            Integer numValueOf;
            AnnotatedString annotatedString;
            Object obj;
            SpanStyle spanStyle;
            LayoutNode layoutNode = semanticsNode.layoutNode;
            SemanticsConfiguration semanticsConfiguration = semanticsNode.unmergedConfig;
            Owner owner = layoutNode.owner;
            Integer numValueOf2 = null;
            if ((owner instanceof AndroidComposeView ? (AndroidComposeView) owner : null) == null) {
                return;
            }
            AccessibilityNodeInfo.ExtraRenderingInfo.Builder builder = new AccessibilityNodeInfo.ExtraRenderingInfo.Builder();
            TextLayoutResult textLayoutResult = InvertMatrixKt.getTextLayoutResult(semanticsConfiguration);
            if (textLayoutResult != null) {
                long jM752getColor0d7_KjU = textLayoutResult.layoutInput.style.m752getColor0d7_KjU();
                numValueOf = jM752getColor0d7_KjU != 16 ? Integer.valueOf(ColorKt.m498toArgb8_81llA(jM752getColor0d7_KjU)) : null;
            }
            if (numValueOf != null) {
                builder.setTextColor(numValueOf.intValue());
            }
            Object obj2 = semanticsConfiguration.props.get(SemanticsProperties.Text);
            if (obj2 == null) {
                obj2 = null;
            }
            List list = (List) obj2;
            if (list != null && (annotatedString = (AnnotatedString) CollectionsKt.firstOrNull(list)) != null) {
                List linkAnnotations = annotatedString.getLinkAnnotations(annotatedString.text.length());
                ArrayList arrayList = new ArrayList(linkAnnotations.size());
                int size = linkAnnotations.size();
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    TextLinkStyles styles = ((LinkAnnotation) ((AnnotatedString.Range) linkAnnotations.get(i2)).item).getStyles();
                    Color color = (styles == null || (spanStyle = styles.style) == null) ? null : new Color(spanStyle.textForegroundStyle.mo768getColor0d7_KjU());
                    if (color != null) {
                        arrayList.add(color);
                    }
                }
                int size2 = arrayList.size();
                while (true) {
                    if (i >= size2) {
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i);
                    if (((Color) obj).value != 16) {
                        break;
                    } else {
                        i++;
                    }
                }
                Color color2 = (Color) obj;
                if (color2 != null) {
                    numValueOf2 = Integer.valueOf(ColorKt.m498toArgb8_81llA(color2.value));
                }
            }
            if (numValueOf2 != null) {
                builder.setLinkTextColor(numValueOf2.intValue());
            }
            accessibilityNodeInfo.setExtraRenderingInfo(builder.build());
        }

        public static final void setInputTextSuggestionTextChangeTypes(SemanticsNode semanticsNode, AccessibilityEvent accessibilityEvent) {
            SemanticsConfiguration semanticsConfiguration = semanticsNode.unmergedConfig;
            Object obj = semanticsConfiguration.props.get(SemanticsProperties.InputTextSuggestionState);
            if (obj == null) {
                obj = null;
            }
            if (obj != null) {
                PathKt$$ExternalSyntheticBUOutline0.m();
            } else {
                Object obj2 = semanticsConfiguration.props.get(SemanticsProperties.TextCompositionRange);
                accessibilityEvent.setTextChangeTypes((((TextRange) (obj2 != null ? obj2 : null)) != null ? 1 : 0) | accessibilityEvent.getTextChangeTypes());
            }
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class ComposeAccessibilityNodeProvider extends AtomicInt {
        public ComposeAccessibilityNodeProvider() {
            super((byte) 6);
        }

        @Override // androidx.datastore.core.AtomicInt
        public final void addExtraDataToAccessibilityNodeInfo(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, String str, Bundle bundle) {
            AndroidComposeViewAccessibilityDelegateCompat.this.addExtraDataToAccessibilityNodeInfoHelper(i, accessibilityNodeInfoCompat, str, bundle);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0085  */
        /* JADX WARN: Removed duplicated region for block: B:424:0x0862  */
        /* JADX WARN: Removed duplicated region for block: B:444:0x08a3  */
        /* JADX WARN: Removed duplicated region for block: B:447:0x08a8  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x002c  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x0182  */
        /* JADX WARN: Type inference failed for: r14v27, types: [androidx.compose.ui.semantics.SemanticsNode[], java.lang.Object[]] */
        /* JADX WARN: Type inference failed for: r3v32, types: [kotlin.collections.EmptyList] */
        /* JADX WARN: Type inference failed for: r3v33, types: [java.util.Collection, java.util.List] */
        /* JADX WARN: Type inference failed for: r3v37, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r9v86, types: [androidx.compose.ui.semantics.SemanticsNode] */
        @Override // androidx.datastore.core.AtomicInt
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final AccessibilityNodeInfoCompat createAccessibilityNodeInfo(int i) {
            AndroidComposeView androidComposeView;
            SparseArrayCompat sparseArrayCompat;
            boolean z;
            AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat;
            SemanticsNode semanticsNode;
            SemanticsConfiguration semanticsConfiguration;
            Role role;
            LayoutNode layoutNode;
            AccessibilityNodeInfo accessibilityNodeInfo;
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat;
            SpannableString spannableString;
            AccessibilityNodeInfo accessibilityNodeInfo2;
            AccessibilityNodeInfo accessibilityNodeInfo3;
            Role role2;
            int i2;
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat2;
            int i3;
            AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat2;
            SemanticsNode parent;
            boolean z2;
            AndroidComposeView androidComposeView2;
            LayoutNode layoutNode2;
            CharSequence text;
            boolean z3;
            boolean zAreEqual;
            boolean zBooleanValue;
            ArrayList arrayList;
            int i4;
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat3;
            AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat3 = AndroidComposeViewAccessibilityDelegateCompat.this;
            AndroidComposeView androidComposeView3 = androidComposeViewAccessibilityDelegateCompat3.view;
            if (((LifecycleRegistry) androidComposeView3.getComposeViewContext().getLifecycleOwner$ui().getLifecycle()).state == Lifecycle.State.DESTROYED) {
                accessibilityNodeInfoCompat3 = !androidComposeViewAccessibilityDelegateCompat3.isAccessibilityEnabled() ? new AccessibilityNodeInfoCompat(AccessibilityNodeInfo.obtain()) : null;
                androidComposeViewAccessibilityDelegateCompat2 = androidComposeViewAccessibilityDelegateCompat3;
                accessibilityNodeInfoCompat2 = accessibilityNodeInfoCompat3;
                i3 = i;
            } else {
                AdjustedSemanticsNode adjustedSemanticsNode = (AdjustedSemanticsNode) androidComposeViewAccessibilityDelegateCompat3.getCurrentSemanticsNodes().get(i);
                if (adjustedSemanticsNode == null) {
                    if (!androidComposeViewAccessibilityDelegateCompat3.isAccessibilityEnabled()) {
                        accessibilityNodeInfoCompat3 = new AccessibilityNodeInfoCompat(AccessibilityNodeInfo.obtain());
                    }
                    androidComposeViewAccessibilityDelegateCompat2 = androidComposeViewAccessibilityDelegateCompat3;
                    accessibilityNodeInfoCompat2 = accessibilityNodeInfoCompat3;
                    i3 = i;
                } else {
                    SemanticsNode semanticsNode2 = adjustedSemanticsNode.semanticsNode;
                    SemanticsConfiguration config = semanticsNode2.getConfig();
                    LayoutNode layoutNode3 = semanticsNode2.layoutNode;
                    Object obj = config.props.get(SemanticsProperties.IsSensitiveData);
                    if (obj == null) {
                        obj = null;
                    }
                    boolean zAreEqual2 = Intrinsics.areEqual(obj, Boolean.TRUE);
                    if (zAreEqual2) {
                        if (Build.VERSION.SDK_INT >= 34 ? TextViewCompat$Api34Impl.isRequestFromAccessibilityTool(androidComposeView3.getComposeViewContext().accessibilityManager.accessibilityManager) : true) {
                            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
                            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat4 = new AccessibilityNodeInfoCompat(accessibilityNodeInfoObtain);
                            int i5 = Build.VERSION.SDK_INT;
                            if (i5 >= 34) {
                                TextViewCompat$Api34Impl.setAccessibilityDataSensitive(accessibilityNodeInfoObtain, zAreEqual2);
                            } else {
                                accessibilityNodeInfoCompat4.setBooleanProperty(64, zAreEqual2);
                            }
                            if (i == -1) {
                                Object parentForAccessibility = androidComposeView3.getParentForAccessibility();
                                View view = parentForAccessibility instanceof View ? (View) parentForAccessibility : null;
                                accessibilityNodeInfoCompat4.mParentVirtualDescendantId = -1;
                                accessibilityNodeInfoObtain.setParent(view);
                            } else {
                                SemanticsNode parent2 = semanticsNode2.getParent();
                                Integer numValueOf = parent2 != null ? Integer.valueOf(parent2.id) : null;
                                if (numValueOf == null) {
                                    InlineClassHelperKt.throwIllegalStateExceptionForNullCheck("semanticsNode " + i + " has null parent");
                                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2();
                                    return null;
                                }
                                int iIntValue = numValueOf.intValue();
                                if (iIntValue == androidComposeView3.getSemanticsOwner().getUnmergedRootSemanticsNode().id) {
                                    iIntValue = -1;
                                }
                                accessibilityNodeInfoCompat4.mParentVirtualDescendantId = iIntValue;
                                accessibilityNodeInfoObtain.setParent(androidComposeView3, iIntValue);
                            }
                            accessibilityNodeInfoCompat4.mVirtualDescendantId = i;
                            accessibilityNodeInfoObtain.setSource(androidComposeView3, i);
                            accessibilityNodeInfoObtain.setBoundsInScreen(androidComposeViewAccessibilityDelegateCompat3.boundsInScreen(adjustedSemanticsNode));
                            SparseArrayCompat sparseArrayCompat2 = androidComposeViewAccessibilityDelegateCompat3.labelToActionId;
                            Resources resources = androidComposeView3.getContext().getResources();
                            AdjustedSemanticsNode adjustedSemanticsNode2 = (AdjustedSemanticsNode) androidComposeViewAccessibilityDelegateCompat3.getCurrentSemanticsNodes().get(i);
                            boolean z4 = adjustedSemanticsNode2 != null && adjustedSemanticsNode2.isInMergingHiddenSubtree;
                            accessibilityNodeInfoCompat4.setClassName("android.view.View");
                            SemanticsConfiguration semanticsConfiguration2 = semanticsNode2.unmergedConfig;
                            MutableScatterMap mutableScatterMap = semanticsConfiguration2.props;
                            if (mutableScatterMap.containsKey(SemanticsProperties.EditableText)) {
                                accessibilityNodeInfoCompat4.setClassName("android.widget.EditText");
                            }
                            if (mutableScatterMap.containsKey(SemanticsProperties.Text)) {
                                accessibilityNodeInfoCompat4.setClassName("android.widget.TextView");
                            }
                            Object obj2 = mutableScatterMap.get(SemanticsProperties.Role);
                            if (obj2 == null) {
                                obj2 = null;
                            }
                            Role role3 = (Role) obj2;
                            if (role3 != null) {
                                byte b = role3.value;
                                if (semanticsNode2.isFake$ui() || semanticsNode2.getChildren$ui((4 & 1) != 0 ? !semanticsNode2.mergingEnabled : false, (4 & 2) == 0).isEmpty()) {
                                    androidComposeView = androidComposeView3;
                                    if (b == 4) {
                                        accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.tab));
                                    } else if (b == 2) {
                                        accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.switch_role));
                                    } else {
                                        String strM713toLegacyClassNameV4PA4sw = InvertMatrixKt.m713toLegacyClassNameV4PA4sw(b);
                                        if (b != 5 || InvertMatrixKt.isUnmergedLeafNode(semanticsNode2) || semanticsConfiguration2.isMergingSemanticsOfDescendants) {
                                            accessibilityNodeInfoCompat4.setClassName(strM713toLegacyClassNameV4PA4sw);
                                        }
                                    }
                                } else {
                                    androidComposeView = androidComposeView3;
                                }
                                accessibilityNodeInfoObtain.setPackageName(androidComposeView.getContext().getPackageName());
                                accessibilityNodeInfoObtain.setImportantForAccessibility(SemanticsNodeKt.isImportantForAccessibility(semanticsNode2));
                                boolean zIsRequestFromAccessibilityTool = i5 >= 34 ? TextViewCompat$Api34Impl.isRequestFromAccessibilityTool(androidComposeView.getComposeViewContext().accessibilityManager.accessibilityManager) : true;
                                Object obj3 = mutableScatterMap.get(SemanticsProperties.IsTraversalGroup);
                                if (obj3 == null) {
                                    obj3 = Boolean.FALSE;
                                }
                                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                                boolean z5 = semanticsConfiguration2.isMergingSemanticsOfDescendants;
                                List children$ui = semanticsNode2.getChildren$ui((4 & 1) != 0 ? !semanticsNode2.mergingEnabled : false, (4 & 2) == 0);
                                int size = children$ui.size();
                                if (zBooleanValue2 && z5 && size > 1) {
                                    int size2 = children$ui.size();
                                    z = z4;
                                    ?? r14 = new SemanticsNode[size2];
                                    sparseArrayCompat = sparseArrayCompat2;
                                    for (int i6 = 0; i6 < size2; i6++) {
                                        r14[i6] = children$ui.get(i6);
                                    }
                                    Comparator[] comparatorArr = SemanticsSortKt.semanticComparators;
                                    LayoutNode$$ExternalSyntheticLambda1 layoutNode$$ExternalSyntheticLambda1 = new LayoutNode$$ExternalSyntheticLambda1((byte) 4);
                                    if (size2 > 1) {
                                        Arrays.sort(r14, layoutNode$$ExternalSyntheticLambda1);
                                    }
                                    int i7 = 0;
                                    int i8 = 0;
                                    while (i7 < size) {
                                        ?? r9 = r14[i7];
                                        int i9 = i7;
                                        int i10 = size;
                                        AdjustedSemanticsNode adjustedSemanticsNode3 = (AdjustedSemanticsNode) androidComposeViewAccessibilityDelegateCompat3.getCurrentSemanticsNodes().get(r9.id);
                                        if (adjustedSemanticsNode3 != null && r9.id != -1) {
                                            androidComposeViewAccessibilityDelegateCompat3.addChildToNodeInfo(adjustedSemanticsNode3, accessibilityNodeInfoCompat4, zIsRequestFromAccessibilityTool, i8);
                                            i8++;
                                        }
                                        i7 = i9 + 1;
                                        size = i10;
                                    }
                                } else {
                                    sparseArrayCompat = sparseArrayCompat2;
                                    z = z4;
                                    int size3 = children$ui.size();
                                    int i11 = 0;
                                    int i12 = 0;
                                    while (i11 < size3) {
                                        SemanticsNode semanticsNode3 = (SemanticsNode) children$ui.get(i11);
                                        int i13 = size3;
                                        List list = children$ui;
                                        AdjustedSemanticsNode adjustedSemanticsNode4 = (AdjustedSemanticsNode) androidComposeViewAccessibilityDelegateCompat3.getCurrentSemanticsNodes().get(semanticsNode3.id);
                                        if (adjustedSemanticsNode4 != null && semanticsNode3.id != -1) {
                                            androidComposeViewAccessibilityDelegateCompat3.addChildToNodeInfo(adjustedSemanticsNode4, accessibilityNodeInfoCompat4, zIsRequestFromAccessibilityTool, i12);
                                            i12++;
                                        }
                                        i11++;
                                        size3 = i13;
                                        children$ui = list;
                                    }
                                }
                                int i14 = androidComposeViewAccessibilityDelegateCompat3.accessibilityFocusedVirtualViewId;
                                AccessibilityNodeInfo accessibilityNodeInfo4 = accessibilityNodeInfoCompat4.mInfo;
                                if (i == i14) {
                                    accessibilityNodeInfo4.setAccessibilityFocused(true);
                                    accessibilityNodeInfoCompat4.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLEAR_ACCESSIBILITY_FOCUS);
                                } else {
                                    accessibilityNodeInfo4.setAccessibilityFocused(false);
                                    accessibilityNodeInfoCompat4.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_ACCESSIBILITY_FOCUS);
                                }
                                AnnotatedString infoText = InvertMatrixKt.getInfoText(semanticsNode2);
                                if (infoText != null) {
                                    androidComposeView.getFontFamilyResolver();
                                    Density density = androidComposeView.getDensity();
                                    EmojiProcessor emojiProcessor = androidComposeViewAccessibilityDelegateCompat3.urlSpanCache;
                                    String str = infoText.text;
                                    List list2 = infoText.annotations;
                                    SpannableString spannableString2 = new SpannableString(str);
                                    ArrayList arrayList2 = infoText.spanStylesOrNull;
                                    layoutNode = layoutNode3;
                                    if (arrayList2 != null) {
                                        int size4 = arrayList2.size();
                                        androidComposeViewAccessibilityDelegateCompat = androidComposeViewAccessibilityDelegateCompat3;
                                        int i15 = 0;
                                        while (i15 < size4) {
                                            int i16 = i15;
                                            AnnotatedString.Range range = (AnnotatedString.Range) arrayList2.get(i15);
                                            int i17 = size4;
                                            SpanStyle spanStyle = (SpanStyle) range.item;
                                            ArrayList arrayList3 = arrayList2;
                                            int i18 = range.start;
                                            int i19 = range.end;
                                            SemanticsConfiguration semanticsConfiguration3 = semanticsConfiguration2;
                                            Role role4 = role3;
                                            long jMo768getColor0d7_KjU = spanStyle.textForegroundStyle.mo768getColor0d7_KjU();
                                            AccessibilityNodeInfo accessibilityNodeInfo5 = accessibilityNodeInfoObtain;
                                            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat5 = accessibilityNodeInfoCompat4;
                                            long j = spanStyle.fontSize;
                                            FontWeight fontWeight = spanStyle.fontWeight;
                                            FontStyle fontStyle = spanStyle.fontStyle;
                                            TextGeometricTransform textGeometricTransform = spanStyle.textGeometricTransform;
                                            LocaleList localeList = spanStyle.localeList;
                                            AccessibilityNodeInfo accessibilityNodeInfo6 = accessibilityNodeInfo4;
                                            SemanticsNode semanticsNode4 = semanticsNode2;
                                            long j2 = spanStyle.background;
                                            TextDecoration textDecoration = spanStyle.textDecoration;
                                            TextForegroundStyle colorStyle = spanStyle.textForegroundStyle;
                                            EmojiProcessor emojiProcessor2 = emojiProcessor;
                                            if (!ULong.m1869equalsimpl0(jMo768getColor0d7_KjU, colorStyle.mo768getColor0d7_KjU())) {
                                                colorStyle = jMo768getColor0d7_KjU != 16 ? new ColorStyle(jMo768getColor0d7_KjU) : TextForegroundStyle.Unspecified.INSTANCE;
                                            }
                                            SizeKt.m871setColorRPmYEkk(spannableString2, colorStyle.mo768getColor0d7_KjU(), i18, i19);
                                            SpannableString spannableString3 = spannableString2;
                                            SizeKt.m872setFontSizeKmRG4DE(spannableString3, j, density, i18, i19);
                                            if (fontWeight == null && fontStyle == null) {
                                                i4 = 33;
                                            } else {
                                                StyleSpan styleSpan = new StyleSpan(DatabaseDao_Impl.AnonymousClass17.m1061getAndroidTypefaceStyleFO1MlWM(fontWeight == null ? FontWeight.Normal : fontWeight, fontStyle != null ? fontStyle.value : 0));
                                                i4 = 33;
                                                spannableString3.setSpan(styleSpan, i18, i19, 33);
                                            }
                                            if (textDecoration != null) {
                                                int i20 = textDecoration.mask;
                                                if ((i20 | 1) == i20) {
                                                    spannableString3.setSpan(new UnderlineSpan(), i18, i19, i4);
                                                }
                                                if ((i20 | 2) == i20) {
                                                    spannableString3.setSpan(new StrikethroughSpan(), i18, i19, i4);
                                                }
                                            }
                                            if (textGeometricTransform != null) {
                                                spannableString3.setSpan(new ScaleXSpan(textGeometricTransform.scaleX), i18, i19, i4);
                                            }
                                            SizeKt.setLocaleList(spannableString3, localeList, i18, i19);
                                            if (j2 != 16) {
                                                spannableString3.setSpan(new BackgroundColorSpan(ColorKt.m498toArgb8_81llA(j2)), i18, i19, i4);
                                            }
                                            spannableString2 = spannableString3;
                                            i15 = i16 + 1;
                                            size4 = i17;
                                            arrayList2 = arrayList3;
                                            semanticsConfiguration2 = semanticsConfiguration3;
                                            role3 = role4;
                                            accessibilityNodeInfoCompat4 = accessibilityNodeInfoCompat5;
                                            accessibilityNodeInfoObtain = accessibilityNodeInfo5;
                                            semanticsNode2 = semanticsNode4;
                                            accessibilityNodeInfo4 = accessibilityNodeInfo6;
                                            emojiProcessor = emojiProcessor2;
                                        }
                                    } else {
                                        androidComposeViewAccessibilityDelegateCompat = androidComposeViewAccessibilityDelegateCompat3;
                                    }
                                    AccessibilityNodeInfo accessibilityNodeInfo7 = accessibilityNodeInfo4;
                                    semanticsNode = semanticsNode2;
                                    semanticsConfiguration = semanticsConfiguration2;
                                    role = role3;
                                    EmojiProcessor emojiProcessor3 = emojiProcessor;
                                    SpannableString spannableString4 = spannableString2;
                                    accessibilityNodeInfo = accessibilityNodeInfoObtain;
                                    accessibilityNodeInfoCompat = accessibilityNodeInfoCompat4;
                                    int length = str.length();
                                    ?? arrayList4 = EmptyList.INSTANCE;
                                    if (list2 != null) {
                                        arrayList = new ArrayList(list2.size());
                                        int size5 = list2.size();
                                        for (int i21 = 0; i21 < size5; i21++) {
                                            Object obj4 = list2.get(i21);
                                            AnnotatedString.Range range2 = (AnnotatedString.Range) obj4;
                                            if ((range2.item instanceof VerbatimTtsAnnotation) && AnnotatedStringKt.intersect(0, length, range2.start, range2.end)) {
                                                arrayList.add(obj4);
                                            }
                                        }
                                    } else {
                                        arrayList = arrayList4;
                                    }
                                    int size6 = arrayList.size();
                                    for (int i22 = 0; i22 < size6; i22++) {
                                        AnnotatedString.Range range3 = (AnnotatedString.Range) arrayList.get(i22);
                                        VerbatimTtsAnnotation verbatimTtsAnnotation = (VerbatimTtsAnnotation) range3.item;
                                        int i23 = range3.start;
                                        int i24 = range3.end;
                                        if (!(verbatimTtsAnnotation instanceof VerbatimTtsAnnotation)) {
                                            PathKt$$ExternalSyntheticBUOutline0.m$1();
                                            return null;
                                        }
                                        spannableString4.setSpan(new TtsSpan.VerbatimBuilder(verbatimTtsAnnotation.verbatim).build(), i23, i24, 33);
                                    }
                                    int length2 = str.length();
                                    if (list2 != null) {
                                        arrayList4 = new ArrayList(list2.size());
                                        int size7 = list2.size();
                                        for (int i25 = 0; i25 < size7; i25++) {
                                            Object obj5 = list2.get(i25);
                                            AnnotatedString.Range range4 = (AnnotatedString.Range) obj5;
                                            if ((range4.item instanceof UrlAnnotation) && AnnotatedStringKt.intersect(0, length2, range4.start, range4.end)) {
                                                arrayList4.add(obj5);
                                            }
                                        }
                                    }
                                    int size8 = arrayList4.size();
                                    int i26 = 0;
                                    while (i26 < size8) {
                                        AnnotatedString.Range range5 = (AnnotatedString.Range) arrayList4.get(i26);
                                        UrlAnnotation urlAnnotation = (UrlAnnotation) range5.item;
                                        int i27 = range5.start;
                                        int i28 = range5.end;
                                        EmojiProcessor emojiProcessor4 = emojiProcessor3;
                                        WeakHashMap weakHashMap = (WeakHashMap) emojiProcessor4.mSpanFactory;
                                        Object uRLSpan = weakHashMap.get(urlAnnotation);
                                        if (uRLSpan == null) {
                                            uRLSpan = new URLSpan(urlAnnotation.url);
                                            weakHashMap.put(urlAnnotation, uRLSpan);
                                        }
                                        spannableString4.setSpan((URLSpan) uRLSpan, i27, i28, 33);
                                        i26++;
                                        emojiProcessor3 = emojiProcessor4;
                                    }
                                    EmojiProcessor emojiProcessor5 = emojiProcessor3;
                                    List linkAnnotations = infoText.getLinkAnnotations(str.length());
                                    int size9 = linkAnnotations.size();
                                    for (int i29 = 0; i29 < size9; i29++) {
                                        AnnotatedString.Range range6 = (AnnotatedString.Range) linkAnnotations.get(i29);
                                        int i30 = range6.start;
                                        Object obj6 = range6.item;
                                        int i31 = range6.end;
                                        if (i30 != i31) {
                                            LinkAnnotation linkAnnotation = (LinkAnnotation) obj6;
                                            if ((linkAnnotation instanceof LinkAnnotation.Url) && ((LinkAnnotation.Url) linkAnnotation).linkInteractionListener == null) {
                                                obj6.getClass();
                                                LinkAnnotation.Url url = (LinkAnnotation.Url) obj6;
                                                AnnotatedString.Range range7 = new AnnotatedString.Range(i30, i31, url);
                                                WeakHashMap weakHashMap2 = (WeakHashMap) emojiProcessor5.mMetadataRepo;
                                                Object uRLSpan2 = weakHashMap2.get(range7);
                                                if (uRLSpan2 == null) {
                                                    uRLSpan2 = new URLSpan(url.url);
                                                    weakHashMap2.put(range7, uRLSpan2);
                                                }
                                                spannableString4.setSpan((URLSpan) uRLSpan2, i30, i31, 33);
                                            } else {
                                                WeakHashMap weakHashMap3 = (WeakHashMap) emojiProcessor5.mGlyphChecker;
                                                Object composeClickableSpan = weakHashMap3.get(range6);
                                                if (composeClickableSpan == null) {
                                                    composeClickableSpan = new ComposeClickableSpan(linkAnnotation);
                                                    weakHashMap3.put(range6, composeClickableSpan);
                                                }
                                                spannableString4.setSpan((ClickableSpan) composeClickableSpan, i30, i31, 33);
                                            }
                                        }
                                    }
                                    spannableString = (SpannableString) AndroidComposeViewAccessibilityDelegateCompat.trimToSize(spannableString4);
                                    accessibilityNodeInfo2 = accessibilityNodeInfo7;
                                } else {
                                    androidComposeViewAccessibilityDelegateCompat = androidComposeViewAccessibilityDelegateCompat3;
                                    semanticsNode = semanticsNode2;
                                    semanticsConfiguration = semanticsConfiguration2;
                                    role = role3;
                                    layoutNode = layoutNode3;
                                    accessibilityNodeInfo = accessibilityNodeInfoObtain;
                                    accessibilityNodeInfoCompat = accessibilityNodeInfoCompat4;
                                    spannableString = null;
                                    accessibilityNodeInfo2 = accessibilityNodeInfo4;
                                }
                                accessibilityNodeInfo2.setText(spannableString);
                                SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.Error;
                                if (mutableScatterMap.containsKey(semanticsPropertyKey)) {
                                    accessibilityNodeInfo3 = accessibilityNodeInfo;
                                    accessibilityNodeInfo3.setContentInvalid(true);
                                    Object obj7 = mutableScatterMap.get(semanticsPropertyKey);
                                    if (obj7 == null) {
                                        obj7 = null;
                                    }
                                    accessibilityNodeInfo3.setError((CharSequence) obj7);
                                } else {
                                    accessibilityNodeInfo3 = accessibilityNodeInfo;
                                }
                                SemanticsNode semanticsNode5 = semanticsNode;
                                String infoStateDescriptionOrNull = InvertMatrixKt.getInfoStateDescriptionOrNull(semanticsNode5, resources);
                                if (Build.VERSION.SDK_INT >= 30) {
                                    BuildCompat.Api30Impl.setStateDescription(accessibilityNodeInfo2, infoStateDescriptionOrNull);
                                } else {
                                    accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", infoStateDescriptionOrNull);
                                }
                                accessibilityNodeInfo3.setCheckable(InvertMatrixKt.getInfoIsCheckable(semanticsNode5));
                                Object obj8 = mutableScatterMap.get(SemanticsProperties.ToggleableState);
                                if (obj8 == null) {
                                    obj8 = null;
                                }
                                ToggleableState toggleableState = (ToggleableState) obj8;
                                if (toggleableState != null) {
                                    if (toggleableState == ToggleableState.On) {
                                        accessibilityNodeInfo2.setChecked(true);
                                    } else if (toggleableState == ToggleableState.Off) {
                                        accessibilityNodeInfo2.setChecked(false);
                                    }
                                }
                                Object obj9 = mutableScatterMap.get(SemanticsProperties.Selected);
                                if (obj9 == null) {
                                    obj9 = null;
                                }
                                Boolean bool = (Boolean) obj9;
                                if (bool != null) {
                                    boolean zBooleanValue3 = bool.booleanValue();
                                    if (role == null) {
                                        role2 = role;
                                        i2 = 4;
                                    } else {
                                        role2 = role;
                                        i2 = 4;
                                        if (role2.value == 4) {
                                            accessibilityNodeInfo3.setSelected(zBooleanValue3);
                                        }
                                    }
                                    accessibilityNodeInfo2.setChecked(zBooleanValue3);
                                } else {
                                    role2 = role;
                                    i2 = 4;
                                }
                                SemanticsConfiguration semanticsConfiguration4 = semanticsConfiguration;
                                if (!semanticsConfiguration4.isMergingSemanticsOfDescendants || semanticsNode5.getChildren$ui((4 & 1) != 0 ? !semanticsNode5.mergingEnabled : false, (4 & 2) == 0).isEmpty()) {
                                    Object obj10 = mutableScatterMap.get(SemanticsProperties.ContentDescription);
                                    if (obj10 == null) {
                                        obj10 = null;
                                    }
                                    List list3 = (List) obj10;
                                    accessibilityNodeInfo3.setContentDescription(list3 != null ? (String) CollectionsKt.firstOrNull(list3) : null);
                                }
                                Object obj11 = mutableScatterMap.get(SemanticsProperties.TestTag);
                                if (obj11 == null) {
                                    obj11 = null;
                                }
                                String str2 = (String) obj11;
                                if (str2 != null) {
                                    SemanticsNode parent3 = semanticsNode5;
                                    while (true) {
                                        if (parent3 == null) {
                                            zBooleanValue = false;
                                            break;
                                        }
                                        SemanticsConfiguration semanticsConfiguration5 = parent3.unmergedConfig;
                                        SemanticsPropertyKey semanticsPropertyKey2 = SemanticsNodeKt.TestTagsAsResourceId;
                                        if (semanticsConfiguration5.props.containsKey(semanticsPropertyKey2)) {
                                            zBooleanValue = ((Boolean) semanticsConfiguration5.get(semanticsPropertyKey2)).booleanValue();
                                            break;
                                        }
                                        parent3 = parent3.getParent();
                                    }
                                    if (zBooleanValue) {
                                        accessibilityNodeInfo3.setViewIdResourceName(str2);
                                    }
                                }
                                Object obj12 = mutableScatterMap.get(SemanticsProperties.HintText);
                                if (obj12 == null) {
                                    obj12 = null;
                                }
                                String str3 = (String) obj12;
                                if (str3 != null) {
                                    accessibilityNodeInfo3.setHintText(str3);
                                }
                                Object obj13 = mutableScatterMap.get(SemanticsProperties.Heading);
                                if (obj13 == null) {
                                    obj13 = null;
                                }
                                if (((Unit) obj13) != null) {
                                    accessibilityNodeInfoCompat2 = accessibilityNodeInfoCompat;
                                    accessibilityNodeInfoCompat2.setHeading(true);
                                } else {
                                    accessibilityNodeInfoCompat2 = accessibilityNodeInfoCompat;
                                }
                                Object obj14 = mutableScatterMap.get(SemanticsProperties.TextEntryKey);
                                if (obj14 == null) {
                                    obj14 = null;
                                }
                                if (((Unit) obj14) != null) {
                                    accessibilityNodeInfoCompat2.setTextEntryKey();
                                }
                                i3 = i;
                                androidComposeViewAccessibilityDelegateCompat2 = androidComposeViewAccessibilityDelegateCompat;
                                if (i3 != -1) {
                                    int orDefault = androidComposeViewAccessibilityDelegateCompat2.drawingOrder.getOrDefault(semanticsNode5.id, -1);
                                    if (orDefault != -1) {
                                        accessibilityNodeInfo3.setDrawingOrder(orDefault);
                                    } else {
                                        Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                                    }
                                }
                                accessibilityNodeInfo3.setPassword(mutableScatterMap.containsKey(SemanticsProperties.Password));
                                Object obj15 = mutableScatterMap.get(SemanticsProperties.IsEditable);
                                if (obj15 == null) {
                                    obj15 = null;
                                }
                                Boolean bool2 = Boolean.TRUE;
                                accessibilityNodeInfo3.setEditable(Intrinsics.areEqual(obj15, bool2));
                                Object obj16 = mutableScatterMap.get(SemanticsProperties.MaxTextLength);
                                if (obj16 == null) {
                                    obj16 = null;
                                }
                                Integer num = (Integer) obj16;
                                accessibilityNodeInfo3.setMaxTextLength(num != null ? num.intValue() : -1);
                                accessibilityNodeInfo3.setEnabled(InvertMatrixKt.enabled(semanticsNode5));
                                SemanticsPropertyKey semanticsPropertyKey3 = SemanticsProperties.Focused;
                                accessibilityNodeInfo3.setFocusable(mutableScatterMap.containsKey(semanticsPropertyKey3));
                                if (accessibilityNodeInfo3.isFocusable()) {
                                    accessibilityNodeInfo3.setFocused(((Boolean) semanticsConfiguration4.get(semanticsPropertyKey3)).booleanValue());
                                    if (accessibilityNodeInfo3.isFocused()) {
                                        accessibilityNodeInfo2.addAction(2);
                                        androidComposeViewAccessibilityDelegateCompat2.focusedVirtualViewId = i3;
                                    } else {
                                        accessibilityNodeInfo2.addAction(1);
                                    }
                                }
                                accessibilityNodeInfo2.setVisibleToUser((SemanticsNodeKt.isHidden(semanticsNode5) || z) ? false : true);
                                if (semanticsNode5.isFake$ui()) {
                                    parent = semanticsNode5.getParent();
                                    parent.getClass();
                                } else {
                                    parent = semanticsNode5;
                                }
                                if (parent.getTouchBoundsInRoot().isEmpty()) {
                                    accessibilityNodeInfo2.setVisibleToUser(false);
                                }
                                Object obj17 = mutableScatterMap.get(SemanticsProperties.LiveRegion);
                                if (obj17 == null) {
                                    obj17 = null;
                                }
                                LiveRegionMode liveRegionMode = (LiveRegionMode) obj17;
                                if (liveRegionMode != null) {
                                    boolean z6 = liveRegionMode.value;
                                    accessibilityNodeInfo3.setLiveRegion((z6 && z6) ? 2 : 1);
                                }
                                accessibilityNodeInfo2.setClickable(false);
                                Object obj18 = mutableScatterMap.get(SemanticsActions.OnClick);
                                if (obj18 == null) {
                                    obj18 = null;
                                }
                                AccessibilityAction accessibilityAction = (AccessibilityAction) obj18;
                                if (accessibilityAction != null) {
                                    Object obj19 = mutableScatterMap.get(SemanticsProperties.Selected);
                                    if (obj19 == null) {
                                        obj19 = null;
                                    }
                                    boolean zAreEqual3 = Intrinsics.areEqual(obj19, bool2);
                                    boolean z7 = (role2 != null && role2.value == 4) || (role2 != null && role2.value == 3);
                                    accessibilityNodeInfo2.setClickable(!z7 || (z7 && !zAreEqual3));
                                    if (InvertMatrixKt.enabled(semanticsNode5) && accessibilityNodeInfo3.isClickable()) {
                                        accessibilityNodeInfoCompat2.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(null, 16, accessibilityAction.label, null));
                                    }
                                }
                                accessibilityNodeInfo2.setLongClickable(false);
                                AccessibilityAction accessibilityAction2 = (AccessibilityAction) SemanticsNodeKt.getOrNull(semanticsConfiguration4, SemanticsActions.OnLongClick);
                                if (accessibilityAction2 != null) {
                                    accessibilityNodeInfo2.setLongClickable(true);
                                    if (InvertMatrixKt.enabled(semanticsNode5)) {
                                        accessibilityNodeInfoCompat2.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(32, accessibilityAction2.label));
                                    }
                                }
                                AccessibilityAction accessibilityAction3 = (AccessibilityAction) SemanticsNodeKt.getOrNull(semanticsConfiguration4, SemanticsActions.CopyText);
                                if (accessibilityAction3 != null) {
                                    accessibilityNodeInfoCompat2.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16384, accessibilityAction3.label));
                                }
                                if (InvertMatrixKt.enabled(semanticsNode5)) {
                                    AccessibilityAction accessibilityAction4 = (AccessibilityAction) SemanticsNodeKt.getOrNull(semanticsConfiguration4, SemanticsActions.SetText);
                                    if (accessibilityAction4 != null) {
                                        accessibilityNodeInfoCompat2.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(2097152, accessibilityAction4.label));
                                    }
                                    AccessibilityAction accessibilityAction5 = (AccessibilityAction) SemanticsNodeKt.getOrNull(semanticsConfiguration4, SemanticsActions.OnImeAction);
                                    if (accessibilityAction5 != null) {
                                        accessibilityNodeInfoCompat2.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(android.R.id.accessibilityActionImeEnter, accessibilityAction5.label));
                                    }
                                    AccessibilityAction accessibilityAction6 = (AccessibilityAction) SemanticsNodeKt.getOrNull(semanticsConfiguration4, SemanticsActions.CutText);
                                    if (accessibilityAction6 != null) {
                                        accessibilityNodeInfoCompat2.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(65536, accessibilityAction6.label));
                                    }
                                    AccessibilityAction accessibilityAction7 = (AccessibilityAction) SemanticsNodeKt.getOrNull(semanticsConfiguration4, SemanticsActions.PasteText);
                                    if (accessibilityAction7 != null && accessibilityNodeInfo3.isFocused()) {
                                        ClipDescription primaryClipDescription = ((CallbackWrapper) androidComposeView.getClipboardManager()).getClipboardManager().getPrimaryClipDescription();
                                        if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                                            accessibilityNodeInfoCompat2.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(32768, accessibilityAction7.label));
                                        }
                                    }
                                }
                                String iterableTextForAccessibility = AndroidComposeViewAccessibilityDelegateCompat.getIterableTextForAccessibility(semanticsNode5);
                                if (iterableTextForAccessibility != null && iterableTextForAccessibility.length() != 0) {
                                    accessibilityNodeInfo3.setTextSelection(androidComposeViewAccessibilityDelegateCompat2.getAccessibilitySelectionStart(semanticsNode5), androidComposeViewAccessibilityDelegateCompat2.getAccessibilitySelectionEnd(semanticsNode5));
                                    AccessibilityAction accessibilityAction8 = (AccessibilityAction) SemanticsNodeKt.getOrNull(semanticsConfiguration4, SemanticsActions.SetSelection);
                                    accessibilityNodeInfoCompat2.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(131072, accessibilityAction8 != null ? accessibilityAction8.label : null));
                                    accessibilityNodeInfo2.addAction(256);
                                    accessibilityNodeInfo2.addAction(512);
                                    accessibilityNodeInfo2.setMovementGranularities(11);
                                    List list4 = (List) SemanticsNodeKt.getOrNull(semanticsConfiguration4, SemanticsProperties.ContentDescription);
                                    if ((list4 == null || list4.isEmpty()) && mutableScatterMap.containsKey(SemanticsActions.GetTextLayoutResult)) {
                                        if (semanticsNode5.unmergedConfig.props.containsKey(SemanticsProperties.EditableText)) {
                                            Object obj20 = semanticsNode5.unmergedConfig.props.get(SemanticsProperties.Focused);
                                            if (obj20 == null) {
                                                obj20 = null;
                                            }
                                            if (Intrinsics.areEqual(obj20, Boolean.TRUE)) {
                                                LayoutNode parent$ui = semanticsNode5.layoutNode.getParent$ui();
                                                while (true) {
                                                    if (parent$ui == null) {
                                                        parent$ui = null;
                                                        break;
                                                    }
                                                    SemanticsConfiguration semanticsConfiguration6 = parent$ui.getSemanticsConfiguration();
                                                    if (semanticsConfiguration6 != null && semanticsConfiguration6.isMergingSemanticsOfDescendants) {
                                                        if (semanticsConfiguration6.props.containsKey(SemanticsProperties.EditableText)) {
                                                            break;
                                                        }
                                                    }
                                                    parent$ui = parent$ui.getParent$ui();
                                                }
                                                if (parent$ui != null) {
                                                    SemanticsConfiguration semanticsConfiguration7 = parent$ui.getSemanticsConfiguration();
                                                    if (semanticsConfiguration7 != null) {
                                                        Object obj21 = semanticsConfiguration7.props.get(SemanticsProperties.Focused);
                                                        if (obj21 == null) {
                                                            obj21 = null;
                                                        }
                                                        zAreEqual = Intrinsics.areEqual(obj21, Boolean.TRUE);
                                                    } else {
                                                        zAreEqual = false;
                                                    }
                                                    if (!zAreEqual) {
                                                    }
                                                    if (!z3) {
                                                    }
                                                }
                                                z3 = false;
                                                if (!z3) {
                                                }
                                            } else {
                                                z3 = true;
                                                if (!z3) {
                                                    accessibilityNodeInfo2.setMovementGranularities(accessibilityNodeInfo3.getMovementGranularities() | 20);
                                                }
                                            }
                                        }
                                    }
                                }
                                ArrayList arrayList5 = new ArrayList();
                                arrayList5.add("androidx.compose.ui.semantics.id");
                                CharSequence text2 = accessibilityNodeInfoCompat2.getText();
                                if (text2 != null && text2.length() != 0 && mutableScatterMap.containsKey(SemanticsActions.GetTextLayoutResult)) {
                                    arrayList5.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                                }
                                if (Build.VERSION.SDK_INT >= 37 && (((text = accessibilityNodeInfoCompat2.getText()) != null && text.length() != 0) || mutableScatterMap.containsKey(SemanticsProperties.EditableText) || mutableScatterMap.containsKey(SemanticsActions.GetTextLayoutResult))) {
                                    arrayList5.add("android.view.accessibility.extra.DATA_RENDERING_INFO_KEY");
                                }
                                if (mutableScatterMap.containsKey(SemanticsProperties.TestTag)) {
                                    arrayList5.add("androidx.compose.ui.semantics.testTag");
                                }
                                if (mutableScatterMap.containsKey(SemanticsProperties.Shape)) {
                                    arrayList5.add("androidx.compose.ui.semantics.shapeType");
                                    arrayList5.add("androidx.compose.ui.semantics.shapeRect");
                                    arrayList5.add("androidx.compose.ui.semantics.shapeCorners");
                                    arrayList5.add("androidx.compose.ui.semantics.shapeRegion");
                                }
                                accessibilityNodeInfo3.setAvailableExtraData(arrayList5);
                                ProgressBarRangeInfo progressBarRangeInfo = (ProgressBarRangeInfo) SemanticsNodeKt.getOrNull(semanticsConfiguration4, SemanticsProperties.ProgressBarRangeInfo);
                                if (progressBarRangeInfo != null) {
                                    float f = progressBarRangeInfo.current;
                                    ClosedFloatRange closedFloatRange = progressBarRangeInfo.range;
                                    SemanticsPropertyKey semanticsPropertyKey4 = SemanticsActions.SetProgress;
                                    if (mutableScatterMap.containsKey(semanticsPropertyKey4)) {
                                        accessibilityNodeInfoCompat2.setClassName("android.widget.SeekBar");
                                    } else {
                                        accessibilityNodeInfoCompat2.setClassName("android.widget.ProgressBar");
                                    }
                                    if (progressBarRangeInfo != ProgressBarRangeInfo.Indeterminate) {
                                        accessibilityNodeInfo2.setRangeInfo((AccessibilityNodeInfo.RangeInfo) new Extras.Key(AccessibilityNodeInfo.RangeInfo.obtain(1, closedFloatRange._start, closedFloatRange._endInclusive, f)).f9default);
                                    }
                                    if (mutableScatterMap.containsKey(semanticsPropertyKey4) && InvertMatrixKt.enabled(semanticsNode5)) {
                                        float f2 = closedFloatRange._endInclusive;
                                        float f3 = closedFloatRange._start;
                                        float fFloatValue = Float.valueOf(f2).floatValue();
                                        float fFloatValue2 = Float.valueOf(f3).floatValue();
                                        if (fFloatValue < fFloatValue2) {
                                            fFloatValue = fFloatValue2;
                                        }
                                        if (f < fFloatValue) {
                                            accessibilityNodeInfoCompat2.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
                                        }
                                        float fFloatValue3 = Float.valueOf(f3).floatValue();
                                        float fFloatValue4 = Float.valueOf(closedFloatRange._endInclusive).floatValue();
                                        if (fFloatValue3 > fFloatValue4) {
                                            fFloatValue3 = fFloatValue4;
                                        }
                                        if (f > fFloatValue3) {
                                            accessibilityNodeInfoCompat2.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
                                        }
                                    }
                                }
                                if (InvertMatrixKt.enabled(semanticsNode5)) {
                                    Object obj22 = semanticsNode5.unmergedConfig.props.get(SemanticsActions.SetProgress);
                                    if (obj22 == null) {
                                        obj22 = null;
                                    }
                                    AccessibilityAction accessibilityAction9 = (AccessibilityAction) obj22;
                                    if (accessibilityAction9 != null) {
                                        accessibilityNodeInfoCompat2.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(null, android.R.id.accessibilityActionSetProgress, accessibilityAction9.label, null));
                                    }
                                }
                                DatabaseDao_Impl.AnonymousClass17.setCollectionInfo(semanticsNode5, accessibilityNodeInfoCompat2);
                                DatabaseDao_Impl.AnonymousClass17.setCollectionItemInfo(semanticsNode5, accessibilityNodeInfoCompat2);
                                ScrollAxisRange scrollAxisRange = (ScrollAxisRange) SemanticsNodeKt.getOrNull(semanticsConfiguration4, SemanticsProperties.HorizontalScrollAxisRange);
                                AccessibilityAction accessibilityAction10 = (AccessibilityAction) SemanticsNodeKt.getOrNull(semanticsConfiguration4, SemanticsActions.ScrollBy);
                                if (scrollAxisRange != null && accessibilityAction10 != null) {
                                    Object obj23 = semanticsNode5.getConfig().props.get(SemanticsProperties.CollectionInfo);
                                    if (obj23 == null) {
                                        obj23 = null;
                                    }
                                    if (obj23 == null) {
                                        Object obj24 = semanticsNode5.getConfig().props.get(SemanticsProperties.SelectableGroup);
                                        if (obj24 == null) {
                                            obj24 = null;
                                        }
                                        if (obj24 == null) {
                                            accessibilityNodeInfoCompat2.setClassName("android.widget.HorizontalScrollView");
                                        }
                                    }
                                    if (((Number) scrollAxisRange.maxValue.invoke()).floatValue() > CropImageView.DEFAULT_ASPECT_RATIO) {
                                        accessibilityNodeInfo2.setScrollable(true);
                                    }
                                    if (InvertMatrixKt.enabled(semanticsNode5)) {
                                        boolean zPopulateAccessibilityNodeInfoProperties$canScrollForward = AndroidComposeViewAccessibilityDelegateCompat.populateAccessibilityNodeInfoProperties$canScrollForward(scrollAxisRange);
                                        LayoutDirection layoutDirection = LayoutDirection.Rtl;
                                        if (zPopulateAccessibilityNodeInfoProperties$canScrollForward) {
                                            accessibilityNodeInfoCompat2.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
                                            layoutNode2 = layoutNode;
                                            accessibilityNodeInfoCompat2.addAction(layoutNode2.layoutDirection == layoutDirection ? AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_LEFT : AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_RIGHT);
                                        } else {
                                            layoutNode2 = layoutNode;
                                        }
                                        if (AndroidComposeViewAccessibilityDelegateCompat.populateAccessibilityNodeInfoProperties$canScrollBackward(scrollAxisRange)) {
                                            accessibilityNodeInfoCompat2.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
                                            accessibilityNodeInfoCompat2.addAction(layoutNode2.layoutDirection == layoutDirection ? AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_RIGHT : AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_LEFT);
                                        }
                                    }
                                }
                                ScrollAxisRange scrollAxisRange2 = (ScrollAxisRange) SemanticsNodeKt.getOrNull(semanticsConfiguration4, SemanticsProperties.VerticalScrollAxisRange);
                                if (scrollAxisRange2 == null || accessibilityAction10 == null) {
                                    z2 = true;
                                } else {
                                    Object obj25 = semanticsNode5.getConfig().props.get(SemanticsProperties.CollectionInfo);
                                    if (obj25 == null) {
                                        obj25 = null;
                                    }
                                    if (obj25 == null) {
                                        Object obj26 = semanticsNode5.getConfig().props.get(SemanticsProperties.SelectableGroup);
                                        if (obj26 == null) {
                                            obj26 = null;
                                        }
                                        if (obj26 == null) {
                                            accessibilityNodeInfoCompat2.setClassName("android.widget.ScrollView");
                                        }
                                    }
                                    z2 = true;
                                    if (((Number) scrollAxisRange2.maxValue.invoke()).floatValue() > CropImageView.DEFAULT_ASPECT_RATIO) {
                                        accessibilityNodeInfo2.setScrollable(true);
                                    }
                                    if (InvertMatrixKt.enabled(semanticsNode5)) {
                                        if (AndroidComposeViewAccessibilityDelegateCompat.populateAccessibilityNodeInfoProperties$canScrollForward(scrollAxisRange2)) {
                                            accessibilityNodeInfoCompat2.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
                                            accessibilityNodeInfoCompat2.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_DOWN);
                                        }
                                        if (AndroidComposeViewAccessibilityDelegateCompat.populateAccessibilityNodeInfoProperties$canScrollBackward(scrollAxisRange2)) {
                                            accessibilityNodeInfoCompat2.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
                                            accessibilityNodeInfoCompat2.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_UP);
                                        }
                                    }
                                }
                                if (Build.VERSION.SDK_INT >= 29) {
                                    InvertMatrixKt.addPageActions(semanticsNode5, accessibilityNodeInfoCompat2);
                                }
                                accessibilityNodeInfoCompat2.setPaneTitle((CharSequence) SemanticsNodeKt.getOrNull(semanticsConfiguration4, SemanticsProperties.PaneTitle));
                                if (InvertMatrixKt.enabled(semanticsNode5)) {
                                    AccessibilityAction accessibilityAction11 = (AccessibilityAction) SemanticsNodeKt.getOrNull(semanticsConfiguration4, SemanticsActions.Expand);
                                    if (accessibilityAction11 != null) {
                                        accessibilityNodeInfoCompat2.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(262144, accessibilityAction11.label));
                                    }
                                    AccessibilityAction accessibilityAction12 = (AccessibilityAction) SemanticsNodeKt.getOrNull(semanticsConfiguration4, SemanticsActions.Collapse);
                                    if (accessibilityAction12 != null) {
                                        accessibilityNodeInfoCompat2.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(524288, accessibilityAction12.label));
                                    }
                                    AccessibilityAction accessibilityAction13 = (AccessibilityAction) SemanticsNodeKt.getOrNull(semanticsConfiguration4, SemanticsActions.Dismiss);
                                    if (accessibilityAction13 != null) {
                                        accessibilityNodeInfoCompat2.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(ByteChannelKt.CHANNEL_MAX_SIZE, accessibilityAction13.label));
                                    }
                                    SemanticsPropertyKey semanticsPropertyKey5 = SemanticsActions.CustomActions;
                                    if (mutableScatterMap.containsKey(semanticsPropertyKey5)) {
                                        List list5 = (List) semanticsConfiguration4.get(semanticsPropertyKey5);
                                        int size10 = list5.size();
                                        MutableIntList mutableIntList = AndroidComposeViewAccessibilityDelegateCompat.AccessibilityActionsResourceIds;
                                        int i32 = mutableIntList._size;
                                        if (size10 >= i32) {
                                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2(IntIntPair$$ExternalSyntheticOutline0.m(i32, "Can't have more than ", " custom actions for one widget"));
                                            return null;
                                        }
                                        SparseArrayCompat sparseArrayCompat3 = new SparseArrayCompat(0);
                                        MutableObjectIntMap mutableObjectIntMapMutableObjectIntMapOf = ObjectIntMapKt.mutableObjectIntMapOf();
                                        SparseArrayCompat sparseArrayCompat4 = sparseArrayCompat;
                                        if (sparseArrayCompat4.garbage) {
                                            ArraySetKt.gc(sparseArrayCompat4);
                                        }
                                        if (ContainerHelpersKt.binarySearch(sparseArrayCompat4.size, i3, sparseArrayCompat4.keys) < 0) {
                                            z2 = false;
                                        }
                                        if (z2) {
                                            MutableObjectIntMap mutableObjectIntMap = (MutableObjectIntMap) ArraySetKt.commonGet(sparseArrayCompat4, i3);
                                            int[] iArr = mutableIntList.content;
                                            int i33 = mutableIntList._size;
                                            int[] iArrCopyOf = new int[16];
                                            int i34 = 0;
                                            int i35 = 0;
                                            while (i34 < i33) {
                                                int i36 = iArr[i34];
                                                int i37 = i33;
                                                int i38 = i35 + 1;
                                                int i39 = i34;
                                                if (iArrCopyOf.length < i38) {
                                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, Math.max(i38, (iArrCopyOf.length * 3) / 2));
                                                }
                                                iArrCopyOf[i35] = i36;
                                                i34 = i39 + 1;
                                                i35 = i38;
                                                i33 = i37;
                                            }
                                            ArrayList arrayList6 = new ArrayList();
                                            if (list5.size() > 0) {
                                                Fragment$5$$ExternalSyntheticOutline0.m833m(list5.get(0));
                                                mutableObjectIntMap.getClass();
                                                throw null;
                                            }
                                            if (arrayList6.size() > 0) {
                                                Fragment$5$$ExternalSyntheticOutline0.m833m(arrayList6.get(0));
                                                if (i35 <= 0) {
                                                    _UtilJvmKt$$ExternalSyntheticLambda0.m("Index must be between 0 and size");
                                                    return null;
                                                }
                                                int i40 = iArrCopyOf[0];
                                                throw null;
                                            }
                                        } else if (list5.size() > 0) {
                                            Fragment$5$$ExternalSyntheticOutline0.m833m(list5.get(0));
                                            mutableIntList.get(0);
                                            throw null;
                                        }
                                        androidComposeViewAccessibilityDelegateCompat2.actionIdToLabel.put(i3, sparseArrayCompat3);
                                        sparseArrayCompat4.put(i3, mutableObjectIntMapMutableObjectIntMapOf);
                                    }
                                }
                                accessibilityNodeInfoCompat2.setScreenReaderFocusable(InvertMatrixKt.isScreenReaderFocusable(semanticsNode5, resources, z));
                                int orDefault2 = androidComposeViewAccessibilityDelegateCompat2.idToBeforeMap.getOrDefault(i3, -1);
                                if (orDefault2 != -1) {
                                    AndroidViewsHandler androidViewsHandler$ui = androidComposeView.getAndroidViewsHandler$ui();
                                    AndroidViewHolder androidViewHolderSemanticsIdToView = androidViewsHandler$ui != null ? InvertMatrixKt.semanticsIdToView(androidViewsHandler$ui, orDefault2) : null;
                                    if (androidViewHolderSemanticsIdToView != null) {
                                        accessibilityNodeInfo2.setTraversalBefore(androidViewHolderSemanticsIdToView);
                                        androidComposeView2 = androidComposeView;
                                    } else {
                                        androidComposeView2 = androidComposeView;
                                        accessibilityNodeInfo2.setTraversalBefore(androidComposeView2, orDefault2);
                                    }
                                    androidComposeViewAccessibilityDelegateCompat2.addExtraDataToAccessibilityNodeInfoHelper(i3, accessibilityNodeInfoCompat2, androidComposeViewAccessibilityDelegateCompat2.ExtraDataTestTraversalBeforeVal, null);
                                } else {
                                    androidComposeView2 = androidComposeView;
                                }
                                int orDefault3 = androidComposeViewAccessibilityDelegateCompat2.idToAfterMap.getOrDefault(i3, -1);
                                if (orDefault3 != -1) {
                                    AndroidViewsHandler androidViewsHandler$ui2 = androidComposeView2.getAndroidViewsHandler$ui();
                                    AndroidViewHolder androidViewHolderSemanticsIdToView2 = androidViewsHandler$ui2 != null ? InvertMatrixKt.semanticsIdToView(androidViewsHandler$ui2, orDefault3) : null;
                                    if (androidViewHolderSemanticsIdToView2 != null) {
                                        accessibilityNodeInfo2.setTraversalAfter(androidViewHolderSemanticsIdToView2);
                                        androidComposeViewAccessibilityDelegateCompat2.addExtraDataToAccessibilityNodeInfoHelper(i3, accessibilityNodeInfoCompat2, androidComposeViewAccessibilityDelegateCompat2.ExtraDataTestTraversalAfterVal, null);
                                    }
                                }
                                String str4 = (String) SemanticsNodeKt.getOrNull(semanticsConfiguration4, SemanticsNodeKt.AccessibilityClassName);
                                if (str4 != null) {
                                    accessibilityNodeInfoCompat2.setClassName(str4);
                                }
                            }
                        } else {
                            androidComposeViewAccessibilityDelegateCompat2 = androidComposeViewAccessibilityDelegateCompat3;
                            i3 = i;
                            accessibilityNodeInfoCompat2 = null;
                        }
                    }
                }
            }
            if (androidComposeViewAccessibilityDelegateCompat2.sendingFocusAffectingEvent) {
                if (i3 == androidComposeViewAccessibilityDelegateCompat2.accessibilityFocusedVirtualViewId) {
                    androidComposeViewAccessibilityDelegateCompat2.currentlyAccessibilityFocusedANI = accessibilityNodeInfoCompat2;
                }
                if (i3 == androidComposeViewAccessibilityDelegateCompat2.focusedVirtualViewId) {
                    androidComposeViewAccessibilityDelegateCompat2.currentlyFocusedANI = accessibilityNodeInfoCompat2;
                }
            }
            return accessibilityNodeInfoCompat2;
        }

        @Override // androidx.datastore.core.AtomicInt
        public final AccessibilityNodeInfoCompat findFocus(int i) {
            AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = AndroidComposeViewAccessibilityDelegateCompat.this;
            if (i != 1) {
                if (i == 2) {
                    return createAccessibilityNodeInfo(androidComposeViewAccessibilityDelegateCompat.accessibilityFocusedVirtualViewId);
                }
                _UtilJvmKt$$ExternalSyntheticLambda0.m$1(IntIntPair$$ExternalSyntheticOutline0.m(i, "Unknown focus type: "));
                return null;
            }
            int i2 = androidComposeViewAccessibilityDelegateCompat.focusedVirtualViewId;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return createAccessibilityNodeInfo(i2);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:622:0x01b9, code lost:
        
            r1 = null;
         */
        /* JADX WARN: Removed duplicated region for block: B:159:0x0269  */
        /* JADX WARN: Removed duplicated region for block: B:162:0x0276  */
        /* JADX WARN: Removed duplicated region for block: B:163:0x0279  */
        /* JADX WARN: Removed duplicated region for block: B:166:0x0298  */
        /* JADX WARN: Removed duplicated region for block: B:170:0x02a7  */
        /* JADX WARN: Removed duplicated region for block: B:173:0x02bf  */
        /* JADX WARN: Removed duplicated region for block: B:177:0x02ce  */
        /* JADX WARN: Removed duplicated region for block: B:180:0x02e5  */
        /* JADX WARN: Removed duplicated region for block: B:181:0x02e7  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
        /* JADX WARN: Removed duplicated region for block: B:339:0x04de  */
        /* JADX WARN: Removed duplicated region for block: B:537:0x075e  */
        /* JADX WARN: Removed duplicated region for block: B:542:0x0770  */
        /* JADX WARN: Removed duplicated region for block: B:568:0x07f7  */
        /* JADX WARN: Removed duplicated region for block: B:96:0x0145  */
        @Override // androidx.datastore.core.AtomicInt
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean performAction(int i, int i2, Bundle bundle) {
            SemanticsNode semanticsNode;
            int i3;
            int i4;
            Integer num;
            BaseMenuWrapper baseMenuWrapper;
            int accessibilitySelectionStart;
            int i5;
            AccessibilityIterators$WordTextSegmentIterator accessibilityIterators$WordTextSegmentIterator;
            TextLayoutResult textLayoutResult;
            Function0 function0;
            Function0 function02;
            Function0 function03;
            Function0 function04;
            Function0 function05;
            Function0 function06;
            Function0 function07;
            Function0 function08;
            Function0 function09;
            Function1 function1;
            AccessibilityAction accessibilityAction;
            long jMo606localToRootMKHz9U;
            float f;
            float f2;
            float f3;
            float f4;
            long jFloatToRawIntBits;
            long jFloatToRawIntBits2;
            Function1 function12;
            Function0 function010;
            float f5;
            float f6;
            Float f7;
            boolean z;
            AccessibilityAction accessibilityAction2;
            Function0 function011;
            float fIntBitsToFloat;
            AccessibilityAction accessibilityAction3;
            Function0 function012;
            Function1 function13;
            Function0 function013;
            Function0 function014;
            Function0 function015;
            Function0 function016;
            Float fValueOf = Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
            AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = AndroidComposeViewAccessibilityDelegateCompat.this;
            AndroidComposeView androidComposeView = androidComposeViewAccessibilityDelegateCompat.view;
            AdjustedSemanticsNode adjustedSemanticsNode = (AdjustedSemanticsNode) androidComposeViewAccessibilityDelegateCompat.getCurrentSemanticsNodes().get(i);
            if (adjustedSemanticsNode != null && (semanticsNode = adjustedSemanticsNode.semanticsNode) != null) {
                LayoutNode layoutNode = semanticsNode.layoutNode;
                int i6 = semanticsNode.id;
                SemanticsConfiguration semanticsConfiguration = semanticsNode.unmergedConfig;
                MutableScatterMap mutableScatterMap = semanticsConfiguration.props;
                Object obj = mutableScatterMap.get(SemanticsProperties.IsSensitiveData);
                if (obj == null) {
                    obj = null;
                }
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(obj, bool)) {
                    if (Build.VERSION.SDK_INT >= 34 ? TextViewCompat$Api34Impl.isRequestFromAccessibilityTool(androidComposeView.getComposeViewContext().accessibilityManager.accessibilityManager) : true) {
                        if (i2 == 64) {
                            if (!androidComposeViewAccessibilityDelegateCompat.isAccessibilityEnabled() || !androidComposeView.getComposeViewContext()._isTouchExplorationEnabled || (i3 = androidComposeViewAccessibilityDelegateCompat.accessibilityFocusedVirtualViewId) == i) {
                                return false;
                            }
                            if (i3 != Integer.MIN_VALUE) {
                                i4 = 12;
                                num = null;
                                AndroidComposeViewAccessibilityDelegateCompat.sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, i3, 65536, null, 12);
                            } else {
                                i4 = 12;
                                num = null;
                            }
                            androidComposeViewAccessibilityDelegateCompat.accessibilityFocusedVirtualViewId = i;
                            androidComposeView.invalidate();
                            AndroidComposeViewAccessibilityDelegateCompat.sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, i, 32768, num, i4);
                            return true;
                        }
                        if (i2 == 128) {
                            if (androidComposeViewAccessibilityDelegateCompat.accessibilityFocusedVirtualViewId != i) {
                                return false;
                            }
                            androidComposeViewAccessibilityDelegateCompat.accessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
                            androidComposeViewAccessibilityDelegateCompat.currentlyAccessibilityFocusedANI = null;
                            androidComposeView.invalidate();
                            AndroidComposeViewAccessibilityDelegateCompat.sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, i, 65536, null, 12);
                            return true;
                        }
                        if (i2 == 256 || i2 == 512) {
                            if (bundle != null) {
                                int i7 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
                                boolean z2 = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
                                boolean z3 = i2 == 256;
                                Integer num2 = androidComposeViewAccessibilityDelegateCompat.previousTraversedNode;
                                if (num2 == null || i6 != num2.intValue()) {
                                    androidComposeViewAccessibilityDelegateCompat.accessibilityCursorPosition = -1;
                                    androidComposeViewAccessibilityDelegateCompat.previousTraversedNode = Integer.valueOf(i6);
                                }
                                String iterableTextForAccessibility = AndroidComposeViewAccessibilityDelegateCompat.getIterableTextForAccessibility(semanticsNode);
                                if (iterableTextForAccessibility != null && iterableTextForAccessibility.length() != 0) {
                                    String iterableTextForAccessibility2 = AndroidComposeViewAccessibilityDelegateCompat.getIterableTextForAccessibility(semanticsNode);
                                    if (iterableTextForAccessibility2 == null || iterableTextForAccessibility2.length() == 0) {
                                        baseMenuWrapper = null;
                                        if (baseMenuWrapper != null) {
                                            int accessibilitySelectionEnd = androidComposeViewAccessibilityDelegateCompat.getAccessibilitySelectionEnd(semanticsNode);
                                            if (accessibilitySelectionEnd == -1) {
                                                accessibilitySelectionEnd = z3 ? 0 : iterableTextForAccessibility.length();
                                            }
                                            int[] iArrFollowing = z3 ? baseMenuWrapper.following(accessibilitySelectionEnd) : baseMenuWrapper.preceding(accessibilitySelectionEnd);
                                            if (iArrFollowing != null) {
                                                int i8 = iArrFollowing[0];
                                                int i9 = iArrFollowing[1];
                                                if (z2 && !mutableScatterMap.containsKey(SemanticsProperties.ContentDescription) && mutableScatterMap.containsKey(SemanticsProperties.EditableText)) {
                                                    accessibilitySelectionStart = androidComposeViewAccessibilityDelegateCompat.getAccessibilitySelectionStart(semanticsNode);
                                                    if (accessibilitySelectionStart == -1) {
                                                        accessibilitySelectionStart = z3 ? i8 : i9;
                                                    }
                                                    i5 = z3 ? i9 : i8;
                                                } else {
                                                    accessibilitySelectionStart = z3 ? i9 : i8;
                                                    i5 = accessibilitySelectionStart;
                                                }
                                                androidComposeViewAccessibilityDelegateCompat.pendingTextTraversedEvent = new PendingTextTraversedEvent(semanticsNode, z3 ? 256 : 512, i7, i8, i9, SystemClock.uptimeMillis());
                                                androidComposeViewAccessibilityDelegateCompat.setAccessibilitySelection(semanticsNode, accessibilitySelectionStart, i5, true);
                                                return true;
                                            }
                                        }
                                    } else {
                                        if (i7 == 1) {
                                            Locale locale = androidComposeView.getContext().getResources().getConfiguration().locale;
                                            accessibilityIterators$WordTextSegmentIterator = AccessibilityIterators$WordTextSegmentIterator.instance$1;
                                            if (accessibilityIterators$WordTextSegmentIterator == null) {
                                                accessibilityIterators$WordTextSegmentIterator = new AccessibilityIterators$WordTextSegmentIterator((byte) 1);
                                                accessibilityIterators$WordTextSegmentIterator.impl = BreakIterator.getCharacterInstance(locale);
                                                AccessibilityIterators$WordTextSegmentIterator.instance$1 = accessibilityIterators$WordTextSegmentIterator;
                                            }
                                            accessibilityIterators$WordTextSegmentIterator.initialize(iterableTextForAccessibility2);
                                        } else if (i7 == 2) {
                                            Locale locale2 = androidComposeView.getContext().getResources().getConfiguration().locale;
                                            accessibilityIterators$WordTextSegmentIterator = AccessibilityIterators$WordTextSegmentIterator.instance;
                                            if (accessibilityIterators$WordTextSegmentIterator == null) {
                                                accessibilityIterators$WordTextSegmentIterator = new AccessibilityIterators$WordTextSegmentIterator((byte) 0);
                                                accessibilityIterators$WordTextSegmentIterator.impl = BreakIterator.getWordInstance(locale2);
                                                AccessibilityIterators$WordTextSegmentIterator.instance = accessibilityIterators$WordTextSegmentIterator;
                                            }
                                            accessibilityIterators$WordTextSegmentIterator.initialize(iterableTextForAccessibility2);
                                        } else if (i7 == 4) {
                                            if (mutableScatterMap.containsKey(SemanticsActions.GetTextLayoutResult) && (textLayoutResult = InvertMatrixKt.getTextLayoutResult(semanticsConfiguration)) != null) {
                                                if (i7 == 4) {
                                                    AccessibilityIterators$WordTextSegmentIterator accessibilityIterators$WordTextSegmentIterator2 = AccessibilityIterators$WordTextSegmentIterator.lineInstance;
                                                    AccessibilityIterators$WordTextSegmentIterator accessibilityIterators$WordTextSegmentIterator3 = accessibilityIterators$WordTextSegmentIterator2;
                                                    if (accessibilityIterators$WordTextSegmentIterator2 == null) {
                                                        AccessibilityIterators$WordTextSegmentIterator accessibilityIterators$WordTextSegmentIterator4 = new AccessibilityIterators$WordTextSegmentIterator((byte) 2);
                                                        AccessibilityIterators$WordTextSegmentIterator.lineInstance = accessibilityIterators$WordTextSegmentIterator4;
                                                        accessibilityIterators$WordTextSegmentIterator3 = accessibilityIterators$WordTextSegmentIterator4;
                                                    }
                                                    accessibilityIterators$WordTextSegmentIterator3.mContext = iterableTextForAccessibility2;
                                                    accessibilityIterators$WordTextSegmentIterator3.impl = textLayoutResult;
                                                    baseMenuWrapper = accessibilityIterators$WordTextSegmentIterator3;
                                                } else {
                                                    AccessibilityIterators$PageTextSegmentIterator accessibilityIterators$PageTextSegmentIterator = AccessibilityIterators$PageTextSegmentIterator.pageInstance;
                                                    AccessibilityIterators$PageTextSegmentIterator accessibilityIterators$PageTextSegmentIterator2 = accessibilityIterators$PageTextSegmentIterator;
                                                    if (accessibilityIterators$PageTextSegmentIterator == null) {
                                                        AccessibilityIterators$PageTextSegmentIterator accessibilityIterators$PageTextSegmentIterator3 = new AccessibilityIterators$PageTextSegmentIterator();
                                                        new Rect();
                                                        AccessibilityIterators$PageTextSegmentIterator.pageInstance = accessibilityIterators$PageTextSegmentIterator3;
                                                        accessibilityIterators$PageTextSegmentIterator2 = accessibilityIterators$PageTextSegmentIterator3;
                                                    }
                                                    accessibilityIterators$PageTextSegmentIterator2.mContext = iterableTextForAccessibility2;
                                                    accessibilityIterators$PageTextSegmentIterator2.layoutResult = textLayoutResult;
                                                    accessibilityIterators$PageTextSegmentIterator2.node = semanticsNode;
                                                    baseMenuWrapper = accessibilityIterators$PageTextSegmentIterator2;
                                                }
                                            }
                                            if (baseMenuWrapper != null) {
                                            }
                                        } else if (i7 == 8) {
                                            AccessibilityIterators$ParagraphTextSegmentIterator accessibilityIterators$ParagraphTextSegmentIterator = AccessibilityIterators$ParagraphTextSegmentIterator.instance;
                                            AccessibilityIterators$ParagraphTextSegmentIterator accessibilityIterators$ParagraphTextSegmentIterator2 = accessibilityIterators$ParagraphTextSegmentIterator;
                                            if (accessibilityIterators$ParagraphTextSegmentIterator == null) {
                                                AccessibilityIterators$ParagraphTextSegmentIterator accessibilityIterators$ParagraphTextSegmentIterator3 = new AccessibilityIterators$ParagraphTextSegmentIterator();
                                                AccessibilityIterators$ParagraphTextSegmentIterator.instance = accessibilityIterators$ParagraphTextSegmentIterator3;
                                                accessibilityIterators$ParagraphTextSegmentIterator2 = accessibilityIterators$ParagraphTextSegmentIterator3;
                                            }
                                            accessibilityIterators$ParagraphTextSegmentIterator2.mContext = iterableTextForAccessibility2;
                                            baseMenuWrapper = accessibilityIterators$ParagraphTextSegmentIterator2;
                                            if (baseMenuWrapper != null) {
                                            }
                                        } else if (i7 != 16) {
                                        }
                                        baseMenuWrapper = accessibilityIterators$WordTextSegmentIterator;
                                        if (baseMenuWrapper != null) {
                                        }
                                    }
                                }
                            }
                        } else if (i2 == 16384) {
                            Object obj2 = mutableScatterMap.get(SemanticsActions.CopyText);
                            AccessibilityAction accessibilityAction4 = (AccessibilityAction) (obj2 == null ? null : obj2);
                            if (accessibilityAction4 != null && (function0 = (Function0) accessibilityAction4.action) != null) {
                                return ((Boolean) function0.invoke()).booleanValue();
                            }
                        } else {
                            if (i2 == 131072) {
                                boolean accessibilitySelection = androidComposeViewAccessibilityDelegateCompat.setAccessibilitySelection(semanticsNode, bundle != null ? bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT", -1) : -1, bundle != null ? bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT", -1) : -1, false);
                                if (accessibilitySelection) {
                                    AndroidComposeViewAccessibilityDelegateCompat.sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.semanticsNodeIdToAccessibilityVirtualNodeId(i6), 0, null, 12);
                                }
                                return accessibilitySelection;
                            }
                            if (InvertMatrixKt.enabled(semanticsNode)) {
                                if (i2 == 1) {
                                    if (androidComposeView.isInTouchMode()) {
                                        androidComposeView.requestFocusFromTouch();
                                    }
                                    Object obj3 = mutableScatterMap.get(SemanticsActions.RequestFocus);
                                    AccessibilityAction accessibilityAction5 = (AccessibilityAction) (obj3 == null ? null : obj3);
                                    if (accessibilityAction5 != null && (function02 = (Function0) accessibilityAction5.action) != null) {
                                        return ((Boolean) function02.invoke()).booleanValue();
                                    }
                                } else if (i2 != 2) {
                                    LayoutDirection layoutDirection = LayoutDirection.Rtl;
                                    switch (i2) {
                                        case 16:
                                            Object obj4 = mutableScatterMap.get(SemanticsActions.OnClick);
                                            if (obj4 == null) {
                                                obj4 = null;
                                            }
                                            AccessibilityAction accessibilityAction6 = (AccessibilityAction) obj4;
                                            Boolean bool2 = (accessibilityAction6 == null || (function03 = (Function0) accessibilityAction6.action) == null) ? null : (Boolean) function03.invoke();
                                            AndroidComposeViewAccessibilityDelegateCompat.sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, i, 1, null, 12);
                                            if (bool2 != null) {
                                                return bool2.booleanValue();
                                            }
                                            break;
                                        case 32:
                                            Object obj5 = mutableScatterMap.get(SemanticsActions.OnLongClick);
                                            AccessibilityAction accessibilityAction7 = (AccessibilityAction) (obj5 == null ? null : obj5);
                                            if (accessibilityAction7 != null && (function04 = (Function0) accessibilityAction7.action) != null) {
                                                return ((Boolean) function04.invoke()).booleanValue();
                                            }
                                            break;
                                        case 4096:
                                        case 8192:
                                            boolean z4 = i2 == 4096;
                                            boolean z5 = i2 == 8192;
                                            boolean z6 = i2 == 16908345;
                                            boolean z7 = i2 == 16908347;
                                            boolean z8 = i2 == 16908344;
                                            boolean z9 = i2 == 16908346;
                                            boolean z10 = z6 || z7 || z4 || z5;
                                            boolean z11 = z8 || z9 || z4 || z5;
                                            if (z4 || z5) {
                                                Object obj6 = mutableScatterMap.get(SemanticsProperties.ProgressBarRangeInfo);
                                                if (obj6 == null) {
                                                    obj6 = null;
                                                }
                                                ProgressBarRangeInfo progressBarRangeInfo = (ProgressBarRangeInfo) obj6;
                                                Object obj7 = mutableScatterMap.get(SemanticsActions.SetProgress);
                                                if (obj7 == null) {
                                                    obj7 = null;
                                                }
                                                AccessibilityAction accessibilityAction8 = (AccessibilityAction) obj7;
                                                if (progressBarRangeInfo != null) {
                                                    ClosedFloatRange closedFloatRange = progressBarRangeInfo.range;
                                                    if (accessibilityAction8 != null) {
                                                        float f8 = closedFloatRange._endInclusive;
                                                        float f9 = closedFloatRange._start;
                                                        float f10 = f8 < f9 ? f9 : f8;
                                                        if (f9 <= f8) {
                                                            f8 = f9;
                                                        }
                                                        int i10 = progressBarRangeInfo.steps;
                                                        if (i10 > 0) {
                                                            f5 = f10 - f8;
                                                            f6 = i10 + 1;
                                                        } else {
                                                            f5 = f10 - f8;
                                                            f6 = 20.0f;
                                                        }
                                                        float f11 = f5 / f6;
                                                        if (z5) {
                                                            f11 = -f11;
                                                        }
                                                        Function1 function14 = (Function1) accessibilityAction8.action;
                                                        if (function14 != null) {
                                                            return ((Boolean) function14.invoke(Float.valueOf(progressBarRangeInfo.current + f11))).booleanValue();
                                                        }
                                                    } else {
                                                        long jM444getSizeNHjbRc = RulerKt.boundsInParent((InnerNodeCoordinator) layoutNode.nodes.innerCoordinator).m444getSizeNHjbRc();
                                                        ArrayList arrayList = new ArrayList();
                                                        Object obj8 = mutableScatterMap.get(SemanticsActions.GetScrollViewportLength);
                                                        if (obj8 == null) {
                                                            obj8 = null;
                                                        }
                                                        AccessibilityAction accessibilityAction9 = (AccessibilityAction) obj8;
                                                        Float f12 = (accessibilityAction9 == null || (function13 = (Function1) accessibilityAction9.action) == null || !((Boolean) function13.invoke(arrayList)).booleanValue()) ? null : (Float) CollectionsKt.firstOrNull((List) arrayList);
                                                        Object obj9 = mutableScatterMap.get(SemanticsActions.ScrollBy);
                                                        if (obj9 == null) {
                                                            obj9 = null;
                                                        }
                                                        AccessibilityAction accessibilityAction10 = (AccessibilityAction) obj9;
                                                        if (accessibilityAction10 != null) {
                                                            Function function = accessibilityAction10.action;
                                                            Object obj10 = mutableScatterMap.get(SemanticsProperties.HorizontalScrollAxisRange);
                                                            if (obj10 == null) {
                                                                obj10 = null;
                                                            }
                                                            ScrollAxisRange scrollAxisRange = (ScrollAxisRange) obj10;
                                                            if (scrollAxisRange == null || !z10) {
                                                                f7 = f12;
                                                                z = z11;
                                                            } else {
                                                                if (f12 != null) {
                                                                    fIntBitsToFloat = f12.floatValue();
                                                                    f7 = f12;
                                                                    z = z11;
                                                                } else {
                                                                    f7 = f12;
                                                                    z = z11;
                                                                    fIntBitsToFloat = Float.intBitsToFloat((int) (jM444getSizeNHjbRc >> 32));
                                                                }
                                                                if (z6 || z5) {
                                                                    fIntBitsToFloat = -fIntBitsToFloat;
                                                                }
                                                                if (layoutNode.layoutDirection == layoutDirection && (z6 || z7)) {
                                                                    fIntBitsToFloat = -fIntBitsToFloat;
                                                                }
                                                                if (AndroidComposeViewAccessibilityDelegateCompat.performActionHelper$canScroll(scrollAxisRange, fIntBitsToFloat)) {
                                                                    SemanticsPropertyKey semanticsPropertyKey = SemanticsActions.PageLeft;
                                                                    if (mutableScatterMap.containsKey(semanticsPropertyKey) || mutableScatterMap.containsKey(SemanticsActions.PageRight)) {
                                                                        if (fIntBitsToFloat > CropImageView.DEFAULT_ASPECT_RATIO) {
                                                                            Object obj11 = mutableScatterMap.get(SemanticsActions.PageRight);
                                                                            accessibilityAction3 = (AccessibilityAction) (obj11 == null ? null : obj11);
                                                                        } else {
                                                                            Object obj12 = mutableScatterMap.get(semanticsPropertyKey);
                                                                            accessibilityAction3 = (AccessibilityAction) (obj12 == null ? null : obj12);
                                                                        }
                                                                        if (accessibilityAction3 != null && (function012 = (Function0) accessibilityAction3.action) != null) {
                                                                            return ((Boolean) function012.invoke()).booleanValue();
                                                                        }
                                                                    } else {
                                                                        Function2 function2 = (Function2) function;
                                                                        if (function2 != null) {
                                                                            return ((Boolean) function2.invoke(Float.valueOf(fIntBitsToFloat), fValueOf)).booleanValue();
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            Object obj13 = mutableScatterMap.get(SemanticsProperties.VerticalScrollAxisRange);
                                                            if (obj13 == null) {
                                                                obj13 = null;
                                                            }
                                                            ScrollAxisRange scrollAxisRange2 = (ScrollAxisRange) obj13;
                                                            if (scrollAxisRange2 != null && z) {
                                                                float fFloatValue = f7 != null ? f7.floatValue() : Float.intBitsToFloat((int) (jM444getSizeNHjbRc & 4294967295L));
                                                                if (z8 || z5) {
                                                                    fFloatValue = -fFloatValue;
                                                                }
                                                                if (AndroidComposeViewAccessibilityDelegateCompat.performActionHelper$canScroll(scrollAxisRange2, fFloatValue)) {
                                                                    SemanticsPropertyKey semanticsPropertyKey2 = SemanticsActions.PageUp;
                                                                    if (mutableScatterMap.containsKey(semanticsPropertyKey2) || mutableScatterMap.containsKey(SemanticsActions.PageDown)) {
                                                                        if (fFloatValue > CropImageView.DEFAULT_ASPECT_RATIO) {
                                                                            Object obj14 = mutableScatterMap.get(SemanticsActions.PageDown);
                                                                            accessibilityAction2 = (AccessibilityAction) (obj14 == null ? null : obj14);
                                                                        } else {
                                                                            Object obj15 = mutableScatterMap.get(semanticsPropertyKey2);
                                                                            accessibilityAction2 = (AccessibilityAction) (obj15 == null ? null : obj15);
                                                                        }
                                                                        if (accessibilityAction2 != null && (function011 = (Function0) accessibilityAction2.action) != null) {
                                                                            return ((Boolean) function011.invoke()).booleanValue();
                                                                        }
                                                                    } else {
                                                                        Function2 function22 = (Function2) function;
                                                                        if (function22 != null) {
                                                                            return ((Boolean) function22.invoke(fValueOf, Float.valueOf(fFloatValue))).booleanValue();
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            break;
                                        case 32768:
                                            Object obj16 = mutableScatterMap.get(SemanticsActions.PasteText);
                                            AccessibilityAction accessibilityAction11 = (AccessibilityAction) (obj16 == null ? null : obj16);
                                            if (accessibilityAction11 != null && (function05 = (Function0) accessibilityAction11.action) != null) {
                                                return ((Boolean) function05.invoke()).booleanValue();
                                            }
                                            break;
                                        case 65536:
                                            Object obj17 = mutableScatterMap.get(SemanticsActions.CutText);
                                            AccessibilityAction accessibilityAction12 = (AccessibilityAction) (obj17 == null ? null : obj17);
                                            if (accessibilityAction12 != null && (function06 = (Function0) accessibilityAction12.action) != null) {
                                                return ((Boolean) function06.invoke()).booleanValue();
                                            }
                                            break;
                                        case 262144:
                                            Object obj18 = mutableScatterMap.get(SemanticsActions.Expand);
                                            AccessibilityAction accessibilityAction13 = (AccessibilityAction) (obj18 == null ? null : obj18);
                                            if (accessibilityAction13 != null && (function07 = (Function0) accessibilityAction13.action) != null) {
                                                return ((Boolean) function07.invoke()).booleanValue();
                                            }
                                            break;
                                        case 524288:
                                            Object obj19 = mutableScatterMap.get(SemanticsActions.Collapse);
                                            AccessibilityAction accessibilityAction14 = (AccessibilityAction) (obj19 == null ? null : obj19);
                                            if (accessibilityAction14 != null && (function08 = (Function0) accessibilityAction14.action) != null) {
                                                return ((Boolean) function08.invoke()).booleanValue();
                                            }
                                            break;
                                        case ByteChannelKt.CHANNEL_MAX_SIZE /* 1048576 */:
                                            Object obj20 = mutableScatterMap.get(SemanticsActions.Dismiss);
                                            AccessibilityAction accessibilityAction15 = (AccessibilityAction) (obj20 == null ? null : obj20);
                                            if (accessibilityAction15 != null && (function09 = (Function0) accessibilityAction15.action) != null) {
                                                return ((Boolean) function09.invoke()).booleanValue();
                                            }
                                            break;
                                        case 2097152:
                                            String string = bundle != null ? bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE") : null;
                                            Object obj21 = mutableScatterMap.get(SemanticsActions.SetText);
                                            AccessibilityAction accessibilityAction16 = (AccessibilityAction) (obj21 == null ? null : obj21);
                                            if (accessibilityAction16 != null && (function1 = (Function1) accessibilityAction16.action) != null) {
                                                if (string == null) {
                                                    string = "";
                                                }
                                                return ((Boolean) function1.invoke(new AnnotatedString(string))).booleanValue();
                                            }
                                            break;
                                        case android.R.id.accessibilityActionShowOnScreen:
                                            SemanticsNode parent = semanticsNode.getParent();
                                            if (parent != null) {
                                                Object obj22 = parent.unmergedConfig.props.get(SemanticsActions.ScrollBy);
                                                if (obj22 == null) {
                                                    obj22 = null;
                                                }
                                                accessibilityAction = (AccessibilityAction) obj22;
                                                while (accessibilityAction == null && parent != null) {
                                                    parent = parent.getParent();
                                                    if (parent != null) {
                                                        Object obj23 = parent.unmergedConfig.props.get(SemanticsActions.ScrollBy);
                                                        if (obj23 == null) {
                                                            obj23 = null;
                                                        }
                                                        accessibilityAction = (AccessibilityAction) obj23;
                                                    }
                                                }
                                                if (parent == null) {
                                                    androidx.compose.ui.geometry.Rect boundsInRoot = semanticsNode.getBoundsInRoot();
                                                    return androidComposeView.requestRectangleOnScreen(new Rect((int) Math.floor(boundsInRoot.left), (int) Math.floor(boundsInRoot.top), MathKt.roundToInt((float) Math.ceil(boundsInRoot.right)), MathKt.roundToInt((float) Math.ceil(boundsInRoot.bottom))));
                                                }
                                                long j = 0;
                                                long jM438minusMKHz9U = 0;
                                                boolean z12 = false;
                                                while (parent != null) {
                                                    LayoutNode layoutNode2 = parent.layoutNode;
                                                    MutableScatterMap mutableScatterMap2 = parent.unmergedConfig.props;
                                                    Object obj24 = mutableScatterMap2.get(SemanticsActions.ScrollBy);
                                                    if (obj24 == null) {
                                                        obj24 = null;
                                                    }
                                                    AccessibilityAction accessibilityAction17 = (AccessibilityAction) obj24;
                                                    if (accessibilityAction17 != null) {
                                                        androidx.compose.ui.geometry.Rect rectBoundsInParent = RulerKt.boundsInParent((InnerNodeCoordinator) layoutNode2.nodes.innerCoordinator);
                                                        LayoutCoordinates parentLayoutCoordinates = ((InnerNodeCoordinator) layoutNode2.nodes.innerCoordinator).getParentLayoutCoordinates();
                                                        androidx.compose.ui.geometry.Rect rectM446translatek4lQ0M = rectBoundsInParent.m446translatek4lQ0M(parentLayoutCoordinates != null ? ((NodeCoordinator) parentLayoutCoordinates).mo606localToRootMKHz9U(j) : j);
                                                        NodeCoordinator nodeCoordinatorFindCoordinatorToGetBounds$ui = semanticsNode.findCoordinatorToGetBounds$ui();
                                                        if (nodeCoordinatorFindCoordinatorToGetBounds$ui == null) {
                                                            jMo606localToRootMKHz9U = j;
                                                            long jM439plusMKHz9U = Offset.m439plusMKHz9U(jMo606localToRootMKHz9U, jM438minusMKHz9U);
                                                            NodeCoordinator nodeCoordinatorFindCoordinatorToGetBounds$ui2 = semanticsNode.findCoordinatorToGetBounds$ui();
                                                            boolean z13 = z12;
                                                            androidx.compose.ui.geometry.Rect rectM896Recttz77jQw = IntMath.m896Recttz77jQw(jM439plusMKHz9U, SizeKt.m876toSizeozmzZPI(nodeCoordinatorFindCoordinatorToGetBounds$ui2 == null ? nodeCoordinatorFindCoordinatorToGetBounds$ui2.measuredSize : j));
                                                            f = rectM896Recttz77jQw.left - rectM446translatek4lQ0M.left;
                                                            f2 = rectM896Recttz77jQw.right - rectM446translatek4lQ0M.right;
                                                            if (Math.signum(f) == Math.signum(f2)) {
                                                                f = 0.0f;
                                                            } else if (Math.abs(f) >= Math.abs(f2)) {
                                                                f = f2;
                                                            }
                                                            f3 = rectM896Recttz77jQw.top - rectM446translatek4lQ0M.top;
                                                            f4 = rectM896Recttz77jQw.bottom - rectM446translatek4lQ0M.bottom;
                                                            if (Math.signum(f3) == Math.signum(f4)) {
                                                                f3 = 0.0f;
                                                            } else if (Math.abs(f3) >= Math.abs(f4)) {
                                                                f3 = f4;
                                                            }
                                                            jFloatToRawIntBits = (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L);
                                                            if (Offset.m434equalsimpl0(jFloatToRawIntBits, j)) {
                                                                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
                                                                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
                                                                Object obj25 = mutableScatterMap2.get(SemanticsProperties.HorizontalScrollAxisRange);
                                                                if (obj25 == null) {
                                                                    obj25 = null;
                                                                }
                                                                if (layoutNode.layoutDirection == layoutDirection) {
                                                                    fIntBitsToFloat2 = -fIntBitsToFloat2;
                                                                }
                                                                Object obj26 = mutableScatterMap2.get(SemanticsProperties.VerticalScrollAxisRange);
                                                                if (obj26 == null) {
                                                                    obj26 = null;
                                                                }
                                                                jFloatToRawIntBits2 = (Float.floatToRawIntBits(fIntBitsToFloat3) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat2) << 32);
                                                            } else {
                                                                jFloatToRawIntBits2 = jFloatToRawIntBits;
                                                            }
                                                            Function2 function23 = (Function2) accessibilityAction17.action;
                                                            boolean z14 = (function23 == null && ((Boolean) function23.invoke(Float.valueOf(Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32))), Float.valueOf(Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L))))).booleanValue()) || z13;
                                                            jM438minusMKHz9U = Offset.m438minusMKHz9U(jM438minusMKHz9U, jFloatToRawIntBits);
                                                            z12 = z14;
                                                        } else {
                                                            if (!nodeCoordinatorFindCoordinatorToGetBounds$ui.getTail().isAttached) {
                                                                nodeCoordinatorFindCoordinatorToGetBounds$ui = null;
                                                            }
                                                            if (nodeCoordinatorFindCoordinatorToGetBounds$ui != null) {
                                                                jMo606localToRootMKHz9U = nodeCoordinatorFindCoordinatorToGetBounds$ui.mo606localToRootMKHz9U(j);
                                                            }
                                                            long jM439plusMKHz9U2 = Offset.m439plusMKHz9U(jMo606localToRootMKHz9U, jM438minusMKHz9U);
                                                            NodeCoordinator nodeCoordinatorFindCoordinatorToGetBounds$ui22 = semanticsNode.findCoordinatorToGetBounds$ui();
                                                            boolean z132 = z12;
                                                            androidx.compose.ui.geometry.Rect rectM896Recttz77jQw2 = IntMath.m896Recttz77jQw(jM439plusMKHz9U2, SizeKt.m876toSizeozmzZPI(nodeCoordinatorFindCoordinatorToGetBounds$ui22 == null ? nodeCoordinatorFindCoordinatorToGetBounds$ui22.measuredSize : j));
                                                            f = rectM896Recttz77jQw2.left - rectM446translatek4lQ0M.left;
                                                            f2 = rectM896Recttz77jQw2.right - rectM446translatek4lQ0M.right;
                                                            if (Math.signum(f) == Math.signum(f2)) {
                                                            }
                                                            f3 = rectM896Recttz77jQw2.top - rectM446translatek4lQ0M.top;
                                                            f4 = rectM896Recttz77jQw2.bottom - rectM446translatek4lQ0M.bottom;
                                                            if (Math.signum(f3) == Math.signum(f4)) {
                                                            }
                                                            jFloatToRawIntBits = (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L);
                                                            if (Offset.m434equalsimpl0(jFloatToRawIntBits, j)) {
                                                            }
                                                            Function2 function232 = (Function2) accessibilityAction17.action;
                                                            if (function232 == null) {
                                                                jM438minusMKHz9U = Offset.m438minusMKHz9U(jM438minusMKHz9U, jFloatToRawIntBits);
                                                                z12 = z14;
                                                            } else {
                                                                jM438minusMKHz9U = Offset.m438minusMKHz9U(jM438minusMKHz9U, jFloatToRawIntBits);
                                                                z12 = z14;
                                                            }
                                                        }
                                                    }
                                                    parent = parent.getParent();
                                                    j = 0;
                                                }
                                                return z12;
                                            }
                                            accessibilityAction = null;
                                            break;
                                        case android.R.id.accessibilityActionSetProgress:
                                            if (bundle != null && bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                                                Object obj27 = mutableScatterMap.get(SemanticsActions.SetProgress);
                                                AccessibilityAction accessibilityAction18 = (AccessibilityAction) (obj27 == null ? null : obj27);
                                                if (accessibilityAction18 != null && (function12 = (Function1) accessibilityAction18.action) != null) {
                                                    return ((Boolean) function12.invoke(Float.valueOf(bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")))).booleanValue();
                                                }
                                            }
                                            break;
                                        case android.R.id.accessibilityActionImeEnter:
                                            Object obj28 = mutableScatterMap.get(SemanticsActions.OnImeAction);
                                            AccessibilityAction accessibilityAction19 = (AccessibilityAction) (obj28 == null ? null : obj28);
                                            if (accessibilityAction19 != null && (function010 = (Function0) accessibilityAction19.action) != null) {
                                                return ((Boolean) function010.invoke()).booleanValue();
                                            }
                                            break;
                                        default:
                                            switch (i2) {
                                                case android.R.id.accessibilityActionScrollUp:
                                                case android.R.id.accessibilityActionScrollLeft:
                                                case android.R.id.accessibilityActionScrollDown:
                                                case android.R.id.accessibilityActionScrollRight:
                                                    break;
                                                default:
                                                    switch (i2) {
                                                        case android.R.id.accessibilityActionPageUp:
                                                            Object obj29 = mutableScatterMap.get(SemanticsActions.PageUp);
                                                            AccessibilityAction accessibilityAction20 = (AccessibilityAction) (obj29 == null ? null : obj29);
                                                            if (accessibilityAction20 != null && (function013 = (Function0) accessibilityAction20.action) != null) {
                                                                return ((Boolean) function013.invoke()).booleanValue();
                                                            }
                                                            break;
                                                        case android.R.id.accessibilityActionPageDown:
                                                            Object obj30 = mutableScatterMap.get(SemanticsActions.PageDown);
                                                            AccessibilityAction accessibilityAction21 = (AccessibilityAction) (obj30 == null ? null : obj30);
                                                            if (accessibilityAction21 != null && (function014 = (Function0) accessibilityAction21.action) != null) {
                                                                return ((Boolean) function014.invoke()).booleanValue();
                                                            }
                                                            break;
                                                        case android.R.id.accessibilityActionPageLeft:
                                                            Object obj31 = mutableScatterMap.get(SemanticsActions.PageLeft);
                                                            AccessibilityAction accessibilityAction22 = (AccessibilityAction) (obj31 == null ? null : obj31);
                                                            if (accessibilityAction22 != null && (function015 = (Function0) accessibilityAction22.action) != null) {
                                                                return ((Boolean) function015.invoke()).booleanValue();
                                                            }
                                                            break;
                                                        case android.R.id.accessibilityActionPageRight:
                                                            Object obj32 = mutableScatterMap.get(SemanticsActions.PageRight);
                                                            AccessibilityAction accessibilityAction23 = (AccessibilityAction) (obj32 == null ? null : obj32);
                                                            if (accessibilityAction23 != null && (function016 = (Function0) accessibilityAction23.action) != null) {
                                                                return ((Boolean) function016.invoke()).booleanValue();
                                                            }
                                                            break;
                                                        default:
                                                            SparseArrayCompat sparseArrayCompat = androidComposeViewAccessibilityDelegateCompat.actionIdToLabel;
                                                            sparseArrayCompat.getClass();
                                                            SparseArrayCompat sparseArrayCompat2 = (SparseArrayCompat) ArraySetKt.commonGet(sparseArrayCompat, i);
                                                            if (sparseArrayCompat2 != null && ((CharSequence) ArraySetKt.commonGet(sparseArrayCompat2, i2)) != null) {
                                                                Object obj33 = mutableScatterMap.get(SemanticsActions.CustomActions);
                                                                List list = (List) (obj33 == null ? null : obj33);
                                                                if (list != null && list.size() > 0) {
                                                                    list.get(0).getClass();
                                                                    PathKt$$ExternalSyntheticBUOutline0.m();
                                                                    return false;
                                                                }
                                                            }
                                                            break;
                                                    }
                                            }
                                    }
                                } else {
                                    Object obj34 = mutableScatterMap.get(SemanticsProperties.Focused);
                                    if (Intrinsics.areEqual(obj34 == null ? null : obj34, bool)) {
                                        ((FocusOwnerImpl) androidComposeView.getFocusOwner()).m409clearFocusI7lrPNg(8, false, true);
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class PendingTextTraversedEvent {
        public final int action;
        public final int fromIndex;
        public final int granularity;
        public final SemanticsNode node;
        public final int toIndex;
        public final long traverseTime;

        public PendingTextTraversedEvent(SemanticsNode semanticsNode, int i, int i2, int i3, int i4, long j) {
            this.node = semanticsNode;
            this.action = i;
            this.granularity = i2;
            this.fromIndex = i3;
            this.toIndex = i4;
            this.traverseTime = j;
        }
    }

    public AndroidComposeViewAccessibilityDelegateCompat(AndroidComposeView androidComposeView) {
        this.view = androidComposeView;
        new Handler(Looper.getMainLooper());
        this.nodeProvider = new ComposeAccessibilityNodeProvider();
        this.accessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
        this.focusedVirtualViewId = Integer.MIN_VALUE;
        this.pendingHorizontalScrollEvents = new MutableIntObjectMap();
        this.pendingVerticalScrollEvents = new MutableIntObjectMap();
        this.actionIdToLabel = new SparseArrayCompat(0);
        this.labelToActionId = new SparseArrayCompat(0);
        this.accessibilityCursorPosition = -1;
        this.subtreeChangedLayoutNodes = new ArraySet(0);
        this.boundsUpdateChannel = EntryPoints.Channel$default(1, 6, null);
        this.currentSemanticsNodesInvalidated = true;
        MutableIntObjectMap mutableIntObjectMap = IntObjectMapKt.EmptyIntObjectMap;
        mutableIntObjectMap.getClass();
        this.currentSemanticsNodes = mutableIntObjectMap;
        this.paneDisplayed = new MutableIntSet();
        this.idToBeforeMap = new MutableIntIntMap();
        this.idToAfterMap = new MutableIntIntMap();
        this.ExtraDataTestTraversalBeforeVal = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.ExtraDataTestTraversalAfterVal = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.urlSpanCache = new EmojiProcessor((byte) 16);
        this.previousSemanticsNodes = new MutableIntObjectMap();
        this.previousSemanticsRoot = new SemanticsNodeCopy(androidComposeView.getSemanticsOwner().getUnmergedRootSemanticsNode(), mutableIntObjectMap);
        int i = IntIntMapKt.$r8$clinit;
        this.drawingOrder = new MutableIntIntMap();
        androidComposeView.addOnAttachStateChangeListener(this);
        this.semanticsChangeChecker = new ActivityCompat$$ExternalSyntheticLambda0((byte) 7, (Object) this);
        this.scrollObservationScopes = new ArrayList();
        this.scheduleScrollEventIfNeededLambda = new AndroidComposeViewAccessibilityDelegateCompat$$ExternalSyntheticLambda2(this, (byte) 1);
    }

    public static String getIterableTextForAccessibility(SemanticsNode semanticsNode) {
        AnnotatedString annotatedString;
        if (semanticsNode != null) {
            SemanticsConfiguration semanticsConfiguration = semanticsNode.unmergedConfig;
            MutableScatterMap mutableScatterMap = semanticsConfiguration.props;
            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.ContentDescription;
            if (mutableScatterMap.containsKey(semanticsPropertyKey)) {
                return ListUtilsKt.fastJoinToString$default((List) semanticsConfiguration.get(semanticsPropertyKey), ",", null, 62);
            }
            SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.EditableText;
            if (mutableScatterMap.containsKey(semanticsPropertyKey2)) {
                Object obj = mutableScatterMap.get(semanticsPropertyKey2);
                if (obj == null) {
                    obj = null;
                }
                AnnotatedString annotatedString2 = (AnnotatedString) obj;
                if (annotatedString2 != null) {
                    return annotatedString2.text;
                }
            } else {
                Object obj2 = mutableScatterMap.get(SemanticsProperties.Text);
                if (obj2 == null) {
                    obj2 = null;
                }
                List list = (List) obj2;
                if (list != null && (annotatedString = (AnnotatedString) CollectionsKt.firstOrNull(list)) != null) {
                    return annotatedString.text;
                }
            }
        }
        return null;
    }

    public static final boolean performActionHelper$canScroll(ScrollAxisRange scrollAxisRange, float f) {
        Function0 function0 = scrollAxisRange.value;
        if (f >= CropImageView.DEFAULT_ASPECT_RATIO || ((Number) function0.invoke()).floatValue() <= CropImageView.DEFAULT_ASPECT_RATIO) {
            return f > CropImageView.DEFAULT_ASPECT_RATIO && ((Number) function0.invoke()).floatValue() < ((Number) scrollAxisRange.maxValue.invoke()).floatValue();
        }
        return true;
    }

    public static final boolean populateAccessibilityNodeInfoProperties$canScrollBackward(ScrollAxisRange scrollAxisRange) {
        Function0 function0 = scrollAxisRange.value;
        if (((Number) function0.invoke()).floatValue() > CropImageView.DEFAULT_ASPECT_RATIO) {
            return true;
        }
        ((Number) function0.invoke()).floatValue();
        ((Number) scrollAxisRange.maxValue.invoke()).floatValue();
        return false;
    }

    public static final boolean populateAccessibilityNodeInfoProperties$canScrollForward(ScrollAxisRange scrollAxisRange) {
        Function0 function0 = scrollAxisRange.value;
        if (((Number) function0.invoke()).floatValue() < ((Number) scrollAxisRange.maxValue.invoke()).floatValue()) {
            return true;
        }
        ((Number) function0.invoke()).floatValue();
        return false;
    }

    public static /* synthetic */ void sendEventForVirtualView$default(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, int i, int i2, Integer num, int i3) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        androidComposeViewAccessibilityDelegateCompat.sendEventForVirtualView(i, i2, num, null);
    }

    public static Rect toAndroidRect(ColorKt colorKt, float f, float f2) {
        if (!(colorKt instanceof Outline$Rectangle) && !(colorKt instanceof Outline$Rounded)) {
            return null;
        }
        androidx.compose.ui.geometry.Rect bounds = colorKt.getBounds();
        return new Rect((int) (bounds.left + f), (int) (bounds.top + f2), (int) (bounds.right + f), (int) (bounds.bottom + f2));
    }

    public static float[] toCornerArray(ColorKt colorKt) {
        if (!(colorKt instanceof Outline$Rounded)) {
            return null;
        }
        RoundRect roundRect = ((Outline$Rounded) colorKt).roundRect;
        long j = roundRect.bottomLeftCornerRadius;
        long j2 = roundRect.bottomRightCornerRadius;
        long j3 = roundRect.topRightCornerRadius;
        long j4 = roundRect.topLeftCornerRadius;
        return new float[]{Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L))};
    }

    public static Region toRegion(ColorKt colorKt, float f, float f2) {
        if (colorKt instanceof Outline$Generic) {
            Outline$Generic outline$Generic = (Outline$Generic) colorKt;
            androidx.compose.ui.geometry.Rect rectTranslate = outline$Generic.getBounds().translate(f, f2);
            Region region = new Region(new Rect((int) (rectTranslate.left + CropImageView.DEFAULT_ASPECT_RATIO), (int) (rectTranslate.top + CropImageView.DEFAULT_ASPECT_RATIO), (int) (rectTranslate.right + CropImageView.DEFAULT_ASPECT_RATIO), (int) (rectTranslate.bottom + CropImageView.DEFAULT_ASPECT_RATIO)));
            Region region2 = new Region();
            AndroidPath androidPath = outline$Generic.path;
            if (androidPath instanceof AndroidPath) {
                Path path = androidPath.internalPath;
                path.offset(f, f2);
                region2.setPath(path, region);
                return region2;
            }
            PathKt$$ExternalSyntheticBUOutline0.m$2("Unable to obtain android.graphics.Path");
        }
        return null;
    }

    public static CharSequence trimToSize(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i = 99999;
                }
                CharSequence charSequenceSubSequence = charSequence.subSequence(0, i);
                charSequenceSubSequence.getClass();
                return charSequenceSubSequence;
            }
        }
        return charSequence;
    }

    public final void addChildToNodeInfo(AdjustedSemanticsNode adjustedSemanticsNode, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, boolean z, int i) {
        AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.mInfo;
        SemanticsNode semanticsNode = adjustedSemanticsNode.semanticsNode;
        AndroidComposeView androidComposeView = this.view;
        AndroidViewsHandler androidViewsHandler$ui = androidComposeView.getAndroidViewsHandler$ui();
        AndroidViewHolder androidViewHolder = androidViewsHandler$ui != null ? androidViewsHandler$ui.getLayoutNodeToHolder().get(semanticsNode.layoutNode) : null;
        if (androidViewHolder != null) {
            accessibilityNodeInfo.addChild(androidViewHolder);
        } else {
            Object obj = semanticsNode.getConfig().props.get(SemanticsProperties.IsSensitiveData);
            boolean zAreEqual = Intrinsics.areEqual(obj != null ? obj : null, Boolean.TRUE);
            if (z || !zAreEqual) {
                accessibilityNodeInfo.addChild(androidComposeView, semanticsNode.id);
            }
        }
        this.drawingOrder.set(semanticsNode.id, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void addExtraDataToAccessibilityNodeInfoHelper(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, String str, Bundle bundle) {
        SemanticsNode semanticsNode;
        RectF[] rectFArr;
        int i2;
        int i3;
        int i4;
        TextLayoutResult textLayoutResult;
        androidx.compose.ui.geometry.Rect rect;
        AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.mInfo;
        AdjustedSemanticsNode adjustedSemanticsNode = (AdjustedSemanticsNode) getCurrentSemanticsNodes().get(i);
        if (adjustedSemanticsNode == null || (semanticsNode = adjustedSemanticsNode.semanticsNode) == null) {
            return;
        }
        LayoutNode layoutNode = semanticsNode.layoutNode;
        SemanticsConfiguration semanticsConfiguration = semanticsNode.unmergedConfig;
        MutableScatterMap mutableScatterMap = semanticsConfiguration.props;
        String iterableTextForAccessibility = getIterableTextForAccessibility(semanticsNode);
        if (Intrinsics.areEqual(str, this.ExtraDataTestTraversalBeforeVal)) {
            int orDefault = this.idToBeforeMap.getOrDefault(i, -1);
            if (orDefault != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, orDefault);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(str, this.ExtraDataTestTraversalAfterVal)) {
            int orDefault2 = this.idToAfterMap.getOrDefault(i, -1);
            if (orDefault2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, orDefault2);
                return;
            }
            return;
        }
        boolean zContainsKey = mutableScatterMap.containsKey(SemanticsActions.GetTextLayoutResult);
        AndroidComposeView androidComposeView = this.view;
        int i5 = 0;
        if (zContainsKey && bundle != null && Intrinsics.areEqual(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            int i6 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
            int i7 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
            if (i7 > 0 && i6 >= 0) {
                if (i6 < (iterableTextForAccessibility != null ? iterableTextForAccessibility.length() : Integer.MAX_VALUE)) {
                    TextLayoutResult textLayoutResult2 = InvertMatrixKt.getTextLayoutResult(semanticsConfiguration);
                    if (textLayoutResult2 == null) {
                        rectFArr = null;
                    } else {
                        InnerNodeCoordinator innerNodeCoordinator = (InnerNodeCoordinator) layoutNode.nodes.innerCoordinator;
                        if (!innerNodeCoordinator.tail.isAttached) {
                            innerNodeCoordinator = null;
                        }
                        if (innerNodeCoordinator != null) {
                            long jMo606localToRootMKHz9U = innerNodeCoordinator.mo606localToRootMKHz9U(0L);
                            androidx.compose.ui.geometry.Rect boundsInRoot = semanticsNode.getBoundsInRoot();
                            RectF[] rectFArr2 = new RectF[i7];
                            while (i5 < i7) {
                                int i8 = i6 + i5;
                                if (i8 >= textLayoutResult2.layoutInput.text.text.length()) {
                                    i3 = i6;
                                    i4 = i7;
                                    textLayoutResult = textLayoutResult2;
                                    rect = boundsInRoot;
                                    i2 = i5;
                                } else {
                                    androidx.compose.ui.geometry.Rect rectM446translatek4lQ0M = textLayoutResult2.getBoundingBox(i8).m446translatek4lQ0M(jMo606localToRootMKHz9U);
                                    if ((rectM446translatek4lQ0M.overlaps(boundsInRoot) ? rectM446translatek4lQ0M.intersect(boundsInRoot) : null) != null) {
                                        i2 = i5;
                                        long jM686localToScreenMKHz9U = androidComposeView.m686localToScreenMKHz9U((Float.floatToRawIntBits(r9.left) << 32) | (Float.floatToRawIntBits(r9.top) & 4294967295L));
                                        long jM686localToScreenMKHz9U2 = androidComposeView.m686localToScreenMKHz9U((Float.floatToRawIntBits(r9.bottom) & 4294967295L) | (Float.floatToRawIntBits(r9.right) << 32));
                                        int i9 = (int) (jM686localToScreenMKHz9U >> 32);
                                        i3 = i6;
                                        i4 = i7;
                                        int i10 = (int) (jM686localToScreenMKHz9U2 >> 32);
                                        textLayoutResult = textLayoutResult2;
                                        rect = boundsInRoot;
                                        int i11 = (int) (jM686localToScreenMKHz9U & 4294967295L);
                                        int i12 = (int) (jM686localToScreenMKHz9U2 & 4294967295L);
                                        rectFArr2[i2] = new RectF(Math.min(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10)), Math.min(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12)), Math.max(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10)), Math.max(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12)));
                                    }
                                }
                                i5 = i2 + 1;
                                textLayoutResult2 = textLayoutResult;
                                i7 = i4;
                                boundsInRoot = rect;
                                i6 = i3;
                            }
                            rectFArr = rectFArr2;
                        }
                    }
                    if (rectFArr == null) {
                        return;
                    }
                    accessibilityNodeInfo.getExtras().putParcelableArray(str, rectFArr);
                    return;
                }
            }
            Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
            return;
        }
        SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.TestTag;
        if (mutableScatterMap.containsKey(semanticsPropertyKey) && bundle != null && Intrinsics.areEqual(str, "androidx.compose.ui.semantics.testTag")) {
            Object obj = mutableScatterMap.get(semanticsPropertyKey);
            String str2 = (String) (obj == null ? null : obj);
            if (str2 != null) {
                accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(str, "androidx.compose.ui.semantics.id")) {
            accessibilityNodeInfo.getExtras().putInt(str, semanticsNode.id);
            return;
        }
        if (Intrinsics.areEqual(str, "androidx.compose.ui.semantics.shapeType")) {
            Object obj2 = mutableScatterMap.get(SemanticsProperties.Shape);
            Shape shape = (Shape) (obj2 == null ? null : obj2);
            if (shape != null) {
                Rect rect2 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect2);
                androidx.compose.ui.geometry.Rect shapeBounds = getShapeBounds(semanticsNode, rect2, shape);
                float f = shapeBounds.top;
                float f2 = shapeBounds.left;
                ColorKt colorKtMo56createOutlinePq9zytI = shape.mo56createOutlinePq9zytI(shapeBounds.m444getSizeNHjbRc(), layoutNode.layoutDirection, androidComposeView.getDensity());
                if (colorKtMo56createOutlinePq9zytI instanceof Outline$Rectangle) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 0);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", toAndroidRect(colorKtMo56createOutlinePq9zytI, f2, f));
                    return;
                } else if (colorKtMo56createOutlinePq9zytI instanceof Outline$Rounded) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 1);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", toAndroidRect(colorKtMo56createOutlinePq9zytI, f2, f));
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", toCornerArray(colorKtMo56createOutlinePq9zytI));
                    return;
                } else if (!(colorKtMo56createOutlinePq9zytI instanceof Outline$Generic)) {
                    PathKt$$ExternalSyntheticBUOutline0.m$1();
                    return;
                } else {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 2);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", toRegion(colorKtMo56createOutlinePq9zytI, f2, f));
                    return;
                }
            }
            return;
        }
        if (Intrinsics.areEqual(str, "androidx.compose.ui.semantics.shapeRect")) {
            Object obj3 = mutableScatterMap.get(SemanticsProperties.Shape);
            Shape shape2 = (Shape) (obj3 == null ? null : obj3);
            if (shape2 != null) {
                Rect rect3 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect3);
                androidx.compose.ui.geometry.Rect shapeBounds2 = getShapeBounds(semanticsNode, rect3, shape2);
                Rect androidRect = toAndroidRect(shape2.mo56createOutlinePq9zytI(shapeBounds2.m444getSizeNHjbRc(), layoutNode.layoutDirection, androidComposeView.getDensity()), shapeBounds2.left, shapeBounds2.top);
                if (androidRect != null) {
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", androidRect);
                    return;
                }
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(str, "androidx.compose.ui.semantics.shapeCorners")) {
            Object obj4 = mutableScatterMap.get(SemanticsProperties.Shape);
            Shape shape3 = (Shape) (obj4 == null ? null : obj4);
            if (shape3 != null) {
                Rect rect4 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect4);
                float[] cornerArray = toCornerArray(shape3.mo56createOutlinePq9zytI(getShapeBounds(semanticsNode, rect4, shape3).m444getSizeNHjbRc(), layoutNode.layoutDirection, androidComposeView.getDensity()));
                if (cornerArray != null) {
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", cornerArray);
                    return;
                }
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, "androidx.compose.ui.semantics.shapeRegion")) {
            if (Build.VERSION.SDK_INT < 37 || !Intrinsics.areEqual(str, "android.view.accessibility.extra.DATA_RENDERING_INFO_KEY")) {
                return;
            }
            Api37Impl.setExtraRenderingInfo(semanticsNode, accessibilityNodeInfo);
            return;
        }
        Object obj5 = mutableScatterMap.get(SemanticsProperties.Shape);
        Shape shape4 = (Shape) (obj5 == null ? null : obj5);
        if (shape4 != null) {
            Rect rect5 = new Rect();
            accessibilityNodeInfo.getBoundsInScreen(rect5);
            androidx.compose.ui.geometry.Rect shapeBounds3 = getShapeBounds(semanticsNode, rect5, shape4);
            Region region = toRegion(shape4.mo56createOutlinePq9zytI(shapeBounds3.m444getSizeNHjbRc(), layoutNode.layoutDirection, androidComposeView.getDensity()), shapeBounds3.left, shapeBounds3.top);
            if (region != null) {
                accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", region);
            }
        }
    }

    public final Rect boundsInScreen(AdjustedSemanticsNode adjustedSemanticsNode) {
        IntRect intRect = adjustedSemanticsNode.adjustedBounds;
        return toBoundsInScreen(intRect.left, intRect.top, intRect.right, intRect.bottom);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00bc, code lost:
    
        if (kotlinx.coroutines.AwaitKt.delay(r7, r0) == r5) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002c, B:24:0x0056, B:28:0x0069, B:30:0x0071, B:32:0x007c, B:34:0x0087, B:37:0x0096, B:39:0x009f, B:40:0x00a2, B:41:0x00a3, B:20:0x0040, B:23:0x0047, B:33:0x0081), top: B:48:0x0022, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r1v8, types: [kotlinx.coroutines.channels.ChannelIterator] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00bc -> B:14:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object boundsUpdatesEventLoop$ui(ContinuationImpl continuationImpl) {
        AndroidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1 androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1;
        MutableIntSet mutableIntSet;
        BufferedChannel.BufferedChannelIterator bufferedChannelIterator;
        MutableIntSet mutableIntSet2;
        Object obj;
        Object objHasNext;
        if (continuationImpl instanceof AndroidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1) {
            androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1 = (AndroidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1) continuationImpl;
            int i = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.label = i - Integer.MIN_VALUE;
            } else {
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1 = new AndroidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1(this, continuationImpl);
            }
        }
        Object obj2 = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.result;
        int i2 = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.label;
        ArraySet arraySet = this.subtreeChangedLayoutNodes;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj2);
                mutableIntSet = new MutableIntSet();
                BufferedChannel bufferedChannel = this.boundsUpdateChannel;
                bufferedChannel.getClass();
                bufferedChannelIterator = bufferedChannel.new BufferedChannelIterator();
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.L$0 = mutableIntSet;
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.L$1 = bufferedChannelIterator;
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.label = 1;
                BufferedChannel.BufferedChannelIterator bufferedChannelIterator2 = bufferedChannelIterator;
                objHasNext = bufferedChannelIterator2.hasNext(androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1);
                if (objHasNext != coroutineSingletons) {
                }
            } else if (i2 == 1) {
                Object obj3 = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.L$1;
                mutableIntSet2 = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.L$0;
                ResultKt.throwOnFailure(obj2);
                obj = obj3;
                if (((Boolean) obj2).booleanValue()) {
                }
            } else {
                if (i2 != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ?? r1 = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.L$1;
                mutableIntSet2 = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.L$0;
                ResultKt.throwOnFailure(obj2);
                BufferedChannel.BufferedChannelIterator bufferedChannelIterator3 = r1;
                mutableIntSet = mutableIntSet2;
                bufferedChannelIterator = bufferedChannelIterator3;
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.L$0 = mutableIntSet;
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.L$1 = bufferedChannelIterator;
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.label = 1;
                BufferedChannel.BufferedChannelIterator bufferedChannelIterator22 = bufferedChannelIterator;
                objHasNext = bufferedChannelIterator22.hasNext(androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1);
                if (objHasNext != coroutineSingletons) {
                    return coroutineSingletons;
                }
                mutableIntSet2 = mutableIntSet;
                obj2 = objHasNext;
                obj = bufferedChannelIterator22;
                if (((Boolean) obj2).booleanValue()) {
                    arraySet.clear();
                    return Unit.INSTANCE;
                }
                BufferedChannel.BufferedChannelIterator bufferedChannelIterator4 = (BufferedChannel.BufferedChannelIterator) obj;
                bufferedChannelIterator4.next();
                if (isEnabled$ui()) {
                    Trace.beginSection("Compose:semantics:boundUpdates");
                    try {
                        updateBounds(mutableIntSet2);
                        mutableIntSet2.clear();
                        Trace.endSection();
                        Handler handler = this.view.getHandler();
                        if (!this.checkingForSemanticsChanges && handler != null) {
                            this.checkingForSemanticsChanges = true;
                            handler.post(this.semanticsChangeChecker);
                        }
                    } finally {
                    }
                }
                arraySet.clear();
                this.pendingHorizontalScrollEvents.clear();
                this.pendingVerticalScrollEvents.clear();
                long j = this.SendRecurringAccessibilityEventsIntervalMillis;
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.L$0 = mutableIntSet2;
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.L$1 = bufferedChannelIterator4;
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.label = 2;
                bufferedChannelIterator3 = bufferedChannelIterator4;
            }
        } catch (Throwable th) {
            arraySet.clear();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00f9  */
    /* renamed from: canScroll-0AR0LA0$ui, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m700canScroll0AR0LA0$ui(int i, long j, boolean z) {
        SemanticsPropertyKey semanticsPropertyKey;
        int i2;
        if (Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            IntObjectMap currentSemanticsNodes = getCurrentSemanticsNodes();
            if (!Offset.m434equalsimpl0(j, 9205357640488583168L) && (((9223372034707292159L & j) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                if (z) {
                    semanticsPropertyKey = SemanticsProperties.VerticalScrollAxisRange;
                } else {
                    if (z) {
                        PathKt$$ExternalSyntheticBUOutline0.m$1();
                        return false;
                    }
                    semanticsPropertyKey = SemanticsProperties.HorizontalScrollAxisRange;
                }
                Object[] objArr = currentSemanticsNodes.values;
                long[] jArr = currentSemanticsNodes.metadata;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    boolean z2 = false;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = 8;
                            int i5 = 8 - ((~(i3 - length)) >>> 31);
                            int i6 = 0;
                            while (i6 < i5) {
                                if ((255 & j2) < 128) {
                                    AdjustedSemanticsNode adjustedSemanticsNode = (AdjustedSemanticsNode) objArr[(i3 << 3) + i6];
                                    IntRect intRect = adjustedSemanticsNode.adjustedBounds;
                                    float f = intRect.left;
                                    i2 = i4;
                                    float f2 = intRect.top;
                                    float f3 = intRect.right;
                                    float f4 = intRect.bottom;
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
                                    if ((fIntBitsToFloat2 < f4) & (fIntBitsToFloat >= f) & (fIntBitsToFloat < f3) & (fIntBitsToFloat2 >= f2)) {
                                        Object obj = adjustedSemanticsNode.semanticsNode.unmergedConfig.props.get(semanticsPropertyKey);
                                        if (obj == null) {
                                            obj = null;
                                        }
                                        ScrollAxisRange scrollAxisRange = (ScrollAxisRange) obj;
                                        if (scrollAxisRange != null) {
                                            Function0 function0 = scrollAxisRange.value;
                                            if (i < 0) {
                                                if (((Number) function0.invoke()).floatValue() > CropImageView.DEFAULT_ASPECT_RATIO) {
                                                    z2 = true;
                                                }
                                            } else if (((Number) function0.invoke()).floatValue() < ((Number) scrollAxisRange.maxValue.invoke()).floatValue()) {
                                            }
                                        }
                                    }
                                } else {
                                    i2 = i4;
                                }
                                j2 >>= i2;
                                i6++;
                                i4 = i2;
                            }
                            if (i5 != i4) {
                                return z2;
                            }
                        }
                        if (i3 == length) {
                            return z2;
                        }
                        i3++;
                    }
                }
            }
        }
        return false;
    }

    public final void checkForSemanticsChanges() {
        Trace.beginSection("Compose:semantics:sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (isEnabled$ui()) {
                sendAccessibilitySemanticsStructureChangeEvents(this.view.getSemanticsOwner().getUnmergedRootSemanticsNode(), this.previousSemanticsRoot);
            }
            Trace.endSection();
            Trace.beginSection("Compose:semantics:sendSemanticsPropertyChangeEvents");
            try {
                sendSemanticsPropertyChangeEvents(getCurrentSemanticsNodes());
                Trace.endSection();
                Trace.beginSection("Compose:semantics:updateSemanticsNodesCopyAndPanes");
                try {
                    updateSemanticsNodesCopyAndPanes();
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public final AccessibilityEvent createEvent(int i, int i2) {
        AdjustedSemanticsNode adjustedSemanticsNode;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        AndroidComposeView androidComposeView = this.view;
        accessibilityEventObtain.setPackageName(androidComposeView.getContext().getPackageName());
        accessibilityEventObtain.setSource(androidComposeView, i);
        if (isEnabled$ui() && (adjustedSemanticsNode = (AdjustedSemanticsNode) getCurrentSemanticsNodes().get(i)) != null) {
            SemanticsNode semanticsNode = adjustedSemanticsNode.semanticsNode;
            accessibilityEventObtain.setPassword(semanticsNode.unmergedConfig.props.containsKey(SemanticsProperties.Password));
            Object obj = semanticsNode.unmergedConfig.props.get(SemanticsProperties.IsSensitiveData);
            if (obj == null) {
                obj = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(obj, Boolean.TRUE);
            if (Build.VERSION.SDK_INT >= 34) {
                TextViewCompat$Api34Impl.setAccessibilityDataSensitive(accessibilityEventObtain, zAreEqual);
            }
        }
        return accessibilityEventObtain;
    }

    public final AccessibilityEvent createTextSelectionChangedEvent(int i, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventCreateEvent = createEvent(i, 8192);
        if (num != null) {
            accessibilityEventCreateEvent.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventCreateEvent.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventCreateEvent.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventCreateEvent.getText().add(charSequence);
        }
        return accessibilityEventCreateEvent;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final AtomicInt getAccessibilityNodeProvider(View view) {
        return this.nodeProvider;
    }

    public final int getAccessibilitySelectionEnd(SemanticsNode semanticsNode) {
        SemanticsConfiguration semanticsConfiguration = semanticsNode.unmergedConfig;
        if (!semanticsConfiguration.props.containsKey(SemanticsProperties.ContentDescription)) {
            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.TextSelectionRange;
            if (semanticsConfiguration.props.containsKey(semanticsPropertyKey)) {
                return (int) (((TextRange) semanticsConfiguration.get(semanticsPropertyKey)).packedValue & 4294967295L);
            }
        }
        return this.accessibilityCursorPosition;
    }

    public final int getAccessibilitySelectionStart(SemanticsNode semanticsNode) {
        SemanticsConfiguration semanticsConfiguration = semanticsNode.unmergedConfig;
        if (!semanticsConfiguration.props.containsKey(SemanticsProperties.ContentDescription)) {
            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.TextSelectionRange;
            if (semanticsConfiguration.props.containsKey(semanticsPropertyKey)) {
                return (int) (((TextRange) semanticsConfiguration.get(semanticsPropertyKey)).packedValue >> 32);
            }
        }
        return this.accessibilityCursorPosition;
    }

    public final IntObjectMap getCurrentSemanticsNodes() {
        if (this.currentSemanticsNodesInvalidated) {
            this.currentSemanticsNodesInvalidated = false;
            AndroidComposeView androidComposeView = this.view;
            this.currentSemanticsNodes = SemanticsNodeKt.getAllUncoveredSemanticsNodesToIntObjectMap(androidComposeView.getSemanticsOwner(), new ComposedModifierKt$$ExternalSyntheticLambda0((byte) 26));
            if (isEnabled$ui()) {
                MutableIntObjectMap mutableIntObjectMap = this.currentSemanticsNodes;
                Resources resources = androidComposeView.getContext().getResources();
                MutableIntIntMap mutableIntIntMap = this.idToBeforeMap;
                mutableIntIntMap.clear();
                MutableIntIntMap mutableIntIntMap2 = this.idToAfterMap;
                mutableIntIntMap2.clear();
                AdjustedSemanticsNode adjustedSemanticsNode = (AdjustedSemanticsNode) mutableIntObjectMap.get(-1);
                SemanticsNode semanticsNode = adjustedSemanticsNode != null ? adjustedSemanticsNode.semanticsNode : null;
                semanticsNode.getClass();
                ArrayList arrayListSubtreeSortedByGeometryGrouping = SemanticsSortKt.subtreeSortedByGeometryGrouping(semanticsNode, new TextKt$$ExternalSyntheticLambda2((byte) 28, mutableIntObjectMap), new ZIndexNode$$ExternalSyntheticLambda0((Object) resources, (Object) mutableIntObjectMap, (byte) 27), CollectionsKt__IterablesKt.listOf(semanticsNode));
                int i = 1;
                int size = arrayListSubtreeSortedByGeometryGrouping.size() - 1;
                if (1 <= size) {
                    while (true) {
                        int i2 = ((SemanticsNode) arrayListSubtreeSortedByGeometryGrouping.get(i - 1)).id;
                        int i3 = ((SemanticsNode) arrayListSubtreeSortedByGeometryGrouping.get(i)).id;
                        mutableIntIntMap.set(i2, i3);
                        mutableIntIntMap2.set(i3, i2);
                        if (i == size) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return this.currentSemanticsNodes;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0075 A[LOOP:0: B:4:0x0016->B:36:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0078 A[EDGE_INSN: B:47:0x0078->B:37:0x0078 BREAK  A[LOOP:0: B:4:0x0016->B:36:0x0075], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final androidx.compose.ui.geometry.Rect getShapeBounds(SemanticsNode semanticsNode, Rect rect, Shape shape) {
        AndroidComposeViewAccessibilityDelegateCompat$getShapeBounds$shapeNodeMatcher$1 androidComposeViewAccessibilityDelegateCompat$getShapeBounds$shapeNodeMatcher$1 = new AndroidComposeViewAccessibilityDelegateCompat$getShapeBounds$shapeNodeMatcher$1(shape);
        LayoutNode layoutNode = semanticsNode.layoutNode;
        Modifier.Node node = (Modifier.Node) layoutNode.nodes.head;
        DelegatableNode delegatableNode = null;
        if ((node.aggregateChildKindSet & 8) != 0) {
            loop0: while (true) {
                if (node == null) {
                    break;
                }
                if ((node.kindSet & 8) != 0) {
                    Modifier.Node nodePop = node;
                    MutableVector mutableVector = null;
                    while (nodePop != null) {
                        if (nodePop instanceof SemanticsModifierNode) {
                            ((SemanticsModifierNode) nodePop).applySemantics(androidComposeViewAccessibilityDelegateCompat$getShapeBounds$shapeNodeMatcher$1);
                            if (androidComposeViewAccessibilityDelegateCompat$getShapeBounds$shapeNodeMatcher$1.hasMatchedShape) {
                                delegatableNode = nodePop;
                                break loop0;
                            }
                        } else if ((nodePop.kindSet & 8) != 0 && (nodePop instanceof DelegatingNode)) {
                            int i = 0;
                            for (Modifier.Node node2 = ((DelegatingNode) nodePop).delegate; node2 != null; node2 = node2.child) {
                                if ((node2.kindSet & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        nodePop = node2;
                                    } else {
                                        if (mutableVector == null) {
                                            mutableVector = new MutableVector(new Modifier.Node[16]);
                                        }
                                        if (nodePop != null) {
                                            mutableVector.add(nodePop);
                                            nodePop = null;
                                        }
                                        mutableVector.add(node2);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        nodePop = HitTestResultKt.pop(mutableVector);
                    }
                    if ((node.aggregateChildKindSet & 8) != 0) {
                        break;
                    }
                    node = node.child;
                } else if ((node.aggregateChildKindSet & 8) != 0) {
                }
            }
        }
        DelegatableNode delegatableNode2 = (SemanticsModifierNode) delegatableNode;
        if (delegatableNode2 == null || !((Modifier.Node) delegatableNode2).node.isAttached) {
            return RulerKt.boundsInWindow((NodeCoordinator) layoutNode.nodes.outerCoordinator, false);
        }
        NodeCoordinator nodeCoordinatorRequireLayoutCoordinates = HitTestResultKt.requireLayoutCoordinates(delegatableNode2);
        androidx.compose.ui.geometry.Rect rectLocalBoundingBoxOf = RulerKt.findRootCoordinates(nodeCoordinatorRequireLayoutCoordinates).localBoundingBoxOf(nodeCoordinatorRequireLayoutCoordinates, false);
        Rect boundsInScreen = toBoundsInScreen(rectLocalBoundingBoxOf.left, rectLocalBoundingBoxOf.top, rectLocalBoundingBoxOf.right, rectLocalBoundingBoxOf.bottom);
        float f = boundsInScreen.left - rect.left;
        float f2 = boundsInScreen.top - rect.top;
        return new androidx.compose.ui.geometry.Rect(f, f2, boundsInScreen.width() + f, boundsInScreen.height() + f2);
    }

    public final boolean isAccessibilityEnabled() {
        ComposeViewContext composeViewContext = this.view.getComposeViewContext();
        return composeViewContext._isAccessibilityEnabled && composeViewContext.accessibilityManager.accessibilityManager.isEnabled();
    }

    public final boolean isEnabled$ui() {
        if (!isAccessibilityEnabled()) {
            return false;
        }
        ComposeViewContext composeViewContext = this.view.getComposeViewContext();
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = composeViewContext._enabledServices;
        if (enabledAccessibilityServiceList == null) {
            enabledAccessibilityServiceList = composeViewContext.accessibilityManager.accessibilityManager.getEnabledAccessibilityServiceList(-1);
            composeViewContext._enabledServices = enabledAccessibilityServiceList;
        }
        return !enabledAccessibilityServiceList.isEmpty();
    }

    public final void notifySubtreeAccessibilityStateChangedIfNeeded(LayoutNode layoutNode) {
        if (this.subtreeChangedLayoutNodes.add(layoutNode)) {
            this.boundsUpdateChannel.mo1712trySendJP2dKIU(Unit.INSTANCE);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Handler handler = this.view.getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.semanticsChangeChecker);
        }
    }

    public final int semanticsNodeIdToAccessibilityVirtualNodeId(int i) {
        if (i == this.view.getSemanticsOwner().getUnmergedRootSemanticsNode().id) {
            return -1;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void sendAccessibilitySemanticsStructureChangeEvents(SemanticsNode semanticsNode, SemanticsNodeCopy semanticsNodeCopy) {
        int[] iArr = IntSetKt.EmptyIntArray;
        MutableIntSet mutableIntSet = new MutableIntSet();
        List children$ui = semanticsNode.getChildren$ui((4 & 1) != 0 ? !semanticsNode.mergingEnabled : false, (4 & 2) == 0);
        LayoutNode layoutNode = semanticsNode.layoutNode;
        int size = children$ui.size();
        for (int i = 0; i < size; i++) {
            SemanticsNode semanticsNode2 = (SemanticsNode) children$ui.get(i);
            IntObjectMap currentSemanticsNodes = getCurrentSemanticsNodes();
            int i2 = semanticsNode2.id;
            if (currentSemanticsNodes.containsKey(i2)) {
                if (!semanticsNodeCopy.children.contains(i2)) {
                    notifySubtreeAccessibilityStateChangedIfNeeded(layoutNode);
                    return;
                }
                mutableIntSet.add(i2);
            }
        }
        MutableIntSet mutableIntSet2 = semanticsNodeCopy.children;
        int[] iArr2 = mutableIntSet2.elements;
        long[] jArr = mutableIntSet2.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128 && !mutableIntSet.contains(iArr2[(i3 << 3) + i5])) {
                            notifySubtreeAccessibilityStateChangedIfNeeded(layoutNode);
                            return;
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 == length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        List children$ui2 = semanticsNode.getChildren$ui((4 & 1) != 0 ? !semanticsNode.mergingEnabled : false, (4 & 2) == 0);
        int size2 = children$ui2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            SemanticsNode semanticsNode3 = (SemanticsNode) children$ui2.get(i6);
            SemanticsNodeCopy semanticsNodeCopy2 = (SemanticsNodeCopy) this.previousSemanticsNodes.get(semanticsNode3.id);
            if (semanticsNodeCopy2 != null && getCurrentSemanticsNodes().containsKey(semanticsNode3.id)) {
                sendAccessibilitySemanticsStructureChangeEvents(semanticsNode3, semanticsNodeCopy2);
            }
        }
    }

    public final boolean sendEvent(AccessibilityEvent accessibilityEvent) {
        if (!isEnabled$ui()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.sendingFocusAffectingEvent = true;
        }
        try {
            return ((Boolean) this.onSendAccessibilityEvent.invoke(accessibilityEvent)).booleanValue();
        } finally {
            this.sendingFocusAffectingEvent = false;
        }
    }

    public final boolean sendEventForVirtualView(int i, int i2, Integer num, List list) {
        if (i == Integer.MIN_VALUE || !isEnabled$ui()) {
            return false;
        }
        AccessibilityEvent accessibilityEventCreateEvent = createEvent(i, i2);
        if (num != null) {
            accessibilityEventCreateEvent.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventCreateEvent.setContentDescription(ListUtilsKt.fastJoinToString$default(list, ",", null, 62));
        }
        return sendEvent(accessibilityEventCreateEvent);
    }

    public final void sendPaneChangeEvents(int i, int i2, String str) {
        AccessibilityEvent accessibilityEventCreateEvent = createEvent(semanticsNodeIdToAccessibilityVirtualNodeId(i), 32);
        accessibilityEventCreateEvent.setContentChangeTypes(i2);
        if (str != null) {
            accessibilityEventCreateEvent.getText().add(str);
        }
        sendEvent(accessibilityEventCreateEvent);
    }

    public final void sendPendingTextTraversedAtGranularityEvent(int i) {
        PendingTextTraversedEvent pendingTextTraversedEvent = this.pendingTextTraversedEvent;
        if (pendingTextTraversedEvent != null) {
            SemanticsNode semanticsNode = pendingTextTraversedEvent.node;
            if (i != semanticsNode.id) {
                return;
            }
            if (SystemClock.uptimeMillis() - pendingTextTraversedEvent.traverseTime <= 1000) {
                AccessibilityEvent accessibilityEventCreateEvent = createEvent(semanticsNodeIdToAccessibilityVirtualNodeId(semanticsNode.id), 131072);
                accessibilityEventCreateEvent.setFromIndex(pendingTextTraversedEvent.fromIndex);
                accessibilityEventCreateEvent.setToIndex(pendingTextTraversedEvent.toIndex);
                accessibilityEventCreateEvent.setAction(pendingTextTraversedEvent.action);
                accessibilityEventCreateEvent.setMovementGranularity(pendingTextTraversedEvent.granularity);
                accessibilityEventCreateEvent.getText().add(getIterableTextForAccessibility(semanticsNode));
                sendEvent(accessibilityEventCreateEvent);
            }
        }
        this.pendingTextTraversedEvent = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:293:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void sendSemanticsPropertyChangeEvents(IntObjectMap intObjectMap) {
        Integer num;
        ArrayList arrayList;
        ArrayList arrayList2;
        int[] iArr;
        long[] jArr;
        Integer num2;
        int i;
        int i2;
        Integer num3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int[] iArr2;
        long[] jArr2;
        int i3;
        int i4;
        Integer num4;
        int i5;
        SemanticsConfiguration semanticsConfiguration;
        SemanticsNode semanticsNode;
        boolean z;
        int i6;
        boolean z2;
        boolean z3;
        MutableScatterMap mutableScatterMap;
        LayoutNode layoutNode;
        int i7;
        SemanticsConfiguration semanticsConfiguration2;
        Integer num5;
        ArrayList arrayList5;
        ArrayList arrayList6;
        long j;
        int i8;
        LayoutNode layoutNode2;
        SemanticsNode semanticsNode2;
        int i9;
        int i10;
        MutableScatterMap mutableScatterMap2;
        int i11;
        Integer num6;
        ScrollObservationScope scrollObservationScope;
        boolean z4;
        ArrayList arrayList7;
        ScrollObservationScope scrollObservationScope2;
        Function function;
        boolean z5;
        int i12;
        String str;
        int i13;
        int i14;
        AccessibilityEvent accessibilityEventCreateTextSelectionChangedEvent;
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this;
        IntObjectMap intObjectMap2 = intObjectMap;
        Integer num7 = 64;
        ArrayList arrayList8 = androidComposeViewAccessibilityDelegateCompat.scrollObservationScopes;
        ArrayList arrayList9 = new ArrayList(arrayList8);
        arrayList8.clear();
        int[] iArr3 = intObjectMap2.keys;
        long[] jArr3 = intObjectMap2.metadata;
        int i15 = 2;
        int length = jArr3.length - 2;
        int i16 = 0;
        Integer num8 = 0;
        if (length < 0) {
            return;
        }
        int i17 = 0;
        while (true) {
            long j2 = jArr3[i17];
            int i18 = i15;
            int i19 = length;
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i20 = 8;
                int i21 = 8 - ((~(i17 - i19)) >>> 31);
                long j3 = j2;
                int i22 = i16;
                while (i22 < i21) {
                    if ((j3 & 255) < 128) {
                        int i23 = iArr3[(i17 << 3) + i22];
                        SemanticsNodeCopy semanticsNodeCopy = (SemanticsNodeCopy) androidComposeViewAccessibilityDelegateCompat.previousSemanticsNodes.get(i23);
                        if (semanticsNodeCopy == null) {
                            i2 = i22;
                            num3 = num7;
                            arrayList3 = arrayList9;
                            arrayList4 = arrayList8;
                            iArr2 = iArr3;
                            jArr2 = jArr3;
                            i3 = i21;
                            i4 = i17;
                            num4 = num8;
                            i5 = i20;
                        } else {
                            SemanticsConfiguration semanticsConfiguration3 = semanticsNodeCopy.unmergedConfig;
                            MutableScatterMap mutableScatterMap3 = semanticsConfiguration3.props;
                            AdjustedSemanticsNode adjustedSemanticsNode = (AdjustedSemanticsNode) intObjectMap2.get(i23);
                            int i24 = i20;
                            SemanticsNode semanticsNode3 = adjustedSemanticsNode != null ? adjustedSemanticsNode.semanticsNode : null;
                            if (semanticsNode3 == null) {
                                throw Fragment$5$$ExternalSyntheticOutline0.m$2("no value for specified key");
                            }
                            LayoutNode layoutNode3 = semanticsNode3.layoutNode;
                            SemanticsConfiguration semanticsConfiguration4 = semanticsNode3.unmergedConfig;
                            iArr2 = iArr3;
                            int i25 = semanticsNode3.id;
                            jArr2 = jArr3;
                            MutableScatterMap mutableScatterMap4 = semanticsConfiguration4.props;
                            i4 = i17;
                            Object[] objArr = mutableScatterMap4.keys;
                            Object[] objArr2 = mutableScatterMap4.values;
                            long[] jArr4 = mutableScatterMap4.metadata;
                            i2 = i22;
                            int length2 = jArr4.length - 2;
                            if (length2 >= 0) {
                                LayoutNode layoutNode4 = layoutNode3;
                                i3 = i21;
                                int i26 = 0;
                                z2 = false;
                                while (true) {
                                    long j4 = jArr4[i26];
                                    SemanticsNode semanticsNode4 = semanticsNode3;
                                    int i27 = i26;
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i28 = 8 - ((~(i27 - length2)) >>> 31);
                                        int i29 = 0;
                                        while (i29 < i28) {
                                            if ((j4 & 255) < 128) {
                                                int i30 = (i27 << 3) + i29;
                                                Object obj = objArr[i30];
                                                int i31 = length2;
                                                Object obj2 = objArr2[i30];
                                                semanticsConfiguration2 = semanticsConfiguration3;
                                                SemanticsPropertyKey semanticsPropertyKey = (SemanticsPropertyKey) obj;
                                                j = j4;
                                                SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.HorizontalScrollAxisRange;
                                                if (Intrinsics.areEqual(semanticsPropertyKey, semanticsPropertyKey2) || Intrinsics.areEqual(semanticsPropertyKey, SemanticsProperties.VerticalScrollAxisRange)) {
                                                    int size = arrayList9.size();
                                                    i8 = i29;
                                                    int i32 = 0;
                                                    while (true) {
                                                        if (i32 >= size) {
                                                            scrollObservationScope = null;
                                                            break;
                                                        }
                                                        int i33 = size;
                                                        if (((ScrollObservationScope) arrayList9.get(i32)).semanticsNodeId == i23) {
                                                            scrollObservationScope = (ScrollObservationScope) arrayList9.get(i32);
                                                            break;
                                                        } else {
                                                            i32++;
                                                            size = i33;
                                                        }
                                                    }
                                                    if (scrollObservationScope != null) {
                                                        z4 = false;
                                                    } else {
                                                        scrollObservationScope = new ScrollObservationScope(i23, arrayList8);
                                                        z4 = true;
                                                    }
                                                    arrayList8.add(scrollObservationScope);
                                                } else {
                                                    i8 = i29;
                                                    z4 = false;
                                                }
                                                if (z4) {
                                                    SemanticsPropertyKey semanticsPropertyKey3 = SemanticsProperties.PaneTitle;
                                                    if (Intrinsics.areEqual(semanticsPropertyKey, semanticsPropertyKey3)) {
                                                        obj2.getClass();
                                                        String str2 = (String) obj2;
                                                        boolean zContainsKey = mutableScatterMap3.containsKey(semanticsPropertyKey3);
                                                        int i34 = i24;
                                                        if (zContainsKey) {
                                                            androidComposeViewAccessibilityDelegateCompat.sendPaneChangeEvents(i23, i34, str2);
                                                        }
                                                    } else {
                                                        int i35 = i24;
                                                        if (Intrinsics.areEqual(semanticsPropertyKey, SemanticsProperties.StateDescription)) {
                                                            sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.semanticsNodeIdToAccessibilityVirtualNodeId(i23), 2048, num7, i35);
                                                            sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.semanticsNodeIdToAccessibilityVirtualNodeId(i23), 2048, num8, i35);
                                                        } else if (Intrinsics.areEqual(semanticsPropertyKey, SemanticsProperties.ToggleableState)) {
                                                            sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.semanticsNodeIdToAccessibilityVirtualNodeId(i23), 2048, 8192, 8);
                                                            sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.semanticsNodeIdToAccessibilityVirtualNodeId(i23), 2048, num8, 8);
                                                        } else if (Intrinsics.areEqual(semanticsPropertyKey, SemanticsProperties.Error)) {
                                                            sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.semanticsNodeIdToAccessibilityVirtualNodeId(i23), 2048, 3072, 8);
                                                        } else if (Intrinsics.areEqual(semanticsPropertyKey, SemanticsProperties.ProgressBarRangeInfo)) {
                                                            sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.semanticsNodeIdToAccessibilityVirtualNodeId(i23), 2048, num7, 8);
                                                            sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.semanticsNodeIdToAccessibilityVirtualNodeId(i23), 2048, num8, 8);
                                                        } else {
                                                            SemanticsPropertyKey semanticsPropertyKey4 = SemanticsProperties.Selected;
                                                            arrayList5 = arrayList9;
                                                            if (Intrinsics.areEqual(semanticsPropertyKey, semanticsPropertyKey4)) {
                                                                Object obj3 = mutableScatterMap4.get(SemanticsProperties.Role);
                                                                if (obj3 == null) {
                                                                    obj3 = null;
                                                                }
                                                                Role role = (Role) obj3;
                                                                if (role != null && role.value == 4) {
                                                                    Object obj4 = mutableScatterMap4.get(semanticsPropertyKey4);
                                                                    if (obj4 == null) {
                                                                        obj4 = null;
                                                                    }
                                                                    if (Intrinsics.areEqual(obj4, Boolean.TRUE)) {
                                                                        AccessibilityEvent accessibilityEventCreateEvent = androidComposeViewAccessibilityDelegateCompat.createEvent(androidComposeViewAccessibilityDelegateCompat.semanticsNodeIdToAccessibilityVirtualNodeId(i23), 4);
                                                                        semanticsNode2 = semanticsNode4;
                                                                        layoutNode2 = layoutNode4;
                                                                        SemanticsNode semanticsNode5 = new SemanticsNode(semanticsNode2.outerSemanticsNode, true, layoutNode2, semanticsConfiguration4);
                                                                        Object obj5 = semanticsNode5.getConfig().props.get(SemanticsProperties.ContentDescription);
                                                                        if (obj5 == null) {
                                                                            obj5 = null;
                                                                        }
                                                                        List list = (List) obj5;
                                                                        i10 = i28;
                                                                        String strFastJoinToString$default = list != null ? ListUtilsKt.fastJoinToString$default(list, ",", null, 62) : null;
                                                                        Object obj6 = semanticsNode5.getConfig().props.get(SemanticsProperties.Text);
                                                                        if (obj6 == null) {
                                                                            obj6 = null;
                                                                        }
                                                                        List list2 = (List) obj6;
                                                                        arrayList7 = arrayList8;
                                                                        String strFastJoinToString$default2 = list2 != null ? ListUtilsKt.fastJoinToString$default(list2, ",", null, 62) : null;
                                                                        if (strFastJoinToString$default != null) {
                                                                            accessibilityEventCreateEvent.setContentDescription(strFastJoinToString$default);
                                                                        }
                                                                        if (strFastJoinToString$default2 != null) {
                                                                            accessibilityEventCreateEvent.getText().add(strFastJoinToString$default2);
                                                                        }
                                                                        androidComposeViewAccessibilityDelegateCompat.sendEvent(accessibilityEventCreateEvent);
                                                                    } else {
                                                                        arrayList7 = arrayList8;
                                                                        layoutNode2 = layoutNode4;
                                                                        semanticsNode2 = semanticsNode4;
                                                                        i10 = i28;
                                                                        sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.semanticsNodeIdToAccessibilityVirtualNodeId(i23), 2048, num8, 8);
                                                                    }
                                                                } else {
                                                                    arrayList7 = arrayList8;
                                                                    layoutNode2 = layoutNode4;
                                                                    semanticsNode2 = semanticsNode4;
                                                                    i10 = i28;
                                                                    sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.semanticsNodeIdToAccessibilityVirtualNodeId(i23), 2048, num7, 8);
                                                                    sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.semanticsNodeIdToAccessibilityVirtualNodeId(i23), 2048, num8, 8);
                                                                }
                                                            } else {
                                                                arrayList7 = arrayList8;
                                                                layoutNode2 = layoutNode4;
                                                                semanticsNode2 = semanticsNode4;
                                                                i10 = i28;
                                                                if (Intrinsics.areEqual(semanticsPropertyKey, SemanticsProperties.ContentDescription)) {
                                                                    int iSemanticsNodeIdToAccessibilityVirtualNodeId = androidComposeViewAccessibilityDelegateCompat.semanticsNodeIdToAccessibilityVirtualNodeId(i23);
                                                                    obj2.getClass();
                                                                    androidComposeViewAccessibilityDelegateCompat.sendEventForVirtualView(iSemanticsNodeIdToAccessibilityVirtualNodeId, 2048, 4, (List) obj2);
                                                                } else {
                                                                    SemanticsPropertyKey semanticsPropertyKey5 = SemanticsProperties.EditableText;
                                                                    String str3 = "";
                                                                    if (Intrinsics.areEqual(semanticsPropertyKey, semanticsPropertyKey5)) {
                                                                        if (mutableScatterMap4.containsKey(SemanticsActions.SetText)) {
                                                                            Object obj7 = mutableScatterMap3.get(semanticsPropertyKey5);
                                                                            if (obj7 == null) {
                                                                                obj7 = null;
                                                                            }
                                                                            AnnotatedString annotatedString = (AnnotatedString) obj7;
                                                                            if (annotatedString == null) {
                                                                                annotatedString = "";
                                                                            }
                                                                            Object obj8 = mutableScatterMap4.get(semanticsPropertyKey5);
                                                                            if (obj8 == null) {
                                                                                obj8 = null;
                                                                            }
                                                                            CharSequence charSequence = (AnnotatedString) obj8;
                                                                            if (charSequence == null) {
                                                                                charSequence = "";
                                                                            }
                                                                            CharSequence charSequenceTrimToSize = trimToSize(charSequence);
                                                                            int length3 = annotatedString.length();
                                                                            int length4 = charSequence.length();
                                                                            int i36 = length3 > length4 ? length4 : length3;
                                                                            Integer num9 = num8;
                                                                            int i37 = 0;
                                                                            while (true) {
                                                                                num5 = num7;
                                                                                if (i37 >= i36) {
                                                                                    i13 = length3;
                                                                                    break;
                                                                                }
                                                                                i13 = length3;
                                                                                if (annotatedString.charAt(i37) != charSequence.charAt(i37)) {
                                                                                    break;
                                                                                }
                                                                                i37++;
                                                                                length3 = i13;
                                                                                num7 = num5;
                                                                            }
                                                                            int i38 = 0;
                                                                            while (true) {
                                                                                if (i38 >= i36 - i37) {
                                                                                    i14 = i38;
                                                                                    break;
                                                                                }
                                                                                i14 = i38;
                                                                                if (annotatedString.charAt((i13 - 1) - i38) != charSequence.charAt((length4 - 1) - i14)) {
                                                                                    break;
                                                                                } else {
                                                                                    i38 = i14 + 1;
                                                                                }
                                                                            }
                                                                            int i39 = (i13 - i14) - i37;
                                                                            int i40 = (length4 - i14) - i37;
                                                                            SemanticsPropertyKey semanticsPropertyKey6 = SemanticsProperties.Password;
                                                                            boolean zContainsKey2 = mutableScatterMap3.containsKey(semanticsPropertyKey6);
                                                                            boolean zContainsKey3 = mutableScatterMap4.containsKey(semanticsPropertyKey6);
                                                                            boolean zContainsKey4 = mutableScatterMap3.containsKey(SemanticsProperties.EditableText);
                                                                            boolean z6 = zContainsKey4 && !zContainsKey2 && zContainsKey3;
                                                                            boolean z7 = zContainsKey4 && zContainsKey2 && !zContainsKey3;
                                                                            if (z6 || z7) {
                                                                                i11 = i23;
                                                                                mutableScatterMap2 = mutableScatterMap3;
                                                                                num8 = num9;
                                                                                accessibilityEventCreateTextSelectionChangedEvent = androidComposeViewAccessibilityDelegateCompat.createTextSelectionChangedEvent(androidComposeViewAccessibilityDelegateCompat.semanticsNodeIdToAccessibilityVirtualNodeId(i23), num8, num9, Integer.valueOf(length4), charSequenceTrimToSize);
                                                                            } else {
                                                                                accessibilityEventCreateTextSelectionChangedEvent = androidComposeViewAccessibilityDelegateCompat.createEvent(androidComposeViewAccessibilityDelegateCompat.semanticsNodeIdToAccessibilityVirtualNodeId(i23), 16);
                                                                                accessibilityEventCreateTextSelectionChangedEvent.setFromIndex(i37);
                                                                                accessibilityEventCreateTextSelectionChangedEvent.setRemovedCount(i39);
                                                                                accessibilityEventCreateTextSelectionChangedEvent.setAddedCount(i40);
                                                                                accessibilityEventCreateTextSelectionChangedEvent.setBeforeText(annotatedString);
                                                                                accessibilityEventCreateTextSelectionChangedEvent.getText().add(charSequenceTrimToSize);
                                                                                i11 = i23;
                                                                                mutableScatterMap2 = mutableScatterMap3;
                                                                                num8 = num9;
                                                                            }
                                                                            accessibilityEventCreateTextSelectionChangedEvent.setClassName("android.widget.EditText");
                                                                            if (Build.VERSION.SDK_INT >= 37) {
                                                                                Api37Impl.setInputTextSuggestionTextChangeTypes(semanticsNode2, accessibilityEventCreateTextSelectionChangedEvent);
                                                                            }
                                                                            androidComposeViewAccessibilityDelegateCompat.sendEvent(accessibilityEventCreateTextSelectionChangedEvent);
                                                                            if (z6 || z7) {
                                                                                long j5 = ((TextRange) semanticsConfiguration4.get(SemanticsProperties.TextSelectionRange)).packedValue;
                                                                                accessibilityEventCreateTextSelectionChangedEvent.setFromIndex((int) (j5 >> 32));
                                                                                accessibilityEventCreateTextSelectionChangedEvent.setToIndex((int) (j5 & 4294967295L));
                                                                                androidComposeViewAccessibilityDelegateCompat.sendEvent(accessibilityEventCreateTextSelectionChangedEvent);
                                                                            }
                                                                        } else {
                                                                            i11 = i23;
                                                                            mutableScatterMap2 = mutableScatterMap3;
                                                                            num5 = num7;
                                                                            sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.semanticsNodeIdToAccessibilityVirtualNodeId(i11), 2048, Integer.valueOf(i18), 8);
                                                                        }
                                                                        num6 = num8;
                                                                        arrayList6 = arrayList7;
                                                                        i9 = i31;
                                                                    } else {
                                                                        i11 = i23;
                                                                        mutableScatterMap2 = mutableScatterMap3;
                                                                        num5 = num7;
                                                                        i9 = i31;
                                                                        SemanticsPropertyKey semanticsPropertyKey7 = SemanticsProperties.TextSelectionRange;
                                                                        if (Intrinsics.areEqual(semanticsPropertyKey, semanticsPropertyKey7)) {
                                                                            Object obj9 = mutableScatterMap4.get(semanticsPropertyKey5);
                                                                            if (obj9 == null) {
                                                                                obj9 = null;
                                                                            }
                                                                            AnnotatedString annotatedString2 = (AnnotatedString) obj9;
                                                                            if (annotatedString2 != null && (str = annotatedString2.text) != null) {
                                                                                str3 = str;
                                                                            }
                                                                            long j6 = ((TextRange) semanticsConfiguration4.get(semanticsPropertyKey7)).packedValue;
                                                                            num6 = num8;
                                                                            androidComposeViewAccessibilityDelegateCompat = this;
                                                                            androidComposeViewAccessibilityDelegateCompat.sendEvent(androidComposeViewAccessibilityDelegateCompat.createTextSelectionChangedEvent(androidComposeViewAccessibilityDelegateCompat.semanticsNodeIdToAccessibilityVirtualNodeId(i11), Integer.valueOf((int) (j6 >> 32)), Integer.valueOf((int) (j6 & 4294967295L)), Integer.valueOf(str3.length()), trimToSize(str3)));
                                                                            androidComposeViewAccessibilityDelegateCompat.sendPendingTextTraversedAtGranularityEvent(i25);
                                                                        } else {
                                                                            num6 = num8;
                                                                            if (Intrinsics.areEqual(semanticsPropertyKey, semanticsPropertyKey2) || Intrinsics.areEqual(semanticsPropertyKey, SemanticsProperties.VerticalScrollAxisRange)) {
                                                                                androidComposeViewAccessibilityDelegateCompat.notifySubtreeAccessibilityStateChangedIfNeeded(layoutNode2);
                                                                                int size2 = arrayList7.size();
                                                                                int i41 = 0;
                                                                                while (true) {
                                                                                    if (i41 >= size2) {
                                                                                        arrayList6 = arrayList7;
                                                                                        scrollObservationScope2 = null;
                                                                                        break;
                                                                                    }
                                                                                    arrayList6 = arrayList7;
                                                                                    if (((ScrollObservationScope) arrayList6.get(i41)).semanticsNodeId == i11) {
                                                                                        scrollObservationScope2 = (ScrollObservationScope) arrayList6.get(i41);
                                                                                        break;
                                                                                    } else {
                                                                                        i41++;
                                                                                        arrayList7 = arrayList6;
                                                                                    }
                                                                                }
                                                                                scrollObservationScope2.getClass();
                                                                                Object obj10 = mutableScatterMap4.get(semanticsPropertyKey2);
                                                                                if (obj10 == null) {
                                                                                    obj10 = null;
                                                                                }
                                                                                scrollObservationScope2.horizontalScrollAxisRange = (ScrollAxisRange) obj10;
                                                                                Object obj11 = mutableScatterMap4.get(SemanticsProperties.VerticalScrollAxisRange);
                                                                                if (obj11 == null) {
                                                                                    obj11 = null;
                                                                                }
                                                                                scrollObservationScope2.verticalScrollAxisRange = (ScrollAxisRange) obj11;
                                                                                if (scrollObservationScope2.allScopes.contains(scrollObservationScope2)) {
                                                                                    androidComposeViewAccessibilityDelegateCompat.view.getSnapshotObserver().observer.observeReads(scrollObservationScope2, androidComposeViewAccessibilityDelegateCompat.scheduleScrollEventIfNeededLambda, new ComponentRegistry$Builder$$ExternalSyntheticLambda2((Object) scrollObservationScope2, (Object) androidComposeViewAccessibilityDelegateCompat, (byte) 1));
                                                                                }
                                                                            } else if (Intrinsics.areEqual(semanticsPropertyKey, SemanticsProperties.Focused)) {
                                                                                obj2.getClass();
                                                                                if (((Boolean) obj2).booleanValue()) {
                                                                                    i12 = 8;
                                                                                    androidComposeViewAccessibilityDelegateCompat.sendEvent(androidComposeViewAccessibilityDelegateCompat.createEvent(androidComposeViewAccessibilityDelegateCompat.semanticsNodeIdToAccessibilityVirtualNodeId(i25), 8));
                                                                                } else {
                                                                                    i12 = 8;
                                                                                }
                                                                                sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.semanticsNodeIdToAccessibilityVirtualNodeId(i25), 2048, num6, i12);
                                                                            } else {
                                                                                SemanticsPropertyKey semanticsPropertyKey8 = SemanticsActions.CustomActions;
                                                                                if (Intrinsics.areEqual(semanticsPropertyKey, semanticsPropertyKey8)) {
                                                                                    List list3 = (List) semanticsConfiguration4.get(semanticsPropertyKey8);
                                                                                    Object obj12 = mutableScatterMap2.get(semanticsPropertyKey8);
                                                                                    if (obj12 == null) {
                                                                                        obj12 = null;
                                                                                    }
                                                                                    List list4 = (List) obj12;
                                                                                    if (list4 != null) {
                                                                                        MutableScatterSet mutableScatterSet = ScatterSetKt.EmptyScatterSet;
                                                                                        MutableScatterSet mutableScatterSet2 = new MutableScatterSet();
                                                                                        if (list3.size() > 0) {
                                                                                            list3.get(0).getClass();
                                                                                            PathKt$$ExternalSyntheticBUOutline0.m();
                                                                                            return;
                                                                                        }
                                                                                        MutableScatterSet mutableScatterSet3 = new MutableScatterSet();
                                                                                        if (list4.size() > 0) {
                                                                                            list4.get(0).getClass();
                                                                                            PathKt$$ExternalSyntheticBUOutline0.m();
                                                                                            return;
                                                                                        }
                                                                                        z5 = z2 || !mutableScatterSet2.equals(mutableScatterSet3);
                                                                                    } else {
                                                                                        z5 = z2 || !list3.isEmpty();
                                                                                    }
                                                                                    z2 = z5;
                                                                                } else if (z2 || !(obj2 instanceof AccessibilityAction)) {
                                                                                    z2 = true;
                                                                                } else {
                                                                                    AccessibilityAction accessibilityAction = (AccessibilityAction) obj2;
                                                                                    Object obj13 = mutableScatterMap2.get(semanticsPropertyKey);
                                                                                    if (obj13 == null) {
                                                                                        obj13 = null;
                                                                                    }
                                                                                    if (accessibilityAction != obj13) {
                                                                                        if (obj13 instanceof AccessibilityAction) {
                                                                                            String str4 = accessibilityAction.label;
                                                                                            AccessibilityAction accessibilityAction2 = (AccessibilityAction) obj13;
                                                                                            Function function2 = accessibilityAction2.action;
                                                                                            if (Intrinsics.areEqual(str4, accessibilityAction2.label) && (((function = accessibilityAction.action) != null || function2 == null) && (function == null || function2 != null))) {
                                                                                            }
                                                                                        }
                                                                                        z2 = true;
                                                                                    }
                                                                                    z2 = false;
                                                                                }
                                                                            }
                                                                        }
                                                                        arrayList6 = arrayList7;
                                                                    }
                                                                }
                                                            }
                                                            num6 = num8;
                                                            i11 = i23;
                                                            mutableScatterMap2 = mutableScatterMap3;
                                                            num5 = num7;
                                                            arrayList6 = arrayList7;
                                                            i9 = i31;
                                                        }
                                                    }
                                                    num5 = num7;
                                                    arrayList5 = arrayList9;
                                                    arrayList6 = arrayList8;
                                                    layoutNode2 = layoutNode4;
                                                    semanticsNode2 = semanticsNode4;
                                                    i9 = i31;
                                                } else {
                                                    Object obj14 = mutableScatterMap3.get(semanticsPropertyKey);
                                                    if (obj14 == null) {
                                                        obj14 = null;
                                                    }
                                                    if (!Intrinsics.areEqual(obj2, obj14)) {
                                                    }
                                                    num5 = num7;
                                                    arrayList5 = arrayList9;
                                                    arrayList6 = arrayList8;
                                                    layoutNode2 = layoutNode4;
                                                    semanticsNode2 = semanticsNode4;
                                                    i9 = i31;
                                                }
                                                i24 = 8;
                                                mutableScatterMap3 = mutableScatterMap2;
                                                layoutNode4 = layoutNode2;
                                                i28 = i10;
                                                i29 = i8 + 1;
                                                i23 = i11;
                                                semanticsNode4 = semanticsNode2;
                                                j4 = j >> 8;
                                                arrayList8 = arrayList6;
                                                length2 = i9;
                                                num8 = num6;
                                                semanticsConfiguration3 = semanticsConfiguration2;
                                                arrayList9 = arrayList5;
                                                num7 = num5;
                                            } else {
                                                semanticsConfiguration2 = semanticsConfiguration3;
                                                num5 = num7;
                                                arrayList5 = arrayList9;
                                                arrayList6 = arrayList8;
                                                j = j4;
                                                i8 = i29;
                                                layoutNode2 = layoutNode4;
                                                semanticsNode2 = semanticsNode4;
                                                i9 = length2;
                                            }
                                            num6 = num8;
                                            i11 = i23;
                                            i10 = i28;
                                            mutableScatterMap2 = mutableScatterMap3;
                                            i24 = 8;
                                            mutableScatterMap3 = mutableScatterMap2;
                                            layoutNode4 = layoutNode2;
                                            i28 = i10;
                                            i29 = i8 + 1;
                                            i23 = i11;
                                            semanticsNode4 = semanticsNode2;
                                            j4 = j >> 8;
                                            arrayList8 = arrayList6;
                                            length2 = i9;
                                            num8 = num6;
                                            semanticsConfiguration3 = semanticsConfiguration2;
                                            arrayList9 = arrayList5;
                                            num7 = num5;
                                        }
                                        semanticsConfiguration = semanticsConfiguration3;
                                        num3 = num7;
                                        arrayList3 = arrayList9;
                                        arrayList4 = arrayList8;
                                        layoutNode = layoutNode4;
                                        semanticsNode = semanticsNode4;
                                        z = true;
                                        i7 = length2;
                                        num4 = num8;
                                        i6 = i23;
                                        int i42 = i28;
                                        mutableScatterMap = mutableScatterMap3;
                                        if (i42 != i24) {
                                            break;
                                        }
                                    } else {
                                        semanticsConfiguration = semanticsConfiguration3;
                                        mutableScatterMap = mutableScatterMap3;
                                        num3 = num7;
                                        arrayList3 = arrayList9;
                                        arrayList4 = arrayList8;
                                        layoutNode = layoutNode4;
                                        semanticsNode = semanticsNode4;
                                        z = true;
                                        i7 = length2;
                                        num4 = num8;
                                        i6 = i23;
                                    }
                                    if (i27 == i7) {
                                        break;
                                    }
                                    num8 = num4;
                                    i23 = i6;
                                    mutableScatterMap3 = mutableScatterMap;
                                    layoutNode4 = layoutNode;
                                    arrayList9 = arrayList3;
                                    i24 = 8;
                                    i26 = i27 + 1;
                                    arrayList8 = arrayList4;
                                    length2 = i7;
                                    semanticsNode3 = semanticsNode;
                                    semanticsConfiguration3 = semanticsConfiguration;
                                    num7 = num3;
                                }
                            } else {
                                semanticsConfiguration = semanticsConfiguration3;
                                num3 = num7;
                                arrayList3 = arrayList9;
                                arrayList4 = arrayList8;
                                i3 = i21;
                                semanticsNode = semanticsNode3;
                                z = true;
                                num4 = num8;
                                i6 = i23;
                                z2 = false;
                            }
                            if (!z2) {
                                Iterator it = semanticsConfiguration.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z3 = false;
                                        break;
                                    } else {
                                        if (!semanticsNode.getConfig().props.containsKey((SemanticsPropertyKey) ((Map.Entry) it.next()).getKey())) {
                                            z3 = z;
                                            break;
                                        }
                                    }
                                }
                                z2 = z3;
                            }
                            if (z2) {
                                i5 = 8;
                                sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.semanticsNodeIdToAccessibilityVirtualNodeId(i6), 2048, num4, 8);
                            } else {
                                i5 = 8;
                            }
                        }
                    }
                    j3 >>= i5;
                    i22 = i2 + 1;
                    intObjectMap2 = intObjectMap;
                    arrayList8 = arrayList4;
                    num8 = num4;
                    i20 = i5;
                    iArr3 = iArr2;
                    jArr3 = jArr2;
                    i17 = i4;
                    i21 = i3;
                    arrayList9 = arrayList3;
                    num7 = num3;
                }
                num = num7;
                arrayList = arrayList9;
                arrayList2 = arrayList8;
                iArr = iArr3;
                jArr = jArr3;
                int i43 = i17;
                num2 = num8;
                if (i21 != i20) {
                    return;
                } else {
                    i = i43;
                }
            } else {
                num = num7;
                arrayList = arrayList9;
                arrayList2 = arrayList8;
                iArr = iArr3;
                jArr = jArr3;
                num2 = num8;
                i = i17;
            }
            if (i == i19) {
                return;
            }
            i17 = i + 1;
            intObjectMap2 = intObjectMap;
            length = i19;
            arrayList8 = arrayList2;
            num8 = num2;
            i15 = i18;
            iArr3 = iArr;
            jArr3 = jArr;
            arrayList9 = arrayList;
            num7 = num;
            i16 = 0;
        }
    }

    public final boolean setAccessibilitySelection(SemanticsNode semanticsNode, int i, int i2, boolean z) {
        String iterableTextForAccessibility;
        SemanticsConfiguration semanticsConfiguration = semanticsNode.unmergedConfig;
        int i3 = semanticsNode.id;
        SemanticsPropertyKey semanticsPropertyKey = SemanticsActions.SetSelection;
        if (semanticsConfiguration.props.containsKey(semanticsPropertyKey) && InvertMatrixKt.enabled(semanticsNode)) {
            Function3 function3 = (Function3) ((AccessibilityAction) semanticsNode.unmergedConfig.get(semanticsPropertyKey)).action;
            if (function3 != null) {
                return ((Boolean) function3.invoke(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
            }
        } else if ((i != i2 || i2 != this.accessibilityCursorPosition) && (iterableTextForAccessibility = getIterableTextForAccessibility(semanticsNode)) != null) {
            if (i < 0 || i != i2 || i2 > iterableTextForAccessibility.length()) {
                i = -1;
            }
            this.accessibilityCursorPosition = i;
            boolean z2 = iterableTextForAccessibility.length() > 0;
            sendEvent(createTextSelectionChangedEvent(semanticsNodeIdToAccessibilityVirtualNodeId(i3), z2 ? Integer.valueOf(this.accessibilityCursorPosition) : null, z2 ? Integer.valueOf(this.accessibilityCursorPosition) : null, z2 ? Integer.valueOf(iterableTextForAccessibility.length()) : null, iterableTextForAccessibility));
            sendPendingTextTraversedAtGranularityEvent(i3);
            return true;
        }
        return false;
    }

    public final Rect toBoundsInScreen(float f, float f2, float f3, float f4) {
        long jFloatToRawIntBits = Float.floatToRawIntBits(f);
        AndroidComposeView androidComposeView = this.view;
        long jM686localToScreenMKHz9U = androidComposeView.m686localToScreenMKHz9U((Float.floatToRawIntBits(f2) & 4294967295L) | (jFloatToRawIntBits << 32));
        long jM686localToScreenMKHz9U2 = androidComposeView.m686localToScreenMKHz9U((Float.floatToRawIntBits(f4) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32));
        int i = (int) (jM686localToScreenMKHz9U >> 32);
        int i2 = (int) (jM686localToScreenMKHz9U2 >> 32);
        int i3 = (int) (jM686localToScreenMKHz9U & 4294967295L);
        int i4 = (int) (jM686localToScreenMKHz9U2 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.floor(Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))));
    }

    public final void updateBounds(MutableIntSet mutableIntSet) {
        AndroidViewsHandler androidViewsHandler$ui;
        HashMap<LayoutNode, AndroidViewHolder> layoutNodeToHolder;
        AndroidViewsHandler androidViewsHandler$ui2;
        LayoutNode parent$ui;
        SemanticsConfiguration semanticsConfiguration;
        HashMap<LayoutNode, AndroidViewHolder> layoutNodeToHolder2;
        ArraySet arraySet = this.subtreeChangedLayoutNodes;
        int i = arraySet._size;
        for (int i2 = 0; i2 < i; i2++) {
            LayoutNode layoutNode = (LayoutNode) arraySet.array[i2];
            boolean zIsAttached$1 = layoutNode.isAttached$1();
            AndroidComposeView androidComposeView = this.view;
            if (zIsAttached$1 && ((androidViewsHandler$ui2 = androidComposeView.getAndroidViewsHandler$ui()) == null || (layoutNodeToHolder2 = androidViewsHandler$ui2.getLayoutNodeToHolder()) == null || !layoutNodeToHolder2.containsKey(layoutNode))) {
                LayoutNode layoutNode2 = null;
                if (!layoutNode.nodes.m662hasH91voCI$ui(8)) {
                    parent$ui = layoutNode.getParent$ui();
                    while (true) {
                        if (parent$ui == null) {
                            parent$ui = null;
                            break;
                        } else if (parent$ui.nodes.m662hasH91voCI$ui(8)) {
                            break;
                        } else {
                            parent$ui = parent$ui.getParent$ui();
                        }
                    }
                } else {
                    parent$ui = layoutNode;
                }
                if (parent$ui != null && (semanticsConfiguration = parent$ui.getSemanticsConfiguration()) != null) {
                    if (!semanticsConfiguration.isMergingSemanticsOfDescendants) {
                        LayoutNode parent$ui2 = parent$ui.getParent$ui();
                        while (true) {
                            if (parent$ui2 == null) {
                                break;
                            }
                            SemanticsConfiguration semanticsConfiguration2 = parent$ui2.getSemanticsConfiguration();
                            if (semanticsConfiguration2 != null && semanticsConfiguration2.isMergingSemanticsOfDescendants) {
                                layoutNode2 = parent$ui2;
                                break;
                            }
                            parent$ui2 = parent$ui2.getParent$ui();
                        }
                        if (layoutNode2 != null) {
                            parent$ui = layoutNode2;
                        }
                    }
                    int i3 = parent$ui.semanticsId;
                    if (mutableIntSet.add(i3)) {
                        sendEventForVirtualView$default(this, semanticsNodeIdToAccessibilityVirtualNodeId(i3), 2048, 1, 8);
                    }
                }
            }
            if (layoutNode.isAttached$1() && ((androidViewsHandler$ui = androidComposeView.getAndroidViewsHandler$ui()) == null || (layoutNodeToHolder = androidViewsHandler$ui.getLayoutNodeToHolder()) == null || !layoutNodeToHolder.containsKey(layoutNode))) {
                int i4 = layoutNode.semanticsId;
                ScrollAxisRange scrollAxisRange = (ScrollAxisRange) this.pendingHorizontalScrollEvents.get(i4);
                ScrollAxisRange scrollAxisRange2 = (ScrollAxisRange) this.pendingVerticalScrollEvents.get(i4);
                if (scrollAxisRange != null || scrollAxisRange2 != null) {
                    AccessibilityEvent accessibilityEventCreateEvent = createEvent(i4, 4096);
                    if (scrollAxisRange != null) {
                        accessibilityEventCreateEvent.setScrollX((int) ((Number) scrollAxisRange.value.invoke()).floatValue());
                        accessibilityEventCreateEvent.setMaxScrollX((int) ((Number) scrollAxisRange.maxValue.invoke()).floatValue());
                    }
                    if (scrollAxisRange2 != null) {
                        accessibilityEventCreateEvent.setScrollY((int) ((Number) scrollAxisRange2.value.invoke()).floatValue());
                        accessibilityEventCreateEvent.setMaxScrollY((int) ((Number) scrollAxisRange2.maxValue.invoke()).floatValue());
                    }
                    sendEvent(accessibilityEventCreateEvent);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x013f, code lost:
    
        r28 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0149, code lost:
    
        if (((r7 & ((~r7) << 6)) & r20) == 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x014b, code lost:
    
        r25 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateSemanticsNodesCopyAndPanes() {
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        long[] jArr2;
        long j4;
        int i;
        int i2;
        int iNumberOfTrailingZeros;
        char c2;
        MutableIntSet mutableIntSet = new MutableIntSet();
        MutableIntSet mutableIntSet2 = this.paneDisplayed;
        int[] iArr = mutableIntSet2.elements;
        long[] jArr3 = mutableIntSet2.metadata;
        int length = jArr3.length - 2;
        MutableIntObjectMap mutableIntObjectMap = this.previousSemanticsNodes;
        int i3 = 8;
        if (length >= 0) {
            int i4 = 0;
            j = 128;
            j2 = 255;
            while (true) {
                long j5 = jArr3[i4];
                char c3 = 7;
                j3 = -9187201950435737472L;
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((j5 & 255) < 128) {
                            int i7 = iArr[(i4 << 3) + i6];
                            c2 = c3;
                            AdjustedSemanticsNode adjustedSemanticsNode = (AdjustedSemanticsNode) getCurrentSemanticsNodes().get(i7);
                            SemanticsNode semanticsNode = adjustedSemanticsNode != null ? adjustedSemanticsNode.semanticsNode : null;
                            if (semanticsNode != null) {
                                if (!semanticsNode.unmergedConfig.props.containsKey(SemanticsProperties.PaneTitle)) {
                                    mutableIntSet.add(i7);
                                    SemanticsNodeCopy semanticsNodeCopy = (SemanticsNodeCopy) mutableIntObjectMap.get(i7);
                                    if (semanticsNodeCopy != null) {
                                        Object obj = semanticsNodeCopy.unmergedConfig.props.get(SemanticsProperties.PaneTitle);
                                        str = obj != 0 ? obj : null;
                                    }
                                    sendPaneChangeEvents(i7, 32, str);
                                }
                            }
                        } else {
                            c2 = c3;
                        }
                        j5 >>= 8;
                        i6++;
                        c3 = c2;
                    }
                    c = c3;
                    if (i5 != 8) {
                        break;
                    }
                } else {
                    c = 7;
                }
                if (i4 == length) {
                    break;
                } else {
                    i4++;
                }
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
        }
        int[] iArr2 = mutableIntSet.elements;
        long[] jArr4 = mutableIntSet.metadata;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i8 = 0;
            while (true) {
                long j6 = jArr4[i8];
                if ((((~j6) << c) & j6 & j3) != j3) {
                    int i9 = 8 - ((~(i8 - length2)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j6 & j2) < j) {
                            int i11 = iArr2[(i8 << 3) + i10];
                            int iHashCode = Integer.hashCode(i11) * (-862048943);
                            int i12 = iHashCode ^ (iHashCode << 16);
                            int i13 = i12 & 127;
                            int i14 = mutableIntSet2._capacity;
                            int i15 = (i12 >>> 7) & i14;
                            i = i3;
                            int i16 = 0;
                            while (true) {
                                long[] jArr5 = mutableIntSet2.metadata;
                                int i17 = i15 >> 3;
                                jArr2 = jArr4;
                                int i18 = (i15 & 7) << 3;
                                j4 = j6;
                                long j7 = (jArr5[i17] >>> i18) | ((jArr5[i17 + 1] << (64 - i18)) & ((-i18) >> 63));
                                int i19 = i14;
                                long j8 = (i13 * 72340172838076673L) ^ j7;
                                long j9 = (j8 - 72340172838076673L) & (~j8) & j3;
                                while (true) {
                                    if (j9 == 0) {
                                        break;
                                    }
                                    iNumberOfTrailingZeros = (i15 + (Long.numberOfTrailingZeros(j9) >> 3)) & i19;
                                    int i20 = i19;
                                    if (mutableIntSet2.elements[iNumberOfTrailingZeros] == i11) {
                                        break;
                                    }
                                    j9 &= j9 - 1;
                                    i19 = i20;
                                }
                                i16 += 8;
                                i15 = (i15 + i16) & i2;
                                jArr4 = jArr2;
                                i14 = i2;
                                j6 = j4;
                            }
                            int i21 = iNumberOfTrailingZeros;
                            if (i21 >= 0) {
                                mutableIntSet2.removeElementAt(i21);
                            }
                        } else {
                            jArr2 = jArr4;
                            j4 = j6;
                            i = i3;
                        }
                        j6 = j4 >> i;
                        i10++;
                        i3 = i;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    if (i9 != i3) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                }
                if (i8 == length2) {
                    break;
                }
                i8++;
                jArr4 = jArr;
                i3 = 8;
            }
        }
        mutableIntObjectMap.clear();
        IntObjectMap currentSemanticsNodes = getCurrentSemanticsNodes();
        int[] iArr3 = currentSemanticsNodes.keys;
        Object[] objArr = currentSemanticsNodes.values;
        long[] jArr6 = currentSemanticsNodes.metadata;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i22 = 0;
            while (true) {
                long j10 = jArr6[i22];
                if ((((~j10) << c) & j10 & j3) != j3) {
                    int i23 = 8 - ((~(i22 - length3)) >>> 31);
                    for (int i24 = 0; i24 < i23; i24++) {
                        if ((j10 & j2) < j) {
                            int i25 = (i22 << 3) + i24;
                            int i26 = iArr3[i25];
                            SemanticsNode semanticsNode2 = ((AdjustedSemanticsNode) objArr[i25]).semanticsNode;
                            SemanticsConfiguration semanticsConfiguration = semanticsNode2.unmergedConfig;
                            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.PaneTitle;
                            if (semanticsConfiguration.props.containsKey(semanticsPropertyKey) && mutableIntSet2.add(i26)) {
                                sendPaneChangeEvents(i26, 16, (String) semanticsNode2.unmergedConfig.get(semanticsPropertyKey));
                            }
                            mutableIntObjectMap.set(i26, new SemanticsNodeCopy(semanticsNode2, getCurrentSemanticsNodes()));
                        }
                        j10 >>= 8;
                    }
                    if (i23 != 8) {
                        break;
                    }
                }
                if (i22 == length3) {
                    break;
                } else {
                    i22++;
                }
            }
        }
        this.previousSemanticsRoot = new SemanticsNodeCopy(this.view.getSemanticsOwner().getUnmergedRootSemanticsNode(), getCurrentSemanticsNodes());
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
