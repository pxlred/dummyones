package androidx.compose.material3;

import android.content.res.Configuration;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimateAsState;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.MarqueeSpacing$Companion$$ExternalSyntheticLambda0;
import androidx.compose.foundation.ScrollState$$ExternalSyntheticLambda3;
import androidx.compose.foundation.gestures.AnchoredDraggableDefaults;
import androidx.compose.foundation.gestures.AnchoredDraggableElement;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.SnapFlingBehavior;
import androidx.compose.foundation.interaction.HoverInteraction$Enter;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.Arrangement$SpacedAligned;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.InsetsPaddingValues;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.OffsetKt$$ExternalSyntheticLambda0;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.UnionInsets;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material3.SliderState;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.internal.Icons$Filled;
import androidx.compose.material3.internal.MutableWindowInsets;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda0;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater$$ExternalSyntheticLambda0;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.ZIndexNode$$ExternalSyntheticLambda0;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.RulerKt;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.platform.AccessibilityManager;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.provider.CallbackWrapper;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda17;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda9;
import com.metrolist.music.db.DatabaseDao_Impl;
import com.metrolist.music.playback.DownloadUtil;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda26;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda34;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.http.CodecsKt$$ExternalSyntheticLambda0;
import io.ktor.http.ContentType;
import io.ktor.http.parsing.ParserDslKt$$ExternalSyntheticLambda0;
import io.ktor.utils.io.ByteChannelKt;
import io.ktor.websocket.WebSocketDeflateExtensionKt;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class ScrimKt {
    public static final void FadeInFadeOutWithScale(SnackbarHostState.SnackbarDataImpl snackbarDataImpl, Modifier modifier, Composer composer, int i) {
        ComposableLambdaImpl composableLambdaImpl = CardKt.f4lambda$1548712596;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-977568115);
        int i2 = (i & 6) == 0 ? (gapComposer.changed(snackbarDataImpl) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= gapComposer.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gapComposer.changedInstance(composableLambdaImpl) ? 256 : 128;
        }
        byte b = 1;
        byte b2 = 0;
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
            String strM373getString2EP1pXo = Icons$Filled.m373getString2EP1pXo(R.string.m3c_snackbar_pane_title, gapComposer);
            Object objRememberedValue = gapComposer.rememberedValue();
            Object obj = objRememberedValue;
            if (objRememberedValue == Composer.Companion.Empty) {
                FadeInFadeOutState fadeInFadeOutState = new FadeInFadeOutState();
                fadeInFadeOutState.current = new Object();
                fadeInFadeOutState.items = new ArrayList();
                gapComposer.updateRememberedValue(fadeInFadeOutState);
                obj = fadeInFadeOutState;
            }
            FadeInFadeOutState fadeInFadeOutState2 = (FadeInFadeOutState) obj;
            Object obj2 = fadeInFadeOutState2.current;
            ArrayList arrayList = fadeInFadeOutState2.items;
            if (Intrinsics.areEqual(snackbarDataImpl, obj2)) {
                gapComposer.startReplaceGroup(1443889109);
                gapComposer.end(false);
            } else {
                gapComposer.startReplaceGroup(1441886385);
                fadeInFadeOutState2.current = snackbarDataImpl;
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    arrayList2.add((SnackbarHostState.SnackbarDataImpl) ((FadeInFadeOutAnimationItem) arrayList.get(i3)).key);
                }
                ArrayList arrayList3 = new ArrayList(arrayList2);
                if (!arrayList3.contains(snackbarDataImpl)) {
                    arrayList3.add(snackbarDataImpl);
                }
                arrayList.clear();
                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                int size2 = arrayList3.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    Object obj3 = arrayList3.get(i4);
                    if (obj3 != null) {
                        arrayList4.add(obj3);
                    }
                }
                int size3 = arrayList4.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    SnackbarHostState.SnackbarDataImpl snackbarDataImpl2 = (SnackbarHostState.SnackbarDataImpl) arrayList4.get(i5);
                    arrayList.add(new FadeInFadeOutAnimationItem(snackbarDataImpl2, Expect_jvmKt.rememberComposableLambda(-1952400805, new SongMenuKt$$ExternalSyntheticLambda34(snackbarDataImpl2, snackbarDataImpl, fadeInFadeOutState2, strM373getString2EP1pXo, (byte) 4), gapComposer)));
                }
                gapComposer.end(false);
            }
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifier);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(LayoutNode.Constructor);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Stack.m390setimpl(gapComposer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Stack.m389reconcileimpl(gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            RecomposeScopeImpl currentRecomposeScope$runtime = gapComposer.getCurrentRecomposeScope$runtime();
            if (currentRecomposeScope$runtime == null) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("no recompose scope found");
                return;
            }
            currentRecomposeScope$runtime.setUsed();
            fadeInFadeOutState2.scope = currentRecomposeScope$runtime;
            gapComposer.startReplaceGroup(-1888182177);
            int size4 = arrayList.size();
            for (int i6 = 0; i6 < size4; i6++) {
                FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem = (FadeInFadeOutAnimationItem) arrayList.get(i6);
                SnackbarHostState.SnackbarDataImpl snackbarDataImpl3 = (SnackbarHostState.SnackbarDataImpl) fadeInFadeOutAnimationItem.key;
                ComposableLambdaImpl composableLambdaImpl2 = fadeInFadeOutAnimationItem.transition;
                gapComposer.startMovableGroup(1325010085, snackbarDataImpl3);
                composableLambdaImpl2.invoke((Object) Expect_jvmKt.rememberComposableLambda(-1893791890, new SnackbarKt$$ExternalSyntheticLambda1(snackbarDataImpl3, b), gapComposer), (Object) gapComposer, (Object) 6);
                gapComposer.end(false);
            }
            gapComposer.end(false);
            gapComposer.end(true);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new SnackbarHostKt$$ExternalSyntheticLambda7(snackbarDataImpl, modifier, i, b2);
        }
    }

    /* renamed from: LegacyOneRowSnackbar-kKq0p4A, reason: not valid java name */
    public static final void m315LegacyOneRowSnackbarkKq0p4A(ComposableLambdaImpl composableLambdaImpl, Function2 function2, Function2 function22, TextStyle textStyle, long j, long j2, Composer composer, int i) {
        Function2 function23;
        TextStyle textStyle2;
        long j3;
        int i2;
        boolean z;
        boolean z2;
        long j4 = j2;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-321841045);
        int i3 = i | (gapComposer.changedInstance(composableLambdaImpl) ? 4 : 2) | (gapComposer.changedInstance(function2) ? 32 : 16) | (gapComposer.changedInstance(function22) ? 256 : 128) | (gapComposer.changed(textStyle) ? 2048 : 1024) | (gapComposer.changed(j) ? 16384 : 8192) | (gapComposer.changed(j4) ? 131072 : 65536);
        byte b = 1;
        if (gapComposer.shouldExecute(i3 & 1, (74899 & i3) != 74898)) {
            float f = function22 == null ? 8.0f : CropImageView.DEFAULT_ASPECT_RATIO;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM139paddingqDBjuR0$default = OffsetKt.m139paddingqDBjuR0$default(companion, 16.0f, CropImageView.DEFAULT_ASPECT_RATIO, f, CropImageView.DEFAULT_ASPECT_RATIO, 10);
            Object objRememberedValue = gapComposer.rememberedValue();
            if (objRememberedValue == Composer.Companion.Empty) {
                objRememberedValue = new BadgeKt$BadgedBox$1$1(b);
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objRememberedValue;
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierM139paddingqDBjuR0$default);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            boolean z3 = gapComposer.inserting;
            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
            if (z3) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer.useNode();
            }
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = ComposeUiNode.Companion.SetMeasurePolicy;
            Stack.m390setimpl(gapComposer, measurePolicy, updater$$ExternalSyntheticLambda0);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda02);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Stack.m390setimpl(gapComposer, numValueOf, updater$$ExternalSyntheticLambda03);
            Stack.m389reconcileimpl(gapComposer);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetModifier;
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier, updater$$ExternalSyntheticLambda04);
            Modifier modifierM137paddingVpY3zN4$default = OffsetKt.m137paddingVpY3zN4$default(RulerKt.layoutId(companion, ContentType.Text.TYPE), CropImageView.DEFAULT_ASPECT_RATIO, 6.0f, 1);
            BiasAlignment biasAlignment = Alignment.Companion.TopStart;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, modifierM137paddingVpY3zN4$default);
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda0);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
            Fragment$5$$ExternalSyntheticOutline0.m(i3 & 14, composableLambdaImpl, gapComposer, true);
            if (function2 != null) {
                gapComposer.startReplaceGroup(989211000);
                Modifier modifierLayoutId = RulerKt.layoutId(companion, "action");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                i2 = 8;
                int iHashCode3 = Long.hashCode(gapComposer.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer, modifierLayoutId);
                gapComposer.startReusableNode();
                if (gapComposer.inserting) {
                    gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
                } else {
                    gapComposer.useNode();
                }
                Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy2, updater$$ExternalSyntheticLambda0);
                Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, updater$$ExternalSyntheticLambda02);
                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode3, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
                Stack.m390setimpl(gapComposer, modifierMaterializeModifier3, updater$$ExternalSyntheticLambda04);
                j3 = j;
                textStyle2 = textStyle;
                Stack.CompositionLocalProvider(new ProvidedValue[]{Fragment$5$$ExternalSyntheticOutline0.m(j3, ContentColorKt.LocalContentColor), TextKt.LocalTextStyle.defaultProvidedValue$runtime(textStyle2)}, function2, gapComposer, (i3 & 112) | 8);
                gapComposer.end(true);
                z = false;
                gapComposer.end(false);
            } else {
                textStyle2 = textStyle;
                j3 = j;
                i2 = 8;
                z = false;
                gapComposer.startReplaceGroup(989526208);
                gapComposer.end(false);
            }
            if (function22 != null) {
                gapComposer.startReplaceGroup(989574568);
                Modifier modifierLayoutId2 = RulerKt.layoutId(companion, "dismissAction");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, z);
                int i4 = i2;
                int iHashCode4 = Long.hashCode(gapComposer.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope4 = gapComposer.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier4 = ZIndexModifierKt.materializeModifier(gapComposer, modifierLayoutId2);
                gapComposer.startReusableNode();
                if (gapComposer.inserting) {
                    gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
                } else {
                    gapComposer.useNode();
                }
                Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy3, updater$$ExternalSyntheticLambda0);
                Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope4, updater$$ExternalSyntheticLambda02);
                IntIntPair$$ExternalSyntheticOutline0.m(iHashCode4, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
                Stack.m390setimpl(gapComposer, modifierMaterializeModifier4, updater$$ExternalSyntheticLambda04);
                j4 = j2;
                int i5 = i4 | ((i3 >> 3) & 112);
                function23 = function22;
                Stack.CompositionLocalProvider(Fragment$5$$ExternalSyntheticOutline0.m(j4, ContentColorKt.LocalContentColor), function23, gapComposer, i5);
                z2 = true;
                gapComposer.end(true);
                gapComposer.end(false);
            } else {
                function23 = function22;
                z2 = true;
                j4 = j2;
                gapComposer.startReplaceGroup(989843648);
                gapComposer.end(z);
            }
            gapComposer.end(z2);
        } else {
            function23 = function22;
            textStyle2 = textStyle;
            j3 = j;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new SnackbarKt$$ExternalSyntheticLambda7(composableLambdaImpl, function2, function23, textStyle2, j3, j4, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:217:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0139  */
    /* JADX WARN: Type inference failed for: r1v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void OutlinedTextField(final String str, final Function1 function1, Modifier modifier, boolean z, boolean z2, TextStyle textStyle, Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, VisualTransformation visualTransformation, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z3, int i, int i2, Shape shape, TextFieldColors textFieldColors, Composer composer, final int i3, final int i4, final int i5) {
        Modifier modifier2;
        int i6;
        boolean z4;
        int i7;
        int i8;
        boolean z5;
        int i9;
        int i10;
        int i11;
        Function2 function26;
        int i12;
        Function2 function27;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        final TextStyle textStyle2;
        final Function2 function28;
        final VisualTransformation visualTransformation2;
        final KeyboardOptions keyboardOptions2;
        final boolean z6;
        final int i24;
        final int i25;
        final Shape shape2;
        final TextFieldColors textFieldColors2;
        final Function2 function29;
        final boolean z7;
        final Function2 function210;
        final boolean z8;
        final Function2 function211;
        final Function2 function212;
        final KeyboardActions keyboardActions2;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        TextStyle textStyle3;
        final Function2 function213;
        final Function2 function214;
        final Function2 function215;
        final VisualTransformation visualTransformation3;
        final Function2 function216;
        final Modifier modifier3;
        final boolean z9;
        boolean z10;
        final TextFieldColors textFieldColorsColors;
        final boolean z11;
        ?? r1;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1901501544);
        int i26 = (gapComposer.changed(str) ? 4 : 2) | i3;
        if ((i3 & 48) == 0) {
            i26 |= gapComposer.changedInstance(function1) ? 32 : 16;
        }
        int i27 = i5 & 4;
        if (i27 != 0) {
            i26 |= 384;
        } else {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i26 |= gapComposer.changed(modifier2) ? 256 : 128;
            }
            i6 = i5 & 8;
            if (i6 == 0) {
                i7 = i26 | 3072;
                z4 = z;
            } else {
                z4 = z;
                i7 = i26 | (gapComposer.changed(z4) ? 2048 : 1024);
            }
            i8 = i5 & 16;
            if (i8 == 0) {
                i7 |= 24576;
            } else {
                if ((i3 & 24576) == 0) {
                    z5 = z2;
                    i7 |= gapComposer.changed(z5) ? 16384 : 8192;
                }
                i9 = i7 | 65536;
                i10 = i5 & 64;
                if (i10 != 0) {
                    i9 = i7 | 1638400;
                } else {
                    if ((i3 & 1572864) == 0) {
                        i9 |= gapComposer.changedInstance(function2) ? 1048576 : 524288;
                    }
                    i11 = i5 & 128;
                    if (i11 == 0) {
                        i9 |= 12582912;
                        function26 = function22;
                    } else {
                        function26 = function22;
                        if ((i3 & 12582912) == 0) {
                            i9 |= gapComposer.changedInstance(function26) ? 8388608 : 4194304;
                        }
                    }
                    i12 = i5 & 256;
                    if (i12 == 0) {
                        i9 |= 100663296;
                        function27 = function23;
                    } else {
                        function27 = function23;
                        if ((i3 & 100663296) == 0) {
                            i9 |= gapComposer.changedInstance(function27) ? 67108864 : 33554432;
                        }
                    }
                    i13 = i5 & 512;
                    if (i13 != 0) {
                        if ((i3 & 805306368) == 0) {
                            i14 = i13;
                            i9 |= gapComposer.changedInstance(function24) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
                        }
                        int i28 = i4 | 54;
                        i15 = i5 & 4096;
                        if (i15 != 0) {
                            i16 = i15;
                            i17 = i4 | 438;
                        } else {
                            i16 = i15;
                            if ((i4 & 384) == 0) {
                                i28 |= gapComposer.changedInstance(function25) ? 256 : 128;
                            }
                            i17 = i28;
                        }
                        int i29 = i17 | 3072;
                        i18 = i5 & 16384;
                        if (i18 != 0) {
                            i19 = i17 | 27648;
                        } else {
                            i19 = i29 | (gapComposer.changed(visualTransformation) ? 16384 : 8192);
                        }
                        i20 = i5 & 32768;
                        if (i20 != 0) {
                            i19 |= 196608;
                        } else if ((i4 & 196608) == 0) {
                            i19 |= gapComposer.changed(keyboardOptions) ? 131072 : 65536;
                        }
                        i21 = i5 & 65536;
                        if (i21 != 0) {
                            i22 = i19 | 1572864;
                        } else {
                            i22 = i19 | (gapComposer.changed(keyboardActions) ? 1048576 : 524288);
                        }
                        i23 = i5 & 131072;
                        if (i23 != 0) {
                            i22 |= 12582912;
                        } else if ((i4 & 12582912) == 0) {
                            i22 |= gapComposer.changed(z3) ? 8388608 : 4194304;
                        }
                        if (gapComposer.shouldExecute(i9 & 1, ((i9 & 306783379) == 306783378 && ((i22 | 838860800) & 306783379) == 306783378 && (((6 | (((i5 & 2097152) != 0 || !gapComposer.changed(shape)) ? (char) 16 : ' ')) | (((i5 & 4194304) != 0 || !gapComposer.changed(textFieldColors)) ? 128 : 256)) & 147) == 146) ? false : true)) {
                            gapComposer.startDefaults();
                            if ((i3 & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                                if (i27 != 0) {
                                    modifier2 = Modifier.Companion.$$INSTANCE;
                                }
                                if (i6 != 0) {
                                    z4 = true;
                                }
                                if (i8 != 0) {
                                    z5 = false;
                                }
                                textStyle3 = (TextStyle) gapComposer.consume(TextKt.LocalTextStyle);
                                Function2 function217 = i10 != 0 ? null : function2;
                                if (i11 != 0) {
                                    function26 = null;
                                }
                                if (i12 != 0) {
                                    function27 = null;
                                }
                                Function2 function218 = i14 != 0 ? null : function24;
                                Function2 function219 = i16 == 0 ? function25 : null;
                                VisualTransformation visualTransformation4 = i18 != 0 ? VisualTransformation.Companion.None : visualTransformation;
                                KeyboardOptions keyboardOptions3 = i20 != 0 ? KeyboardOptions.Default : keyboardOptions;
                                KeyboardActions keyboardActions3 = i21 != 0 ? KeyboardActions.Default : keyboardActions;
                                z6 = i23 != 0 ? false : z3;
                                i24 = z6 ? 1 : Integer.MAX_VALUE;
                                Shape value = (i5 & 2097152) != 0 ? ShapesKt.getValue(4, gapComposer) : shape;
                                if ((i5 & 4194304) != 0) {
                                    function213 = function219;
                                    shape2 = value;
                                    function214 = function27;
                                    function215 = function218;
                                    visualTransformation3 = visualTransformation4;
                                    function216 = function26;
                                    modifier3 = modifier2;
                                    z9 = z4;
                                    i25 = 1;
                                    z10 = false;
                                    textFieldColorsColors = TextFieldDefaults.colors(6, gapComposer);
                                    keyboardActions2 = keyboardActions3;
                                    textStyle3 = textStyle3;
                                } else {
                                    function213 = function219;
                                    shape2 = value;
                                    function214 = function27;
                                    function215 = function218;
                                    visualTransformation3 = visualTransformation4;
                                    function216 = function26;
                                    modifier3 = modifier2;
                                    z9 = z4;
                                    i25 = 1;
                                    z10 = false;
                                    textFieldColorsColors = textFieldColors;
                                    keyboardActions2 = keyboardActions3;
                                }
                                keyboardOptions2 = keyboardOptions3;
                                z11 = z5;
                                function211 = function217;
                                r1 = z10;
                            } else {
                                gapComposer.skipToGroupEnd();
                                textStyle3 = textStyle;
                                function215 = function24;
                                function213 = function25;
                                visualTransformation3 = visualTransformation;
                                keyboardOptions2 = keyboardOptions;
                                z6 = z3;
                                i24 = i;
                                i25 = i2;
                                shape2 = shape;
                                textFieldColorsColors = textFieldColors;
                                function214 = function27;
                                z11 = z5;
                                function216 = function26;
                                modifier3 = modifier2;
                                z9 = z4;
                                r1 = 0;
                                function211 = function2;
                                keyboardActions2 = keyboardActions;
                            }
                            gapComposer.endDefaults();
                            gapComposer.startReplaceGroup(1310000147);
                            Object objRememberedValue = gapComposer.rememberedValue();
                            if (objRememberedValue == Composer.Companion.Empty) {
                                objRememberedValue = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer);
                            }
                            final MutableInteractionSourceImpl mutableInteractionSourceImpl = (MutableInteractionSourceImpl) objRememberedValue;
                            gapComposer.end(r1);
                            gapComposer.startReplaceGroup(1981926178);
                            long jM752getColor0d7_KjU = textStyle3.m752getColor0d7_KjU();
                            if (jM752getColor0d7_KjU == 16) {
                                jM752getColor0d7_KjU = textFieldColorsColors.m346textColorXeAY9LY(z9, ((Boolean) DatabaseDao_Impl.AnonymousClass17.collectIsFocusedAsState(mutableInteractionSourceImpl, gapComposer, r1).getValue()).booleanValue());
                            }
                            gapComposer.end(r1);
                            final TextStyle textStyleMerge = textStyle3.merge(new TextStyle(jM752getColor0d7_KjU, 0L, null, null, null, 0L, 0, 0L, null, null, 16777214));
                            Stack.CompositionLocalProvider(TextSelectionColorsKt.LocalTextSelectionColors.defaultProvidedValue$runtime(textFieldColorsColors.textSelectionColors), Expect_jvmKt.rememberComposableLambda(1874034984, new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Composer composer2 = (Composer) obj;
                                    int iIntValue = ((Integer) obj2).intValue();
                                    GapComposer gapComposer2 = (GapComposer) composer2;
                                    if (gapComposer2.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                                        Function2 function220 = function211;
                                        Modifier modifierM139paddingqDBjuR0$default = Modifier.Companion.$$INSTANCE;
                                        if (function220 != null) {
                                            gapComposer2.startReplaceGroup(-2119688641);
                                            Object objRememberedValue2 = gapComposer2.rememberedValue();
                                            if (objRememberedValue2 == Composer.Companion.Empty) {
                                                objRememberedValue2 = new TextKt$$ExternalSyntheticLambda0((byte) 23);
                                                gapComposer2.updateRememberedValue(objRememberedValue2);
                                            }
                                            modifierM139paddingqDBjuR0$default = OffsetKt.m139paddingqDBjuR0$default(SemanticsModifierKt.semantics(modifierM139paddingqDBjuR0$default, true, (Function1) objRememberedValue2), CropImageView.DEFAULT_ASPECT_RATIO, Icons$Filled.minimizedLabelHalfHeight(gapComposer2), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 13);
                                            gapComposer2.end(false);
                                        } else {
                                            gapComposer2.startReplaceGroup(-2119398202);
                                            gapComposer2.end(false);
                                        }
                                        Modifier modifierThen = modifier3.then(modifierM139paddingqDBjuR0$default);
                                        Icons$Filled.m373getString2EP1pXo(R.string.default_error_message, gapComposer2);
                                        Modifier modifierM143defaultMinSizeVpY3zN4 = SizeKt.m143defaultMinSizeVpY3zN4(modifierThen, 280.0f, 56.0f);
                                        TextFieldColors textFieldColors3 = textFieldColorsColors;
                                        SolidColor solidColor = new SolidColor(textFieldColors3.cursorColor);
                                        String str2 = str;
                                        boolean z12 = z9;
                                        boolean z13 = z6;
                                        VisualTransformation visualTransformation5 = visualTransformation3;
                                        MutableInteractionSourceImpl mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                                        BasicTextKt.BasicTextField(str2, function1, modifierM143defaultMinSizeVpY3zN4, z12, z11, textStyleMerge, keyboardOptions2, keyboardActions2, z13, i24, i25 ? 1 : 0, visualTransformation5, (Function1) null, mutableInteractionSourceImpl2, solidColor, Expect_jvmKt.rememberComposableLambda(-1189274459, new MainActivity$$ExternalSyntheticLambda17(str2, z12, z13, visualTransformation5, mutableInteractionSourceImpl2, function220, function216, function214, function215, function213, textFieldColors3, shape2), gapComposer2), gapComposer2, 0);
                                    } else {
                                        gapComposer2.skipToGroupEnd();
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, gapComposer), gapComposer, 56);
                            modifier2 = modifier3;
                            z8 = z9;
                            z7 = z11;
                            visualTransformation2 = visualTransformation3;
                            function29 = function214;
                            function28 = function215;
                            function212 = function213;
                            textStyle2 = textStyle3;
                            textFieldColors2 = textFieldColorsColors;
                            function210 = function216;
                        } else {
                            gapComposer.skipToGroupEnd();
                            textStyle2 = textStyle;
                            function28 = function24;
                            visualTransformation2 = visualTransformation;
                            keyboardOptions2 = keyboardOptions;
                            z6 = z3;
                            i24 = i;
                            i25 = i2;
                            shape2 = shape;
                            textFieldColors2 = textFieldColors;
                            function29 = function27;
                            z7 = z5;
                            function210 = function26;
                            z8 = z4;
                            function211 = function2;
                            function212 = function25;
                            keyboardActions2 = keyboardActions;
                        }
                        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                        if (recomposeScopeImplEndRestartGroup != null) {
                            final Modifier modifier4 = modifier2;
                            final KeyboardOptions keyboardOptions4 = keyboardOptions2;
                            final KeyboardActions keyboardActions4 = keyboardActions2;
                            final boolean z12 = z6;
                            final int i30 = i24;
                            final int i31 = i25;
                            final Shape shape3 = shape2;
                            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iUpdateChangedFlags = Stack.updateChangedFlags(i3 | 1);
                                    int iUpdateChangedFlags2 = Stack.updateChangedFlags(i4);
                                    String str2 = str;
                                    Function1 function12 = function1;
                                    Modifier modifier5 = modifier4;
                                    boolean z13 = z8;
                                    boolean z14 = z7;
                                    TextStyle textStyle4 = textStyle2;
                                    Function2 function220 = function211;
                                    Function2 function221 = function210;
                                    Function2 function222 = function29;
                                    Function2 function223 = function28;
                                    Function2 function224 = function212;
                                    VisualTransformation visualTransformation5 = visualTransformation2;
                                    KeyboardOptions keyboardOptions5 = keyboardOptions4;
                                    KeyboardActions keyboardActions5 = keyboardActions4;
                                    boolean z15 = z12;
                                    int i32 = i30;
                                    boolean z16 = i31;
                                    Shape shape4 = shape3;
                                    TextFieldColors textFieldColors3 = textFieldColors2;
                                    int i33 = i5;
                                    ScrimKt.OutlinedTextField(str2, function12, modifier5, z13, z14, textStyle4, function220, function221, function222, function223, function224, visualTransformation5, keyboardOptions5, keyboardActions5, z15, i32, z16 ? 1 : 0, shape4, textFieldColors3, (Composer) obj, iUpdateChangedFlags, iUpdateChangedFlags2, i33);
                                    return Unit.INSTANCE;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    i9 |= 805306368;
                    i14 = i13;
                    int i282 = i4 | 54;
                    i15 = i5 & 4096;
                    if (i15 != 0) {
                    }
                    int i292 = i17 | 3072;
                    i18 = i5 & 16384;
                    if (i18 != 0) {
                    }
                    i20 = i5 & 32768;
                    if (i20 != 0) {
                    }
                    i21 = i5 & 65536;
                    if (i21 != 0) {
                    }
                    i23 = i5 & 131072;
                    if (i23 != 0) {
                    }
                    if (gapComposer.shouldExecute(i9 & 1, ((i9 & 306783379) == 306783378 && ((i22 | 838860800) & 306783379) == 306783378 && (((6 | (((i5 & 2097152) != 0 || !gapComposer.changed(shape)) ? (char) 16 : ' ')) | (((i5 & 4194304) != 0 || !gapComposer.changed(textFieldColors)) ? 128 : 256)) & 147) == 146) ? false : true)) {
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup != null) {
                    }
                }
                i11 = i5 & 128;
                if (i11 == 0) {
                }
                i12 = i5 & 256;
                if (i12 == 0) {
                }
                i13 = i5 & 512;
                if (i13 != 0) {
                }
                i14 = i13;
                int i2822 = i4 | 54;
                i15 = i5 & 4096;
                if (i15 != 0) {
                }
                int i2922 = i17 | 3072;
                i18 = i5 & 16384;
                if (i18 != 0) {
                }
                i20 = i5 & 32768;
                if (i20 != 0) {
                }
                i21 = i5 & 65536;
                if (i21 != 0) {
                }
                i23 = i5 & 131072;
                if (i23 != 0) {
                }
                if (gapComposer.shouldExecute(i9 & 1, ((i9 & 306783379) == 306783378 && ((i22 | 838860800) & 306783379) == 306783378 && (((6 | (((i5 & 2097152) != 0 || !gapComposer.changed(shape)) ? (char) 16 : ' ')) | (((i5 & 4194304) != 0 || !gapComposer.changed(textFieldColors)) ? 128 : 256)) & 147) == 146) ? false : true)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                }
            }
            z5 = z2;
            i9 = i7 | 65536;
            i10 = i5 & 64;
            if (i10 != 0) {
            }
            i11 = i5 & 128;
            if (i11 == 0) {
            }
            i12 = i5 & 256;
            if (i12 == 0) {
            }
            i13 = i5 & 512;
            if (i13 != 0) {
            }
            i14 = i13;
            int i28222 = i4 | 54;
            i15 = i5 & 4096;
            if (i15 != 0) {
            }
            int i29222 = i17 | 3072;
            i18 = i5 & 16384;
            if (i18 != 0) {
            }
            i20 = i5 & 32768;
            if (i20 != 0) {
            }
            i21 = i5 & 65536;
            if (i21 != 0) {
            }
            i23 = i5 & 131072;
            if (i23 != 0) {
            }
            if (gapComposer.shouldExecute(i9 & 1, ((i9 & 306783379) == 306783378 && ((i22 | 838860800) & 306783379) == 306783378 && (((6 | (((i5 & 2097152) != 0 || !gapComposer.changed(shape)) ? (char) 16 : ' ')) | (((i5 & 4194304) != 0 || !gapComposer.changed(textFieldColors)) ? 128 : 256)) & 147) == 146) ? false : true)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i6 = i5 & 8;
        if (i6 == 0) {
        }
        i8 = i5 & 16;
        if (i8 == 0) {
        }
        z5 = z2;
        i9 = i7 | 65536;
        i10 = i5 & 64;
        if (i10 != 0) {
        }
        i11 = i5 & 128;
        if (i11 == 0) {
        }
        i12 = i5 & 256;
        if (i12 == 0) {
        }
        i13 = i5 & 512;
        if (i13 != 0) {
        }
        i14 = i13;
        int i282222 = i4 | 54;
        i15 = i5 & 4096;
        if (i15 != 0) {
        }
        int i292222 = i17 | 3072;
        i18 = i5 & 16384;
        if (i18 != 0) {
        }
        i20 = i5 & 32768;
        if (i20 != 0) {
        }
        i21 = i5 & 65536;
        if (i21 != 0) {
        }
        i23 = i5 & 131072;
        if (i23 != 0) {
        }
        if (gapComposer.shouldExecute(i9 & 1, ((i9 & 306783379) == 306783378 && ((i22 | 838860800) & 306783379) == 306783378 && (((6 | (((i5 & 2097152) != 0 || !gapComposer.changed(shape)) ? (char) 16 : ' ')) | (((i5 & 4194304) != 0 || !gapComposer.changed(textFieldColors)) ? 128 : 256)) & 147) == 146) ? false : true)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }

    public static final void RadioButton(boolean z, Function0 function0, Modifier modifier, boolean z2, RadioButtonColors radioButtonColors, Composer composer, int i) {
        Function0 function02;
        Modifier modifier2;
        boolean z3;
        RadioButtonColors radioButtonColors2;
        int i2;
        Modifier modifier3;
        int i3;
        RadioButtonColors radioButtonColors3;
        boolean z4;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(408580840);
        int i4 = i | (gapComposer.changed(z) ? 4 : 2);
        if ((i & 48) == 0) {
            function02 = function0;
            i4 |= gapComposer.changedInstance(function02) ? 32 : 16;
        } else {
            function02 = function0;
        }
        int i5 = i4 | 208256;
        if (gapComposer.shouldExecute(i5 & 1, (74899 & i5) != 74898)) {
            gapComposer.startDefaults();
            if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                ColorScheme colorScheme = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme;
                RadioButtonColors radioButtonColors4 = colorScheme.defaultRadioButtonColorsCached;
                if (radioButtonColors4 == null) {
                    long jM284fromToken_Htp75A = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 25);
                    long jM284fromToken_Htp75A2 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 18);
                    long jM284fromToken_Htp75A3 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 17);
                    long jColor = ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A3), Color.m484getGreenimpl(jM284fromToken_Htp75A3), Color.m482getBlueimpl(jM284fromToken_Htp75A3), 0.38f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A3));
                    i2 = -57345;
                    long jM284fromToken_Htp75A4 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 17);
                    RadioButtonColors radioButtonColors5 = new RadioButtonColors(jM284fromToken_Htp75A, jM284fromToken_Htp75A2, jColor, ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A4), Color.m484getGreenimpl(jM284fromToken_Htp75A4), Color.m482getBlueimpl(jM284fromToken_Htp75A4), 0.38f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A4)));
                    colorScheme.defaultRadioButtonColorsCached = radioButtonColors5;
                    radioButtonColors4 = radioButtonColors5;
                } else {
                    i2 = -57345;
                }
                modifier3 = Modifier.Companion.$$INSTANCE;
                i3 = i5 & i2;
                radioButtonColors3 = radioButtonColors4;
                z4 = true;
            } else {
                gapComposer.skipToGroupEnd();
                modifier3 = modifier;
                radioButtonColors3 = radioButtonColors;
                i3 = i5 & (-57345);
                z4 = z2;
            }
            gapComposer.endDefaults();
            radioButtonColors3.getClass();
            Modifier modifier4 = modifier3;
            boolean z5 = z4;
            m316RadioButtonImpljgcpOPg(z, function02, modifier4, z5, (z4 && z) ? radioButtonColors3.selectedColor : (!z4 || z) ? (z4 || !z) ? radioButtonColors3.disabledUnselectedColor : radioButtonColors3.disabledSelectedColor : radioButtonColors3.unselectedColor, z ? 6.0f : CropImageView.DEFAULT_ASPECT_RATIO, gapComposer, (i3 & 8190) | 1572864);
            z3 = z5;
            radioButtonColors2 = radioButtonColors3;
            modifier2 = modifier4;
        } else {
            gapComposer.skipToGroupEnd();
            modifier2 = modifier;
            z3 = z2;
            radioButtonColors2 = radioButtonColors;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new CheckboxKt$$ExternalSyntheticLambda1(z, function0, modifier2, z3, radioButtonColors2, i, (byte) 1);
        }
    }

    /* renamed from: RadioButtonImpl-jgcpOPg, reason: not valid java name */
    public static final void m316RadioButtonImpljgcpOPg(final boolean z, final Function0 function0, final Modifier modifier, final boolean z2, final long j, final float f, Composer composer, final int i) {
        int i2;
        float f2;
        byte b;
        int i3;
        State stateRememberUpdatedState;
        int i4;
        AnimateAsState animateAsState;
        byte b2;
        Modifier modifierM181selectableO2vRcR0;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1062082816);
        if ((i & 6) == 0) {
            i2 = (gapComposer.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gapComposer.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gapComposer.changed(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= gapComposer.changed(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            f2 = f;
            i2 |= gapComposer.changed(f2) ? 131072 : 65536;
        } else {
            f2 = f;
        }
        if ((1572864 & i) == 0) {
            i2 |= gapComposer.changed((Object) null) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if (gapComposer.shouldExecute(i2 & 1, (599187 & i2) != 599186)) {
            AnimateAsState animateAsStateM18animateDpAsStateAjpBEmI = AnimateAsStateKt.m18animateDpAsStateAjpBEmI(f2, CardKt.m272valueyDoVZcs(1, gapComposer), null, gapComposer, (i2 >> 15) & 14, 12);
            if (z2) {
                gapComposer.startReplaceGroup(515408562);
                b = 1;
                int i5 = (i2 >> 12) & 14;
                i3 = 0;
                stateRememberUpdatedState = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(j, CardKt.m272valueyDoVZcs(3, gapComposer), null, gapComposer, i5, 12);
                gapComposer.end(false);
            } else {
                b = 1;
                i3 = 0;
                gapComposer.startReplaceGroup(515589447);
                stateRememberUpdatedState = Stack.rememberUpdatedState(new Color(j), gapComposer);
                gapComposer.end(false);
            }
            if (function0 != null) {
                HorizontalAlignmentLine horizontalAlignmentLine = InteractiveComponentSizeKt.MinimumInteractiveTopAlignmentLine;
                animateAsState = animateAsStateM18animateDpAsStateAjpBEmI;
                i4 = i3;
                b2 = b;
                modifierM181selectableO2vRcR0 = SelectableKt.m181selectableO2vRcR0(MinimumInteractiveModifier.INSTANCE, z, null, RippleKt.m313rippleOu1YvPQ$default(false, 20.0f, 0L, RoundedCornerShapeKt.CircleShape, 244), z2, new Role(3), function0);
            } else {
                i4 = i3;
                animateAsState = animateAsStateM18animateDpAsStateAjpBEmI;
                b2 = b;
                modifierM181selectableO2vRcR0 = Modifier.Companion.$$INSTANCE;
            }
            Modifier modifierM148requiredSize3ABfNKs = SizeKt.m148requiredSize3ABfNKs(OffsetKt.m135padding3ABfNKs(SizeKt.wrapContentSize$default(modifier.then(modifierM181selectableO2vRcR0)), 2.0f));
            boolean zChanged = gapComposer.changed(stateRememberUpdatedState) | gapComposer.changed(animateAsState);
            Object objRememberedValue = gapComposer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                objRememberedValue = new TooltipKt$$ExternalSyntheticLambda7(stateRememberUpdatedState, animateAsState, b2);
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            ImageKt.Canvas(i4, gapComposer, modifierM148requiredSize3ABfNKs, (Function1) objRememberedValue);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.RadioButtonKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ScrimKt.m316RadioButtonImpljgcpOPg(z, function0, modifier, z2, j, f, (Composer) obj, Stack.updateChangedFlags(i | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* renamed from: Scaffold-TvnljyQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m317ScaffoldTvnljyQ(Modifier modifier, final ComposableLambdaImpl composableLambdaImpl, Function2 function2, Function2 function22, Function2 function23, int i, long j, long j2, WindowInsets windowInsets, final ComposableLambdaImpl composableLambdaImpl2, Composer composer, final int i2, final int i3) {
        Modifier modifier2;
        int i4;
        Function2 function24;
        int i5;
        Function2 function25;
        int i6;
        Function2 function26;
        long j3;
        int i7;
        final int i8;
        final Modifier modifier3;
        final Function2 function27;
        final Function2 function28;
        final Function2 function29;
        GapComposer gapComposer;
        final long j4;
        final long j5;
        final WindowInsets windowInsets2;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        int i9;
        WindowInsets unionInsets;
        Modifier modifier4;
        long j6;
        long j7;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-1211482744);
        int i10 = i3 & 1;
        int i11 = 2;
        if (i10 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else {
            modifier2 = modifier;
            i4 = (gapComposer2.changed(modifier2) ? 4 : 2) | i2;
        }
        int i12 = i3 & 4;
        if (i12 != 0) {
            i4 |= 384;
        } else {
            if ((i2 & 384) == 0) {
                function24 = function2;
                i4 |= gapComposer2.changedInstance(function24) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 == 0) {
                i4 |= 3072;
            } else {
                if ((i2 & 3072) == 0) {
                    function25 = function22;
                    i4 |= gapComposer2.changedInstance(function25) ? 2048 : 1024;
                }
                i6 = i3 & 16;
                if (i6 == 0) {
                    if ((i2 & 24576) == 0) {
                        function26 = function23;
                        i4 |= gapComposer2.changedInstance(function26) ? 16384 : 8192;
                    }
                    int i13 = i4 | 65536;
                    if ((1572864 & i2) != 0) {
                        if ((i3 & 64) == 0) {
                            j3 = j;
                            int i14 = gapComposer2.changed(j3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                            i13 |= i14;
                        } else {
                            j3 = j;
                        }
                        i13 |= i14;
                    } else {
                        j3 = j;
                    }
                    i7 = i13 | 37748736;
                    if (gapComposer2.shouldExecute(i7 & 1, (306783379 & i7) == 306783378)) {
                        gapComposer2.skipToGroupEnd();
                        i8 = i;
                        modifier3 = modifier2;
                        function27 = function24;
                        function28 = function25;
                        function29 = function26;
                        gapComposer = gapComposer2;
                        j4 = j3;
                        j5 = j2;
                        windowInsets2 = windowInsets;
                    } else {
                        gapComposer2.startDefaults();
                        if ((i2 & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                            if (i10 != 0) {
                                modifier2 = Modifier.Companion.$$INSTANCE;
                            }
                            if (i12 != 0) {
                                function24 = CardKt.lambda$1582488484;
                            }
                            if (i5 != 0) {
                                function25 = CardKt.lambda$414328099;
                            }
                            if (i6 != 0) {
                                function26 = CardKt.f3lambda$1514016380;
                            }
                            int i15 = i7 & (-458753);
                            if ((i3 & 64) != 0) {
                                j3 = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).colorScheme.background;
                                i15 = i7 & (-4128769);
                            }
                            long jM282contentColorForek8zF_U = ColorSchemeKt.m282contentColorForek8zF_U(j3, gapComposer2);
                            WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
                            i9 = i15 & (-264241153);
                            unionInsets = new UnionInsets(OffsetKt.current(gapComposer2).systemBars, OffsetKt.current(gapComposer2).displayCutout);
                            modifier4 = modifier2;
                            long j8 = j3;
                            j6 = jM282contentColorForek8zF_U;
                            j7 = j8;
                        } else {
                            gapComposer2.skipToGroupEnd();
                            int i16 = i7 & (-458753);
                            if ((i3 & 64) != 0) {
                                i16 = i7 & (-4128769);
                            }
                            i9 = i16 & (-264241153);
                            i11 = i;
                            unionInsets = windowInsets;
                            modifier4 = modifier2;
                            j7 = j3;
                            j6 = j2;
                        }
                        gapComposer2.endDefaults();
                        boolean zChanged = gapComposer2.changed(unionInsets);
                        Object objRememberedValue = gapComposer2.rememberedValue();
                        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                        if (zChanged || objRememberedValue == neverEqualPolicy) {
                            objRememberedValue = new MutableWindowInsets(unionInsets);
                            gapComposer2.updateRememberedValue(objRememberedValue);
                        }
                        MutableWindowInsets mutableWindowInsets = (MutableWindowInsets) objRememberedValue;
                        boolean zChanged2 = gapComposer2.changed(mutableWindowInsets) | gapComposer2.changed(unionInsets);
                        int i17 = i9;
                        Object objRememberedValue2 = gapComposer2.rememberedValue();
                        if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
                            objRememberedValue2 = new ZIndexNode$$ExternalSyntheticLambda0((Object) mutableWindowInsets, (Object) unionInsets, (byte) 14);
                            gapComposer2.updateRememberedValue(objRememberedValue2);
                        }
                        int i18 = i11;
                        Function2 function210 = function24;
                        Function2 function211 = function25;
                        Function2 function212 = function26;
                        long j9 = j6;
                        SurfaceKt.m337SurfaceT9BRK9s(OffsetKt.onConsumedWindowInsetsChanged(modifier4, (Function1) objRememberedValue2), null, j7, j9, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, Expect_jvmKt.rememberComposableLambda(848889571, new CardKt$$ExternalSyntheticLambda0(i18, composableLambdaImpl, composableLambdaImpl2, function211, function212, mutableWindowInsets, function210), gapComposer2), gapComposer2, ((i17 >> 12) & 896) | 12582912, 114);
                        j4 = j7;
                        gapComposer = gapComposer2;
                        modifier3 = modifier4;
                        windowInsets2 = unionInsets;
                        function27 = function210;
                        i8 = i18;
                        j5 = j9;
                        function28 = function211;
                        function29 = function212;
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup == null) {
                        recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.ScaffoldKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iUpdateChangedFlags = Stack.updateChangedFlags(i2 | 1);
                                ScrimKt.m317ScaffoldTvnljyQ(modifier3, composableLambdaImpl, function27, function28, function29, i8, j4, j5, windowInsets2, composableLambdaImpl2, (Composer) obj, iUpdateChangedFlags, i3);
                                return Unit.INSTANCE;
                            }
                        };
                        return;
                    }
                    return;
                }
                i4 |= 24576;
                function26 = function23;
                int i132 = i4 | 65536;
                if ((1572864 & i2) != 0) {
                }
                i7 = i132 | 37748736;
                if (gapComposer2.shouldExecute(i7 & 1, (306783379 & i7) == 306783378)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup == null) {
                }
            }
            function25 = function22;
            i6 = i3 & 16;
            if (i6 == 0) {
            }
            function26 = function23;
            int i1322 = i4 | 65536;
            if ((1572864 & i2) != 0) {
            }
            i7 = i1322 | 37748736;
            if (gapComposer2.shouldExecute(i7 & 1, (306783379 & i7) == 306783378)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
            }
        }
        function24 = function2;
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        function25 = function22;
        i6 = i3 & 16;
        if (i6 == 0) {
        }
        function26 = function23;
        int i13222 = i4 | 65536;
        if ((1572864 & i2) != 0) {
        }
        i7 = i13222 | 37748736;
        if (gapComposer2.shouldExecute(i7 & 1, (306783379 & i7) == 306783378)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* renamed from: ScaffoldLayout-FMILGgc, reason: not valid java name */
    public static final void m318ScaffoldLayoutFMILGgc(final int i, final ComposableLambdaImpl composableLambdaImpl, final ComposableLambdaImpl composableLambdaImpl2, final Function2 function2, final Function2 function22, final WindowInsets windowInsets, final Function2 function23, Composer composer, int i2) {
        int i3;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-280287501);
        int i4 = i2 | (gapComposer.changed(i) ? 4 : 2) | (gapComposer.changedInstance(composableLambdaImpl) ? 32 : 16) | (gapComposer.changedInstance(composableLambdaImpl2) ? 256 : 128) | (gapComposer.changedInstance(function2) ? 2048 : 1024) | (gapComposer.changedInstance(function22) ? 16384 : 8192) | (gapComposer.changed(windowInsets) ? 131072 : 65536) | (gapComposer.changedInstance(function23) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        if (gapComposer.shouldExecute(i4 & 1, (599187 & i4) != 599186)) {
            Object objRememberedValue = gapComposer.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy) {
                objRememberedValue = new ScaffoldKt$ScaffoldLayout$contentPadding$1$1();
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            final ScaffoldKt$ScaffoldLayout$contentPadding$1$1 scaffoldKt$ScaffoldLayout$contentPadding$1$1 = (ScaffoldKt$ScaffoldLayout$contentPadding$1$1) objRememberedValue;
            boolean z = ((i4 & 896) == 256) | ((i4 & 458752) == 131072) | ((i4 & 112) == 32) | ((i4 & 7168) == 2048) | ((57344 & i4) == 16384) | ((i4 & 14) == 4) | ((3670016 & i4) == 1048576);
            Object objRememberedValue2 = gapComposer.rememberedValue();
            if (z || objRememberedValue2 == neverEqualPolicy) {
                i3 = 0;
                objRememberedValue2 = new Function2() { // from class: androidx.compose.material3.ScaffoldKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Object obj3;
                        int i5;
                        Object obj4;
                        Object obj5;
                        FabPlacement fabPlacement;
                        Object obj6;
                        Integer numValueOf;
                        int iMo75roundToPx0680j_4;
                        int bottom;
                        Object obj7;
                        Object obj8;
                        int iMo75roundToPx0680j_42;
                        int iMo75roundToPx0680j_43;
                        final SubcomposeMeasureScope subcomposeMeasureScope = (SubcomposeMeasureScope) obj;
                        Constraints constraints = (Constraints) obj2;
                        int iM784getMaxWidthimpl = Constraints.m784getMaxWidthimpl(constraints.value);
                        int iM783getMaxHeightimpl = Constraints.m783getMaxHeightimpl(constraints.value);
                        long jM777copyZbe2FdA$default = Constraints.m777copyZbe2FdA$default(0, 0, 0, 0, 10, constraints.value);
                        LayoutDirection layoutDirection = subcomposeMeasureScope.getLayoutDirection();
                        final WindowInsets windowInsets2 = windowInsets;
                        int left = windowInsets2.getLeft(subcomposeMeasureScope, layoutDirection);
                        int right = windowInsets2.getRight(subcomposeMeasureScope, subcomposeMeasureScope.getLayoutDirection());
                        int bottom2 = windowInsets2.getBottom(subcomposeMeasureScope);
                        List listSubcompose = subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.TopBar, composableLambdaImpl);
                        ArrayList arrayList = new ArrayList(listSubcompose.size());
                        int size = listSubcompose.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            arrayList.add(((Measurable) listSubcompose.get(i6)).mo598measureBRTryo0(jM777copyZbe2FdA$default));
                        }
                        int i7 = 1;
                        if (arrayList.isEmpty()) {
                            i5 = 1;
                            obj3 = null;
                        } else {
                            obj3 = arrayList.get(0);
                            int i8 = ((Placeable) obj3).height;
                            int size2 = arrayList.size() - 1;
                            i5 = 1;
                            if (1 <= size2) {
                                while (true) {
                                    Object obj9 = arrayList.get(i7);
                                    int i9 = ((Placeable) obj9).height;
                                    if (i8 < i9) {
                                        i8 = i9;
                                        obj3 = obj9;
                                    }
                                    if (i7 == size2) {
                                        break;
                                    }
                                    i7++;
                                }
                            }
                        }
                        Placeable placeable = (Placeable) obj3;
                        int i10 = placeable != null ? placeable.height : 0;
                        List listSubcompose2 = subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.Snackbar, function2);
                        final ArrayList arrayList2 = new ArrayList(listSubcompose2.size());
                        int size3 = listSubcompose2.size();
                        int i11 = 0;
                        while (i11 < size3) {
                            int i12 = right;
                            arrayList2.add(((Measurable) listSubcompose2.get(i11)).mo598measureBRTryo0(ConstraintsKt.m793offsetNN6EwU((-left) - i12, -bottom2, jM777copyZbe2FdA$default)));
                            i11++;
                            iM784getMaxWidthimpl = iM784getMaxWidthimpl;
                            right = i12;
                            iM783getMaxHeightimpl = iM783getMaxHeightimpl;
                            arrayList = arrayList;
                        }
                        int i13 = right;
                        final int i14 = iM784getMaxWidthimpl;
                        final int i15 = iM783getMaxHeightimpl;
                        final ArrayList arrayList3 = arrayList;
                        if (arrayList2.isEmpty()) {
                            obj4 = null;
                        } else {
                            obj4 = arrayList2.get(0);
                            int i16 = ((Placeable) obj4).height;
                            int size4 = arrayList2.size() - 1;
                            if (i5 <= size4) {
                                Object obj10 = obj4;
                                int i17 = i16;
                                int i18 = 1;
                                while (true) {
                                    Object obj11 = arrayList2.get(i18);
                                    int i19 = ((Placeable) obj11).height;
                                    if (i17 < i19) {
                                        obj10 = obj11;
                                        i17 = i19;
                                    }
                                    if (i18 == size4) {
                                        break;
                                    }
                                    i18++;
                                }
                                obj4 = obj10;
                            }
                        }
                        Placeable placeable2 = (Placeable) obj4;
                        int i20 = placeable2 != null ? placeable2.height : 0;
                        if (arrayList2.isEmpty()) {
                            obj5 = null;
                        } else {
                            obj5 = arrayList2.get(0);
                            int i21 = ((Placeable) obj5).width;
                            int size5 = arrayList2.size() - 1;
                            if (1 <= size5) {
                                Object obj12 = obj5;
                                int i22 = i21;
                                int i23 = 1;
                                while (true) {
                                    Object obj13 = arrayList2.get(i23);
                                    int i24 = ((Placeable) obj13).width;
                                    if (i22 < i24) {
                                        obj12 = obj13;
                                        i22 = i24;
                                    }
                                    if (i23 == size5) {
                                        break;
                                    }
                                    i23++;
                                }
                                obj5 = obj12;
                            }
                        }
                        Placeable placeable3 = (Placeable) obj5;
                        int i25 = placeable3 != null ? placeable3.width : 0;
                        List listSubcompose3 = subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.Fab, function22);
                        final ArrayList arrayList4 = new ArrayList(listSubcompose3.size());
                        int size6 = listSubcompose3.size();
                        int i26 = 0;
                        while (i26 < size6) {
                            int i27 = i20;
                            int i28 = left;
                            Placeable placeableMo598measureBRTryo0 = ((Measurable) listSubcompose3.get(i26)).mo598measureBRTryo0(ConstraintsKt.m793offsetNN6EwU((-left) - i13, -bottom2, jM777copyZbe2FdA$default));
                            if (placeableMo598measureBRTryo0.height == 0 || placeableMo598measureBRTryo0.width == 0) {
                                placeableMo598measureBRTryo0 = null;
                            }
                            if (placeableMo598measureBRTryo0 != null) {
                                arrayList4.add(placeableMo598measureBRTryo0);
                            }
                            i26++;
                            i20 = i27;
                            left = i28;
                        }
                        int i29 = left;
                        int i30 = i20;
                        boolean zIsEmpty = arrayList4.isEmpty();
                        byte b = i;
                        if (zIsEmpty) {
                            fabPlacement = null;
                        } else {
                            if (arrayList4.isEmpty()) {
                                obj7 = null;
                            } else {
                                obj7 = arrayList4.get(0);
                                int i31 = ((Placeable) obj7).width;
                                int size7 = arrayList4.size() - 1;
                                if (1 <= size7) {
                                    Object obj14 = obj7;
                                    int i32 = i31;
                                    int i33 = 1;
                                    while (true) {
                                        Object obj15 = arrayList4.get(i33);
                                        int i34 = ((Placeable) obj15).width;
                                        if (i32 < i34) {
                                            i32 = i34;
                                            obj14 = obj15;
                                        }
                                        if (i33 == size7) {
                                            break;
                                        }
                                        i33++;
                                    }
                                    obj7 = obj14;
                                }
                            }
                            obj7.getClass();
                            int i35 = ((Placeable) obj7).width;
                            if (arrayList4.isEmpty()) {
                                obj8 = null;
                            } else {
                                obj8 = arrayList4.get(0);
                                int i36 = ((Placeable) obj8).height;
                                int size8 = arrayList4.size() - 1;
                                if (1 <= size8) {
                                    Object obj16 = obj8;
                                    int i37 = i36;
                                    int i38 = 1;
                                    while (true) {
                                        Object obj17 = arrayList4.get(i38);
                                        int i39 = ((Placeable) obj17).height;
                                        if (i37 < i39) {
                                            i37 = i39;
                                            obj16 = obj17;
                                        }
                                        if (i38 == size8) {
                                            break;
                                        }
                                        i38++;
                                    }
                                    obj8 = obj16;
                                }
                            }
                            obj8.getClass();
                            int i40 = ((Placeable) obj8).height;
                            LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
                            if (b != 0) {
                                if (b != 2 && b != 3) {
                                    iMo75roundToPx0680j_43 = (((i14 - i35) + i29) - i13) / 2;
                                } else if (subcomposeMeasureScope.getLayoutDirection() == layoutDirection2) {
                                    iMo75roundToPx0680j_43 = ((i14 - subcomposeMeasureScope.mo75roundToPx0680j_4(16.0f)) - i35) - i13;
                                } else {
                                    iMo75roundToPx0680j_42 = subcomposeMeasureScope.mo75roundToPx0680j_4(16.0f);
                                    iMo75roundToPx0680j_43 = iMo75roundToPx0680j_42 + i29;
                                }
                                fabPlacement = new FabPlacement(iMo75roundToPx0680j_43, i40);
                            } else if (subcomposeMeasureScope.getLayoutDirection() == layoutDirection2) {
                                iMo75roundToPx0680j_42 = subcomposeMeasureScope.mo75roundToPx0680j_4(16.0f);
                                iMo75roundToPx0680j_43 = iMo75roundToPx0680j_42 + i29;
                                fabPlacement = new FabPlacement(iMo75roundToPx0680j_43, i40);
                            } else {
                                iMo75roundToPx0680j_43 = ((i14 - subcomposeMeasureScope.mo75roundToPx0680j_4(16.0f)) - i35) - i13;
                                fabPlacement = new FabPlacement(iMo75roundToPx0680j_43, i40);
                            }
                        }
                        List listSubcompose4 = subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.BottomBar, function23);
                        final ArrayList arrayList5 = new ArrayList(listSubcompose4.size());
                        int size9 = listSubcompose4.size();
                        for (int i41 = 0; i41 < size9; i41++) {
                            arrayList5.add(((Measurable) listSubcompose4.get(i41)).mo598measureBRTryo0(jM777copyZbe2FdA$default));
                        }
                        if (arrayList5.isEmpty()) {
                            obj6 = null;
                        } else {
                            obj6 = arrayList5.get(0);
                            int i42 = ((Placeable) obj6).height;
                            int size10 = arrayList5.size() - 1;
                            if (1 <= size10) {
                                Object obj18 = obj6;
                                int i43 = 1;
                                while (true) {
                                    Object obj19 = arrayList5.get(i43);
                                    Object obj20 = obj18;
                                    int i44 = ((Placeable) obj19).height;
                                    if (i42 < i44) {
                                        i42 = i44;
                                        obj18 = obj19;
                                    } else {
                                        obj18 = obj20;
                                    }
                                    if (i43 == size10) {
                                        break;
                                    }
                                    i43++;
                                }
                                obj6 = obj18;
                            }
                        }
                        Placeable placeable4 = (Placeable) obj6;
                        final Integer numValueOf2 = placeable4 != null ? Integer.valueOf(placeable4.height) : null;
                        if (fabPlacement != null) {
                            int i45 = fabPlacement.height;
                            if (numValueOf2 == null || b == 3) {
                                iMo75roundToPx0680j_4 = subcomposeMeasureScope.mo75roundToPx0680j_4(16.0f) + i45;
                                bottom = windowInsets2.getBottom(subcomposeMeasureScope);
                            } else {
                                iMo75roundToPx0680j_4 = numValueOf2.intValue() + i45;
                                bottom = subcomposeMeasureScope.mo75roundToPx0680j_4(16.0f);
                            }
                            numValueOf = Integer.valueOf(bottom + iMo75roundToPx0680j_4);
                        } else {
                            numValueOf = null;
                        }
                        final int iIntValue = i30 != 0 ? i30 + (numValueOf != null ? numValueOf.intValue() : numValueOf2 != null ? numValueOf2.intValue() : windowInsets2.getBottom(subcomposeMeasureScope)) : 0;
                        InsetsPaddingValues insetsPaddingValues = new InsetsPaddingValues(windowInsets2, subcomposeMeasureScope);
                        final Integer num = numValueOf;
                        PaddingValuesImpl paddingValuesImpl = new PaddingValuesImpl(OffsetKt.calculateStartPadding(insetsPaddingValues, subcomposeMeasureScope.getLayoutDirection()), arrayList3.isEmpty() ? insetsPaddingValues.mo125calculateTopPaddingD9Ej5fM() : subcomposeMeasureScope.mo78toDpu2uoSUM(i10), OffsetKt.calculateEndPadding(insetsPaddingValues, subcomposeMeasureScope.getLayoutDirection()), numValueOf2 != null ? subcomposeMeasureScope.mo78toDpu2uoSUM(numValueOf2.intValue()) : insetsPaddingValues.mo122calculateBottomPaddingD9Ej5fM());
                        ScaffoldKt$ScaffoldLayout$contentPadding$1$1 scaffoldKt$ScaffoldLayout$contentPadding$1$12 = scaffoldKt$ScaffoldLayout$contentPadding$1$1;
                        scaffoldKt$ScaffoldLayout$contentPadding$1$12.paddingHolder$delegate.setValue(paddingValuesImpl);
                        List listSubcompose5 = subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.MainContent, new ComposableLambdaImpl(true, -278021671, new ButtonKt$$ExternalSyntheticLambda1(composableLambdaImpl2, scaffoldKt$ScaffoldLayout$contentPadding$1$12, (byte) 22)));
                        final ArrayList arrayList6 = new ArrayList(listSubcompose5.size());
                        int size11 = listSubcompose5.size();
                        for (int i46 = 0; i46 < size11; i46++) {
                            arrayList6.add(((Measurable) listSubcompose5.get(i46)).mo598measureBRTryo0(jM777copyZbe2FdA$default));
                        }
                        final int i47 = i25;
                        final FabPlacement fabPlacement2 = fabPlacement;
                        return subcomposeMeasureScope.layout(i14, i15, EmptyMap.INSTANCE, new Function1() { // from class: androidx.compose.material3.ScaffoldKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj21) {
                                int i48;
                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj21;
                                ArrayList arrayList7 = arrayList3;
                                int size12 = arrayList7.size();
                                for (int i49 = 0; i49 < size12; i49++) {
                                    placementScope.place((Placeable) arrayList7.get(i49), 0, 0, 1.0f);
                                }
                                ArrayList arrayList8 = arrayList6;
                                int size13 = arrayList8.size();
                                for (int i50 = 0; i50 < size13; i50++) {
                                    placementScope.place((Placeable) arrayList8.get(i50), 0, 0, CropImageView.DEFAULT_ASPECT_RATIO);
                                }
                                ArrayList arrayList9 = arrayList2;
                                int size14 = arrayList9.size();
                                int i51 = 0;
                                while (true) {
                                    i48 = i15;
                                    if (i51 >= size14) {
                                        break;
                                    }
                                    Placeable placeable5 = (Placeable) arrayList9.get(i51);
                                    int i52 = i14 - i47;
                                    SubcomposeMeasureScope subcomposeMeasureScope2 = subcomposeMeasureScope;
                                    LayoutDirection layoutDirection3 = subcomposeMeasureScope2.getLayoutDirection();
                                    WindowInsets windowInsets3 = windowInsets2;
                                    placementScope.place(placeable5, ((windowInsets3.getLeft(subcomposeMeasureScope2, layoutDirection3) + i52) - windowInsets3.getRight(subcomposeMeasureScope2, subcomposeMeasureScope2.getLayoutDirection())) / 2, i48 - iIntValue, 2.0f);
                                    i51++;
                                }
                                FabPlacement fabPlacement3 = fabPlacement2;
                                if (fabPlacement3 != null) {
                                    ArrayList arrayList10 = arrayList4;
                                    int size15 = arrayList10.size();
                                    for (int i53 = 0; i53 < size15; i53++) {
                                        Placeable placeable6 = (Placeable) arrayList10.get(i53);
                                        int i54 = fabPlacement3.left;
                                        Integer num2 = num;
                                        num2.getClass();
                                        placementScope.place(placeable6, i54, i48 - num2.intValue(), 4.0f);
                                    }
                                }
                                ArrayList arrayList11 = arrayList5;
                                int size16 = arrayList11.size();
                                for (int i55 = 0; i55 < size16; i55++) {
                                    Placeable placeable7 = (Placeable) arrayList11.get(i55);
                                    Integer num3 = numValueOf2;
                                    placementScope.place(placeable7, 0, i48 - (num3 != null ? num3.intValue() : 0), 3.0f);
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                };
                gapComposer.updateRememberedValue(objRememberedValue2);
            } else {
                i3 = 0;
            }
            RulerKt.SubcomposeLayout((Modifier) null, (Function2) objRememberedValue2, gapComposer, i3, 1);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new CardKt$$ExternalSyntheticLambda0(i, composableLambdaImpl, composableLambdaImpl2, function2, function22, windowInsets, function23, i2);
        }
    }

    /* renamed from: Scrim-yrwZFoE, reason: not valid java name */
    public static final void m319ScrimyrwZFoE(String str, Modifier modifier, Function0 function0, Function0 function02, long j, Composer composer, int i) {
        Modifier modifier2;
        Modifier modifier3;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-2078815310);
        int i2 = i | (gapComposer.changed(str) ? 4 : 2) | 48 | (gapComposer.changedInstance(function0) ? 256 : 128) | (gapComposer.changedInstance(function02) ? 2048 : 1024) | (gapComposer.changed(j) ? 16384 : 8192);
        byte b = 0;
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 9363) != 9362)) {
            gapComposer.startDefaults();
            int i3 = i & 1;
            Modifier modifierSemantics = Modifier.Companion.$$INSTANCE;
            if (i3 == 0 || gapComposer.getDefaultsInvalid()) {
                modifier3 = modifierSemantics;
            } else {
                gapComposer.skipToGroupEnd();
                modifier3 = modifier;
            }
            gapComposer.endDefaults();
            if (j != 16) {
                gapComposer.startReplaceGroup(-853219337);
                NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                if (function0 != null) {
                    gapComposer.startReplaceGroup(-853120974);
                    int i4 = i2 & 896;
                    boolean z = i4 == 256;
                    Object objRememberedValue = gapComposer.rememberedValue();
                    if (z || objRememberedValue == neverEqualPolicy) {
                        objRememberedValue = new ScrimKt$Scrim$dismissModifier$1$1(b, function0);
                        gapComposer.updateRememberedValue(objRememberedValue);
                    }
                    Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierSemantics, function0, (PointerInputEventHandler) objRememberedValue);
                    boolean z2 = ((i2 & 14) == 4) | (i4 == 256);
                    Object objRememberedValue2 = gapComposer.rememberedValue();
                    if (z2 || objRememberedValue2 == neverEqualPolicy) {
                        objRememberedValue2 = new ZIndexNode$$ExternalSyntheticLambda0((Object) str, (Object) function0, (byte) 15);
                        gapComposer.updateRememberedValue(objRememberedValue2);
                    }
                    modifierSemantics = SemanticsModifierKt.semantics(modifierPointerInput, true, (Function1) objRememberedValue2);
                    gapComposer.end(false);
                } else {
                    gapComposer.startReplaceGroup(-852623672);
                    gapComposer.end(false);
                }
                Modifier modifierThen = modifier3.then(SizeKt.FillWholeMaxSize).then(modifierSemantics);
                boolean z3 = ((((57344 & i2) ^ 24576) > 16384 && gapComposer.changed(j)) || (i2 & 24576) == 16384) | ((i2 & 7168) == 2048);
                Object objRememberedValue3 = gapComposer.rememberedValue();
                if (z3 || objRememberedValue3 == neverEqualPolicy) {
                    objRememberedValue3 = new ScrimKt$$ExternalSyntheticLambda1(j, function02, b);
                    gapComposer.updateRememberedValue(objRememberedValue3);
                }
                ImageKt.Canvas(0, gapComposer, modifierThen, (Function1) objRememberedValue3);
                gapComposer.end(false);
            } else {
                gapComposer.startReplaceGroup(-852426512);
                gapComposer.end(false);
            }
            modifier2 = modifier3;
        } else {
            gapComposer.skipToGroupEnd();
            modifier2 = modifier;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ChipKt$$ExternalSyntheticLambda11(str, modifier2, function0, function02, j, i);
        }
    }

    public static final void SegmentedButton(SingleChoiceSegmentedButtonScopeWrapper singleChoiceSegmentedButtonScopeWrapper, boolean z, Function0 function0, Shape shape, Modifier modifier, boolean z2, SegmentedButtonColors segmentedButtonColors, BorderStroke borderStroke, PaddingValues paddingValues, Function2 function2, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        boolean z3;
        SegmentedButtonColors segmentedButtonColors2;
        BorderStroke borderStroke2;
        PaddingValues paddingValues2;
        Function2 function22;
        int i3;
        SegmentedButtonColors segmentedButtonColors3;
        PaddingValues paddingValues3;
        int i4;
        Modifier modifier3;
        Function2 function23;
        BorderStroke borderStroke3;
        boolean z4;
        boolean z5;
        long j;
        long j2;
        long j3;
        long j4;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1532041126);
        if ((i & 6) == 0) {
            i2 = (gapComposer.changed(singleChoiceSegmentedButtonScopeWrapper) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gapComposer.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gapComposer.changed(shape) ? 2048 : 1024;
        }
        int i5 = 221184 | i2;
        if ((1572864 & i) == 0) {
            i5 = 745472 | i2;
        }
        if ((12582912 & i) == 0) {
            i5 |= 4194304;
        }
        int i6 = 905969664 | i5;
        byte b = 1;
        if (gapComposer.shouldExecute(i6 & 1, (306783379 & i6) != 306783378)) {
            gapComposer.startDefaults();
            if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                SegmentedButtonDefaults segmentedButtonDefaults = SegmentedButtonDefaults.INSTANCE;
                ColorScheme colorScheme = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme;
                SegmentedButtonColors segmentedButtonColors4 = colorScheme.defaultSegmentedButtonColorsCached;
                if (segmentedButtonColors4 == null) {
                    long jM284fromToken_Htp75A = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 31);
                    long jM284fromToken_Htp75A2 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 14);
                    long jM284fromToken_Htp75A3 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 23);
                    long jM284fromToken_Htp75A4 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 17);
                    long jM284fromToken_Htp75A5 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 23);
                    long jM284fromToken_Htp75A6 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 31);
                    i3 = -33030145;
                    long jM284fromToken_Htp75A7 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 17);
                    long jColor = ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A7), Color.m484getGreenimpl(jM284fromToken_Htp75A7), Color.m482getBlueimpl(jM284fromToken_Htp75A7), 0.38f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A7));
                    long jM284fromToken_Htp75A8 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 23);
                    long jColor2 = ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A8), Color.m484getGreenimpl(jM284fromToken_Htp75A8), Color.m482getBlueimpl(jM284fromToken_Htp75A8), 0.12f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A8));
                    long jM284fromToken_Htp75A9 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 17);
                    long jColor3 = ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A9), Color.m484getGreenimpl(jM284fromToken_Htp75A9), Color.m482getBlueimpl(jM284fromToken_Htp75A9), 0.38f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A9));
                    long jM284fromToken_Htp75A10 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 23);
                    segmentedButtonColors3 = new SegmentedButtonColors(jM284fromToken_Htp75A, jM284fromToken_Htp75A2, jM284fromToken_Htp75A3, jM284fromToken_Htp75A4, jM284fromToken_Htp75A5, jM284fromToken_Htp75A6, jColor, jColor2, jColor3, ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A10), Color.m484getGreenimpl(jM284fromToken_Htp75A10), Color.m482getBlueimpl(jM284fromToken_Htp75A10), 0.12f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A10)));
                    colorScheme.defaultSegmentedButtonColorsCached = segmentedButtonColors3;
                } else {
                    i3 = -33030145;
                    segmentedButtonColors3 = segmentedButtonColors4;
                }
                BorderStroke borderStrokeM38BorderStrokecXLIe8U = ImageKt.m38BorderStrokecXLIe8U(z ? segmentedButtonColors3.activeBorderColor : !z ? segmentedButtonColors3.inactiveBorderColor : segmentedButtonColors3.disabledInactiveBorderColor, 1.0f);
                paddingValues3 = SegmentedButtonDefaults.ContentPadding;
                ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(-643804033, new SongMenuKt$$ExternalSyntheticLambda26(b, z), gapComposer);
                i4 = i6 & i3;
                modifier3 = Modifier.Companion.$$INSTANCE;
                function23 = composableLambdaImplRememberComposableLambda;
                borderStroke3 = borderStrokeM38BorderStrokecXLIe8U;
                z4 = true;
            } else {
                gapComposer.skipToGroupEnd();
                z4 = z2;
                segmentedButtonColors3 = segmentedButtonColors;
                borderStroke3 = borderStroke;
                paddingValues3 = paddingValues;
                function23 = function2;
                i4 = i6 & (-33030145);
                modifier3 = modifier;
            }
            gapComposer.endDefaults();
            gapComposer.startReplaceGroup(-1579573323);
            Object objRememberedValue = gapComposer.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy) {
                objRememberedValue = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer);
            }
            MutableInteractionSourceImpl mutableInteractionSourceImpl = (MutableInteractionSourceImpl) objRememberedValue;
            gapComposer.end(false);
            segmentedButtonColors3.getClass();
            if (z4 && z) {
                z5 = z4;
                j = segmentedButtonColors3.activeContainerColor;
            } else {
                z5 = z4;
                j = 0;
                if ((!z5 || z) && !z5 && z) {
                    j = segmentedButtonColors3.disabledActiveContainerColor;
                }
            }
            if (z5 && z) {
                j2 = j;
                j3 = segmentedButtonColors3.activeContentColor;
            } else {
                j2 = j;
                j3 = (!z5 || z) ? (z5 || !z) ? segmentedButtonColors3.disabledInactiveContentColor : segmentedButtonColors3.disabledActiveContentColor : segmentedButtonColors3.inactiveContentColor;
            }
            Object objRememberedValue2 = gapComposer.rememberedValue();
            if (objRememberedValue2 == neverEqualPolicy) {
                objRememberedValue2 = Fragment$5$$ExternalSyntheticOutline0.m(0, gapComposer);
            }
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = (ParcelableSnapshotMutableIntState) objRememberedValue2;
            boolean zChanged = gapComposer.changed(mutableInteractionSourceImpl);
            Object objRememberedValue3 = gapComposer.rememberedValue();
            if (zChanged || objRememberedValue3 == neverEqualPolicy) {
                j4 = j3;
                objRememberedValue3 = new SliderState.AnonymousClass2(mutableInteractionSourceImpl, parcelableSnapshotMutableIntState, null, (byte) 17);
                gapComposer.updateRememberedValue(objRememberedValue3);
            } else {
                j4 = j3;
            }
            Stack.LaunchedEffect(gapComposer, mutableInteractionSourceImpl, (Function2) objRememberedValue3);
            Modifier modifierLayout = RulerKt.layout(singleChoiceSegmentedButtonScopeWrapper.weight(modifier3, 1.0f, true), new SliderKt$$ExternalSyntheticLambda1((Object) parcelableSnapshotMutableIntState, z, (byte) 1));
            PaddingValuesImpl paddingValuesImpl = ButtonDefaults.ContentPadding;
            Modifier modifierM143defaultMinSizeVpY3zN4 = SizeKt.m143defaultMinSizeVpY3zN4(modifierLayout, ButtonDefaults.MinWidth, ButtonDefaults.m250getMinHeightD9Ej5fM());
            Object objRememberedValue4 = gapComposer.rememberedValue();
            if (objRememberedValue4 == neverEqualPolicy) {
                objRememberedValue4 = new TextKt$$ExternalSyntheticLambda0((byte) 3);
                gapComposer.updateRememberedValue(objRememberedValue4);
            }
            SegmentedButtonColors segmentedButtonColors5 = segmentedButtonColors3;
            boolean z6 = z5;
            SurfaceKt.m338Surfaced85dljk(z, function0, SemanticsModifierKt.semantics(modifierM143defaultMinSizeVpY3zN4, false, (Function1) objRememberedValue4), z6, shape, j2, j4, CropImageView.DEFAULT_ASPECT_RATIO, borderStroke3, mutableInteractionSourceImpl, Expect_jvmKt.rememberComposableLambda(-1208080836, new SegmentedButtonKt$$ExternalSyntheticLambda3(function23, composableLambdaImpl, paddingValues3), gapComposer), gapComposer, ((i4 >> 6) & 7168) | ((i4 >> 3) & 126) | (57344 & (i4 << 3)), 384);
            z3 = z6;
            borderStroke2 = borderStroke3;
            segmentedButtonColors2 = segmentedButtonColors5;
            function22 = function23;
            paddingValues2 = paddingValues3;
            modifier2 = modifier3;
        } else {
            gapComposer.skipToGroupEnd();
            modifier2 = modifier;
            z3 = z2;
            segmentedButtonColors2 = segmentedButtonColors;
            borderStroke2 = borderStroke;
            paddingValues2 = paddingValues;
            function22 = function2;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new SegmentedButtonKt$$ExternalSyntheticLambda4(singleChoiceSegmentedButtonScopeWrapper, z, function0, shape, modifier2, z3, segmentedButtonColors2, borderStroke2, paddingValues2, function22, composableLambdaImpl, i);
        }
    }

    public static final void SegmentedButtonContent(Function2 function2, ComposableLambdaImpl composableLambdaImpl, PaddingValues paddingValues, Composer composer, int i) {
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1069265073);
        int i2 = (gapComposer.changedInstance(function2) ? 4 : 2) | i | (gapComposer.changedInstance(composableLambdaImpl) ? 32 : 16) | (gapComposer.changed(paddingValues) ? 256 : 128);
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
            BiasAlignment biasAlignment = Alignment.Companion.Center;
            Modifier modifierPadding = OffsetKt.padding(Modifier.Companion.$$INSTANCE, paddingValues);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierPadding);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(LayoutNode.Constructor);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Stack.m390setimpl(gapComposer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Stack.m389reconcileimpl(gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            TextKt.ProvideTextStyle(CardKt.getValue(9, gapComposer), Expect_jvmKt.rememberComposableLambda(-1372614088, new MainActivity$$ExternalSyntheticLambda9((Object) function2, (Object) composableLambdaImpl, (Object) CardKt.m272valueyDoVZcs(1, gapComposer), (byte) 8), gapComposer), gapComposer, 48);
            gapComposer.end(true);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new SegmentedButtonKt$$ExternalSyntheticLambda3(function2, composableLambdaImpl, paddingValues, i);
        }
    }

    /* renamed from: SingleChoiceSegmentedButtonRow-uFdPcIQ, reason: not valid java name */
    public static final void m320SingleChoiceSegmentedButtonRowuFdPcIQ(Modifier modifier, float f, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i) {
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(2041406825);
        int i2 = i | 48;
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
            SegmentedButtonDefaults segmentedButtonDefaults = SegmentedButtonDefaults.INSTANCE;
            Modifier modifierWidth = OffsetKt.width(SizeKt.m144defaultMinSizeVpY3zN4$default(SemanticsModifierKt.semantics(modifier, false, new OffsetKt$$ExternalSyntheticLambda0((byte) 22)), CropImageView.DEFAULT_ASPECT_RATIO, 40.0f, 1), IntrinsicSize.Min);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(new Arrangement$SpacedAligned(-1.0f, true, new MarqueeSpacing$Companion$$ExternalSyntheticLambda0((byte) 5)), Alignment.Companion.CenterVertically, gapComposer, 48);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierWidth);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(LayoutNode.Constructor);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Stack.m390setimpl(gapComposer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Stack.m389reconcileimpl(gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            Object objRememberedValue = gapComposer.rememberedValue();
            if (objRememberedValue == Composer.Companion.Empty) {
                objRememberedValue = new SingleChoiceSegmentedButtonScopeWrapper();
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            composableLambdaImpl.invoke(objRememberedValue, (Object) gapComposer, (Object) 54);
            gapComposer.end(true);
            f = 1.0f;
        } else {
            gapComposer.skipToGroupEnd();
        }
        float f2 = f;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new TimePickerKt$$ExternalSyntheticLambda23(modifier, f2, composableLambdaImpl, i, (byte) 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0106  */
    /* renamed from: Snackbar-eQBnUkQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m321SnackbareQBnUkQ(final Modifier modifier, Function2 function2, Function2 function22, Shape shape, long j, long j2, long j3, long j4, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i, final int i2) {
        int i3;
        Function2 function23;
        int i4;
        Function2 function24;
        Shape shape2;
        long j5;
        long j6;
        int i5;
        int i6;
        final Function2 function25;
        final Function2 function26;
        final Shape shape3;
        final long j7;
        GapComposer gapComposer;
        final long j8;
        final long j9;
        final long j10;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        Function2 function27;
        Shape value;
        long value2;
        long value3;
        long value4;
        long value5;
        Shape shape4;
        long j11;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-1218779924);
        if ((i & 6) == 0) {
            i3 = (gapComposer2.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                function23 = function2;
                i3 |= gapComposer2.changedInstance(function23) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    function24 = function22;
                    i3 |= gapComposer2.changedInstance(function24) ? 256 : 128;
                }
                if ((i2 & 8) != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    i3 |= gapComposer2.changed(false) ? 2048 : 1024;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        shape2 = shape;
                        int i8 = gapComposer2.changed(shape2) ? 16384 : 8192;
                        i3 |= i8;
                    } else {
                        shape2 = shape;
                    }
                    i3 |= i8;
                } else {
                    shape2 = shape;
                }
                if ((196608 & i) == 0) {
                    j5 = j;
                    i3 |= ((i2 & 32) == 0 && gapComposer2.changed(j5)) ? 131072 : 65536;
                } else {
                    j5 = j;
                }
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        j6 = j2;
                        int i9 = gapComposer2.changed(j6) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                        i3 |= i9;
                    } else {
                        j6 = j2;
                    }
                    i3 |= i9;
                } else {
                    j6 = j2;
                }
                if ((i & 12582912) == 0) {
                    i6 = 12582912;
                    i5 = i3 | (((i2 & 128) == 0 && gapComposer2.changed(j3)) ? 8388608 : 4194304);
                } else {
                    i5 = i3;
                    i6 = 12582912;
                }
                if ((i & 100663296) == 0) {
                    i5 |= ((i2 & 256) == 0 && gapComposer2.changed(j4)) ? 67108864 : 33554432;
                }
                if ((805306368 & i) == 0) {
                    i5 |= gapComposer2.changedInstance(composableLambdaImpl) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
                }
                if (gapComposer2.shouldExecute(i5 & 1, (i5 & 306783379) != 306783378)) {
                    gapComposer2.startDefaults();
                    if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                        if (i7 != 0) {
                            function23 = null;
                        }
                        function27 = i4 == 0 ? function24 : null;
                        if ((i2 & 16) != 0) {
                            value = ShapesKt.getValue(4, gapComposer2);
                            i5 &= -57345;
                        } else {
                            value = shape2;
                        }
                        if ((i2 & 32) != 0) {
                            value2 = ColorSchemeKt.getValue(5, gapComposer2);
                            i5 &= -458753;
                        } else {
                            value2 = j5;
                        }
                        if ((i2 & 64) != 0) {
                            value3 = ColorSchemeKt.getValue(3, gapComposer2);
                            i5 &= -3670017;
                        } else {
                            value3 = j6;
                        }
                        if ((i2 & 128) != 0) {
                            value4 = ColorSchemeKt.getValue(4, gapComposer2);
                            i5 &= -29360129;
                        } else {
                            value4 = j3;
                        }
                        if ((i2 & 256) != 0) {
                            value5 = ColorSchemeKt.getValue(3, gapComposer2);
                            i5 &= -234881025;
                        } else {
                            value5 = j4;
                        }
                        shape4 = value;
                        j11 = value2;
                    } else {
                        gapComposer2.skipToGroupEnd();
                        if ((i2 & 16) != 0) {
                            i5 &= -57345;
                        }
                        if ((i2 & 32) != 0) {
                            i5 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            i5 &= -3670017;
                        }
                        if ((i2 & 128) != 0) {
                            i5 &= -29360129;
                        }
                        if ((i2 & 256) != 0) {
                            i5 &= -234881025;
                        }
                        value5 = j4;
                        function27 = function24;
                        shape4 = shape2;
                        value3 = j6;
                        j11 = j5;
                        value4 = j3;
                    }
                    gapComposer2.endDefaults();
                    final Function2 function28 = function27;
                    final Function2 function29 = function23;
                    final long j12 = value4;
                    final long j13 = value5;
                    int i10 = i5 >> 9;
                    int i11 = (i5 & 14) | i6 | (i10 & 112) | (i10 & 896) | (i10 & 7168);
                    long j14 = value3;
                    SurfaceKt.m337SurfaceT9BRK9s(modifier, shape4, j11, j14, CropImageView.DEFAULT_ASPECT_RATIO, 6.0f, null, Expect_jvmKt.rememberComposableLambda(-1343524879, new Function2() { // from class: androidx.compose.material3.SnackbarKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Composer composer2 = (Composer) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            GapComposer gapComposer3 = (GapComposer) composer2;
                            if (gapComposer3.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                                Stack.CompositionLocalProvider(TextKt.LocalTextStyle.defaultProvidedValue$runtime(CardKt.getValue(1, gapComposer3)), Expect_jvmKt.rememberComposableLambda(969655473, new SnackbarKt$$ExternalSyntheticLambda7(function29, composableLambdaImpl, function28, CardKt.getValue(9, gapComposer3), j12, j13), gapComposer3), gapComposer3, 56);
                            } else {
                                gapComposer3.skipToGroupEnd();
                            }
                            return Unit.INSTANCE;
                        }
                    }, gapComposer2), gapComposer2, i11, 80);
                    j7 = j14;
                    gapComposer = gapComposer2;
                    j9 = j12;
                    j10 = j13;
                    shape3 = shape4;
                    j8 = j11;
                    function25 = function29;
                    function26 = function28;
                } else {
                    gapComposer2.skipToGroupEnd();
                    function25 = function23;
                    function26 = function24;
                    shape3 = shape2;
                    j7 = j6;
                    gapComposer = gapComposer2;
                    j8 = j5;
                    j9 = j3;
                    j10 = j4;
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.SnackbarKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iUpdateChangedFlags = Stack.updateChangedFlags(i | 1);
                            ScrimKt.m321SnackbareQBnUkQ(modifier, function25, function26, shape3, j8, j7, j9, j10, composableLambdaImpl, (Composer) obj, iUpdateChangedFlags, i2);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 384;
            function24 = function22;
            if ((i2 & 8) != 0) {
            }
            if ((i & 24576) == 0) {
            }
            if ((196608 & i) == 0) {
            }
            if ((1572864 & i) == 0) {
            }
            if ((i & 12582912) == 0) {
            }
            if ((i & 100663296) == 0) {
            }
            if ((805306368 & i) == 0) {
            }
            if (gapComposer2.shouldExecute(i5 & 1, (i5 & 306783379) != 306783378)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        }
        function23 = function2;
        i4 = i2 & 4;
        if (i4 != 0) {
        }
        function24 = function22;
        if ((i2 & 8) != 0) {
        }
        if ((i & 24576) == 0) {
        }
        if ((196608 & i) == 0) {
        }
        if ((1572864 & i) == 0) {
        }
        if ((i & 12582912) == 0) {
        }
        if ((i & 100663296) == 0) {
        }
        if ((805306368 & i) == 0) {
        }
        if (gapComposer2.shouldExecute(i5 & 1, (i5 & 306783379) != 306783378)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }

    /* renamed from: Snackbar-sDKtq54, reason: not valid java name */
    public static final void m322SnackbarsDKtq54(final SnackbarHostState.SnackbarDataImpl snackbarDataImpl, Modifier modifier, Shape shape, long j, long j2, long j3, long j4, long j5, Composer composer, final int i) {
        int i2;
        GapComposer gapComposer;
        final Modifier modifier2;
        final Shape shape2;
        final long j6;
        final long j7;
        final long j8;
        final long j9;
        final long j10;
        long value;
        Modifier modifier3;
        long j11;
        long j12;
        long j13;
        long j14;
        Shape shape3;
        int i3;
        ComposableLambdaImpl composableLambdaImpl;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(274621471);
        if ((i & 6) == 0) {
            i2 = (gapComposer2.changed(snackbarDataImpl) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 432;
        if ((i & 3072) == 0) {
            i4 = i2 | 1456;
        }
        if ((i & 24576) == 0) {
            i4 |= 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= 65536;
        }
        if ((1572864 & i) == 0) {
            i4 |= 524288;
        }
        if ((12582912 & i) == 0) {
            i4 |= 4194304;
        }
        if ((100663296 & i) == 0) {
            i4 |= 33554432;
        }
        byte b = 0;
        if (gapComposer2.shouldExecute(i4 & 1, (38347923 & i4) != 38347922)) {
            gapComposer2.startDefaults();
            if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                Shape value2 = ShapesKt.getValue(4, gapComposer2);
                long value3 = ColorSchemeKt.getValue(5, gapComposer2);
                long value4 = ColorSchemeKt.getValue(3, gapComposer2);
                value = ColorSchemeKt.getValue(4, gapComposer2);
                long value5 = ColorSchemeKt.getValue(4, gapComposer2);
                long value6 = ColorSchemeKt.getValue(3, gapComposer2);
                int i5 = i4 & (-268434433);
                modifier3 = Modifier.Companion.$$INSTANCE;
                j11 = value3;
                j12 = value4;
                j13 = value5;
                j14 = value6;
                shape3 = value2;
                i3 = i5;
            } else {
                gapComposer2.skipToGroupEnd();
                i3 = i4 & (-268434433);
                modifier3 = modifier;
                shape3 = shape;
                j11 = j;
                j12 = j2;
                value = j3;
                j13 = j4;
                j14 = j5;
            }
            gapComposer2.endDefaults();
            String str = snackbarDataImpl.visuals.actionLabel;
            if (str != null) {
                gapComposer2.startReplaceGroup(-663827885);
                ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(-1378313599, new ButtonKt$$ExternalSyntheticLambda4(value, snackbarDataImpl, str, (byte) 4), gapComposer2);
                gapComposer2.end(false);
                composableLambdaImpl = composableLambdaImplRememberComposableLambda;
            } else {
                gapComposer2.startReplaceGroup(-663528921);
                gapComposer2.end(false);
                composableLambdaImpl = null;
            }
            snackbarDataImpl.visuals.getClass();
            gapComposer2.startReplaceGroup(-662527001);
            gapComposer2.end(false);
            gapComposer = gapComposer2;
            m321SnackbareQBnUkQ(OffsetKt.m135padding3ABfNKs(modifier3, 12.0f), composableLambdaImpl, null, shape3, j11, j12, j13, j14, Expect_jvmKt.rememberComposableLambda(-1266389126, new SnackbarKt$$ExternalSyntheticLambda1(snackbarDataImpl, b), gapComposer2), gapComposer, ((i3 << 3) & 7168) | 805306368, 0);
            modifier2 = modifier3;
            j8 = value;
            shape2 = shape3;
            j6 = j11;
            j7 = j12;
            j9 = j13;
            j10 = j14;
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
            modifier2 = modifier;
            shape2 = shape;
            j6 = j;
            j7 = j2;
            j8 = j3;
            j9 = j4;
            j10 = j5;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.SnackbarKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(i | 1);
                    ScrimKt.m322SnackbarsDKtq54(snackbarDataImpl, modifier2, shape2, j6, j7, j8, j9, j10, (Composer) obj, iUpdateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void SnackbarHost(SnackbarHostState snackbarHostState, Modifier modifier, Function3 function3, Composer composer, int i, int i2) {
        int i3;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1077081618);
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 = i | 48;
        } else {
            i3 = (gapComposer.changed(modifier) ? 32 : 16) | i;
        }
        int i5 = i3 | 384;
        if (gapComposer.shouldExecute(i5 & 1, (i5 & 147) != 146)) {
            if (i4 != 0) {
                modifier = Modifier.Companion.$$INSTANCE;
            }
            function3 = CardKt.f4lambda$1548712596;
            SnackbarHostState.SnackbarDataImpl snackbarDataImpl = (SnackbarHostState.SnackbarDataImpl) snackbarHostState.currentSnackbarData$delegate.getValue();
            AccessibilityManager accessibilityManager = (AccessibilityManager) gapComposer.consume(CompositionLocalsKt.LocalAccessibilityManager);
            boolean zChanged = gapComposer.changed(snackbarDataImpl) | gapComposer.changedInstance(accessibilityManager);
            Object objRememberedValue = gapComposer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                objRememberedValue = new SliderState.AnonymousClass2(snackbarDataImpl, accessibilityManager, null, (byte) 19);
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            Stack.LaunchedEffect(gapComposer, snackbarDataImpl, (Function2) objRememberedValue);
            FadeInFadeOutWithScale((SnackbarHostState.SnackbarDataImpl) snackbarHostState.currentSnackbarData$delegate.getValue(), modifier, gapComposer, i5 & 1008);
        } else {
            gapComposer.skipToGroupEnd();
        }
        Modifier modifier2 = modifier;
        Function3 function32 = function3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new SnackbarHostKt$$ExternalSyntheticLambda4(snackbarHostState, modifier2, function32, i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0, types: [androidx.compose.runtime.internal.ComposableLambdaImpl] */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.runtime.Composer, androidx.compose.runtime.GapComposer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.compose.runtime.internal.ComposableLambdaImpl] */
    public static final void SwipeToDismissBox(final SwipeToDismissBoxState swipeToDismissBoxState, final ComposableLambdaImpl composableLambdaImpl, Modifier modifier, boolean z, boolean z2, boolean z3, Function1 function1, ComposableLambdaImpl composableLambdaImpl2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final ComposableLambdaImpl composableLambdaImpl3;
        final boolean z4;
        final Function1 function12;
        GapComposer gapComposer;
        final Modifier modifier3;
        final boolean z5;
        final boolean z6;
        SnapFlingBehavior snapFlingBehaviorFlingBehavior;
        Function1 function13;
        NodeChain nodeChain = swipeToDismissBoxState.anchoredDraggableState;
        ?? r5 = (GapComposer) composer;
        r5.startRestartGroup(-741495334);
        int i4 = i | (r5.changedInstance(swipeToDismissBoxState) ? 4 : 2);
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
            modifier2 = modifier;
        } else {
            modifier2 = modifier;
            i3 = i4 | (r5.changed(modifier2) ? 256 : 128);
        }
        int i6 = i3 | 1797120;
        if (r5.shouldExecute(i6 & 1, (4793491 & i6) != 4793490)) {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifier4 = i5 != 0 ? companion : modifier2;
            Object objRememberedValue = r5.rememberedValue();
            Object obj = Composer.Companion.Empty;
            if (objRememberedValue == obj) {
                objRememberedValue = new TextKt$$ExternalSyntheticLambda0((byte) 6);
                r5.updateRememberedValue(objRememberedValue);
            }
            Function1 function14 = (Function1) objRememberedValue;
            boolean z7 = ((SwipeToDismissBoxValue) ((ParcelableSnapshotMutableState) nodeChain.outerCoordinator).getValue()) == SwipeToDismissBoxValue.Settled;
            if (swipeToDismissBoxState.positionalThreshold != null) {
                r5.startReplaceGroup(387580721);
                TweenSpec tweenSpec = AnchoredDraggableDefaults.SnapAnimationSpec;
                Function1 function15 = swipeToDismissBoxState.positionalThreshold;
                if (function15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("positionalThreshold");
                    throw null;
                }
                snapFlingBehaviorFlingBehavior = AnchoredDraggableDefaults.flingBehavior(nodeChain, function15, null, r5, AnchoredDraggableDefaults.$stable << 9, 4);
                r5.end(false);
            } else {
                r5.startReplaceGroup(-869697757);
                r5.end(false);
                snapFlingBehaviorFlingBehavior = null;
            }
            Orientation orientation = Orientation.Horizontal;
            Modifier modifierThen = modifier4.then(new AnchoredDraggableElement(nodeChain, orientation, z7, snapFlingBehaviorFlingBehavior));
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, true);
            Modifier modifier5 = modifier4;
            int iHashCode = Long.hashCode(r5.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = r5.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(r5, modifierThen);
            ComposeUiNode.Companion.getClass();
            r5.startReusableNode();
            boolean z8 = r5.inserting;
            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
            if (z8) {
                r5.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                r5.useNode();
            }
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = ComposeUiNode.Companion.SetMeasurePolicy;
            Stack.m390setimpl(r5, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda0);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Stack.m390setimpl(r5, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda02);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Stack.m390setimpl(r5, numValueOf, updater$$ExternalSyntheticLambda03);
            Stack.m389reconcileimpl(r5);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetModifier;
            Stack.m390setimpl(r5, modifierMaterializeModifier, updater$$ExternalSyntheticLambda04);
            Modifier modifierMatchParentSize = BoxScopeInstance.INSTANCE.matchParentSize();
            Arrangement$End$1 arrangement$End$1 = OffsetKt.Start;
            BiasAlignment.Vertical vertical = Alignment.Companion.Top;
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$End$1, vertical, r5, 0);
            int iHashCode2 = Long.hashCode(r5.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = r5.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(r5, modifierMatchParentSize);
            r5.startReusableNode();
            if (r5.inserting) {
                r5.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                r5.useNode();
            }
            Stack.m390setimpl(r5, rowMeasurePolicy, updater$$ExternalSyntheticLambda0);
            Stack.m390setimpl(r5, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, (GapComposer) r5, updater$$ExternalSyntheticLambda03, (GapComposer) r5);
            Stack.m390setimpl(r5, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            composableLambdaImpl.invoke(rowScopeInstance, r5, 54);
            r5.end(true);
            boolean zChangedInstance = r5.changedInstance(swipeToDismissBoxState);
            Object objRememberedValue2 = r5.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == obj) {
                objRememberedValue2 = new ComposerKt$$ExternalSyntheticLambda0((byte) 18, swipeToDismissBoxState);
                r5.updateRememberedValue(objRememberedValue2);
            }
            Modifier modifierDraggableAnchors = Icons$Filled.draggableAnchors(companion, nodeChain, orientation, (Function2) objRememberedValue2);
            RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement$End$1, vertical, r5, 0);
            int iHashCode3 = Long.hashCode(r5.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = r5.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(r5, modifierDraggableAnchors);
            r5.startReusableNode();
            if (r5.inserting) {
                r5.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                r5.useNode();
            }
            Stack.m390setimpl(r5, rowMeasurePolicy2, updater$$ExternalSyntheticLambda0);
            Stack.m390setimpl(r5, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, updater$$ExternalSyntheticLambda02);
            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode3, (GapComposer) r5, updater$$ExternalSyntheticLambda03, (GapComposer) r5);
            Stack.m390setimpl(r5, modifierMaterializeModifier3, updater$$ExternalSyntheticLambda04);
            ?? r8 = composableLambdaImpl2;
            r8.invoke(rowScopeInstance, r5, 54);
            r5.end(true);
            r5.end(true);
            SwipeToDismissBoxValue swipeToDismissBoxValue = (SwipeToDismissBoxValue) ((ParcelableSnapshotMutableState) nodeChain.outerCoordinator).getValue();
            boolean zChangedInstance2 = r5.changedInstance(swipeToDismissBoxState);
            Object objRememberedValue3 = r5.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == obj) {
                function13 = function14;
                objRememberedValue3 = new DownloadUtil.AnonymousClass2(swipeToDismissBoxState, function13, null, (byte) 3);
                r5.updateRememberedValue(objRememberedValue3);
            } else {
                function13 = function14;
            }
            Stack.LaunchedEffect(swipeToDismissBoxValue, function13, (Function2) objRememberedValue3, r5);
            modifier3 = modifier5;
            z4 = true;
            function12 = function13;
            z6 = true;
            gapComposer = r5;
            z5 = true;
            composableLambdaImpl3 = r8;
        } else {
            composableLambdaImpl3 = composableLambdaImpl2;
            r5.skipToGroupEnd();
            z4 = z;
            function12 = function1;
            gapComposer = r5;
            modifier3 = modifier2;
            z5 = z2;
            z6 = z3;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2(composableLambdaImpl, modifier3, z4, z5, z6, function12, composableLambdaImpl3, i, i2) { // from class: androidx.compose.material3.SwipeToDismissBoxKt$$ExternalSyntheticLambda2
                public final /* synthetic */ ComposableLambdaImpl f$1;
                public final /* synthetic */ Modifier f$2;
                public final /* synthetic */ boolean f$3;
                public final /* synthetic */ boolean f$4;
                public final /* synthetic */ boolean f$5;
                public final /* synthetic */ Function1 f$6;
                public final /* synthetic */ ComposableLambdaImpl f$7;
                public final /* synthetic */ byte f$9;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.f$9 = i2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(12582969);
                    ScrimKt.SwipeToDismissBox(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, (Composer) obj2, iUpdateChangedFlags, this.f$9);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TextField(final String str, final Function1 function1, final Modifier modifier, boolean z, TextStyle textStyle, Function2 function2, Function2 function22, VisualTransformation visualTransformation, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z2, int i, int i2, Shape shape, TextFieldColors textFieldColors, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        TextStyle textStyle2;
        final Function2 function23;
        int i7;
        Function2 function24;
        int i8;
        int i9;
        KeyboardOptions keyboardOptions2;
        int i10;
        int i11;
        KeyboardActions keyboardActions2;
        int i12;
        int i13;
        final boolean z3;
        final VisualTransformation visualTransformation2;
        final int i14;
        final Shape shape2;
        final Function2 function25;
        final TextStyle textStyle3;
        final KeyboardOptions keyboardOptions3;
        final KeyboardActions keyboardActions3;
        final boolean z4;
        final int i15;
        final TextFieldColors textFieldColors2;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        TextStyle textStyle4;
        final Function2 function26;
        final boolean z5;
        final Function2 function27;
        final Shape shape3;
        final VisualTransformation visualTransformation3;
        final KeyboardOptions keyboardOptions4;
        final KeyboardActions keyboardActions4;
        final boolean z6;
        final int i16;
        final int i17;
        final TextFieldColors textFieldColorsColors;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-154966360);
        if ((i3 & 6) == 0) {
            i6 = (gapComposer.changed(str) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 |= gapComposer.changedInstance(function1) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i6 |= gapComposer.changed(modifier) ? 256 : 128;
        }
        int i18 = i6 | 27648;
        if ((i3 & 196608) == 0) {
            if ((i5 & 32) == 0) {
                textStyle2 = textStyle;
                int i19 = gapComposer.changed(textStyle2) ? 131072 : 65536;
                i18 |= i19;
            } else {
                textStyle2 = textStyle;
            }
            i18 |= i19;
        } else {
            textStyle2 = textStyle;
        }
        int i20 = i5 & 64;
        int i21 = ByteChannelKt.CHANNEL_MAX_SIZE;
        if (i20 != 0) {
            i18 |= 1572864;
            function23 = function2;
        } else {
            function23 = function2;
            if ((i3 & 1572864) == 0) {
                i18 |= gapComposer.changedInstance(function23) ? 1048576 : 524288;
            }
        }
        int i22 = i5 & 128;
        if (i22 != 0) {
            i18 |= 12582912;
        } else {
            if ((i3 & 12582912) == 0) {
                i7 = 196608;
                function24 = function22;
                i18 |= gapComposer.changedInstance(function24) ? 8388608 : 4194304;
            }
            i8 = i18 | 905969664;
            int i23 = i4 | 28086;
            i9 = i5 & 32768;
            if (i9 != 0) {
                keyboardOptions2 = keyboardOptions;
                if ((i4 & i7) == 0) {
                    i10 = 131072;
                    i23 |= gapComposer.changed(keyboardOptions2) ? 131072 : 65536;
                }
                i11 = i5 & 65536;
                if (i11 != 0) {
                    i12 = i23 | 1572864;
                    keyboardActions2 = keyboardActions;
                } else {
                    keyboardActions2 = keyboardActions;
                    if (!gapComposer.changed(keyboardActions2)) {
                        i21 = 524288;
                    }
                    i12 = i23 | i21;
                }
                i13 = i5 & i10;
                if (i13 != 0) {
                    i12 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    i12 |= gapComposer.changed(z2) ? 8388608 : 4194304;
                }
                if (gapComposer.shouldExecute(i8 & 1, ((i8 & 306783379) == 306783378 && ((i12 | 838860800) & 306783379) == 306783378 && ((22 | (((i5 & 4194304) != 0 || !gapComposer.changed(textFieldColors)) ? (char) 128 : (char) 256)) & 147) == 146) ? false : true)) {
                    gapComposer.startDefaults();
                    if ((i3 & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                        textStyle4 = (i5 & 32) != 0 ? (TextStyle) gapComposer.consume(TextKt.LocalTextStyle) : textStyle2;
                        if (i20 != 0) {
                            function23 = null;
                        }
                        Function2 function28 = i22 == 0 ? function24 : null;
                        if (i9 != 0) {
                            keyboardOptions2 = KeyboardOptions.Default;
                        }
                        if (i11 != 0) {
                            keyboardActions2 = KeyboardActions.Default;
                        }
                        boolean z7 = i13 != 0 ? false : z2;
                        int i24 = z7 ? 1 : Integer.MAX_VALUE;
                        Shape value = ShapesKt.getValue(5, gapComposer);
                        int i25 = i5 & 4194304;
                        ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 = VisualTransformation.Companion.None;
                        if (i25 != 0) {
                            function26 = function28;
                            z5 = z7;
                            function27 = function23;
                            shape3 = value;
                            visualTransformation3 = viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
                            keyboardOptions4 = keyboardOptions2;
                            keyboardActions4 = keyboardActions2;
                            z6 = true;
                            i16 = 1;
                            i17 = i24;
                            textFieldColorsColors = TextFieldDefaults.colors(gapComposer);
                        } else {
                            function26 = function28;
                            z5 = z7;
                            function27 = function23;
                            shape3 = value;
                            visualTransformation3 = viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
                            keyboardOptions4 = keyboardOptions2;
                            keyboardActions4 = keyboardActions2;
                            z6 = true;
                            i16 = 1;
                            i17 = i24;
                            textFieldColorsColors = textFieldColors;
                        }
                    } else {
                        gapComposer.skipToGroupEnd();
                        visualTransformation3 = visualTransformation;
                        z5 = z2;
                        i16 = i2;
                        shape3 = shape;
                        textFieldColorsColors = textFieldColors;
                        function27 = function23;
                        function26 = function24;
                        textStyle4 = textStyle2;
                        keyboardOptions4 = keyboardOptions2;
                        keyboardActions4 = keyboardActions2;
                        z6 = z;
                        i17 = i;
                    }
                    gapComposer.endDefaults();
                    gapComposer.startReplaceGroup(488158419);
                    Object objRememberedValue = gapComposer.rememberedValue();
                    if (objRememberedValue == Composer.Companion.Empty) {
                        objRememberedValue = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer);
                    }
                    final MutableInteractionSourceImpl mutableInteractionSourceImpl = (MutableInteractionSourceImpl) objRememberedValue;
                    gapComposer.end(false);
                    gapComposer.startReplaceGroup(1401225826);
                    long jM752getColor0d7_KjU = textStyle4.m752getColor0d7_KjU();
                    if (jM752getColor0d7_KjU == 16) {
                        jM752getColor0d7_KjU = textFieldColorsColors.m346textColorXeAY9LY(z6, ((Boolean) DatabaseDao_Impl.AnonymousClass17.collectIsFocusedAsState(mutableInteractionSourceImpl, gapComposer, 0).getValue()).booleanValue());
                    }
                    long j = jM752getColor0d7_KjU;
                    gapComposer.end(false);
                    final TextStyle textStyleMerge = textStyle4.merge(new TextStyle(j, 0L, null, null, null, 0L, 0, 0L, null, null, 16777214));
                    Stack.CompositionLocalProvider(TextSelectionColorsKt.LocalTextSelectionColors.defaultProvidedValue$runtime(textFieldColorsColors.textSelectionColors), Expect_jvmKt.rememberComposableLambda(1459735400, new Function2() { // from class: androidx.compose.material3.TextFieldKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Composer composer2 = (Composer) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            GapComposer gapComposer2 = (GapComposer) composer2;
                            if (gapComposer2.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                                Icons$Filled.m373getString2EP1pXo(R.string.default_error_message, gapComposer2);
                                Modifier modifierM143defaultMinSizeVpY3zN4 = SizeKt.m143defaultMinSizeVpY3zN4(modifier, 280.0f, 56.0f);
                                final TextFieldColors textFieldColors3 = textFieldColorsColors;
                                SolidColor solidColor = new SolidColor(textFieldColors3.cursorColor);
                                final String str2 = str;
                                final boolean z8 = z6;
                                final boolean z9 = z5;
                                final VisualTransformation visualTransformation4 = visualTransformation3;
                                final MutableInteractionSourceImpl mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                                final Function2 function29 = function27;
                                final Function2 function210 = function26;
                                final Shape shape4 = shape3;
                                BasicTextKt.BasicTextField(str2, function1, modifierM143defaultMinSizeVpY3zN4, z8, false, textStyleMerge, keyboardOptions4, keyboardActions4, z9, i17, i16 ? 1 : 0, visualTransformation4, (Function1) null, mutableInteractionSourceImpl2, solidColor, Expect_jvmKt.rememberComposableLambda(1451491557, new Function3() { // from class: androidx.compose.material3.TextFieldKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                        Function2 function211 = (Function2) obj3;
                                        Composer composer3 = (Composer) obj4;
                                        int iIntValue2 = ((Integer) obj5).intValue();
                                        if ((iIntValue2 & 6) == 0) {
                                            iIntValue2 |= ((GapComposer) composer3).changedInstance(function211) ? 4 : 2;
                                        }
                                        GapComposer gapComposer3 = (GapComposer) composer3;
                                        if (gapComposer3.shouldExecute(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                            TextFieldDefaults.INSTANCE.DecorationBox(str2, function211, z8, z9, visualTransformation4, mutableInteractionSourceImpl2, function29, function210, shape4, textFieldColors3, null, null, gapComposer3, (iIntValue2 << 3) & 112);
                                        } else {
                                            gapComposer3.skipToGroupEnd();
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }, gapComposer2), (Composer) gapComposer2, 0);
                            } else {
                                gapComposer2.skipToGroupEnd();
                            }
                            return Unit.INSTANCE;
                        }
                    }, gapComposer), gapComposer, 56);
                    textStyle3 = textStyle4;
                    z3 = z6;
                    keyboardOptions3 = keyboardOptions4;
                    keyboardActions3 = keyboardActions4;
                    z4 = z5;
                    i14 = i17;
                    i15 = i16;
                    visualTransformation2 = visualTransformation3;
                    function23 = function27;
                    shape2 = shape3;
                    textFieldColors2 = textFieldColorsColors;
                    function25 = function26;
                } else {
                    gapComposer.skipToGroupEnd();
                    z3 = z;
                    visualTransformation2 = visualTransformation;
                    i14 = i;
                    shape2 = shape;
                    function25 = function24;
                    textStyle3 = textStyle2;
                    keyboardOptions3 = keyboardOptions2;
                    keyboardActions3 = keyboardActions2;
                    z4 = z2;
                    i15 = i2;
                    textFieldColors2 = textFieldColors;
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.TextFieldKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iUpdateChangedFlags = Stack.updateChangedFlags(i3 | 1);
                            int iUpdateChangedFlags2 = Stack.updateChangedFlags(i4);
                            String str2 = str;
                            Function1 function12 = function1;
                            Modifier modifier2 = modifier;
                            boolean z8 = z3;
                            TextStyle textStyle5 = textStyle3;
                            Function2 function29 = function23;
                            Function2 function210 = function25;
                            VisualTransformation visualTransformation4 = visualTransformation2;
                            KeyboardOptions keyboardOptions5 = keyboardOptions3;
                            KeyboardActions keyboardActions5 = keyboardActions3;
                            boolean z9 = z4;
                            int i26 = i14;
                            boolean z10 = i15;
                            Shape shape4 = shape2;
                            TextFieldColors textFieldColors3 = textFieldColors2;
                            int i27 = i5;
                            ScrimKt.TextField(str2, function12, modifier2, z8, textStyle5, function29, function210, visualTransformation4, keyboardOptions5, keyboardActions5, z9, i26, z10 ? 1 : 0, shape4, textFieldColors3, (Composer) obj, iUpdateChangedFlags, iUpdateChangedFlags2, i27);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            i23 = 224694 | i4;
            keyboardOptions2 = keyboardOptions;
            i10 = 131072;
            i11 = i5 & 65536;
            if (i11 != 0) {
            }
            i13 = i5 & i10;
            if (i13 != 0) {
            }
            if (gapComposer.shouldExecute(i8 & 1, ((i8 & 306783379) == 306783378 && ((i12 | 838860800) & 306783379) == 306783378 && ((22 | (((i5 & 4194304) != 0 || !gapComposer.changed(textFieldColors)) ? (char) 128 : (char) 256)) & 147) == 146) ? false : true)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        }
        i7 = 196608;
        function24 = function22;
        i8 = i18 | 905969664;
        int i232 = i4 | 28086;
        i9 = i5 & 32768;
        if (i9 != 0) {
        }
        i10 = 131072;
        i11 = i5 & 65536;
        if (i11 != 0) {
        }
        i13 = i5 & i10;
        if (i13 != 0) {
        }
        if (gapComposer.shouldExecute(i8 & 1, ((i8 & 306783379) == 306783378 && ((i12 | 838860800) & 306783379) == 306783378 && ((22 | (((i5 & 4194304) != 0 || !gapComposer.changed(textFieldColors)) ? (char) 128 : (char) 256)) & 147) == 146) ? false : true)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0450  */
    /* renamed from: ToggleButton-EwToSPQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m323ToggleButtonEwToSPQ(final boolean z, final Function1 function1, final Modifier modifier, float f, boolean z2, final ToggleButtonShapes toggleButtonShapes, final ToggleButtonColors toggleButtonColors, ToggleButtonElevation toggleButtonElevation, final PaddingValuesImpl paddingValuesImpl, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        GapComposer gapComposer;
        final float f2;
        final boolean z3;
        final ToggleButtonElevation toggleButtonElevation2;
        float f3;
        ToggleButtonElevation toggleButtonElevation3;
        int i5;
        boolean z4;
        long j;
        long j2;
        MutableState mutableState;
        long j3;
        float f4;
        MutableInteractionSourceImpl mutableInteractionSourceImpl;
        ToggleButtonElevation toggleButtonElevation4;
        AnimationState animationState;
        boolean z5;
        AnimateAsState animateAsStateM18animateDpAsStateAjpBEmI;
        BorderStroke borderStroke;
        float f5;
        final float f6;
        boolean z6;
        TextStyle textStyle;
        Object objRememberedValue;
        MutableInteractionSourceImpl mutableInteractionSourceImpl2;
        Shape shape = toggleButtonShapes.shape;
        Shape shape2 = toggleButtonShapes.checkedShape;
        Shape shape3 = toggleButtonShapes.pressedShape;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(465053648);
        if ((i & 6) == 0) {
            i3 = (gapComposer2.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gapComposer2.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gapComposer2.changed(modifier) ? 256 : 128;
        }
        int i6 = i3 | 224256;
        if ((1572864 & i) == 0) {
            i6 |= gapComposer2.changed(toggleButtonShapes) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i6 |= gapComposer2.changed(toggleButtonColors) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i6 |= 33554432;
        }
        int i7 = i6 | 805306368;
        if ((i2 & 6) == 0) {
            i4 = (gapComposer2.changed(paddingValuesImpl) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i8 = i4 | 48;
        if ((i2 & 384) == 0) {
            i8 |= gapComposer2.changedInstance(composableLambdaImpl) ? 256 : 128;
        }
        if (gapComposer2.shouldExecute(i7 & 1, ((i7 & 306783379) == 306783378 && (i8 & 147) == 146) ? false : true)) {
            gapComposer2.startDefaults();
            if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                f3 = ToggleButtonDefaults.size;
                toggleButtonElevation3 = new ToggleButtonElevation();
                i5 = i7 & (-234881025);
                z4 = true;
            } else {
                gapComposer2.skipToGroupEnd();
                z4 = z2;
                toggleButtonElevation3 = toggleButtonElevation;
                i5 = i7 & (-234881025);
                f3 = f;
            }
            gapComposer2.endDefaults();
            gapComposer2.startReplaceGroup(-1150462613);
            Object objRememberedValue2 = gapComposer2.rememberedValue();
            int i9 = i5;
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (objRememberedValue2 == neverEqualPolicy) {
                objRememberedValue2 = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer2);
            }
            MutableInteractionSourceImpl mutableInteractionSourceImpl3 = (MutableInteractionSourceImpl) objRememberedValue2;
            gapComposer2.end(false);
            FiniteAnimationSpec finiteAnimationSpecM272valueyDoVZcs = CardKt.m272valueyDoVZcs(1, gapComposer2);
            MutableState mutableStateCollectIsPressedAsState = coil3.size.SizeKt.collectIsPressedAsState(mutableInteractionSourceImpl3, gapComposer2, 0);
            long j4 = (z4 && z) ? toggleButtonColors.checkedContainerColor : (!z4 || z) ? toggleButtonColors.disabledContainerColor : toggleButtonColors.containerColor;
            if (z4 && z) {
                j = j4;
                j2 = toggleButtonColors.checkedContentColor;
            } else {
                j = j4;
                j2 = (!z4 || z) ? toggleButtonColors.disabledContentColor : toggleButtonColors.contentColor;
            }
            if (toggleButtonElevation3 == null) {
                gapComposer2.startReplaceGroup(-1150047834);
                gapComposer2.end(false);
                f4 = f3;
                mutableInteractionSourceImpl = mutableInteractionSourceImpl3;
                mutableState = mutableStateCollectIsPressedAsState;
                j3 = j2;
                animationState = null;
                toggleButtonElevation4 = toggleButtonElevation3;
            } else {
                gapComposer2.startReplaceGroup(239996347);
                int i10 = i9 >> 12;
                Object objRememberedValue3 = gapComposer2.rememberedValue();
                if (objRememberedValue3 == neverEqualPolicy) {
                    objRememberedValue3 = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2);
                }
                SnapshotStateList snapshotStateList = (SnapshotStateList) objRememberedValue3;
                boolean zChanged = gapComposer2.changed(mutableInteractionSourceImpl3);
                Object objRememberedValue4 = gapComposer2.rememberedValue();
                if (zChanged || objRememberedValue4 == neverEqualPolicy) {
                    mutableState = mutableStateCollectIsPressedAsState;
                    j3 = j2;
                    objRememberedValue4 = new CardElevation$animateElevation$1$1(mutableInteractionSourceImpl3, snapshotStateList, null, (byte) 4);
                    gapComposer2.updateRememberedValue(objRememberedValue4);
                } else {
                    mutableState = mutableStateCollectIsPressedAsState;
                    j3 = j2;
                }
                Stack.LaunchedEffect(gapComposer2, mutableInteractionSourceImpl3, (Function2) objRememberedValue4);
                Interaction interaction = (Interaction) CollectionsKt.lastOrNull(snapshotStateList);
                float f7 = CropImageView.DEFAULT_ASPECT_RATIO;
                if (z4 && !(interaction instanceof PressInteraction.Press) && (interaction instanceof HoverInteraction$Enter)) {
                    f7 = 1.0f;
                }
                Object objRememberedValue5 = gapComposer2.rememberedValue();
                if (objRememberedValue5 == neverEqualPolicy) {
                    f4 = f3;
                    mutableInteractionSourceImpl = mutableInteractionSourceImpl3;
                    objRememberedValue5 = new Animatable(new Dp(f7), ArcSplineKt.DpToVector, (Object) null, 12);
                    gapComposer2.updateRememberedValue(objRememberedValue5);
                } else {
                    f4 = f3;
                    mutableInteractionSourceImpl = mutableInteractionSourceImpl3;
                }
                Animatable animatable = (Animatable) objRememberedValue5;
                Dp dp = new Dp(f7);
                boolean zChangedInstance = gapComposer2.changedInstance(animatable) | gapComposer2.changed(f7) | (((i10 & 14) ^ 6) > 4 && gapComposer2.changed(z4)) | gapComposer2.changed(toggleButtonElevation3) | gapComposer2.changedInstance(interaction);
                Object objRememberedValue6 = gapComposer2.rememberedValue();
                if (zChangedInstance || objRememberedValue6 == neverEqualPolicy) {
                    ToggleButtonElevation toggleButtonElevation5 = toggleButtonElevation3;
                    objRememberedValue6 = new CardElevation$animateElevation$2$1(animatable, f7, z4, toggleButtonElevation5, interaction, null, (byte) 2);
                    toggleButtonElevation4 = toggleButtonElevation5;
                    gapComposer2.updateRememberedValue(objRememberedValue6);
                } else {
                    toggleButtonElevation4 = toggleButtonElevation3;
                }
                Stack.LaunchedEffect(gapComposer2, dp, (Function2) objRememberedValue6);
                animationState = animatable.internalState;
                gapComposer2.end(false);
            }
            float f8 = animationState != null ? ((Dp) animationState.value$delegate.getValue()).value : 0.0f;
            boolean zBooleanValue = ((Boolean) mutableState.getValue()).booleanValue();
            gapComposer2.startReplaceGroup(-585100128);
            Shape shapeRememberAnimatedShape = zBooleanValue ? shape3 : z ? shape2 : shape;
            if ((shape instanceof RoundedCornerShape) && (shape3 instanceof RoundedCornerShape) && (shape2 instanceof RoundedCornerShape)) {
                gapComposer2.startReplaceGroup(-1740235478);
                gapComposer2.startMovableGroup(359505585, toggleButtonShapes);
                shapeRememberAnimatedShape.getClass();
                z5 = false;
                shapeRememberAnimatedShape = Icons$Filled.rememberAnimatedShape((RoundedCornerShape) shapeRememberAnimatedShape, finiteAnimationSpecM272valueyDoVZcs, gapComposer2, 0);
            } else if ((shape instanceof RoundedCornerShape) && (shape3 instanceof RoundedCornerShape) && (shape2 instanceof RoundedCornerShape)) {
                gapComposer2.startReplaceGroup(-1740097652);
                gapComposer2.startMovableGroup(359510031, toggleButtonShapes);
                shapeRememberAnimatedShape.getClass();
                z5 = false;
                shapeRememberAnimatedShape = Icons$Filled.rememberAnimatedShape((RoundedCornerShape) shapeRememberAnimatedShape, finiteAnimationSpecM272valueyDoVZcs, gapComposer2, 0);
            } else {
                gapComposer2.startReplaceGroup(-1740015006);
                gapComposer2.end(false);
                gapComposer2.end(false);
                Shape shape4 = shapeRememberAnimatedShape;
                gapComposer2.startReplaceGroup(909402813);
                animateAsStateM18animateDpAsStateAjpBEmI = AnimateAsStateKt.m18animateDpAsStateAjpBEmI(CropImageView.DEFAULT_ASPECT_RATIO, CardKt.m272valueyDoVZcs(1, gapComposer2), null, gapComposer2, 0, 12);
                AnimateAsState animateAsStateM17animateColorAsStateeuL9pac = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(0L, CardKt.m272valueyDoVZcs(3, gapComposer2), null, gapComposer2, 0, 12);
                if (Dp.m795compareTo0680j_4(((Dp) animateAsStateM18animateDpAsStateAjpBEmI.getValue()).value, CropImageView.DEFAULT_ASPECT_RATIO) > 0) {
                    gapComposer2.end(false);
                    borderStroke = null;
                } else {
                    boolean zChanged2 = gapComposer2.changed(((Dp) animateAsStateM18animateDpAsStateAjpBEmI.getValue()).value) | gapComposer2.changed(((Color) animateAsStateM17animateColorAsStateeuL9pac.getValue()).value) | gapComposer2.changed((Object) null);
                    Object objRememberedValue7 = gapComposer2.rememberedValue();
                    if (zChanged2 || objRememberedValue7 == neverEqualPolicy) {
                        objRememberedValue7 = new BorderStroke(((Dp) animateAsStateM18animateDpAsStateAjpBEmI.getValue()).value, new SolidColor(((Color) animateAsStateM17animateColorAsStateeuL9pac.getValue()).value));
                        gapComposer2.updateRememberedValue(objRememberedValue7);
                    }
                    borderStroke = (BorderStroke) objRememberedValue7;
                    gapComposer2.end(false);
                }
                PaddingValuesImpl paddingValuesImpl2 = ButtonDefaults.ContentPadding;
                float fM250getMinHeightD9Ej5fM = ButtonDefaults.m250getMinHeightD9Ej5fM();
                f5 = ButtonDefaults.MediumContainerHeight;
                float f9 = ButtonDefaults.LargeContainerHeight;
                float f10 = ButtonDefaults.ExtraLargeContainerHeight;
                f6 = f4;
                final float f11 = Dp.m795compareTo0680j_4(f6, fM250getMinHeightD9Ej5fM) >= 0 ? ButtonDefaults.ExtraSmallIconSize : Dp.m795compareTo0680j_4(f6, f5) < 0 ? ButtonDefaults.SmallIconSize : Dp.m795compareTo0680j_4(f6, f9) < 0 ? ButtonDefaults.MediumIconSize : Dp.m795compareTo0680j_4(f6, f10) < 0 ? ButtonDefaults.LargeIconSize : ButtonDefaults.ExtraLargeIconSize;
                final float f12 = Dp.m795compareTo0680j_4(f6, ButtonDefaults.m250getMinHeightD9Ej5fM()) >= 0 ? ButtonDefaults.ExtraSmallIconSpacing : Dp.m795compareTo0680j_4(f6, f5) < 0 ? ButtonDefaults.IconSpacing : Dp.m795compareTo0680j_4(f6, f9) < 0 ? ButtonDefaults.MediumIconSpacing : Dp.m795compareTo0680j_4(f6, f10) < 0 ? ButtonDefaults.LargeIconSpacing : ButtonDefaults.ExtraLargeIconSpacing;
                if (Dp.m795compareTo0680j_4(f6, f5) >= 0) {
                    gapComposer2.startReplaceGroup(-623485538);
                    textStyle = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).typography.labelLarge;
                    z6 = false;
                    gapComposer2.end(false);
                } else {
                    z6 = false;
                    if (Dp.m795compareTo0680j_4(f6, f9) < 0) {
                        gapComposer2.startReplaceGroup(-623483041);
                        textStyle = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).typography.titleMedium;
                        gapComposer2.end(false);
                    } else if (Dp.m795compareTo0680j_4(f6, f10) < 0) {
                        gapComposer2.startReplaceGroup(-623480479);
                        textStyle = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).typography.headlineSmall;
                        gapComposer2.end(false);
                    } else {
                        gapComposer2.startReplaceGroup(-623478591);
                        textStyle = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).typography.headlineLarge;
                        gapComposer2.end(false);
                    }
                }
                final TextStyle textStyle2 = textStyle;
                objRememberedValue = gapComposer2.rememberedValue();
                if (objRememberedValue == neverEqualPolicy) {
                    objRememberedValue = new TextKt$$ExternalSyntheticLambda0((byte) 12);
                    gapComposer2.updateRememberedValue(objRememberedValue);
                }
                Modifier modifierSemantics = SemanticsModifierKt.semantics(modifier, z6, (Function1) objRememberedValue);
                final long j5 = j3;
                ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(-1060133766, new Function2() { // from class: androidx.compose.material3.ToggleButtonKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Composer composer2 = (Composer) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        GapComposer gapComposer3 = (GapComposer) composer2;
                        if (gapComposer3.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                            Icons$Filled.m370ProvideContentColorTextStyle3JVO9M(j5, textStyle2, Expect_jvmKt.rememberComposableLambda(2064547490, new AlertDialogKt$$ExternalSyntheticLambda11(f6, paddingValuesImpl, f11, f12, composableLambdaImpl), gapComposer3), gapComposer3, 384);
                        } else {
                            gapComposer3.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    }
                }, gapComposer2);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = SurfaceKt.LocalAbsoluteTonalElevation;
                if (mutableInteractionSourceImpl != null) {
                    gapComposer2.startReplaceGroup(643383721);
                    Object objRememberedValue8 = gapComposer2.rememberedValue();
                    if (objRememberedValue8 == neverEqualPolicy) {
                        objRememberedValue8 = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer2);
                    }
                    mutableInteractionSourceImpl2 = (MutableInteractionSourceImpl) objRememberedValue8;
                    gapComposer2.end(false);
                } else {
                    gapComposer2.startReplaceGroup(-533435666);
                    gapComposer2.end(false);
                    mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                }
                StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = SurfaceKt.LocalAbsoluteTonalElevation;
                float f13 = ((Dp) gapComposer2.consume(staticProvidableCompositionLocal2)).value + CropImageView.DEFAULT_ASPECT_RATIO + CropImageView.DEFAULT_ASPECT_RATIO;
                ToggleButtonElevation toggleButtonElevation6 = toggleButtonElevation4;
                gapComposer = gapComposer2;
                Stack.CompositionLocalProvider(new ProvidedValue[]{Fragment$5$$ExternalSyntheticOutline0.m(j5, ContentColorKt.LocalContentColor), staticProvidableCompositionLocal2.defaultProvidedValue$runtime(new Dp(f13))}, Expect_jvmKt.rememberComposableLambda(-1839065134, new SurfaceKt$$ExternalSyntheticLambda0(modifierSemantics, mutableInteractionSourceImpl2, shape4, j, f13, borderStroke, z, z4, function1, f8, composableLambdaImplRememberComposableLambda, (byte) 1), gapComposer), gapComposer, 56);
                toggleButtonElevation2 = toggleButtonElevation6;
                z3 = z4;
                f2 = f6;
            }
            Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, z5, z5, z5);
            Shape shape42 = shapeRememberAnimatedShape;
            gapComposer2.startReplaceGroup(909402813);
            animateAsStateM18animateDpAsStateAjpBEmI = AnimateAsStateKt.m18animateDpAsStateAjpBEmI(CropImageView.DEFAULT_ASPECT_RATIO, CardKt.m272valueyDoVZcs(1, gapComposer2), null, gapComposer2, 0, 12);
            AnimateAsState animateAsStateM17animateColorAsStateeuL9pac2 = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(0L, CardKt.m272valueyDoVZcs(3, gapComposer2), null, gapComposer2, 0, 12);
            if (Dp.m795compareTo0680j_4(((Dp) animateAsStateM18animateDpAsStateAjpBEmI.getValue()).value, CropImageView.DEFAULT_ASPECT_RATIO) > 0) {
            }
            PaddingValuesImpl paddingValuesImpl22 = ButtonDefaults.ContentPadding;
            float fM250getMinHeightD9Ej5fM2 = ButtonDefaults.m250getMinHeightD9Ej5fM();
            f5 = ButtonDefaults.MediumContainerHeight;
            float f92 = ButtonDefaults.LargeContainerHeight;
            float f102 = ButtonDefaults.ExtraLargeContainerHeight;
            f6 = f4;
            final float f112 = Dp.m795compareTo0680j_4(f6, fM250getMinHeightD9Ej5fM2) >= 0 ? ButtonDefaults.ExtraSmallIconSize : Dp.m795compareTo0680j_4(f6, f5) < 0 ? ButtonDefaults.SmallIconSize : Dp.m795compareTo0680j_4(f6, f92) < 0 ? ButtonDefaults.MediumIconSize : Dp.m795compareTo0680j_4(f6, f102) < 0 ? ButtonDefaults.LargeIconSize : ButtonDefaults.ExtraLargeIconSize;
            final float f122 = Dp.m795compareTo0680j_4(f6, ButtonDefaults.m250getMinHeightD9Ej5fM()) >= 0 ? ButtonDefaults.ExtraSmallIconSpacing : Dp.m795compareTo0680j_4(f6, f5) < 0 ? ButtonDefaults.IconSpacing : Dp.m795compareTo0680j_4(f6, f92) < 0 ? ButtonDefaults.MediumIconSpacing : Dp.m795compareTo0680j_4(f6, f102) < 0 ? ButtonDefaults.LargeIconSpacing : ButtonDefaults.ExtraLargeIconSpacing;
            if (Dp.m795compareTo0680j_4(f6, f5) >= 0) {
            }
            final TextStyle textStyle22 = textStyle;
            objRememberedValue = gapComposer2.rememberedValue();
            if (objRememberedValue == neverEqualPolicy) {
            }
            Modifier modifierSemantics2 = SemanticsModifierKt.semantics(modifier, z6, (Function1) objRememberedValue);
            final long j52 = j3;
            ComposableLambdaImpl composableLambdaImplRememberComposableLambda2 = Expect_jvmKt.rememberComposableLambda(-1060133766, new Function2() { // from class: androidx.compose.material3.ToggleButtonKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Composer composer2 = (Composer) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    GapComposer gapComposer3 = (GapComposer) composer2;
                    if (gapComposer3.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                        Icons$Filled.m370ProvideContentColorTextStyle3JVO9M(j52, textStyle22, Expect_jvmKt.rememberComposableLambda(2064547490, new AlertDialogKt$$ExternalSyntheticLambda11(f6, paddingValuesImpl, f112, f122, composableLambdaImpl), gapComposer3), gapComposer3, 384);
                    } else {
                        gapComposer3.skipToGroupEnd();
                    }
                    return Unit.INSTANCE;
                }
            }, gapComposer2);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = SurfaceKt.LocalAbsoluteTonalElevation;
            if (mutableInteractionSourceImpl != null) {
            }
            StaticProvidableCompositionLocal staticProvidableCompositionLocal22 = SurfaceKt.LocalAbsoluteTonalElevation;
            float f132 = ((Dp) gapComposer2.consume(staticProvidableCompositionLocal22)).value + CropImageView.DEFAULT_ASPECT_RATIO + CropImageView.DEFAULT_ASPECT_RATIO;
            ToggleButtonElevation toggleButtonElevation62 = toggleButtonElevation4;
            gapComposer = gapComposer2;
            Stack.CompositionLocalProvider(new ProvidedValue[]{Fragment$5$$ExternalSyntheticOutline0.m(j52, ContentColorKt.LocalContentColor), staticProvidableCompositionLocal22.defaultProvidedValue$runtime(new Dp(f132))}, Expect_jvmKt.rememberComposableLambda(-1839065134, new SurfaceKt$$ExternalSyntheticLambda0(modifierSemantics2, mutableInteractionSourceImpl2, shape42, j, f132, borderStroke, z, z4, function1, f8, composableLambdaImplRememberComposableLambda2, (byte) 1), gapComposer), gapComposer, 56);
            toggleButtonElevation2 = toggleButtonElevation62;
            z3 = z4;
            f2 = f6;
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
            f2 = f;
            z3 = z2;
            toggleButtonElevation2 = toggleButtonElevation;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.ToggleButtonKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ScrimKt.m323ToggleButtonEwToSPQ(z, function1, modifier, f2, z3, toggleButtonShapes, toggleButtonColors, toggleButtonElevation2, paddingValuesImpl, composableLambdaImpl, (Composer) obj, Stack.updateChangedFlags(i | 1), Stack.updateChangedFlags(i2));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* renamed from: colors-V1nXRL4, reason: not valid java name */
    public static SwitchColors m324colorsV1nXRL4(long j, long j2, long j3, GapComposer gapComposer) {
        long value = ColorSchemeKt.getValue(10, gapComposer);
        long value2 = ColorSchemeKt.getValue(38, gapComposer);
        long value3 = ColorSchemeKt.getValue(23, gapComposer);
        long value4 = ColorSchemeKt.getValue(38, gapComposer);
        long value5 = ColorSchemeKt.getValue(34, gapComposer);
        long jColor = ColorKt.Color(Color.m485getRedimpl(value5), Color.m484getGreenimpl(value5), Color.m482getBlueimpl(value5), 1.0f, Color.m483getColorSpaceimpl(value5));
        StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
        long jM489compositeOverOWjLjI = ColorKt.m489compositeOverOWjLjI(jColor, ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.surface);
        long value6 = ColorSchemeKt.getValue(17, gapComposer);
        long jM489compositeOverOWjLjI2 = ColorKt.m489compositeOverOWjLjI(ColorKt.Color(Color.m485getRedimpl(value6), Color.m484getGreenimpl(value6), Color.m482getBlueimpl(value6), 0.12f, Color.m483getColorSpaceimpl(value6)), ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.surface);
        long value7 = ColorSchemeKt.getValue(17, gapComposer);
        long jM489compositeOverOWjLjI3 = ColorKt.m489compositeOverOWjLjI(ColorKt.Color(Color.m485getRedimpl(value7), Color.m484getGreenimpl(value7), Color.m482getBlueimpl(value7), 0.38f, Color.m483getColorSpaceimpl(value7)), ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.surface);
        long value8 = ColorSchemeKt.getValue(17, gapComposer);
        long jM489compositeOverOWjLjI4 = ColorKt.m489compositeOverOWjLjI(ColorKt.Color(Color.m485getRedimpl(value8), Color.m484getGreenimpl(value8), Color.m482getBlueimpl(value8), 0.38f, Color.m483getColorSpaceimpl(value8)), ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.surface);
        long value9 = ColorSchemeKt.getValue(38, gapComposer);
        long jM489compositeOverOWjLjI5 = ColorKt.m489compositeOverOWjLjI(ColorKt.Color(Color.m485getRedimpl(value9), Color.m484getGreenimpl(value9), Color.m482getBlueimpl(value9), 0.12f, Color.m483getColorSpaceimpl(value9)), ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.surface);
        long value10 = ColorSchemeKt.getValue(17, gapComposer);
        long jM489compositeOverOWjLjI6 = ColorKt.m489compositeOverOWjLjI(ColorKt.Color(Color.m485getRedimpl(value10), Color.m484getGreenimpl(value10), Color.m482getBlueimpl(value10), 0.12f, Color.m483getColorSpaceimpl(value10)), ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.surface);
        long value11 = ColorSchemeKt.getValue(38, gapComposer);
        return new SwitchColors(j, j2, value, j3, value2, value3, value4, jM489compositeOverOWjLjI, jM489compositeOverOWjLjI2, jM489compositeOverOWjLjI3, jM489compositeOverOWjLjI4, jM489compositeOverOWjLjI5, jM489compositeOverOWjLjI6, ColorKt.m489compositeOverOWjLjI(ColorKt.Color(Color.m485getRedimpl(value11), Color.m484getGreenimpl(value11), Color.m482getBlueimpl(value11), 0.38f, Color.m483getColorSpaceimpl(value11)), ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).colorScheme.surface));
    }

    public static final int defaultTimePickerLayoutType(Composer composer) {
        Configuration configuration = (Configuration) ((GapComposer) composer).consume(AndroidCompositionLocals_androidKt.LocalConfiguration);
        return configuration.screenHeightDp < configuration.screenWidthDp ? 0 : 1;
    }

    public static final SwipeToDismissBoxState rememberSwipeToDismissBoxState(Function1 function1, GapComposer gapComposer) {
        Object[] objArr = new Object[0];
        CallbackWrapper callbackWrapper = new CallbackWrapper(new ScrollState$$ExternalSyntheticLambda3((byte) 19), new CodecsKt$$ExternalSyntheticLambda0(function1, (byte) 9), (byte) 7);
        boolean zChanged = gapComposer.changed(SwipeToDismissBoxValue.Settled.ordinal());
        Object objRememberedValue = gapComposer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.Empty) {
            objRememberedValue = new ParserDslKt$$ExternalSyntheticLambda0(function1);
            gapComposer.updateRememberedValue(objRememberedValue);
        }
        return (SwipeToDismissBoxState) SaverKt.m393rememberSaveable(objArr, (Saver) callbackWrapper, (Function0) objRememberedValue, (Composer) gapComposer, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TextField(final TextFieldValue textFieldValue, final Function1 function1, final Modifier modifier, boolean z, TextStyle textStyle, final Function2 function2, VisualTransformation visualTransformation, final KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, final boolean z2, int i, int i2, Shape shape, final TextFieldColors textFieldColors, Composer composer, final int i3, final int i4, final int i5) {
        final Function1 function12;
        TextStyle textStyle2;
        int i6;
        int i7;
        int i8;
        KeyboardActions keyboardActions2;
        int i9;
        int i10;
        int i11;
        GapComposer gapComposer;
        final boolean z3;
        final VisualTransformation visualTransformation2;
        final int i12;
        final TextStyle textStyle3;
        final KeyboardActions keyboardActions3;
        final int i13;
        final Shape shape2;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        final KeyboardActions keyboardActions4;
        final Shape value;
        final VisualTransformation visualTransformation3;
        final int i14;
        TextStyle textStyle4;
        final int i15;
        boolean z4;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-1126989771);
        int i16 = i3 | (gapComposer2.changed(textFieldValue) ? 4 : 2);
        if ((i3 & 48) == 0) {
            function12 = function1;
            i16 |= gapComposer2.changedInstance(function12) ? 32 : 16;
        } else {
            function12 = function1;
        }
        int i17 = i16 | (gapComposer2.changed(modifier) ? 256 : 128) | 27648;
        if ((i5 & 32) == 0) {
            textStyle2 = textStyle;
            if (gapComposer2.changed(textStyle2)) {
                i6 = 131072;
            }
            int i18 = i17 | i6 | 1572864;
            if ((i3 & 12582912) == 0) {
                i18 |= gapComposer2.changedInstance(function2) ? 8388608 : 4194304;
            }
            i7 = i18 | 905969664;
            int i19 = i4 | 28086;
            if ((i4 & 196608) == 0) {
                i19 |= gapComposer2.changed(keyboardOptions) ? 131072 : 65536;
            }
            i8 = i5 & 65536;
            if (i8 == 0) {
                i9 = i19 | 1572864;
                keyboardActions2 = keyboardActions;
            } else {
                keyboardActions2 = keyboardActions;
                i9 = i19 | (gapComposer2.changed(keyboardActions2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
            }
            if ((i4 & 12582912) == 0) {
                i9 |= gapComposer2.changed(z2) ? 8388608 : 4194304;
            }
            if ((i5 & 262144) != 0) {
                i10 = i;
                i11 = gapComposer2.changed(i10) ? 67108864 : 33554432;
                if (gapComposer2.shouldExecute(i7 & 1, ((i7 & 306783379) == 306783378 && (((i9 | i11) | 805306368) & 306783379) == 306783378 && ((22 | (gapComposer2.changed(textFieldColors) ? (char) 256 : (char) 128)) & 147) == 146) ? false : true)) {
                    gapComposer2.startDefaults();
                    if ((i3 & 1) != 0 && !gapComposer2.getDefaultsInvalid()) {
                        gapComposer2.skipToGroupEnd();
                        z4 = z;
                        visualTransformation3 = visualTransformation;
                        value = shape;
                        textStyle4 = textStyle2;
                        keyboardActions4 = keyboardActions2;
                        i15 = i10;
                        i14 = i2;
                    } else {
                        TextStyle textStyle5 = (i5 & 32) != 0 ? (TextStyle) gapComposer2.consume(TextKt.LocalTextStyle) : textStyle2;
                        KeyboardActions keyboardActions5 = i8 != 0 ? KeyboardActions.Default : keyboardActions2;
                        int i20 = (i5 & 262144) != 0 ? z2 ? 1 : Integer.MAX_VALUE : i10;
                        keyboardActions4 = keyboardActions5;
                        value = ShapesKt.getValue(5, gapComposer2);
                        visualTransformation3 = VisualTransformation.Companion.None;
                        i14 = 1;
                        textStyle4 = textStyle5;
                        i15 = i20;
                        z4 = true;
                    }
                    gapComposer2.endDefaults();
                    gapComposer2.startReplaceGroup(-391753178);
                    Object objRememberedValue = gapComposer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.Empty) {
                        objRememberedValue = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer2);
                    }
                    final MutableInteractionSourceImpl mutableInteractionSourceImpl = (MutableInteractionSourceImpl) objRememberedValue;
                    gapComposer2.end(false);
                    gapComposer2.startReplaceGroup(-705368401);
                    long jM752getColor0d7_KjU = textStyle4.m752getColor0d7_KjU();
                    if (jM752getColor0d7_KjU == 16) {
                        jM752getColor0d7_KjU = textFieldColors.m346textColorXeAY9LY(z4, ((Boolean) DatabaseDao_Impl.AnonymousClass17.collectIsFocusedAsState(mutableInteractionSourceImpl, gapComposer2, 0).getValue()).booleanValue());
                    }
                    long j = jM752getColor0d7_KjU;
                    gapComposer2.end(false);
                    final TextStyle textStyleMerge = textStyle4.merge(new TextStyle(j, 0L, null, null, null, 0L, 0, 0L, null, null, 16777214));
                    final boolean z5 = z4;
                    TextStyle textStyle6 = textStyle4;
                    gapComposer = gapComposer2;
                    Stack.CompositionLocalProvider(TextSelectionColorsKt.LocalTextSelectionColors.defaultProvidedValue$runtime(textFieldColors.textSelectionColors), Expect_jvmKt.rememberComposableLambda(-306109195, new Function2() { // from class: androidx.compose.material3.TextFieldKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Composer composer2 = (Composer) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            GapComposer gapComposer3 = (GapComposer) composer2;
                            if (gapComposer3.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                                Icons$Filled.m373getString2EP1pXo(R.string.default_error_message, gapComposer3);
                                Modifier modifierM143defaultMinSizeVpY3zN4 = SizeKt.m143defaultMinSizeVpY3zN4(modifier, 280.0f, 56.0f);
                                TextFieldColors textFieldColors2 = textFieldColors;
                                SolidColor solidColor = new SolidColor(textFieldColors2.cursorColor);
                                TextFieldValue textFieldValue2 = textFieldValue;
                                boolean z6 = z5;
                                boolean z7 = z2;
                                VisualTransformation visualTransformation4 = visualTransformation3;
                                MutableInteractionSourceImpl mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                                BasicTextKt.BasicTextField(textFieldValue2, function12, modifierM143defaultMinSizeVpY3zN4, z6, textStyleMerge, keyboardOptions, keyboardActions4, z7, i15, i14 ? 1 : 0, visualTransformation4, (Function1) null, mutableInteractionSourceImpl2, solidColor, Expect_jvmKt.rememberComposableLambda(-609710734, new TextFieldKt$$ExternalSyntheticLambda2(textFieldValue2, z6, z7, visualTransformation4, mutableInteractionSourceImpl2, function2, value, textFieldColors2), gapComposer3), gapComposer3, 0, 4096);
                            } else {
                                gapComposer3.skipToGroupEnd();
                            }
                            return Unit.INSTANCE;
                        }
                    }, gapComposer), gapComposer, 56);
                    z3 = z5;
                    keyboardActions3 = keyboardActions4;
                    visualTransformation2 = visualTransformation3;
                    shape2 = value;
                    textStyle3 = textStyle6;
                    i12 = i14;
                    i13 = i15;
                } else {
                    gapComposer = gapComposer2;
                    gapComposer.skipToGroupEnd();
                    z3 = z;
                    visualTransformation2 = visualTransformation;
                    i12 = i2;
                    textStyle3 = textStyle2;
                    keyboardActions3 = keyboardActions2;
                    i13 = i10;
                    shape2 = shape;
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.TextFieldKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iUpdateChangedFlags = Stack.updateChangedFlags(i3 | 1);
                            int iUpdateChangedFlags2 = Stack.updateChangedFlags(i4);
                            TextFieldValue textFieldValue2 = textFieldValue;
                            Function1 function13 = function1;
                            Modifier modifier2 = modifier;
                            boolean z6 = z3;
                            TextStyle textStyle7 = textStyle3;
                            Function2 function22 = function2;
                            VisualTransformation visualTransformation4 = visualTransformation2;
                            KeyboardOptions keyboardOptions2 = keyboardOptions;
                            KeyboardActions keyboardActions6 = keyboardActions3;
                            boolean z7 = z2;
                            int i21 = i13;
                            boolean z8 = i12;
                            Shape shape3 = shape2;
                            TextFieldColors textFieldColors2 = textFieldColors;
                            int i22 = i5;
                            ScrimKt.TextField(textFieldValue2, function13, modifier2, z6, textStyle7, function22, visualTransformation4, keyboardOptions2, keyboardActions6, z7, i21, z8 ? 1 : 0, shape3, textFieldColors2, (Composer) obj, iUpdateChangedFlags, iUpdateChangedFlags2, i22);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            i10 = i;
            if (gapComposer2.shouldExecute(i7 & 1, ((i7 & 306783379) == 306783378 && (((i9 | i11) | 805306368) & 306783379) == 306783378 && ((22 | (gapComposer2.changed(textFieldColors) ? (char) 256 : (char) 128)) & 147) == 146) ? false : true)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        } else {
            textStyle2 = textStyle;
        }
        i6 = 65536;
        int i182 = i17 | i6 | 1572864;
        if ((i3 & 12582912) == 0) {
        }
        i7 = i182 | 905969664;
        int i192 = i4 | 28086;
        if ((i4 & 196608) == 0) {
        }
        i8 = i5 & 65536;
        if (i8 == 0) {
        }
        if ((i4 & 12582912) == 0) {
        }
        if ((i5 & 262144) != 0) {
        }
        if (gapComposer2.shouldExecute(i7 & 1, ((i7 & 306783379) == 306783378 && (((i9 | i11) | 805306368) & 306783379) == 306783378 && ((22 | (gapComposer2.changed(textFieldColors) ? (char) 256 : (char) 128)) & 147) == 146) ? false : true)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void OutlinedTextField(final TextFieldValue textFieldValue, final Function1 function1, Modifier modifier, boolean z, TextStyle textStyle, Function2 function2, Function2 function22, Function2 function23, Function2 function24, VisualTransformation visualTransformation, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, final boolean z2, int i, int i2, Shape shape, TextFieldColors textFieldColors, Composer composer, final int i3, final int i4, final int i5) {
        Modifier modifier2;
        int i6;
        TextStyle textStyle2;
        int i7;
        int i8;
        final Function2 function25;
        int i9;
        Function2 function26;
        int i10;
        Function2 function27;
        int i11;
        int i12;
        int i13;
        int i14;
        final boolean z3;
        final Function2 function28;
        final KeyboardOptions keyboardOptions2;
        final int i15;
        final Shape shape2;
        final TextFieldColors textFieldColors2;
        final Function2 function29;
        final Modifier modifier3;
        final TextStyle textStyle3;
        final Function2 function210;
        final VisualTransformation visualTransformation2;
        final KeyboardActions keyboardActions2;
        final int i16;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        final Function2 function211;
        final Function2 function212;
        TextStyle textStyle4;
        final Function2 function213;
        final VisualTransformation visualTransformation3;
        final boolean z4;
        final int i17;
        final KeyboardActions keyboardActions3;
        final int i18;
        final Shape shape3;
        final Modifier modifier4;
        final TextFieldColors textFieldColorsColors;
        final KeyboardOptions keyboardOptions3;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(2057288437);
        int i19 = i3 | (gapComposer.changed(textFieldValue) ? 4 : 2) | (gapComposer.changedInstance(function1) ? 32 : 16);
        int i20 = i5 & 4;
        if (i20 != 0) {
            i6 = i19 | 384;
            modifier2 = modifier;
        } else {
            modifier2 = modifier;
            i6 = i19 | (gapComposer.changed(modifier2) ? 256 : 128);
        }
        int i21 = i6 | 27648;
        if ((i5 & 32) == 0) {
            textStyle2 = textStyle;
            int i22 = gapComposer.changed(textStyle2) ? 131072 : 65536;
            i7 = i21 | i22;
            i8 = i5 & 64;
            if (i8 == 0) {
                i7 |= 1572864;
                function25 = function2;
            } else {
                function25 = function2;
                if ((i3 & 1572864) == 0) {
                    i7 |= gapComposer.changedInstance(function25) ? 1048576 : 524288;
                }
            }
            i9 = i5 & 128;
            if (i9 == 0) {
                i7 |= 12582912;
                function26 = function22;
            } else {
                function26 = function22;
                if ((i3 & 12582912) == 0) {
                    i7 |= gapComposer.changedInstance(function26) ? 8388608 : 4194304;
                }
            }
            i10 = i5 & 256;
            if (i10 == 0) {
                i7 |= 100663296;
                function27 = function23;
            } else {
                function27 = function23;
                if ((i3 & 100663296) == 0) {
                    i7 |= gapComposer.changedInstance(function27) ? 67108864 : 33554432;
                }
            }
            i11 = i5 & 512;
            if (i11 == 0) {
                i7 |= 805306368;
            } else if ((i3 & 805306368) == 0) {
                i7 |= gapComposer.changedInstance(function24) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
            }
            int i23 = i4 | 28086;
            i12 = i5 & 32768;
            if (i12 == 0) {
                i23 = 12807606;
            } else if ((i4 & 196608) == 0) {
                i23 |= gapComposer.changed(keyboardOptions) ? 131072 : 65536;
            }
            i13 = i5 & 65536;
            if (i13 == 0) {
                i14 = i23 | 1572864;
            } else {
                i14 = i23 | (gapComposer.changed(keyboardActions) ? 1048576 : 524288);
            }
            if (!gapComposer.shouldExecute(i7 & 1, ((i7 & 306783379) != 306783378 && ((i14 | 838860800) & 306783379) == 306783378 && (((6 | (((i5 & 2097152) == 0 || !gapComposer.changed(shape)) ? (char) 16 : ' ')) | (((i5 & 4194304) == 0 || !gapComposer.changed(textFieldColors)) ? 128 : 256)) & 147) == 146) ? false : true)) {
                gapComposer.startDefaults();
                if ((i3 & 1) != 0 && !gapComposer.getDefaultsInvalid()) {
                    gapComposer.skipToGroupEnd();
                    function211 = function24;
                    visualTransformation3 = visualTransformation;
                    i18 = i;
                    i17 = i2;
                    shape3 = shape;
                    textFieldColorsColors = textFieldColors;
                    function212 = function26;
                    modifier4 = modifier2;
                    textStyle4 = textStyle2;
                    function213 = function27;
                    z4 = z;
                    keyboardOptions3 = keyboardOptions;
                    keyboardActions3 = keyboardActions;
                } else {
                    if (i20 != 0) {
                        modifier2 = Modifier.Companion.$$INSTANCE;
                    }
                    if ((i5 & 32) != 0) {
                        textStyle2 = (TextStyle) gapComposer.consume(TextKt.LocalTextStyle);
                    }
                    if (i8 != 0) {
                        function25 = null;
                    }
                    if (i9 != 0) {
                        function26 = null;
                    }
                    if (i10 != 0) {
                        function27 = null;
                    }
                    Function2 function214 = i11 == 0 ? function24 : null;
                    KeyboardOptions keyboardOptions4 = i12 != 0 ? KeyboardOptions.Default : keyboardOptions;
                    KeyboardActions keyboardActions4 = i13 != 0 ? KeyboardActions.Default : keyboardActions;
                    int i24 = z2 ? 1 : Integer.MAX_VALUE;
                    Shape value = (i5 & 2097152) != 0 ? ShapesKt.getValue(4, gapComposer) : shape;
                    int i25 = i5 & 4194304;
                    ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 = VisualTransformation.Companion.None;
                    if (i25 != 0) {
                        function211 = function214;
                        function212 = function26;
                        textStyle4 = textStyle2;
                        function213 = function27;
                        visualTransformation3 = viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
                        z4 = true;
                        i17 = 1;
                        keyboardActions3 = keyboardActions4;
                        i18 = i24;
                        shape3 = value;
                        textFieldColorsColors = TextFieldDefaults.colors(6, gapComposer);
                        modifier4 = modifier2;
                    } else {
                        function211 = function214;
                        function212 = function26;
                        textStyle4 = textStyle2;
                        function213 = function27;
                        visualTransformation3 = viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
                        z4 = true;
                        i17 = 1;
                        keyboardActions3 = keyboardActions4;
                        i18 = i24;
                        shape3 = value;
                        modifier4 = modifier2;
                        textFieldColorsColors = textFieldColors;
                    }
                    keyboardOptions3 = keyboardOptions4;
                }
                gapComposer.endDefaults();
                gapComposer.startReplaceGroup(-502301594);
                Object objRememberedValue = gapComposer.rememberedValue();
                if (objRememberedValue == Composer.Companion.Empty) {
                    objRememberedValue = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer);
                }
                final MutableInteractionSourceImpl mutableInteractionSourceImpl = (MutableInteractionSourceImpl) objRememberedValue;
                gapComposer.end(false);
                gapComposer.startReplaceGroup(1369275503);
                long jM752getColor0d7_KjU = textStyle4.m752getColor0d7_KjU();
                if (jM752getColor0d7_KjU == 16) {
                    jM752getColor0d7_KjU = textFieldColorsColors.m346textColorXeAY9LY(z4, ((Boolean) DatabaseDao_Impl.AnonymousClass17.collectIsFocusedAsState(mutableInteractionSourceImpl, gapComposer, 0).getValue()).booleanValue());
                }
                long j = jM752getColor0d7_KjU;
                gapComposer.end(false);
                final TextStyle textStyleMerge = textStyle4.merge(new TextStyle(j, 0L, null, null, null, 0L, 0, 0L, null, null, 16777214));
                Stack.CompositionLocalProvider(TextSelectionColorsKt.LocalTextSelectionColors.defaultProvidedValue$runtime(textFieldColorsColors.textSelectionColors), Expect_jvmKt.rememberComposableLambda(-2094276683, new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Composer composer2 = (Composer) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        GapComposer gapComposer2 = (GapComposer) composer2;
                        if (gapComposer2.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                            final Function2 function215 = function25;
                            Modifier modifierM139paddingqDBjuR0$default = Modifier.Companion.$$INSTANCE;
                            if (function215 != null) {
                                gapComposer2.startReplaceGroup(-2119688641);
                                Object objRememberedValue2 = gapComposer2.rememberedValue();
                                if (objRememberedValue2 == Composer.Companion.Empty) {
                                    objRememberedValue2 = new TextKt$$ExternalSyntheticLambda0((byte) 23);
                                    gapComposer2.updateRememberedValue(objRememberedValue2);
                                }
                                modifierM139paddingqDBjuR0$default = OffsetKt.m139paddingqDBjuR0$default(SemanticsModifierKt.semantics(modifierM139paddingqDBjuR0$default, true, (Function1) objRememberedValue2), CropImageView.DEFAULT_ASPECT_RATIO, Icons$Filled.minimizedLabelHalfHeight(gapComposer2), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 13);
                                gapComposer2.end(false);
                            } else {
                                gapComposer2.startReplaceGroup(-2119398202);
                                gapComposer2.end(false);
                            }
                            Modifier modifierThen = modifier4.then(modifierM139paddingqDBjuR0$default);
                            Icons$Filled.m373getString2EP1pXo(R.string.default_error_message, gapComposer2);
                            Modifier modifierM143defaultMinSizeVpY3zN4 = SizeKt.m143defaultMinSizeVpY3zN4(modifierThen, 280.0f, 56.0f);
                            final TextFieldColors textFieldColors3 = textFieldColorsColors;
                            SolidColor solidColor = new SolidColor(textFieldColors3.cursorColor);
                            final TextFieldValue textFieldValue2 = textFieldValue;
                            final boolean z5 = z4;
                            final boolean z6 = z2;
                            final VisualTransformation visualTransformation4 = visualTransformation3;
                            final MutableInteractionSourceImpl mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                            final Function2 function216 = function212;
                            final Function2 function217 = function213;
                            final Function2 function218 = function211;
                            final Shape shape4 = shape3;
                            BasicTextKt.BasicTextField(textFieldValue2, function1, modifierM143defaultMinSizeVpY3zN4, z5, textStyleMerge, keyboardOptions3, keyboardActions3, z6, i18, i17 ? 1 : 0, visualTransformation4, (Function1) null, mutableInteractionSourceImpl2, solidColor, Expect_jvmKt.rememberComposableLambda(674541106, new Function3() { // from class: androidx.compose.material3.OutlinedTextFieldKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                    Function2 function219 = (Function2) obj3;
                                    Composer composer3 = (Composer) obj4;
                                    int iIntValue2 = ((Integer) obj5).intValue();
                                    if ((iIntValue2 & 6) == 0) {
                                        iIntValue2 |= ((GapComposer) composer3).changedInstance(function219) ? 4 : 2;
                                    }
                                    GapComposer gapComposer3 = (GapComposer) composer3;
                                    if (gapComposer3.shouldExecute(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                        TextFieldDefaults textFieldDefaults = TextFieldDefaults.INSTANCE$3;
                                        String str = textFieldValue2.annotatedString.text;
                                        boolean z7 = z5;
                                        MutableInteractionSourceImpl mutableInteractionSourceImpl3 = mutableInteractionSourceImpl2;
                                        TextFieldColors textFieldColors4 = textFieldColors3;
                                        textFieldDefaults.DecorationBox(str, function219, z7, z6, visualTransformation4, mutableInteractionSourceImpl3, function215, function216, function217, function218, null, textFieldColors4, null, Expect_jvmKt.rememberComposableLambda(1409265477, new OutlinedTextFieldKt$$ExternalSyntheticLambda6(z7, mutableInteractionSourceImpl3, textFieldColors4, shape4, (byte) 0), gapComposer3), gapComposer3, (iIntValue2 << 3) & 112);
                                    } else {
                                        gapComposer3.skipToGroupEnd();
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, gapComposer2), gapComposer2, 0, 4096);
                        } else {
                            gapComposer2.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    }
                }, gapComposer), gapComposer, 56);
                modifier3 = modifier4;
                z3 = z4;
                keyboardOptions2 = keyboardOptions3;
                keyboardActions2 = keyboardActions3;
                i16 = i18;
                i15 = i17;
                visualTransformation2 = visualTransformation3;
                function210 = function213;
                function28 = function211;
                shape2 = shape3;
                textStyle3 = textStyle4;
                textFieldColors2 = textFieldColorsColors;
                function29 = function212;
            } else {
                gapComposer.skipToGroupEnd();
                z3 = z;
                function28 = function24;
                keyboardOptions2 = keyboardOptions;
                i15 = i2;
                shape2 = shape;
                textFieldColors2 = textFieldColors;
                function29 = function26;
                modifier3 = modifier2;
                textStyle3 = textStyle2;
                function210 = function27;
                visualTransformation2 = visualTransformation;
                keyboardActions2 = keyboardActions;
                i16 = i;
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iUpdateChangedFlags = Stack.updateChangedFlags(i3 | 1);
                        int iUpdateChangedFlags2 = Stack.updateChangedFlags(i4);
                        TextFieldValue textFieldValue2 = textFieldValue;
                        Function1 function12 = function1;
                        Modifier modifier5 = modifier3;
                        boolean z5 = z3;
                        TextStyle textStyle5 = textStyle3;
                        Function2 function215 = function25;
                        Function2 function216 = function29;
                        Function2 function217 = function210;
                        Function2 function218 = function28;
                        VisualTransformation visualTransformation4 = visualTransformation2;
                        KeyboardOptions keyboardOptions5 = keyboardOptions2;
                        KeyboardActions keyboardActions5 = keyboardActions2;
                        boolean z6 = z2;
                        int i26 = i16;
                        boolean z7 = i15;
                        Shape shape4 = shape2;
                        TextFieldColors textFieldColors3 = textFieldColors2;
                        int i27 = i5;
                        ScrimKt.OutlinedTextField(textFieldValue2, function12, modifier5, z5, textStyle5, function215, function216, function217, function218, visualTransformation4, keyboardOptions5, keyboardActions5, z6, i26, z7 ? 1 : 0, shape4, textFieldColors3, (Composer) obj, iUpdateChangedFlags, iUpdateChangedFlags2, i27);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        textStyle2 = textStyle;
        i7 = i21 | i22;
        i8 = i5 & 64;
        if (i8 == 0) {
        }
        i9 = i5 & 128;
        if (i9 == 0) {
        }
        i10 = i5 & 256;
        if (i10 == 0) {
        }
        i11 = i5 & 512;
        if (i11 == 0) {
        }
        int i232 = i4 | 28086;
        i12 = i5 & 32768;
        if (i12 == 0) {
        }
        i13 = i5 & 65536;
        if (i13 == 0) {
        }
        if (!gapComposer.shouldExecute(i7 & 1, ((i7 & 306783379) != 306783378 && ((i14 | 838860800) & 306783379) == 306783378 && (((6 | (((i5 & 2097152) == 0 || !gapComposer.changed(shape)) ? (char) 16 : ' ')) | (((i5 & 4194304) == 0 || !gapComposer.changed(textFieldColors)) ? 128 : 256)) & 147) == 146) ? false : true)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }
}
