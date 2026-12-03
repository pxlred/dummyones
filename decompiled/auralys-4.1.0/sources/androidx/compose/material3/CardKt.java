package androidx.compose.material3;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.collection.internal.Lock;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimateAsState;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.animation.core.SnapSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionInstance;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.ScrollState$$ExternalSyntheticLambda3;
import androidx.compose.foundation.gestures.AnchoredDraggableDefaults;
import androidx.compose.foundation.gestures.AnchoredDraggableElement;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.SnapFlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxKt$$ExternalSyntheticLambda0;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LimitInsets;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.UnionInsets;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.SliderState;
import androidx.compose.material3.internal.ChildSemanticsNodeElement;
import androidx.compose.material3.internal.DropdownMenuPositionProvider;
import androidx.compose.material3.internal.Icons$Filled;
import androidx.compose.material3.internal.MappedInteractionSource;
import androidx.compose.material3.internal.colorUtil.CamUtils;
import androidx.compose.material3.internal.colorUtil.Frame;
import androidx.compose.material3.tokens.CheckboxTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda0;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.GapComposer$$ExternalSyntheticLambda0;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Recomposer$$ExternalSyntheticLambda6;
import androidx.compose.runtime.SnapshotStateKt__DerivedStateKt;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater$$ExternalSyntheticLambda0;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.ZIndexNode$$ExternalSyntheticLambda0;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.RulerKt;
import androidx.compose.ui.layout.VerticalRuler;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.InlineClassHelperKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.PopupProperties;
import androidx.core.content.res.CamColor;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.media3.extractor.flv.TagPayloadReader;
import coil3.RealImageLoader;
import coil3.compose.AsyncImagePainter;
import coil3.util.LifecyclesKt;
import coil3.util.UtilsKt;
import com.google.common.math.IntMath;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda22;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda29;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda44;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda9;
import com.metrolist.music.ui.component.DialogKt;
import com.metrolist.music.ui.component.LibraryKt$$ExternalSyntheticLambda6;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda37;
import com.metrolist.music.ui.menu.SongMenuKt$$ExternalSyntheticLambda63;
import com.metrolist.music.ui.player.PlayerKt$$ExternalSyntheticLambda84;
import com.metrolist.music.ui.player.QueueKt;
import com.metrolist.music.ui.player.ThumbnailKt$$ExternalSyntheticLambda1;
import com.metrolist.music.ui.screens.LoginScreenKt$$ExternalSyntheticLambda17;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.http.LinkHeader;
import io.ktor.http.parsing.ParserDslKt$$ExternalSyntheticLambda0;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import io.ktor.util.StringValuesKt$$ExternalSyntheticLambda1;
import io.ktor.utils.io.ByteChannelKt;
import io.ktor.websocket.WebSocketDeflateExtensionKt;
import java.util.List;
import java.util.UUID;
import java.util.WeakHashMap;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Handshake$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class CardKt {
    public static final SpringSpec ProgressAnimationSpec;
    public static final SnapSpec SnapSpec;
    public static final RippleThemeConfiguration ThemeConfiguration;

    /* renamed from: lambda$-1514016380, reason: not valid java name */
    public static final ComposableLambdaImpl f3lambda$1514016380;

    /* renamed from: lambda$-1548712596, reason: not valid java name */
    public static final ComposableLambdaImpl f4lambda$1548712596;
    public static final ComposableLambdaImpl lambda$1582488484;
    public static final ComposableLambdaImpl lambda$1863131183;
    public static final ComposableLambdaImpl lambda$414328099;
    public static final ModalBottomSheetProperties properties;
    public static final Lock typographyTokens;
    public static final VerticalRuler BadgeTopRuler = new VerticalRuler(null, (byte) 1);
    public static final VerticalRuler BadgeEndRuler = new VerticalRuler(null, (byte) 0);

    /* renamed from: lambda$-91331245, reason: not valid java name */
    public static final ComposableLambdaImpl f5lambda$91331245 = new ComposableLambdaImpl(false, -91331245, new ScrollState$$ExternalSyntheticLambda3(9));

    static {
        new ComposableLambdaImpl(false, -39202156, new ScrollState$$ExternalSyntheticLambda3((byte) 10));
        lambda$1582488484 = new ComposableLambdaImpl(false, 1582488484, new ScrollState$$ExternalSyntheticLambda3((byte) 11));
        lambda$414328099 = new ComposableLambdaImpl(false, 414328099, new ScrollState$$ExternalSyntheticLambda3((byte) 12));
        f3lambda$1514016380 = new ComposableLambdaImpl(false, -1514016380, new ScrollState$$ExternalSyntheticLambda3((byte) 13));
        lambda$1863131183 = new ComposableLambdaImpl(false, 1863131183, new ScrollState$$ExternalSyntheticLambda3((byte) 14));
        f4lambda$1548712596 = new ComposableLambdaImpl(false, -1548712596, new MainActivity$$ExternalSyntheticLambda44((byte) 3));
        properties = new ModalBottomSheetProperties();
        ProgressAnimationSpec = new SpringSpec(1.0f, 50.0f, Float.valueOf(0.001f));
        ThemeConfiguration = new RippleThemeConfiguration();
        SnapSpec = new SnapSpec(0);
        typographyTokens = new Lock((byte) 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0101  */
    /* renamed from: AlertDialog-Oix01E0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m251AlertDialogOix01E0(final Function0 function0, final ComposableLambdaImpl composableLambdaImpl, Modifier modifier, Function2 function2, Function2 function22, final Function2 function23, final Function2 function24, Shape shape, long j, long j2, long j3, long j4, DialogProperties dialogProperties, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        Function2 function25;
        int i6;
        Function2 function26;
        Shape shape2;
        long value;
        int i7;
        int i8;
        int i9;
        int i10;
        GapComposer gapComposer;
        final DialogProperties dialogProperties2;
        final Shape shape3;
        final Modifier modifier3;
        final long j5;
        final Function2 function27;
        final Function2 function28;
        final long j6;
        final long j7;
        final long j8;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        Shape value2;
        long value3;
        Modifier modifier4;
        int i11;
        int i12;
        Function2 function29;
        long j9;
        DialogProperties dialogProperties3;
        Function2 function210;
        long j10;
        Shape shape4;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(94478519);
        if ((i & 6) == 0) {
            i4 = (gapComposer2.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i13 = i3 & 4;
        if (i13 != 0) {
            i5 = i4 | 384;
            modifier2 = modifier;
        } else {
            modifier2 = modifier;
            i5 = i4 | (gapComposer2.changed(modifier2) ? 256 : 128);
        }
        int i14 = i3 & 8;
        if (i14 != 0) {
            i5 |= 3072;
        } else {
            if ((i & 3072) == 0) {
                function25 = function2;
                i5 |= gapComposer2.changedInstance(function25) ? 2048 : 1024;
            }
            i6 = i3 & 16;
            if (i6 == 0) {
                i5 |= 24576;
            } else {
                if ((i & 24576) == 0) {
                    function26 = function22;
                    i5 |= gapComposer2.changedInstance(function26) ? 16384 : 8192;
                }
                if ((i3 & 128) == 0) {
                    shape2 = shape;
                    int i15 = gapComposer2.changed(shape2) ? 8388608 : 4194304;
                    int i16 = i5 | i15;
                    if ((i & 100663296) != 0) {
                        value = j;
                        i16 |= ((i3 & 256) == 0 && gapComposer2.changed(value)) ? 67108864 : 33554432;
                    } else {
                        value = j;
                    }
                    i7 = i16 | WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
                    int i17 = i2 | 18;
                    if ((i3 & 4096) == 0) {
                        i8 = i2 | 402;
                    } else {
                        if ((i2 & 384) == 0) {
                            i17 |= gapComposer2.changed(CropImageView.DEFAULT_ASPECT_RATIO) ? 256 : 128;
                        }
                        i8 = i17;
                    }
                    i9 = i3 & 8192;
                    if (i9 != 0) {
                        i10 = i9;
                        if ((i2 & 3072) == 0) {
                            i8 |= gapComposer2.changed(dialogProperties) ? 2048 : 1024;
                        }
                        if (gapComposer2.shouldExecute(i7 & 1, ((i7 & 306783379) == 306783378 && (i8 & 1171) == 1170) ? false : true)) {
                            gapComposer2.startDefaults();
                            if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                                Modifier modifier5 = i13 != 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                                if (i14 != 0) {
                                    function25 = null;
                                }
                                if (i6 != 0) {
                                    function26 = null;
                                }
                                if ((i3 & 128) != 0) {
                                    value2 = ShapesKt.getValue(1, gapComposer2);
                                    i7 &= -29360129;
                                } else {
                                    value2 = shape2;
                                }
                                if ((i3 & 256) != 0) {
                                    i7 &= -234881025;
                                    value = ColorSchemeKt.getValue(37, gapComposer2);
                                }
                                long value4 = ColorSchemeKt.getValue(30, gapComposer2);
                                int i18 = (-1879048193) & i7;
                                long value5 = ColorSchemeKt.getValue(17, gapComposer2);
                                value3 = ColorSchemeKt.getValue(18, gapComposer2);
                                int i19 = i8 & (-127);
                                if (i10 != 0) {
                                    modifier4 = modifier5;
                                    i11 = i18;
                                    i12 = i19;
                                    function29 = function25;
                                    j9 = value4;
                                    dialogProperties3 = new DialogProperties();
                                } else {
                                    modifier4 = modifier5;
                                    i11 = i18;
                                    i12 = i19;
                                    function29 = function25;
                                    j9 = value4;
                                    dialogProperties3 = dialogProperties;
                                }
                                function210 = function26;
                                j10 = value5;
                                shape4 = value2;
                            } else {
                                gapComposer2.skipToGroupEnd();
                                if ((i3 & 128) != 0) {
                                    i7 &= -29360129;
                                }
                                if ((i3 & 256) != 0) {
                                    i7 &= -234881025;
                                }
                                i11 = i7 & (-1879048193);
                                i12 = i8 & (-127);
                                value3 = j4;
                                dialogProperties3 = dialogProperties;
                                shape4 = shape2;
                                modifier4 = modifier2;
                                function29 = function25;
                                function210 = function26;
                                j9 = j2;
                                j10 = j3;
                            }
                            gapComposer2.endDefaults();
                            gapComposer = gapComposer2;
                            AlertDialogKt.m239AlertDialogImplwrnwzgE(function0, composableLambdaImpl, modifier4, function29, function210, function23, function24, shape4, value, j9, j10, value3, dialogProperties3, gapComposer, i11 & 2147483646, i12 & 8190);
                            modifier3 = modifier4;
                            function27 = function29;
                            function28 = function210;
                            shape3 = shape4;
                            j5 = value;
                            j6 = j9;
                            j7 = j10;
                            j8 = value3;
                            dialogProperties2 = dialogProperties3;
                        } else {
                            gapComposer = gapComposer2;
                            gapComposer.skipToGroupEnd();
                            dialogProperties2 = dialogProperties;
                            shape3 = shape2;
                            modifier3 = modifier2;
                            j5 = value;
                            function27 = function25;
                            function28 = function26;
                            j6 = j2;
                            j7 = j3;
                            j8 = j4;
                        }
                        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                        if (recomposeScopeImplEndRestartGroup != null) {
                            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.AndroidAlertDialog_androidKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iUpdateChangedFlags = Stack.updateChangedFlags(i | 1);
                                    int iUpdateChangedFlags2 = Stack.updateChangedFlags(i2);
                                    CardKt.m251AlertDialogOix01E0(function0, composableLambdaImpl, modifier3, function27, function28, function23, function24, shape3, j5, j6, j7, j8, dialogProperties2, (Composer) obj, iUpdateChangedFlags, iUpdateChangedFlags2, i3);
                                    return Unit.INSTANCE;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    i8 |= 3072;
                    i10 = i9;
                    if (gapComposer2.shouldExecute(i7 & 1, ((i7 & 306783379) == 306783378 && (i8 & 1171) == 1170) ? false : true)) {
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup != null) {
                    }
                } else {
                    shape2 = shape;
                }
                int i162 = i5 | i15;
                if ((i & 100663296) != 0) {
                }
                i7 = i162 | WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
                int i172 = i2 | 18;
                if ((i3 & 4096) == 0) {
                }
                i9 = i3 & 8192;
                if (i9 != 0) {
                }
                if (gapComposer2.shouldExecute(i7 & 1, ((i7 & 306783379) == 306783378 && (i8 & 1171) == 1170) ? false : true)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                }
            }
            function26 = function22;
            if ((i3 & 128) == 0) {
            }
            int i1622 = i5 | i15;
            if ((i & 100663296) != 0) {
            }
            i7 = i1622 | WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
            int i1722 = i2 | 18;
            if ((i3 & 4096) == 0) {
            }
            i9 = i3 & 8192;
            if (i9 != 0) {
            }
            if (gapComposer2.shouldExecute(i7 & 1, ((i7 & 306783379) == 306783378 && (i8 & 1171) == 1170) ? false : true)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        }
        function25 = function2;
        i6 = i3 & 16;
        if (i6 == 0) {
        }
        function26 = function22;
        if ((i3 & 128) == 0) {
        }
        int i16222 = i5 | i15;
        if ((i & 100663296) != 0) {
        }
        i7 = i16222 | WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
        int i17222 = i2 | 18;
        if ((i3 & 4096) == 0) {
        }
        i9 = i3 & 8192;
        if (i9 != 0) {
        }
        if (gapComposer2.shouldExecute(i7 & 1, ((i7 & 306783379) == 306783378 && (i8 & 1171) == 1170) ? false : true)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* renamed from: Badge-eopBjH0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m252BadgeeopBjH0(Modifier modifier, long j, long j2, Composer composer, final int i, final int i2) {
        long j3;
        int i3;
        final Modifier modifier2;
        final long j4;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        long jM282contentColorForek8zF_U;
        Modifier modifier3;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1428256508);
        int i4 = i | 6;
        if ((i2 & 2) == 0) {
            j3 = j;
            int i5 = gapComposer.changed(j3) ? 32 : 16;
            i3 = i4 | i5 | 3200;
            if (gapComposer.shouldExecute(i3 & 1, (i3 & 1171) == 1170)) {
                gapComposer.skipToGroupEnd();
                modifier2 = modifier;
                j4 = j2;
            } else {
                gapComposer.startDefaults();
                int i6 = i & 1;
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                if (i6 == 0 || gapComposer.getDefaultsInvalid()) {
                    long value = (i2 & 2) != 0 ? ColorSchemeKt.getValue(1, gapComposer) : j3;
                    jM282contentColorForek8zF_U = ColorSchemeKt.m282contentColorForek8zF_U(value, gapComposer);
                    j3 = value;
                    modifier3 = companion;
                } else {
                    gapComposer.skipToGroupEnd();
                    modifier3 = modifier;
                    jM282contentColorForek8zF_U = j2;
                }
                gapComposer.endDefaults();
                gapComposer.startReplaceGroup(-1050967433);
                Shape value2 = ShapesKt.getValue(6, gapComposer);
                gapComposer.end(false);
                Modifier modifierThen = ImageKt.m39backgroundbw27NRU(SizeKt.m143defaultMinSizeVpY3zN4(modifier3, 6.0f, 6.0f), j3, value2).then(companion);
                RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(OffsetKt.Center, Alignment.Companion.CenterVertically, gapComposer, 54);
                int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierThen);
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
                gapComposer.startReplaceGroup(1346141834);
                gapComposer.end(false);
                gapComposer.end(true);
                modifier2 = modifier3;
                j4 = jM282contentColorForek8zF_U;
            }
            final long j5 = j3;
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new Function2(j5, j4, i, i2) { // from class: androidx.compose.material3.BadgeKt$$ExternalSyntheticLambda1
                    public final /* synthetic */ long f$1;
                    public final /* synthetic */ long f$2;
                    public final /* synthetic */ byte f$5;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.f$5 = i2;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iUpdateChangedFlags = Stack.updateChangedFlags(1);
                        CardKt.m252BadgeeopBjH0(this.f$0, this.f$1, this.f$2, (Composer) obj, iUpdateChangedFlags, this.f$5);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        j3 = j;
        i3 = i4 | i5 | 3200;
        if (gapComposer.shouldExecute(i3 & 1, (i3 & 1171) == 1170)) {
        }
        final long j52 = j3;
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    public static final void BadgedBox(ComposableLambdaImpl composableLambdaImpl, Modifier modifier, ComposableLambdaImpl composableLambdaImpl2, Composer composer, int i) {
        Function3 function3;
        Modifier modifier2;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1693825945);
        int i2 = i | 48;
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
            Object objRememberedValue = gapComposer.rememberedValue();
            if (objRememberedValue == Composer.Companion.Empty) {
                objRememberedValue = BadgeKt$BadgedBox$1$1.INSTANCE;
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objRememberedValue;
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, companion);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            boolean z = gapComposer.inserting;
            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
            if (z) {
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
            Modifier modifierLayoutId = RulerKt.layoutId(companion, LinkHeader.Parameters.Anchor);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, modifierLayoutId);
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
            Object obj = BoxScopeInstance.INSTANCE;
            composableLambdaImpl2.invoke(obj, (Object) gapComposer, (Object) 54);
            gapComposer.end(true);
            Modifier modifierLayoutId2 = RulerKt.layoutId(companion, "badge");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode3 = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer, modifierLayoutId2);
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
            function3 = composableLambdaImpl;
            function3.invoke(obj, gapComposer, 54);
            gapComposer.end(true);
            gapComposer.end(true);
            modifier2 = companion;
        } else {
            function3 = composableLambdaImpl;
            gapComposer.skipToGroupEnd();
            modifier2 = modifier;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new MainActivity$$ExternalSyntheticLambda9((byte) 4, i, function3, modifier2, composableLambdaImpl2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018e  */
    /* renamed from: BottomSheet-jyqLk6I, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m253BottomSheetjyqLk6I(final Modifier modifier, final SheetState sheetState, final Function0 function0, final float f, final boolean z, final ComposableLambdaImpl composableLambdaImpl, final Function2 function2, final Shape shape, final long j, final long j2, final float f2, final ComposableLambdaImpl composableLambdaImpl2, Composer composer, final int i) {
        int i2;
        boolean z2;
        boolean zChangedInstance;
        Object objRememberedValue;
        NeverEqualPolicy neverEqualPolicy;
        NeverEqualPolicy neverEqualPolicy2;
        int i3;
        int i4;
        int i5;
        Object objRememberedValue2;
        Animatable animatable;
        Object objRememberedValue3;
        CoroutineScope coroutineScope;
        boolean zChangedInstance2;
        Object objRememberedValue4;
        Function0 function02;
        Function0 function03;
        boolean zChangedInstance3;
        Object objRememberedValue5;
        SheetState sheetState2 = sheetState;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(57000307);
        int i6 = i | (gapComposer.changed(modifier) ? 4 : 2) | (gapComposer.changed(sheetState2) ? 32 : 16) | (gapComposer.changedInstance(function0) ? 256 : 128) | (gapComposer.changed(f) ? 2048 : 1024) | (gapComposer.changed(z) ? 16384 : 8192) | (gapComposer.changed(true) ? 131072 : 65536) | (gapComposer.changedInstance(composableLambdaImpl) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (gapComposer.changedInstance(function2) ? 8388608 : 4194304) | (gapComposer.changed(shape) ? 67108864 : 33554432) | (gapComposer.changed(j) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE);
        int i7 = (gapComposer.changed(j2) ? 4 : 2) | (gapComposer.changed(f2) ? 32 : 16) | 384 | (gapComposer.changedInstance(composableLambdaImpl2) ? 2048 : 1024);
        if (gapComposer.shouldExecute(i6 & 1, ((i6 & 306783379) == 306783378 && (i7 & 1171) == 1170) ? false : true)) {
            gapComposer.startDefaults();
            if ((i & 1) != 0 && !gapComposer.getDefaultsInvalid()) {
                gapComposer.skipToGroupEnd();
            }
            gapComposer.endDefaults();
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMaterialTheme;
            SpringSpec springSpecDefaultSpatialSpec = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).motionScheme.defaultSpatialSpec();
            SpringSpec springSpecFastEffectsSpec = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).motionScheme.fastEffectsSpec();
            SpringSpec springSpecDefaultSpatialSpec2 = ((MaterialTheme$Values) gapComposer.consume(staticProvidableCompositionLocal)).motionScheme.defaultSpatialSpec();
            int i8 = (i6 & 112) ^ 48;
            if (i8 <= 32 || !gapComposer.changed(sheetState2)) {
                i2 = i7;
                if ((i6 & 48) != 32) {
                    z2 = false;
                }
                zChangedInstance = z2 | gapComposer.changedInstance(springSpecDefaultSpatialSpec) | gapComposer.changedInstance(springSpecFastEffectsSpec) | gapComposer.changedInstance(springSpecDefaultSpatialSpec2);
                objRememberedValue = gapComposer.rememberedValue();
                neverEqualPolicy = Composer.Companion.Empty;
                if (!zChangedInstance || objRememberedValue == neverEqualPolicy) {
                    neverEqualPolicy2 = neverEqualPolicy;
                    i3 = i6;
                    i4 = i2;
                    i5 = i8;
                    GapComposer$$ExternalSyntheticLambda0 gapComposer$$ExternalSyntheticLambda0 = new GapComposer$$ExternalSyntheticLambda0(sheetState2, springSpecDefaultSpatialSpec, springSpecFastEffectsSpec, springSpecDefaultSpatialSpec2, (byte) 4);
                    sheetState2 = sheetState2;
                    gapComposer.updateRememberedValue(gapComposer$$ExternalSyntheticLambda0);
                    objRememberedValue = gapComposer$$ExternalSyntheticLambda0;
                } else {
                    neverEqualPolicy2 = neverEqualPolicy;
                    i3 = i6;
                    i4 = i2;
                    i5 = i8;
                }
                Stack.SideEffect((Function0) objRememberedValue, gapComposer);
                objRememberedValue2 = gapComposer.rememberedValue();
                if (objRememberedValue2 == neverEqualPolicy2) {
                    objRememberedValue2 = ArcSplineKt.Animatable$default(CropImageView.DEFAULT_ASPECT_RATIO);
                    gapComposer.updateRememberedValue(objRememberedValue2);
                }
                animatable = (Animatable) objRememberedValue2;
                objRememberedValue3 = gapComposer.rememberedValue();
                if (objRememberedValue3 == neverEqualPolicy2) {
                    objRememberedValue3 = Stack.createCompositionCoroutineScope(gapComposer);
                    gapComposer.updateRememberedValue(objRememberedValue3);
                }
                coroutineScope = (CoroutineScope) objRememberedValue3;
                zChangedInstance2 = gapComposer.changedInstance(coroutineScope) | ((i5 <= 32 && gapComposer.changed(sheetState2)) || (i3 & 48) == 32) | gapComposer.changedInstance(animatable) | ((i3 & 896) == 256);
                objRememberedValue4 = gapComposer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue4 == neverEqualPolicy2) {
                    function02 = function0;
                    objRememberedValue4 = new SongMenuKt$$ExternalSyntheticLambda63(sheetState2, coroutineScope, animatable, function02);
                    gapComposer.updateRememberedValue(objRememberedValue4);
                } else {
                    function02 = function0;
                }
                function03 = (Function0) objRememberedValue4;
                boolean zIsVisible = sheetState2.isVisible();
                zChangedInstance3 = gapComposer.changedInstance(animatable) | gapComposer.changed(function03);
                objRememberedValue5 = gapComposer.rememberedValue();
                if (!zChangedInstance3 || objRememberedValue5 == neverEqualPolicy2) {
                    objRememberedValue5 = new AsyncImagePainter.AnonymousClass1(function03, animatable, null, (byte) 5);
                    gapComposer.updateRememberedValue(objRememberedValue5);
                }
                Icons$Filled.PredictiveBackHandler(zIsVisible, (Function2) objRememberedValue5, gapComposer, 0);
                int i9 = i3 >> 6;
                int i10 = ((i3 << 3) & 524272) | (3670016 & i9) | (i9 & 29360128);
                int i11 = i4 << 24;
                int i12 = i10 | (234881024 & i11) | (i11 & 1879048192);
                int i13 = i3 >> 15;
                m254BottomSheetImpll84tTqM(((Number) animatable.getValue()).floatValue(), modifier, sheetState2, function02, f, z, shape, j, j2, f2, composableLambdaImpl, function2, composableLambdaImpl2, gapComposer, i12, (i13 & 896) | (i13 & 112) | 6 | (i4 & 7168));
            } else {
                i2 = i7;
            }
            z2 = true;
            zChangedInstance = z2 | gapComposer.changedInstance(springSpecDefaultSpatialSpec) | gapComposer.changedInstance(springSpecFastEffectsSpec) | gapComposer.changedInstance(springSpecDefaultSpatialSpec2);
            objRememberedValue = gapComposer.rememberedValue();
            neverEqualPolicy = Composer.Companion.Empty;
            if (zChangedInstance) {
                neverEqualPolicy2 = neverEqualPolicy;
                i3 = i6;
                i4 = i2;
                i5 = i8;
                GapComposer$$ExternalSyntheticLambda0 gapComposer$$ExternalSyntheticLambda02 = new GapComposer$$ExternalSyntheticLambda0(sheetState2, springSpecDefaultSpatialSpec, springSpecFastEffectsSpec, springSpecDefaultSpatialSpec2, (byte) 4);
                sheetState2 = sheetState2;
                gapComposer.updateRememberedValue(gapComposer$$ExternalSyntheticLambda02);
                objRememberedValue = gapComposer$$ExternalSyntheticLambda02;
                Stack.SideEffect((Function0) objRememberedValue, gapComposer);
                objRememberedValue2 = gapComposer.rememberedValue();
                if (objRememberedValue2 == neverEqualPolicy2) {
                }
                animatable = (Animatable) objRememberedValue2;
                objRememberedValue3 = gapComposer.rememberedValue();
                if (objRememberedValue3 == neverEqualPolicy2) {
                }
                coroutineScope = (CoroutineScope) objRememberedValue3;
                if (i5 <= 32) {
                    zChangedInstance2 = gapComposer.changedInstance(coroutineScope) | ((i5 <= 32 && gapComposer.changed(sheetState2)) || (i3 & 48) == 32) | gapComposer.changedInstance(animatable) | ((i3 & 896) == 256);
                    objRememberedValue4 = gapComposer.rememberedValue();
                    if (zChangedInstance2) {
                        function02 = function0;
                        objRememberedValue4 = new SongMenuKt$$ExternalSyntheticLambda63(sheetState2, coroutineScope, animatable, function02);
                        gapComposer.updateRememberedValue(objRememberedValue4);
                        function03 = (Function0) objRememberedValue4;
                        boolean zIsVisible2 = sheetState2.isVisible();
                        zChangedInstance3 = gapComposer.changedInstance(animatable) | gapComposer.changed(function03);
                        objRememberedValue5 = gapComposer.rememberedValue();
                        if (!zChangedInstance3) {
                            objRememberedValue5 = new AsyncImagePainter.AnonymousClass1(function03, animatable, null, (byte) 5);
                            gapComposer.updateRememberedValue(objRememberedValue5);
                            Icons$Filled.PredictiveBackHandler(zIsVisible2, (Function2) objRememberedValue5, gapComposer, 0);
                            int i92 = i3 >> 6;
                            int i102 = ((i3 << 3) & 524272) | (3670016 & i92) | (i92 & 29360128);
                            int i112 = i4 << 24;
                            int i122 = i102 | (234881024 & i112) | (i112 & 1879048192);
                            int i132 = i3 >> 15;
                            m254BottomSheetImpll84tTqM(((Number) animatable.getValue()).floatValue(), modifier, sheetState2, function02, f, z, shape, j, j2, f2, composableLambdaImpl, function2, composableLambdaImpl2, gapComposer, i122, (i132 & 896) | (i132 & 112) | 6 | (i4 & 7168));
                        }
                    }
                } else {
                    zChangedInstance2 = gapComposer.changedInstance(coroutineScope) | ((i5 <= 32 && gapComposer.changed(sheetState2)) || (i3 & 48) == 32) | gapComposer.changedInstance(animatable) | ((i3 & 896) == 256);
                    objRememberedValue4 = gapComposer.rememberedValue();
                    if (zChangedInstance2) {
                    }
                }
            }
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2(sheetState, function0, f, z, composableLambdaImpl, function2, shape, j, j2, f2, composableLambdaImpl2, i) { // from class: androidx.compose.material3.BottomSheetKt$$ExternalSyntheticLambda2
                public final /* synthetic */ SheetState f$1;
                public final /* synthetic */ long f$10;
                public final /* synthetic */ float f$11;
                public final /* synthetic */ ComposableLambdaImpl f$13;
                public final /* synthetic */ Function0 f$2;
                public final /* synthetic */ float f$3;
                public final /* synthetic */ boolean f$4;
                public final /* synthetic */ ComposableLambdaImpl f$6;
                public final /* synthetic */ Function2 f$7;
                public final /* synthetic */ Shape f$8;
                public final /* synthetic */ long f$9;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(1);
                    CardKt.m253BottomSheetjyqLk6I(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$6, this.f$7, this.f$8, this.f$9, this.f$10, this.f$11, this.f$13, (Composer) obj, iUpdateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x0275  */
    /* renamed from: BottomSheetImpl-l84tTqM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m254BottomSheetImpll84tTqM(final float f, final Modifier modifier, final SheetState sheetState, final Function0 function0, final float f2, final boolean z, final Shape shape, final long j, final long j2, final float f3, final ComposableLambdaImpl composableLambdaImpl, final Function2 function2, final ComposableLambdaImpl composableLambdaImpl2, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        GapComposer gapComposer;
        Object bottomSheetKt$BottomSheetImpl$modalBottomSheetFlingBehavior$1$1;
        int i5;
        Function0 function02;
        CoroutineScope coroutineScope;
        boolean z2;
        Object objRememberedValue;
        final SheetState sheetState2 = sheetState;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-780255289);
        if ((i & 6) == 0) {
            i3 = (gapComposer2.changed(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gapComposer2.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gapComposer2.changed(sheetState2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gapComposer2.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= gapComposer2.changed(f2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= gapComposer2.changed(z) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= gapComposer2.changed(shape) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= gapComposer2.changed(j) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= gapComposer2.changed(j2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= gapComposer2.changed(f3) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
        }
        int i6 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | (gapComposer2.changed(CropImageView.DEFAULT_ASPECT_RATIO) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= gapComposer2.changedInstance(composableLambdaImpl) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= gapComposer2.changedInstance(function2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= gapComposer2.changedInstance(composableLambdaImpl2) ? 2048 : 1024;
        }
        if (gapComposer2.shouldExecute(i6 & 1, ((306783379 & i6) == 306783378 && (i4 & 1171) == 1170) ? false : true)) {
            gapComposer2.startDefaults();
            if ((i & 1) != 0 && !gapComposer2.getDefaultsInvalid()) {
                gapComposer2.skipToGroupEnd();
            }
            gapComposer2.endDefaults();
            String strM373getString2EP1pXo = Icons$Filled.m373getString2EP1pXo(R.string.m3c_bottom_sheet_pane_title, gapComposer2);
            ViewConfiguration viewConfiguration = (ViewConfiguration) gapComposer2.consume(CompositionLocalsKt.LocalViewConfiguration);
            SpringSpec springSpecDefaultSpatialSpec = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).motionScheme.defaultSpatialSpec();
            Density density = (Density) gapComposer2.consume(CompositionLocalsKt.LocalDensity);
            TweenSpec tweenSpec = AnchoredDraggableDefaults.SnapAnimationSpec;
            NodeChain nodeChain = sheetState2.anchoredDraggableState;
            NodeChain nodeChain2 = sheetState2.anchoredDraggableState;
            int i7 = i4;
            int i8 = (i6 & 896) ^ 384;
            boolean z3 = (i8 > 256 && gapComposer2.changed(sheetState2)) || (i6 & 384) == 256;
            Object objRememberedValue2 = gapComposer2.rememberedValue();
            Object obj = Composer.Companion.Empty;
            if (z3 || objRememberedValue2 == obj) {
                objRememberedValue2 = new BottomSheetKt$$ExternalSyntheticLambda4(sheetState2, (byte) 0);
                gapComposer2.updateRememberedValue(objRememberedValue2);
            }
            SnapFlingBehavior snapFlingBehaviorFlingBehavior = AnchoredDraggableDefaults.flingBehavior(nodeChain, (Function1) objRememberedValue2, springSpecDefaultSpatialSpec, gapComposer2, AnchoredDraggableDefaults.$stable << 9, 0);
            boolean zChanged = gapComposer2.changed(snapFlingBehaviorFlingBehavior) | ((i8 > 256 && gapComposer2.changed(sheetState2)) || (i6 & 384) == 256) | gapComposer2.changed(viewConfiguration) | gapComposer2.changed(density);
            Object objRememberedValue3 = gapComposer2.rememberedValue();
            if (zChanged || objRememberedValue3 == obj) {
                i5 = i8;
                bottomSheetKt$BottomSheetImpl$modalBottomSheetFlingBehavior$1$1 = new BottomSheetKt$BottomSheetImpl$modalBottomSheetFlingBehavior$1$1(viewConfiguration, sheetState2, density, snapFlingBehaviorFlingBehavior, function0);
                sheetState2 = sheetState2;
                function02 = function0;
                gapComposer2.updateRememberedValue(bottomSheetKt$BottomSheetImpl$modalBottomSheetFlingBehavior$1$1);
            } else {
                function02 = function0;
                bottomSheetKt$BottomSheetImpl$modalBottomSheetFlingBehavior$1$1 = objRememberedValue3;
                i5 = i8;
            }
            BottomSheetKt$BottomSheetImpl$modalBottomSheetFlingBehavior$1$1 bottomSheetKt$BottomSheetImpl$modalBottomSheetFlingBehavior$1$12 = (BottomSheetKt$BottomSheetImpl$modalBottomSheetFlingBehavior$1$1) bottomSheetKt$BottomSheetImpl$modalBottomSheetFlingBehavior$1$1;
            Object objRememberedValue4 = gapComposer2.rememberedValue();
            if (objRememberedValue4 == obj) {
                objRememberedValue4 = Stack.createCompositionCoroutineScope(gapComposer2);
                gapComposer2.updateRememberedValue(objRememberedValue4);
            }
            CoroutineScope coroutineScope2 = (CoroutineScope) objRememberedValue4;
            boolean zChangedInstance = ((i5 > 256 && gapComposer2.changed(sheetState2)) || (i6 & 384) == 256) | gapComposer2.changedInstance(coroutineScope2) | ((i6 & 7168) == 2048);
            Object objRememberedValue5 = gapComposer2.rememberedValue();
            if (zChangedInstance || objRememberedValue5 == obj) {
                objRememberedValue5 = new BottomSheetKt$$ExternalSyntheticLambda5(sheetState2, coroutineScope2, function02, (byte) 0);
                gapComposer2.updateRememberedValue(objRememberedValue5);
            }
            final Function0 function03 = (Function0) objRememberedValue5;
            Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(SizeKt.m157widthInVpY3zN4$default(modifier, CropImageView.DEFAULT_ASPECT_RATIO, f2, 1), 1.0f);
            Modifier modifierNestedScroll = Modifier.Companion.$$INSTANCE;
            if (z) {
                gapComposer2.startReplaceGroup(1794078282);
                if (i5 <= 256 || !gapComposer2.changed(sheetState2)) {
                    coroutineScope = coroutineScope2;
                    if ((i6 & 384) != 256) {
                        z2 = false;
                    }
                    objRememberedValue = gapComposer2.rememberedValue();
                    if (!z2 || objRememberedValue == obj) {
                        int i9 = SheetDefaultsKt.$r8$clinit;
                        objRememberedValue = new SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1(sheetState2, bottomSheetKt$BottomSheetImpl$modalBottomSheetFlingBehavior$1$12);
                        gapComposer2.updateRememberedValue(objRememberedValue);
                    }
                    modifierNestedScroll = NestedScrollModifierKt.nestedScroll(modifierNestedScroll, (NestedScrollConnection) objRememberedValue, null);
                    gapComposer2.end(false);
                } else {
                    coroutineScope = coroutineScope2;
                }
                z2 = true;
                objRememberedValue = gapComposer2.rememberedValue();
                if (!z2) {
                    int i92 = SheetDefaultsKt.$r8$clinit;
                    objRememberedValue = new SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1(sheetState2, bottomSheetKt$BottomSheetImpl$modalBottomSheetFlingBehavior$1$12);
                    gapComposer2.updateRememberedValue(objRememberedValue);
                    modifierNestedScroll = NestedScrollModifierKt.nestedScroll(modifierNestedScroll, (NestedScrollConnection) objRememberedValue, null);
                    gapComposer2.end(false);
                }
            } else {
                coroutineScope = coroutineScope2;
                gapComposer2.startReplaceGroup(1794093103);
                gapComposer2.end(false);
            }
            Modifier modifierThen = modifierFillMaxWidth.then(modifierNestedScroll);
            boolean z4 = (i5 > 256 && gapComposer2.changed(sheetState2)) || (i6 & 384) == 256;
            Object objRememberedValue6 = gapComposer2.rememberedValue();
            if (z4 || objRememberedValue6 == obj) {
                objRememberedValue6 = new ComposerKt$$ExternalSyntheticLambda0((byte) 14, sheetState2);
                gapComposer2.updateRememberedValue(objRememberedValue6);
            }
            Orientation orientation = Orientation.Vertical;
            Modifier modifierThen2 = Icons$Filled.draggableAnchors(modifierThen, nodeChain2, orientation, (Function2) objRememberedValue6).then(new AnchoredDraggableElement(nodeChain2, orientation, z && sheetState2.getCurrentValue() != SheetValue.Hidden, bottomSheetKt$BottomSheetImpl$modalBottomSheetFlingBehavior$1$12));
            boolean zChanged2 = gapComposer2.changed(strM373getString2EP1pXo);
            Object objRememberedValue7 = gapComposer2.rememberedValue();
            if (zChanged2 || objRememberedValue7 == obj) {
                objRememberedValue7 = new IconKt$$ExternalSyntheticLambda1(strM373getString2EP1pXo, (byte) 4);
                gapComposer2.updateRememberedValue(objRememberedValue7);
            }
            Modifier modifierGraphicsLayer = ColorKt.graphicsLayer(SemanticsModifierKt.semantics(modifierThen2, false, (Function1) objRememberedValue7), new BottomSheetKt$$ExternalSyntheticLambda13(sheetState2, f, (byte) 0));
            int i10 = SheetDefaultsKt.$r8$clinit;
            final CoroutineScope coroutineScope3 = coroutineScope;
            int i11 = i6 >> 15;
            SurfaceKt.m337SurfaceT9BRK9s(ColorKt.graphicsLayer(modifierGraphicsLayer, new BottomSheetKt$$ExternalSyntheticLambda4(sheetState2, (byte) 1)), shape, j, j2, f3, CropImageView.DEFAULT_ASPECT_RATIO, null, Expect_jvmKt.rememberComposableLambda(1483196812, new Function2() { // from class: androidx.compose.material3.BottomSheetKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Composer composer2 = (Composer) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    byte b = 0;
                    GapComposer gapComposer3 = (GapComposer) composer2;
                    if (gapComposer3.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                        Modifier modifierGraphicsLayer2 = ColorKt.graphicsLayer(OffsetKt.windowInsetsPadding(SizeKt.fillMaxWidth(companion, 1.0f), (WindowInsets) function2.invoke(gapComposer3, 0)), new BottomSheetKt$$ExternalSyntheticLambda18(f, b));
                        int i12 = SheetDefaultsKt.$r8$clinit;
                        final SheetState sheetState3 = sheetState2;
                        Modifier modifierGraphicsLayer3 = ColorKt.graphicsLayer(modifierGraphicsLayer2, new BottomSheetKt$$ExternalSyntheticLambda4(sheetState3, (byte) 2));
                        ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(OffsetKt.Top, Alignment.Companion.Start, gapComposer3, 0);
                        int iHashCode = Long.hashCode(gapComposer3.compositeKeyHashCode);
                        PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer3.currentCompositionLocalScope();
                        Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer3, modifierGraphicsLayer3);
                        ComposeUiNode.Companion.getClass();
                        gapComposer3.startReusableNode();
                        if (gapComposer3.inserting) {
                            gapComposer3.createNode(LayoutNode.Constructor);
                        } else {
                            gapComposer3.useNode();
                        }
                        Stack.m390setimpl(gapComposer3, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                        Stack.m390setimpl(gapComposer3, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        Stack.m390setimpl(gapComposer3, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                        Stack.m389reconcileimpl(gapComposer3);
                        Stack.m390setimpl(gapComposer3, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                        gapComposer3.startReplaceGroup(-444181086);
                        final String strM373getString2EP1pXo2 = Icons$Filled.m373getString2EP1pXo(R.string.m3c_bottom_sheet_collapse_description, gapComposer3);
                        final String strM373getString2EP1pXo3 = Icons$Filled.m373getString2EP1pXo(R.string.m3c_bottom_sheet_dismiss_description, gapComposer3);
                        final String strM373getString2EP1pXo4 = Icons$Filled.m373getString2EP1pXo(R.string.m3c_bottom_sheet_expand_description, gapComposer3);
                        boolean zChanged3 = gapComposer3.changed(sheetState3);
                        final Function0 function04 = function03;
                        boolean zChanged4 = zChanged3 | gapComposer3.changed(function04);
                        final CoroutineScope coroutineScope4 = coroutineScope3;
                        boolean zChangedInstance2 = zChanged4 | gapComposer3.changedInstance(coroutineScope4);
                        Object objRememberedValue8 = gapComposer3.rememberedValue();
                        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                        if (zChangedInstance2 || objRememberedValue8 == neverEqualPolicy) {
                            objRememberedValue8 = new BottomSheetKt$$ExternalSyntheticLambda5(sheetState3, function04, coroutineScope4);
                            gapComposer3.updateRememberedValue(objRememberedValue8);
                        }
                        Modifier modifierM46clickableoSLSa3U$default = ImageKt.m46clickableoSLSa3U$default(companion, false, null, (Function0) objRememberedValue8, 15);
                        final boolean z5 = z;
                        boolean zChanged5 = gapComposer3.changed(z5) | gapComposer3.changed(sheetState3) | gapComposer3.changed(strM373getString2EP1pXo3) | gapComposer3.changed(function04) | gapComposer3.changed(strM373getString2EP1pXo4) | gapComposer3.changedInstance(coroutineScope4) | gapComposer3.changed(strM373getString2EP1pXo2);
                        Object objRememberedValue9 = gapComposer3.rememberedValue();
                        if (zChanged5 || objRememberedValue9 == neverEqualPolicy) {
                            Function1 function1 = new Function1() { // from class: androidx.compose.material3.BottomSheetKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj4;
                                    if (z5) {
                                        Handshake$$ExternalSyntheticLambda0 handshake$$ExternalSyntheticLambda0 = new Handshake$$ExternalSyntheticLambda0(function04, (byte) 2);
                                        KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                                        semanticsPropertyReceiver.set(SemanticsActions.Dismiss, new AccessibilityAction(strM373getString2EP1pXo3, handshake$$ExternalSyntheticLambda0));
                                        SheetState sheetState4 = sheetState3;
                                        SheetValue currentValue = sheetState4.getCurrentValue();
                                        CoroutineScope coroutineScope5 = coroutineScope4;
                                        SheetValue sheetValue = SheetValue.PartiallyExpanded;
                                        if (currentValue == sheetValue) {
                                            semanticsPropertyReceiver.set(SemanticsActions.Expand, new AccessibilityAction(strM373getString2EP1pXo4, new GapComposer$$ExternalSyntheticLambda0(sheetState4, coroutineScope5, sheetState4, (byte) 5)));
                                        } else if (sheetState4.anchoredDraggableState.getAnchors().hasPositionFor(sheetValue)) {
                                            semanticsPropertyReceiver.set(SemanticsActions.Collapse, new AccessibilityAction(strM373getString2EP1pXo2, new Recomposer$$ExternalSyntheticLambda6(sheetState4, coroutineScope5, (byte) 18)));
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            gapComposer3.updateRememberedValue(function1);
                            objRememberedValue9 = function1;
                        }
                        SheetDefaultsKt.DragHandleWithTooltip(SemanticsModifierKt.semantics(modifierM46clickableoSLSa3U$default, true, (Function1) objRememberedValue9), composableLambdaImpl, gapComposer3, 0);
                        gapComposer3.end(false);
                        composableLambdaImpl2.invoke((Object) ColumnScopeInstance.INSTANCE, (Object) gapComposer3, (Object) 6);
                        gapComposer3.end(true);
                    } else {
                        gapComposer3.skipToGroupEnd();
                    }
                    return Unit.INSTANCE;
                }
            }, gapComposer2), gapComposer2, (i11 & 57344) | (i11 & 112) | 12582912 | (i11 & 896) | (i11 & 7168) | (458752 & (i7 << 15)), 64);
            gapComposer = gapComposer2;
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.BottomSheetKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(i | 1);
                    int iUpdateChangedFlags2 = Stack.updateChangedFlags(i2);
                    CardKt.m254BottomSheetImpll84tTqM(f, modifier, sheetState, function0, f2, z, shape, j, j2, f3, composableLambdaImpl, function2, composableLambdaImpl2, (Composer) obj2, iUpdateChangedFlags, iUpdateChangedFlags2);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Button(Function0 function0, ButtonShapes buttonShapes, Modifier modifier, boolean z, ButtonColors buttonColors, ButtonElevation buttonElevation, PaddingValues paddingValues, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i, int i2) {
        int i3;
        int i4;
        boolean z2;
        ButtonColors buttonColors2;
        ButtonElevation buttonElevation2;
        PaddingValues paddingValues2;
        int i5;
        GapComposer gapComposer;
        Modifier modifier2;
        boolean z3;
        ButtonColors buttonColors3;
        ButtonElevation buttonElevation3;
        PaddingValues paddingValues3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        Modifier modifier3;
        ButtonColors defaultButtonColors$material3;
        int i6;
        PaddingValues paddingValuesM248contentPaddingFor8Feqmps$default;
        PaddingValues paddingValues4;
        ButtonElevation buttonElevation4;
        boolean z4;
        AnimationState animationStateShadowElevation$material3;
        boolean z5;
        Object objRememberedValue;
        Shape shape = buttonShapes.shape;
        Shape shape2 = buttonShapes.pressedShape;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-311513973);
        if ((i & 6) == 0) {
            i3 = (gapComposer2.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gapComposer2.changed(buttonShapes) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i3 |= 384;
        } else {
            if ((i & 384) == 0) {
                i3 |= gapComposer2.changed(modifier) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    z2 = z;
                    i3 |= gapComposer2.changed(z2) ? 2048 : 1024;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        buttonColors2 = buttonColors;
                        int i8 = gapComposer2.changed(buttonColors2) ? 16384 : 8192;
                        i3 |= i8;
                    } else {
                        buttonColors2 = buttonColors;
                    }
                    i3 |= i8;
                } else {
                    buttonColors2 = buttonColors;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        buttonElevation2 = buttonElevation;
                        int i9 = gapComposer2.changed(buttonElevation2) ? 131072 : 65536;
                        i3 |= i9;
                    } else {
                        buttonElevation2 = buttonElevation;
                    }
                    i3 |= i9;
                } else {
                    buttonElevation2 = buttonElevation;
                }
                if ((i2 & 64) != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    i3 |= gapComposer2.changed((Object) null) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                }
                if ((12582912 & i) == 0) {
                    if ((i2 & 128) == 0) {
                        paddingValues2 = paddingValues;
                        int i10 = gapComposer2.changed(paddingValues2) ? 8388608 : 4194304;
                        i3 |= i10;
                    } else {
                        paddingValues2 = paddingValues;
                    }
                    i3 |= i10;
                } else {
                    paddingValues2 = paddingValues;
                }
                if ((i2 & 256) == 0) {
                    if ((i & 100663296) == 0) {
                        i3 |= gapComposer2.changed((Object) null) ? 67108864 : 33554432;
                    }
                    if ((i & 805306368) == 0) {
                        i3 |= gapComposer2.changedInstance(composableLambdaImpl) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
                    }
                    i5 = i3;
                    if (gapComposer2.shouldExecute(i5 & 1, (i5 & 306783379) == 306783378)) {
                        gapComposer = gapComposer2;
                        gapComposer.skipToGroupEnd();
                        modifier2 = modifier;
                        z3 = z2;
                        buttonColors3 = buttonColors2;
                        buttonElevation3 = buttonElevation2;
                        paddingValues3 = paddingValues2;
                    } else {
                        gapComposer2.startDefaults();
                        if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                            modifier3 = i7 != 0 ? Modifier.Companion.$$INSTANCE : modifier;
                            if (i4 != 0) {
                                z2 = true;
                            }
                            if ((i2 & 16) != 0) {
                                PaddingValuesImpl paddingValuesImpl = ButtonDefaults.ContentPadding;
                                defaultButtonColors$material3 = ButtonDefaults.getDefaultButtonColors$material3(((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).colorScheme);
                                i6 = i5 & (-57345);
                            } else {
                                defaultButtonColors$material3 = buttonColors2;
                                i6 = i5;
                            }
                            if ((i2 & 32) != 0) {
                                PaddingValuesImpl paddingValuesImpl2 = ButtonDefaults.ContentPadding;
                                buttonElevation2 = new ButtonElevation();
                                i6 &= -458753;
                            }
                            if ((i2 & 128) != 0) {
                                PaddingValuesImpl paddingValuesImpl3 = ButtonDefaults.ContentPadding;
                                paddingValuesM248contentPaddingFor8Feqmps$default = ButtonDefaults.m248contentPaddingFor8Feqmps$default(ButtonDefaults.m250getMinHeightD9Ej5fM());
                                i6 &= -29360129;
                            } else {
                                paddingValuesM248contentPaddingFor8Feqmps$default = paddingValues2;
                            }
                            paddingValues4 = paddingValuesM248contentPaddingFor8Feqmps$default;
                            buttonElevation4 = buttonElevation2;
                            z4 = z2;
                        } else {
                            gapComposer2.skipToGroupEnd();
                            int i11 = (i2 & 16) != 0 ? i5 & (-57345) : i5;
                            if ((i2 & 32) != 0) {
                                i11 &= -458753;
                            }
                            if ((i2 & 128) != 0) {
                                i11 &= -29360129;
                            }
                            defaultButtonColors$material3 = buttonColors2;
                            buttonElevation4 = buttonElevation2;
                            paddingValues4 = paddingValues2;
                            i6 = i11;
                            z4 = z2;
                            modifier3 = modifier;
                        }
                        gapComposer2.endDefaults();
                        gapComposer2.startReplaceGroup(1112124656);
                        Object objRememberedValue2 = gapComposer2.rememberedValue();
                        NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                        if (objRememberedValue2 == neverEqualPolicy) {
                            objRememberedValue2 = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer2);
                        }
                        MutableInteractionSourceImpl mutableInteractionSourceImpl = (MutableInteractionSourceImpl) objRememberedValue2;
                        gapComposer2.end(false);
                        FiniteAnimationSpec finiteAnimationSpecM272valueyDoVZcs = m272valueyDoVZcs(3, gapComposer2);
                        MutableState mutableStateCollectIsPressedAsState = coil3.size.SizeKt.collectIsPressedAsState(mutableInteractionSourceImpl, gapComposer2, 0);
                        long j = z4 ? defaultButtonColors$material3.containerColor : defaultButtonColors$material3.disabledContainerColor;
                        long j2 = z4 ? defaultButtonColors$material3.contentColor : defaultButtonColors$material3.disabledContentColor;
                        if (buttonElevation4 == null) {
                            gapComposer2.startReplaceGroup(1112635659);
                            gapComposer2.end(false);
                            animationStateShadowElevation$material3 = null;
                        } else {
                            gapComposer2.startReplaceGroup(1282817462);
                            animationStateShadowElevation$material3 = buttonElevation4.shadowElevation$material3(z4, mutableInteractionSourceImpl, gapComposer2, (i6 >> 9) & 910);
                            gapComposer2.end(false);
                        }
                        float f = animationStateShadowElevation$material3 != null ? ((Dp) animationStateShadowElevation$material3.value$delegate.getValue()).value : CropImageView.DEFAULT_ASPECT_RATIO;
                        boolean zBooleanValue = ((Boolean) mutableStateCollectIsPressedAsState.getValue()).booleanValue();
                        int i12 = i6 >> 3;
                        ButtonElevation buttonElevation5 = buttonElevation4;
                        gapComposer2.startReplaceGroup(802092292);
                        Shape shapeRememberAnimatedShape = zBooleanValue ? shape2 : shape;
                        if ((shape instanceof RoundedCornerShape) && (shape2 instanceof RoundedCornerShape)) {
                            gapComposer2.startReplaceGroup(-2066263642);
                            gapComposer2.startMovableGroup(2011556533, buttonShapes);
                            shapeRememberAnimatedShape.getClass();
                            z5 = false;
                            shapeRememberAnimatedShape = Icons$Filled.rememberAnimatedShape((RoundedCornerShape) shapeRememberAnimatedShape, finiteAnimationSpecM272valueyDoVZcs, gapComposer2, 0);
                        } else if ((shape instanceof RoundedCornerShape) && (shape2 instanceof RoundedCornerShape)) {
                            gapComposer2.startReplaceGroup(-2066125816);
                            gapComposer2.startMovableGroup(2011560979, buttonShapes);
                            shapeRememberAnimatedShape.getClass();
                            z5 = false;
                            shapeRememberAnimatedShape = Icons$Filled.rememberAnimatedShape((RoundedCornerShape) shapeRememberAnimatedShape, finiteAnimationSpecM272valueyDoVZcs, gapComposer2, 0);
                        } else {
                            z5 = false;
                            gapComposer2.startReplaceGroup(-2066043170);
                            gapComposer2.end(false);
                            gapComposer2.end(false);
                            objRememberedValue = gapComposer2.rememberedValue();
                            if (objRememberedValue == neverEqualPolicy) {
                                objRememberedValue = new ChipKt$$ExternalSyntheticLambda3((byte) 20);
                                gapComposer2.updateRememberedValue(objRememberedValue);
                            }
                            gapComposer = gapComposer2;
                            SurfaceKt.m339Surfaceo_FOJdg(function0, SemanticsModifierKt.semantics(modifier3, z5, (Function1) objRememberedValue), z4, shapeRememberAnimatedShape, j, j2, CropImageView.DEFAULT_ASPECT_RATIO, f, null, mutableInteractionSourceImpl, Expect_jvmKt.rememberComposableLambda(1669820704, new ButtonKt$$ExternalSyntheticLambda4(j2, paddingValues4, composableLambdaImpl, (byte) 0), gapComposer2), gapComposer, (i12 & 896) | (i6 & 14) | (234881024 & (i6 << 6)), 64);
                            buttonElevation3 = buttonElevation5;
                            modifier2 = modifier3;
                            buttonColors3 = defaultButtonColors$material3;
                            z3 = z4;
                            paddingValues3 = paddingValues4;
                        }
                        Fragment$5$$ExternalSyntheticOutline0.m(gapComposer2, z5, z5, z5);
                        objRememberedValue = gapComposer2.rememberedValue();
                        if (objRememberedValue == neverEqualPolicy) {
                        }
                        gapComposer = gapComposer2;
                        SurfaceKt.m339Surfaceo_FOJdg(function0, SemanticsModifierKt.semantics(modifier3, z5, (Function1) objRememberedValue), z4, shapeRememberAnimatedShape, j, j2, CropImageView.DEFAULT_ASPECT_RATIO, f, null, mutableInteractionSourceImpl, Expect_jvmKt.rememberComposableLambda(1669820704, new ButtonKt$$ExternalSyntheticLambda4(j2, paddingValues4, composableLambdaImpl, (byte) 0), gapComposer2), gapComposer, (i12 & 896) | (i6 & 14) | (234881024 & (i6 << 6)), 64);
                        buttonElevation3 = buttonElevation5;
                        modifier2 = modifier3;
                        buttonColors3 = defaultButtonColors$material3;
                        z3 = z4;
                        paddingValues3 = paddingValues4;
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup == null) {
                        recomposeScopeImplEndRestartGroup.block = new ButtonKt$$ExternalSyntheticLambda2(function0, buttonShapes, modifier2, z3, buttonColors3, buttonElevation3, paddingValues3, composableLambdaImpl, i, i2);
                        return;
                    }
                    return;
                }
                i3 |= 100663296;
                if ((i & 805306368) == 0) {
                }
                i5 = i3;
                if (gapComposer2.shouldExecute(i5 & 1, (i5 & 306783379) == 306783378)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup == null) {
                }
            }
            z2 = z;
            if ((i & 24576) == 0) {
            }
            if ((196608 & i) == 0) {
            }
            if ((i2 & 64) != 0) {
            }
            if ((12582912 & i) == 0) {
            }
            if ((i2 & 256) == 0) {
            }
            if ((i & 805306368) == 0) {
            }
            i5 = i3;
            if (gapComposer2.shouldExecute(i5 & 1, (i5 & 306783379) == 306783378)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
            }
        }
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        z2 = z;
        if ((i & 24576) == 0) {
        }
        if ((196608 & i) == 0) {
        }
        if ((i2 & 64) != 0) {
        }
        if ((12582912 & i) == 0) {
        }
        if ((i2 & 256) == 0) {
        }
        if ((i & 805306368) == 0) {
        }
        i5 = i3;
        if (gapComposer2.shouldExecute(i5 & 1, (i5 & 306783379) == 306783378)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Card(Modifier modifier, Shape shape, CardColors cardColors, CardElevation cardElevation, BorderStroke borderStroke, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Shape shape2;
        CardColors cardColors2;
        CardElevation cardElevation2;
        BorderStroke borderStroke2;
        GapComposer gapComposer;
        final Modifier modifier3;
        final Shape shape3;
        final CardColors cardColors3;
        final CardElevation cardElevation3;
        final BorderStroke borderStroke3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        Shape value;
        CardColors defaultCardColors$material3;
        Modifier modifier4;
        CardElevation cardElevation4;
        Shape shape4;
        BorderStroke borderStroke4;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1359693790);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (gapComposer2.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                shape2 = shape;
                int i5 = gapComposer2.changed(shape2) ? 32 : 16;
                i3 |= i5;
            } else {
                shape2 = shape;
            }
            i3 |= i5;
        } else {
            shape2 = shape;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                cardColors2 = cardColors;
                int i6 = gapComposer2.changed(cardColors2) ? 256 : 128;
                i3 |= i6;
            } else {
                cardColors2 = cardColors;
            }
            i3 |= i6;
        } else {
            cardColors2 = cardColors;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                cardElevation2 = cardElevation;
                int i7 = gapComposer2.changed(cardElevation2) ? 2048 : 1024;
                i3 |= i7;
            } else {
                cardElevation2 = cardElevation;
            }
            i3 |= i7;
        } else {
            cardElevation2 = cardElevation;
        }
        int i8 = i2 & 16;
        if (i8 == 0) {
            if ((i & 24576) == 0) {
                borderStroke2 = borderStroke;
                i3 |= gapComposer2.changed(borderStroke2) ? 16384 : 8192;
            }
            if ((196608 & i) == 0) {
                i3 |= gapComposer2.changedInstance(composableLambdaImpl) ? 131072 : 65536;
            }
            if (gapComposer2.shouldExecute(i3 & 1, (74899 & i3) == 74898)) {
                gapComposer = gapComposer2;
                gapComposer.skipToGroupEnd();
                modifier3 = modifier2;
                shape3 = shape2;
                cardColors3 = cardColors2;
                cardElevation3 = cardElevation2;
                borderStroke3 = borderStroke2;
            } else {
                gapComposer2.startDefaults();
                if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                    Modifier modifier5 = i4 != 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                    if ((i2 & 2) != 0) {
                        value = ShapesKt.getValue(12, gapComposer2);
                        i3 &= -113;
                    } else {
                        value = shape2;
                    }
                    if ((i2 & 4) != 0) {
                        defaultCardColors$material3 = getDefaultCardColors$material3(((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).colorScheme);
                        i3 &= -897;
                    } else {
                        defaultCardColors$material3 = cardColors2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        cardElevation2 = new CardElevation(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, 6.0f);
                    }
                    if (i8 != 0) {
                        CardElevation cardElevation5 = cardElevation2;
                        modifier4 = modifier5;
                        cardElevation4 = cardElevation5;
                        shape4 = value;
                        borderStroke4 = null;
                    } else {
                        CardElevation cardElevation6 = cardElevation2;
                        modifier4 = modifier5;
                        cardElevation4 = cardElevation6;
                        shape4 = value;
                        borderStroke4 = borderStroke2;
                    }
                } else {
                    gapComposer2.skipToGroupEnd();
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    shape4 = shape2;
                    defaultCardColors$material3 = cardColors2;
                    cardElevation4 = cardElevation2;
                    borderStroke4 = borderStroke2;
                    modifier4 = modifier2;
                }
                gapComposer2.endDefaults();
                gapComposer = gapComposer2;
                SurfaceKt.m337SurfaceT9BRK9s(modifier4, shape4, defaultCardColors$material3.containerColor, defaultCardColors$material3.contentColor, CropImageView.DEFAULT_ASPECT_RATIO, ((Dp) cardElevation4.shadowElevation$material3(true, null, gapComposer2, ((i3 >> 3) & 896) | 54).getValue()).value, borderStroke4, Expect_jvmKt.rememberComposableLambda(-97109725, new CardKt$$ExternalSyntheticLambda1(composableLambdaImpl, (byte) 0), gapComposer2), gapComposer, (i3 & 14) | 12582912 | (i3 & 112) | ((i3 << 6) & 3670016), 16);
                cardColors3 = defaultCardColors$material3;
                shape3 = shape4;
                borderStroke3 = borderStroke4;
                cardElevation3 = cardElevation4;
                modifier3 = modifier4;
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.CardKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        CardKt.Card(modifier3, shape3, cardColors3, cardElevation3, borderStroke3, composableLambdaImpl, (Composer) obj, Stack.updateChangedFlags(i | 1), i2);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 24576;
        borderStroke2 = borderStroke;
        if ((196608 & i) == 0) {
        }
        if (gapComposer2.shouldExecute(i3 & 1, (74899 & i3) == 74898)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    public static final void Checkbox(boolean z, Function1 function1, Modifier modifier, boolean z2, CheckboxColors checkboxColors, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        boolean z3;
        GapComposer gapComposer;
        CheckboxColors checkboxColors2;
        Modifier modifier3;
        CheckboxColors checkboxColors3;
        boolean z4;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-1406741137);
        if ((i & 6) == 0) {
            i2 = i | (gapComposer2.changed(z) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer2.changedInstance(function1) ? 32 : 16;
        }
        int i3 = i2 | 208256;
        if (gapComposer2.shouldExecute(i3 & 1, (74899 & i3) != 74898)) {
            gapComposer2.startDefaults();
            if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                CheckboxColors checkboxColorsColors = colors(gapComposer2);
                modifier3 = Modifier.Companion.$$INSTANCE;
                checkboxColors3 = checkboxColorsColors;
                z4 = true;
            } else {
                gapComposer2.skipToGroupEnd();
                modifier3 = modifier;
                z4 = z2;
                checkboxColors3 = checkboxColors;
            }
            gapComposer2.endDefaults();
            Modifier modifier4 = modifier3;
            CheckboxImpl(12804150, checkboxColors3, gapComposer2, modifier4, z ? ToggleableState.On : ToggleableState.Off, function1 != null ? new CheckboxKt$$ExternalSyntheticLambda2((byte) 0, function1, z) : null, z4);
            gapComposer = gapComposer2;
            modifier2 = modifier4;
            checkboxColors2 = checkboxColors3;
            z3 = z4;
        } else {
            gapComposer2.skipToGroupEnd();
            modifier2 = modifier;
            z3 = z2;
            gapComposer = gapComposer2;
            checkboxColors2 = checkboxColors;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new CheckboxKt$$ExternalSyntheticLambda1(z, function1, modifier2, z3, checkboxColors2, i, (byte) 0);
        }
    }

    public static final void CheckboxImpl(int i, CheckboxColors checkboxColors, Composer composer, Modifier modifier, ToggleableState toggleableState, Function0 function0, boolean z) {
        int i2;
        int i3;
        long j;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(587995643);
        if ((i & 6) == 0) {
            i2 = (gapComposer.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gapComposer.changed(toggleableState.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gapComposer.changed(checkboxColors) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? gapComposer.changed((Object) null) : gapComposer.changedInstance(null) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= (262144 & i) == 0 ? gapComposer.changed((Object) null) : gapComposer.changedInstance(null) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= gapComposer.changedInstance(function0) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= gapComposer.changed((Object) null) ? 8388608 : 4194304;
        }
        if (gapComposer.shouldExecute(i2 & 1, (4793491 & i2) != 4793490)) {
            checkboxColors.getClass();
            long j2 = 0;
            long j3 = toggleableState == ToggleableState.Off ? 0L : checkboxColors.checkedCheckmarkColor;
            if (z) {
                int iOrdinal = toggleableState.ordinal();
                if (iOrdinal == 0) {
                    j2 = checkboxColors.checkedBoxColor;
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        PathKt$$ExternalSyntheticBUOutline0.m$1();
                        return;
                    }
                    j2 = checkboxColors.checkedBoxColor;
                }
            } else {
                int iOrdinal2 = toggleableState.ordinal();
                if (iOrdinal2 == 0) {
                    j2 = checkboxColors.disabledCheckedBoxColor;
                } else if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        PathKt$$ExternalSyntheticBUOutline0.m$1();
                        return;
                    }
                    j2 = checkboxColors.disabledIndeterminateBoxColor;
                }
            }
            if (z) {
                int iOrdinal3 = toggleableState.ordinal();
                if (iOrdinal3 == 0) {
                    i3 = i2;
                    j = checkboxColors.checkedBorderColor;
                } else if (iOrdinal3 != 1) {
                    if (iOrdinal3 != 2) {
                        PathKt$$ExternalSyntheticBUOutline0.m$1();
                        return;
                    }
                    i3 = i2;
                    j = checkboxColors.checkedBorderColor;
                } else {
                    i3 = i2;
                    j = checkboxColors.uncheckedBorderColor;
                }
            } else {
                i3 = i2;
                int iOrdinal4 = toggleableState.ordinal();
                if (iOrdinal4 == 0) {
                    j = checkboxColors.disabledBorderColor;
                } else if (iOrdinal4 == 1) {
                    j = checkboxColors.disabledUncheckedBorderColor;
                } else {
                    if (iOrdinal4 != 2) {
                        PathKt$$ExternalSyntheticBUOutline0.m$1();
                        return;
                    }
                    j = checkboxColors.disabledIndeterminateBorderColor;
                }
            }
            int i4 = i3 << 9;
            m255CheckboxImplFn5IGeM(z, toggleableState, modifier, j3, j2, j, ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, ColorSpaces.Unspecified), function0, gapComposer, ((i3 >> 3) & 126) | ((i3 << 6) & 896) | 16777216 | (29360128 & i4) | 134217728 | (i4 & 234881024), (i3 >> 12) & 8064);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new CheckboxKt$$ExternalSyntheticLambda3(i, checkboxColors, modifier, toggleableState, function0, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x0238 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0278 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x037e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x04ee A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x04f0  */
    /* renamed from: CheckboxImpl-Fn5IGeM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m255CheckboxImplFn5IGeM(final boolean z, ToggleableState toggleableState, final Modifier modifier, final long j, final long j2, long j3, final long j4, final Function0 function0, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        ToggleableState toggleableState2;
        long j5;
        Modifier modifier2;
        int i5;
        float f;
        Modifier modifierM183triStateToggleableO2vRcR0;
        FiniteAnimationSpec finiteAnimationSpec;
        Object objM;
        float f2;
        boolean zChanged;
        Object objRememberedValue;
        byte b;
        int iOrdinal;
        float f3;
        boolean zChanged2;
        Object objRememberedValue2;
        Object objM2;
        int iOrdinal2;
        float f4;
        boolean zChanged3;
        Object objRememberedValue3;
        int iOrdinal3;
        boolean z2;
        boolean z3;
        float f5;
        boolean zChanged4;
        Object objRememberedValue4;
        Transition.Segment segment;
        FiniteAnimationSpec finiteAnimationSpec2;
        SnapSpec snapSpec;
        Object objRememberedValue5;
        boolean z4;
        char c;
        FiniteAnimationSpec finiteAnimationSpecM272valueyDoVZcs;
        boolean z5;
        State stateRememberUpdatedState;
        State state;
        State stateRememberUpdatedState2;
        Object obj;
        boolean z6;
        boolean z7;
        Object objRememberedValue6;
        boolean z8;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-844909794);
        if ((i & 6) == 0) {
            i3 = (gapComposer.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gapComposer.changed(toggleableState.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gapComposer.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gapComposer.changed(j) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= gapComposer.changed(j2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= gapComposer.changed(j3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= gapComposer.changed(j4) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= (i & 16777216) == 0 ? gapComposer.changed((Object) null) : gapComposer.changedInstance(null) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= (i & 134217728) == 0 ? gapComposer.changed((Object) null) : gapComposer.changedInstance(null) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i3 |= gapComposer.changed(20.0f) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
        }
        int i6 = i3;
        if ((i2 & 6) == 0) {
            i4 = (gapComposer.changed(2.0f) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= gapComposer.changed(2.0f) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= gapComposer.changedInstance(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= gapComposer.changed((Object) null) ? 2048 : 1024;
        }
        if (gapComposer.shouldExecute(i6 & 1, ((i6 & 306783379) == 306783378 && (i4 & 1171) == 1170) ? false : true)) {
            int i7 = CheckboxTokens.$r8$clinit;
            RippleNodeFactory rippleNodeFactoryM313rippleOu1YvPQ$default = RippleKt.m313rippleOu1YvPQ$default(false, 20.0f, j4, RoundedCornerShapeKt.RoundedCornerShape(25), 240);
            int i8 = i4;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            if (function0 != null) {
                HorizontalAlignmentLine horizontalAlignmentLine = InteractiveComponentSizeKt.MinimumInteractiveTopAlignmentLine;
                modifier2 = MinimumInteractiveModifier.INSTANCE;
            } else {
                modifier2 = companion;
            }
            Modifier modifierThen = modifier.then(modifier2);
            if (function0 != null) {
                i5 = i8;
                f = 2.0f;
                toggleableState2 = toggleableState;
                modifierM183triStateToggleableO2vRcR0 = SelectableKt.m183triStateToggleableO2vRcR0(companion, toggleableState2, rippleNodeFactoryM313rippleOu1YvPQ$default, z, new Role(1), function0);
            } else {
                toggleableState2 = toggleableState;
                i5 = i8;
                f = 2.0f;
                modifierM183triStateToggleableO2vRcR0 = companion;
            }
            Modifier modifierThen2 = modifierThen.then(modifierM183triStateToggleableO2vRcR0);
            Modifier modifierM135padding3ABfNKs = companion;
            if (!Dp.m796equalsimpl0(f, Float.NaN)) {
                modifierM135padding3ABfNKs = OffsetKt.m135padding3ABfNKs(companion, f);
            }
            Modifier modifierM148requiredSize3ABfNKs = SizeKt.m148requiredSize3ABfNKs(SizeKt.wrapContentSize$default(modifierThen2.then(modifierM135padding3ABfNKs)));
            TransitionInstance transitionInstanceUpdateTransition = ArcSplineKt.updateTransition(toggleableState2, null, gapComposer, (i6 >> 3) & 14, 2);
            TagPayloadReader tagPayloadReader = transitionInstanceUpdateTransition.transitionState;
            FiniteAnimationSpec finiteAnimationSpecM272valueyDoVZcs2 = m272valueyDoVZcs(0, gapComposer);
            TwoWayConverterImpl twoWayConverterImpl = ArcSplineKt.FloatToVector;
            boolean zIsSeeking = transitionInstanceUpdateTransition.isSeeking();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (zIsSeeking) {
                finiteAnimationSpec = finiteAnimationSpecM272valueyDoVZcs2;
                objM = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer, 1666827533, false, tagPayloadReader);
            } else {
                gapComposer.startReplaceGroup(1666573488);
                boolean zChanged5 = gapComposer.changed(transitionInstanceUpdateTransition);
                objM = gapComposer.rememberedValue();
                if (zChanged5 || objM == neverEqualPolicy) {
                    Snapshot currentThreadSnapshot = Lock.getCurrentThreadSnapshot();
                    Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                    Snapshot snapshotMakeCurrentNonObservable = Lock.makeCurrentNonObservable(currentThreadSnapshot);
                    finiteAnimationSpec = finiteAnimationSpecM272valueyDoVZcs2;
                    try {
                        Object currentState = tagPayloadReader.getCurrentState();
                        Lock.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                        gapComposer.updateRememberedValue(currentState);
                        objM = currentState;
                        z8 = false;
                    } finally {
                    }
                } else {
                    finiteAnimationSpec = finiteAnimationSpecM272valueyDoVZcs2;
                    z8 = false;
                }
                gapComposer.end(z8);
            }
            gapComposer.startReplaceGroup(-519708456);
            int iOrdinal4 = ((ToggleableState) objM).ordinal();
            if (iOrdinal4 == 0) {
                f2 = 1.0f;
                gapComposer.end(false);
                Float fValueOf = Float.valueOf(f2);
                zChanged = gapComposer.changed(transitionInstanceUpdateTransition);
                objRememberedValue = gapComposer.rememberedValue();
                b = 3;
                if (zChanged || objRememberedValue == neverEqualPolicy) {
                    objRememberedValue = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, b));
                    gapComposer.updateRememberedValue(objRememberedValue);
                }
                ToggleableState toggleableState3 = (ToggleableState) ((State) objRememberedValue).getValue();
                gapComposer.startReplaceGroup(-519708456);
                iOrdinal = toggleableState3.ordinal();
                if (iOrdinal == 0) {
                    f3 = 1.0f;
                    gapComposer.end(false);
                    Float fValueOf2 = Float.valueOf(f3);
                    zChanged2 = gapComposer.changed(transitionInstanceUpdateTransition);
                    objRememberedValue2 = gapComposer.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == neverEqualPolicy) {
                        objRememberedValue2 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 4));
                        gapComposer.updateRememberedValue(objRememberedValue2);
                    }
                    Transition.Segment segment2 = (Transition.Segment) ((State) objRememberedValue2).getValue();
                    gapComposer.startReplaceGroup(-300210216);
                    Object initialState = segment2.getInitialState();
                    ToggleableState toggleableState4 = ToggleableState.Off;
                    FiniteAnimationSpec snapSpec2 = (initialState != toggleableState4 && segment2.getTargetState() == toggleableState4) ? new SnapSpec(100) : finiteAnimationSpec;
                    gapComposer.end(false);
                    Transition.TransitionAnimationState transitionAnimationStateCreateTransitionAnimation = ArcSplineKt.createTransitionAnimation(transitionInstanceUpdateTransition, fValueOf, fValueOf2, snapSpec2, twoWayConverterImpl, gapComposer, 0);
                    if (transitionInstanceUpdateTransition.isSeeking()) {
                        gapComposer.startReplaceGroup(1666573488);
                        boolean zChanged6 = gapComposer.changed(transitionInstanceUpdateTransition);
                        objM2 = gapComposer.rememberedValue();
                        if (zChanged6 || objM2 == neverEqualPolicy) {
                            Snapshot currentThreadSnapshot2 = Lock.getCurrentThreadSnapshot();
                            Function1 readObserver2 = currentThreadSnapshot2 != null ? currentThreadSnapshot2.getReadObserver() : null;
                            Snapshot snapshotMakeCurrentNonObservable2 = Lock.makeCurrentNonObservable(currentThreadSnapshot2);
                            try {
                                Object currentState2 = tagPayloadReader.getCurrentState();
                                Lock.restoreNonObservable(currentThreadSnapshot2, snapshotMakeCurrentNonObservable2, readObserver2);
                                gapComposer.updateRememberedValue(currentState2);
                                objM2 = currentState2;
                            } finally {
                            }
                        }
                        gapComposer.end(false);
                    } else {
                        objM2 = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer, 1666827533, false, tagPayloadReader);
                    }
                    gapComposer.startReplaceGroup(244721199);
                    iOrdinal2 = ((ToggleableState) objM2).ordinal();
                    if (iOrdinal2 != 0 || iOrdinal2 == 1) {
                        f4 = CropImageView.DEFAULT_ASPECT_RATIO;
                    } else {
                        if (iOrdinal2 != 2) {
                            PathKt$$ExternalSyntheticBUOutline0.m$1();
                            return;
                        }
                        f4 = 1.0f;
                    }
                    gapComposer.end(false);
                    Float fValueOf3 = Float.valueOf(f4);
                    zChanged3 = gapComposer.changed(transitionInstanceUpdateTransition);
                    objRememberedValue3 = gapComposer.rememberedValue();
                    if (!zChanged3 || objRememberedValue3 == neverEqualPolicy) {
                        objRememberedValue3 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 5));
                        gapComposer.updateRememberedValue(objRememberedValue3);
                    }
                    ToggleableState toggleableState5 = (ToggleableState) ((State) objRememberedValue3).getValue();
                    gapComposer.startReplaceGroup(244721199);
                    iOrdinal3 = toggleableState5.ordinal();
                    if (iOrdinal3 == 0) {
                        z2 = true;
                        if (iOrdinal3 != 1) {
                            if (iOrdinal3 != 2) {
                                PathKt$$ExternalSyntheticBUOutline0.m$1();
                                return;
                            } else {
                                z3 = false;
                                f5 = 1.0f;
                            }
                        }
                        gapComposer.end(z3);
                        Float fValueOf4 = Float.valueOf(f5);
                        zChanged4 = gapComposer.changed(transitionInstanceUpdateTransition);
                        objRememberedValue4 = gapComposer.rememberedValue();
                        if (zChanged4 || objRememberedValue4 == neverEqualPolicy) {
                            objRememberedValue4 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 6));
                            gapComposer.updateRememberedValue(objRememberedValue4);
                        }
                        segment = (Transition.Segment) ((State) objRememberedValue4).getValue();
                        gapComposer.startReplaceGroup(562539823);
                        if (segment.getInitialState() != toggleableState4) {
                            snapSpec = ArcSplineKt.snap$default();
                        } else if (segment.getTargetState() == toggleableState4) {
                            snapSpec = new SnapSpec(100);
                        } else {
                            finiteAnimationSpec2 = finiteAnimationSpec;
                            gapComposer.end(false);
                            Transition.TransitionAnimationState transitionAnimationStateCreateTransitionAnimation2 = ArcSplineKt.createTransitionAnimation(transitionInstanceUpdateTransition, fValueOf3, fValueOf4, finiteAnimationSpec2, twoWayConverterImpl, gapComposer, 0);
                            objRememberedValue5 = gapComposer.rememberedValue();
                            if (objRememberedValue5 == neverEqualPolicy) {
                                objRememberedValue5 = new CheckDrawingCache();
                                gapComposer.updateRememberedValue(objRememberedValue5);
                            }
                            CheckDrawingCache checkDrawingCache = (CheckDrawingCache) objRememberedValue5;
                            if (toggleableState2 == toggleableState4) {
                                gapComposer.startReplaceGroup(-1251369636);
                                c = 4;
                                finiteAnimationSpecM272valueyDoVZcs = m272valueyDoVZcs(4, gapComposer);
                                z4 = false;
                                gapComposer.end(false);
                            } else {
                                z4 = false;
                                c = 4;
                                gapComposer.startReplaceGroup(-1251288230);
                                finiteAnimationSpecM272valueyDoVZcs = m272valueyDoVZcs(3, gapComposer);
                                gapComposer.end(false);
                            }
                            FiniteAnimationSpec finiteAnimationSpec3 = finiteAnimationSpecM272valueyDoVZcs;
                            AnimateAsState animateAsStateM17animateColorAsStateeuL9pac = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(j, finiteAnimationSpec3, null, gapComposer, (i6 >> 9) & 14, 12);
                            if (z) {
                                gapComposer.startReplaceGroup(2098967323);
                                z5 = z2;
                                stateRememberUpdatedState = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(j2, finiteAnimationSpec3, null, gapComposer, (i6 >> 12) & 14, 12);
                                gapComposer.end(z4);
                            } else {
                                z5 = z2;
                                gapComposer.startReplaceGroup(2099049318);
                                stateRememberUpdatedState = Stack.rememberUpdatedState(new Color(j2), gapComposer);
                                gapComposer.end(z4);
                            }
                            State state2 = stateRememberUpdatedState;
                            if (z) {
                                gapComposer.startReplaceGroup(2099286840);
                                j5 = j3;
                                state = state2;
                                stateRememberUpdatedState2 = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(j5, finiteAnimationSpec3, null, gapComposer, (i6 >> 15) & 14, 12);
                                gapComposer.end(z4);
                            } else {
                                j5 = j3;
                                state = state2;
                                gapComposer.startReplaceGroup(2099371811);
                                stateRememberUpdatedState2 = Stack.rememberUpdatedState(new Color(j5), gapComposer);
                                gapComposer.end(z4);
                            }
                            gapComposer.startReplaceGroup(2099646595);
                            float fFloor = (float) Math.floor(((Density) gapComposer.consume(CompositionLocalsKt.LocalDensity)).mo81toPx0680j_4(2.0f));
                            gapComposer.end(z4);
                            boolean zChanged7 = gapComposer.changed(state) | gapComposer.changed(stateRememberUpdatedState2) | ((i5 & 14) == 4 ? z5 : z4);
                            if ((i6 & 234881024) != 67108864) {
                                if ((i6 & 134217728) != 0) {
                                    obj = null;
                                    if (gapComposer.changedInstance(null)) {
                                    }
                                    boolean zChanged8 = zChanged7 | z6 | gapComposer.changed(fFloor) | gapComposer.changed(animateAsStateM17animateColorAsStateeuL9pac) | gapComposer.changed(transitionAnimationStateCreateTransitionAnimation) | gapComposer.changed(transitionAnimationStateCreateTransitionAnimation2);
                                    if ((i6 & 29360128) != 8388608 && ((i6 & 16777216) == 0 || !gapComposer.changedInstance(obj))) {
                                        z5 = false;
                                    }
                                    z7 = zChanged8 | z5;
                                    objRememberedValue6 = gapComposer.rememberedValue();
                                    if (z7 || objRememberedValue6 == neverEqualPolicy) {
                                        objRememberedValue6 = new CheckboxKt$$ExternalSyntheticLambda4(fFloor, transitionAnimationStateCreateTransitionAnimation, transitionAnimationStateCreateTransitionAnimation2, checkDrawingCache, state, stateRememberUpdatedState2, animateAsStateM17animateColorAsStateeuL9pac);
                                        gapComposer.updateRememberedValue(objRememberedValue6);
                                    }
                                    ImageKt.Canvas(0, gapComposer, modifierM148requiredSize3ABfNKs, (Function1) objRememberedValue6);
                                } else {
                                    obj = null;
                                }
                                z6 = z4;
                                boolean zChanged82 = zChanged7 | z6 | gapComposer.changed(fFloor) | gapComposer.changed(animateAsStateM17animateColorAsStateeuL9pac) | gapComposer.changed(transitionAnimationStateCreateTransitionAnimation) | gapComposer.changed(transitionAnimationStateCreateTransitionAnimation2);
                                if ((i6 & 29360128) != 8388608) {
                                    z5 = false;
                                }
                                z7 = zChanged82 | z5;
                                objRememberedValue6 = gapComposer.rememberedValue();
                                if (z7) {
                                    objRememberedValue6 = new CheckboxKt$$ExternalSyntheticLambda4(fFloor, transitionAnimationStateCreateTransitionAnimation, transitionAnimationStateCreateTransitionAnimation2, checkDrawingCache, state, stateRememberUpdatedState2, animateAsStateM17animateColorAsStateeuL9pac);
                                    gapComposer.updateRememberedValue(objRememberedValue6);
                                    ImageKt.Canvas(0, gapComposer, modifierM148requiredSize3ABfNKs, (Function1) objRememberedValue6);
                                }
                            } else {
                                obj = null;
                            }
                            z6 = z5;
                            boolean zChanged822 = zChanged7 | z6 | gapComposer.changed(fFloor) | gapComposer.changed(animateAsStateM17animateColorAsStateeuL9pac) | gapComposer.changed(transitionAnimationStateCreateTransitionAnimation) | gapComposer.changed(transitionAnimationStateCreateTransitionAnimation2);
                            if ((i6 & 29360128) != 8388608) {
                            }
                            z7 = zChanged822 | z5;
                            objRememberedValue6 = gapComposer.rememberedValue();
                            if (z7) {
                            }
                        }
                        finiteAnimationSpec2 = snapSpec;
                        gapComposer.end(false);
                        Transition.TransitionAnimationState transitionAnimationStateCreateTransitionAnimation22 = ArcSplineKt.createTransitionAnimation(transitionInstanceUpdateTransition, fValueOf3, fValueOf4, finiteAnimationSpec2, twoWayConverterImpl, gapComposer, 0);
                        objRememberedValue5 = gapComposer.rememberedValue();
                        if (objRememberedValue5 == neverEqualPolicy) {
                        }
                        CheckDrawingCache checkDrawingCache2 = (CheckDrawingCache) objRememberedValue5;
                        if (toggleableState2 == toggleableState4) {
                        }
                        FiniteAnimationSpec finiteAnimationSpec32 = finiteAnimationSpecM272valueyDoVZcs;
                        AnimateAsState animateAsStateM17animateColorAsStateeuL9pac2 = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(j, finiteAnimationSpec32, null, gapComposer, (i6 >> 9) & 14, 12);
                        if (z) {
                        }
                        State state22 = stateRememberUpdatedState;
                        if (z) {
                        }
                        gapComposer.startReplaceGroup(2099646595);
                        float fFloor2 = (float) Math.floor(((Density) gapComposer.consume(CompositionLocalsKt.LocalDensity)).mo81toPx0680j_4(2.0f));
                        gapComposer.end(z4);
                        boolean zChanged72 = gapComposer.changed(state) | gapComposer.changed(stateRememberUpdatedState2) | ((i5 & 14) == 4 ? z5 : z4);
                        if ((i6 & 234881024) != 67108864) {
                        }
                        z6 = z5;
                        boolean zChanged8222 = zChanged72 | z6 | gapComposer.changed(fFloor2) | gapComposer.changed(animateAsStateM17animateColorAsStateeuL9pac2) | gapComposer.changed(transitionAnimationStateCreateTransitionAnimation) | gapComposer.changed(transitionAnimationStateCreateTransitionAnimation22);
                        if ((i6 & 29360128) != 8388608) {
                        }
                        z7 = zChanged8222 | z5;
                        objRememberedValue6 = gapComposer.rememberedValue();
                        if (z7) {
                        }
                    } else {
                        z2 = true;
                    }
                    z3 = false;
                    f5 = CropImageView.DEFAULT_ASPECT_RATIO;
                    gapComposer.end(z3);
                    Float fValueOf42 = Float.valueOf(f5);
                    zChanged4 = gapComposer.changed(transitionInstanceUpdateTransition);
                    objRememberedValue4 = gapComposer.rememberedValue();
                    if (zChanged4) {
                        objRememberedValue4 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 6));
                        gapComposer.updateRememberedValue(objRememberedValue4);
                        segment = (Transition.Segment) ((State) objRememberedValue4).getValue();
                        gapComposer.startReplaceGroup(562539823);
                        if (segment.getInitialState() != toggleableState4) {
                        }
                        finiteAnimationSpec2 = snapSpec;
                        gapComposer.end(false);
                        Transition.TransitionAnimationState transitionAnimationStateCreateTransitionAnimation222 = ArcSplineKt.createTransitionAnimation(transitionInstanceUpdateTransition, fValueOf3, fValueOf42, finiteAnimationSpec2, twoWayConverterImpl, gapComposer, 0);
                        objRememberedValue5 = gapComposer.rememberedValue();
                        if (objRememberedValue5 == neverEqualPolicy) {
                        }
                        CheckDrawingCache checkDrawingCache22 = (CheckDrawingCache) objRememberedValue5;
                        if (toggleableState2 == toggleableState4) {
                        }
                        FiniteAnimationSpec finiteAnimationSpec322 = finiteAnimationSpecM272valueyDoVZcs;
                        AnimateAsState animateAsStateM17animateColorAsStateeuL9pac22 = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(j, finiteAnimationSpec322, null, gapComposer, (i6 >> 9) & 14, 12);
                        if (z) {
                        }
                        State state222 = stateRememberUpdatedState;
                        if (z) {
                        }
                        gapComposer.startReplaceGroup(2099646595);
                        float fFloor22 = (float) Math.floor(((Density) gapComposer.consume(CompositionLocalsKt.LocalDensity)).mo81toPx0680j_4(2.0f));
                        gapComposer.end(z4);
                        boolean zChanged722 = gapComposer.changed(state) | gapComposer.changed(stateRememberUpdatedState2) | ((i5 & 14) == 4 ? z5 : z4);
                        if ((i6 & 234881024) != 67108864) {
                        }
                        z6 = z5;
                        boolean zChanged82222 = zChanged722 | z6 | gapComposer.changed(fFloor22) | gapComposer.changed(animateAsStateM17animateColorAsStateeuL9pac22) | gapComposer.changed(transitionAnimationStateCreateTransitionAnimation) | gapComposer.changed(transitionAnimationStateCreateTransitionAnimation222);
                        if ((i6 & 29360128) != 8388608) {
                        }
                        z7 = zChanged82222 | z5;
                        objRememberedValue6 = gapComposer.rememberedValue();
                        if (z7) {
                        }
                    }
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        PathKt$$ExternalSyntheticBUOutline0.m$1();
                        return;
                    }
                    f3 = 1.0f;
                    gapComposer.end(false);
                    Float fValueOf22 = Float.valueOf(f3);
                    zChanged2 = gapComposer.changed(transitionInstanceUpdateTransition);
                    objRememberedValue2 = gapComposer.rememberedValue();
                    if (zChanged2) {
                        objRememberedValue2 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 4));
                        gapComposer.updateRememberedValue(objRememberedValue2);
                        Transition.Segment segment22 = (Transition.Segment) ((State) objRememberedValue2).getValue();
                        gapComposer.startReplaceGroup(-300210216);
                        Object initialState2 = segment22.getInitialState();
                        ToggleableState toggleableState42 = ToggleableState.Off;
                        if (initialState2 != toggleableState42) {
                            gapComposer.end(false);
                            Transition.TransitionAnimationState transitionAnimationStateCreateTransitionAnimation3 = ArcSplineKt.createTransitionAnimation(transitionInstanceUpdateTransition, fValueOf, fValueOf22, snapSpec2, twoWayConverterImpl, gapComposer, 0);
                            if (transitionInstanceUpdateTransition.isSeeking()) {
                            }
                            gapComposer.startReplaceGroup(244721199);
                            iOrdinal2 = ((ToggleableState) objM2).ordinal();
                            if (iOrdinal2 != 0) {
                                f4 = CropImageView.DEFAULT_ASPECT_RATIO;
                                gapComposer.end(false);
                                Float fValueOf32 = Float.valueOf(f4);
                                zChanged3 = gapComposer.changed(transitionInstanceUpdateTransition);
                                objRememberedValue3 = gapComposer.rememberedValue();
                                if (!zChanged3) {
                                    objRememberedValue3 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, (byte) 5));
                                    gapComposer.updateRememberedValue(objRememberedValue3);
                                    ToggleableState toggleableState52 = (ToggleableState) ((State) objRememberedValue3).getValue();
                                    gapComposer.startReplaceGroup(244721199);
                                    iOrdinal3 = toggleableState52.ordinal();
                                    if (iOrdinal3 == 0) {
                                    }
                                    z3 = false;
                                    f5 = CropImageView.DEFAULT_ASPECT_RATIO;
                                    gapComposer.end(z3);
                                    Float fValueOf422 = Float.valueOf(f5);
                                    zChanged4 = gapComposer.changed(transitionInstanceUpdateTransition);
                                    objRememberedValue4 = gapComposer.rememberedValue();
                                    if (zChanged4) {
                                    }
                                }
                            }
                        }
                    }
                } else {
                    f3 = CropImageView.DEFAULT_ASPECT_RATIO;
                    gapComposer.end(false);
                    Float fValueOf222 = Float.valueOf(f3);
                    zChanged2 = gapComposer.changed(transitionInstanceUpdateTransition);
                    objRememberedValue2 = gapComposer.rememberedValue();
                    if (zChanged2) {
                    }
                }
            } else if (iOrdinal4 != 1) {
                if (iOrdinal4 != 2) {
                    PathKt$$ExternalSyntheticBUOutline0.m$1();
                    return;
                }
                f2 = 1.0f;
                gapComposer.end(false);
                Float fValueOf5 = Float.valueOf(f2);
                zChanged = gapComposer.changed(transitionInstanceUpdateTransition);
                objRememberedValue = gapComposer.rememberedValue();
                b = 3;
                if (zChanged) {
                    objRememberedValue = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ListItemKt$InteractiveListItem$$inlined$animateColor$1(transitionInstanceUpdateTransition, b));
                    gapComposer.updateRememberedValue(objRememberedValue);
                    ToggleableState toggleableState32 = (ToggleableState) ((State) objRememberedValue).getValue();
                    gapComposer.startReplaceGroup(-519708456);
                    iOrdinal = toggleableState32.ordinal();
                    if (iOrdinal == 0) {
                    }
                }
            } else {
                f2 = CropImageView.DEFAULT_ASPECT_RATIO;
                gapComposer.end(false);
                Float fValueOf52 = Float.valueOf(f2);
                zChanged = gapComposer.changed(transitionInstanceUpdateTransition);
                objRememberedValue = gapComposer.rememberedValue();
                b = 3;
                if (zChanged) {
                }
            }
        } else {
            toggleableState2 = toggleableState;
            j5 = j3;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            final ToggleableState toggleableState6 = toggleableState2;
            final long j6 = j5;
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.CheckboxKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(i | 1);
                    int iUpdateChangedFlags2 = Stack.updateChangedFlags(i2);
                    CardKt.m255CheckboxImplFn5IGeM(z, toggleableState6, modifier, j, j2, j6, j4, function0, (Composer) obj2, iUpdateChangedFlags, iUpdateChangedFlags2);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* renamed from: DropdownMenu-IlH_yew, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m256DropdownMenuIlH_yew(final boolean z, final Function0 function0, Modifier modifier, long j, ScrollState scrollState, PopupProperties popupProperties, Shape shape, long j2, float f, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i, final int i2) {
        Function0 function02;
        Modifier modifier2;
        int i3;
        PopupProperties popupProperties2;
        int i4;
        final long j3;
        final ScrollState scrollState2;
        final Shape shape2;
        final long j4;
        final float f2;
        final Modifier modifier3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        long jFloatToRawIntBits;
        Modifier modifier4;
        Shape value;
        ScrollState scrollState3;
        int i5;
        long value2;
        float f3;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1725609375);
        int i6 = (gapComposer.changed(z) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            function02 = function0;
            i6 |= gapComposer.changedInstance(function02) ? 32 : 16;
        } else {
            function02 = function0;
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i6 |= 384;
        } else {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i6 |= gapComposer.changed(modifier2) ? 256 : 128;
            }
            int i8 = i6 | 11264;
            i3 = i2 & 32;
            if (i3 != 0) {
                if ((196608 & i) == 0) {
                    popupProperties2 = popupProperties;
                    i8 |= gapComposer.changed(popupProperties2) ? 131072 : 65536;
                }
                i4 = i8 | 910688256;
                if (gapComposer.shouldExecute(i4 & 1, (306783379 & i4) != 306783378)) {
                    gapComposer.startDefaults();
                    if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                        Modifier modifier5 = i7 != 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                        jFloatToRawIntBits = (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) & 4294967295L) | (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) << 32);
                        ScrollState scrollStateRememberScrollState = ImageKt.rememberScrollState(gapComposer);
                        if (i3 != 0) {
                            popupProperties2 = MenuDefaults.DefaultMenuProperties;
                        }
                        PopupProperties popupProperties3 = MenuDefaults.DefaultMenuProperties;
                        modifier4 = modifier5;
                        value = ShapesKt.getValue(4, gapComposer);
                        scrollState3 = scrollStateRememberScrollState;
                        i5 = i4 & (-33087489);
                        value2 = ColorSchemeKt.getValue(36, gapComposer);
                        f3 = MenuDefaults.ShadowElevation;
                    } else {
                        gapComposer.skipToGroupEnd();
                        i5 = i4 & (-33087489);
                        jFloatToRawIntBits = j;
                        scrollState3 = scrollState;
                        value = shape;
                        value2 = j2;
                        f3 = f;
                        modifier4 = modifier2;
                    }
                    gapComposer.endDefaults();
                    Object objRememberedValue = gapComposer.rememberedValue();
                    Object obj = Composer.Companion.Empty;
                    if (objRememberedValue == obj) {
                        objRememberedValue = new MutableTransitionState(Boolean.FALSE);
                        gapComposer.updateRememberedValue(objRememberedValue);
                    }
                    MutableTransitionState mutableTransitionState = (MutableTransitionState) objRememberedValue;
                    mutableTransitionState.targetState$delegate.setValue(Boolean.valueOf(z));
                    if (((Boolean) mutableTransitionState.currentState$delegate.getValue()).booleanValue() || ((Boolean) mutableTransitionState.targetState$delegate.getValue()).booleanValue()) {
                        gapComposer.startReplaceGroup(1165885407);
                        Density density = (Density) gapComposer.consume(CompositionLocalsKt.LocalDensity);
                        boolean zChanged = gapComposer.changed(density);
                        Object objRememberedValue2 = gapComposer.rememberedValue();
                        if (zChanged || objRememberedValue2 == obj) {
                            objRememberedValue2 = new DropdownMenuPositionProvider(jFloatToRawIntBits, density);
                            gapComposer.updateRememberedValue(objRememberedValue2);
                        }
                        DropdownMenuPositionProvider dropdownMenuPositionProvider = (DropdownMenuPositionProvider) objRememberedValue2;
                        AndroidPopup_androidKt.Popup(dropdownMenuPositionProvider, function02, popupProperties2, Expect_jvmKt.rememberComposableLambda(-917492520, new MenuKt$$ExternalSyntheticLambda4(modifier4, mutableTransitionState, dropdownMenuPositionProvider, scrollState3, value, value2, f3, composableLambdaImpl), gapComposer), gapComposer, ((i5 >> 9) & 896) | (i5 & 112) | 3072, 0);
                        gapComposer.end(false);
                    } else {
                        gapComposer.startReplaceGroup(1166904067);
                        gapComposer.end(false);
                    }
                    j3 = jFloatToRawIntBits;
                    modifier3 = modifier4;
                    scrollState2 = scrollState3;
                    shape2 = value;
                    j4 = value2;
                    f2 = f3;
                } else {
                    gapComposer.skipToGroupEnd();
                    j3 = j;
                    scrollState2 = scrollState;
                    shape2 = shape;
                    j4 = j2;
                    f2 = f;
                    modifier3 = modifier2;
                }
                final PopupProperties popupProperties4 = popupProperties2;
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.AndroidMenu_androidKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            int iUpdateChangedFlags = Stack.updateChangedFlags(i | 1);
                            CardKt.m256DropdownMenuIlH_yew(z, function0, modifier3, j3, scrollState2, popupProperties4, shape2, j4, f2, composableLambdaImpl, (Composer) obj2, iUpdateChangedFlags, i2);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            i8 = 207872 | i6;
            popupProperties2 = popupProperties;
            i4 = i8 | 910688256;
            if (gapComposer.shouldExecute(i4 & 1, (306783379 & i4) != 306783378)) {
            }
            final PopupProperties popupProperties42 = popupProperties2;
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        int i82 = i6 | 11264;
        i3 = i2 & 32;
        if (i3 != 0) {
        }
        popupProperties2 = popupProperties;
        i4 = i82 | 910688256;
        if (gapComposer.shouldExecute(i4 & 1, (306783379 & i4) != 306783378)) {
        }
        final PopupProperties popupProperties422 = popupProperties2;
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void DropdownMenuItem(ComposableLambdaImpl composableLambdaImpl, Function0 function0, Modifier modifier, Function2 function2, Function2 function22, boolean z, MenuItemColors menuItemColors, PaddingValues paddingValues, Composer composer, int i, int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Function2 function23;
        int i5;
        Function2 function24;
        int i6;
        boolean z2;
        int i7;
        GapComposer gapComposer;
        PaddingValues paddingValues2;
        Function2 function25;
        Function2 function26;
        boolean z3;
        MenuItemColors menuItemColors2;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        int i8;
        MenuItemColors menuItemColors3;
        int i9;
        Modifier modifier3;
        PaddingValues paddingValues3;
        MenuItemColors menuItemColors4;
        Function2 function27;
        boolean z4;
        Function2 function28;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-532959117);
        if ((i & 48) == 0) {
            i3 = (gapComposer2.changedInstance(function0) ? 32 : 16) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 4;
        if (i10 != 0) {
            i3 |= 384;
        } else {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= gapComposer2.changed(modifier2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    function23 = function2;
                    i3 |= gapComposer2.changedInstance(function23) ? 2048 : 1024;
                }
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else {
                    if ((i & 24576) == 0) {
                        function24 = function22;
                        i3 |= gapComposer2.changedInstance(function24) ? 16384 : 8192;
                    }
                    i6 = i2 & 32;
                    if (i6 != 0) {
                        if ((196608 & i) == 0) {
                            z2 = z;
                            i3 |= gapComposer2.changed(z2) ? 131072 : 65536;
                        }
                        i7 = i3 | 113770496;
                        if (gapComposer2.shouldExecute(i7 & 1, (38347923 & i7) != 38347922)) {
                            gapComposer2.startDefaults();
                            if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                                Modifier modifier4 = i10 != 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                                if (i4 != 0) {
                                    function23 = null;
                                }
                                if (i5 != 0) {
                                    function24 = null;
                                }
                                if (i6 != 0) {
                                    z2 = true;
                                }
                                PopupProperties popupProperties = MenuDefaults.DefaultMenuProperties;
                                ColorScheme colorScheme = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).colorScheme;
                                MenuItemColors menuItemColors5 = colorScheme.defaultMenuItemColorsCached;
                                if (menuItemColors5 == null) {
                                    long jM284fromToken_Htp75A = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 17);
                                    long jM284fromToken_Htp75A2 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 18);
                                    long jM284fromToken_Htp75A3 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 18);
                                    i8 = -3670017;
                                    long jM284fromToken_Htp75A4 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 17);
                                    long jColor = ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A4), Color.m484getGreenimpl(jM284fromToken_Htp75A4), Color.m482getBlueimpl(jM284fromToken_Htp75A4), 0.38f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A4));
                                    long jM284fromToken_Htp75A5 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 17);
                                    long jColor2 = ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A5), Color.m484getGreenimpl(jM284fromToken_Htp75A5), Color.m482getBlueimpl(jM284fromToken_Htp75A5), 0.38f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A5));
                                    long jM284fromToken_Htp75A6 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 17);
                                    menuItemColors3 = new MenuItemColors(jM284fromToken_Htp75A, jM284fromToken_Htp75A2, jM284fromToken_Htp75A3, jColor, jColor2, ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A6), Color.m484getGreenimpl(jM284fromToken_Htp75A6), Color.m482getBlueimpl(jM284fromToken_Htp75A6), 0.38f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A6)));
                                    colorScheme.defaultMenuItemColorsCached = menuItemColors3;
                                } else {
                                    i8 = -3670017;
                                    menuItemColors3 = menuItemColors5;
                                }
                                i9 = i7 & i8;
                                modifier3 = modifier4;
                                paddingValues3 = MenuDefaults.DropdownMenuItemContentPadding;
                                menuItemColors4 = menuItemColors3;
                                function27 = function23;
                                z4 = z2;
                                function28 = function24;
                            } else {
                                gapComposer2.skipToGroupEnd();
                                i9 = i7 & (-3670017);
                                menuItemColors4 = menuItemColors;
                                paddingValues3 = paddingValues;
                                modifier3 = modifier2;
                                function27 = function23;
                                function28 = function24;
                                z4 = z2;
                            }
                            gapComposer2.endDefaults();
                            gapComposer = gapComposer2;
                            MenuKt.DropdownMenuItemContent(composableLambdaImpl, function0, modifier3, function27, function28, z4, menuItemColors4, paddingValues3, gapComposer, i9 & 268435454);
                            modifier2 = modifier3;
                            function25 = function27;
                            function26 = function28;
                            z3 = z4;
                            menuItemColors2 = menuItemColors4;
                            paddingValues2 = paddingValues3;
                        } else {
                            gapComposer = gapComposer2;
                            gapComposer.skipToGroupEnd();
                            paddingValues2 = paddingValues;
                            function25 = function23;
                            function26 = function24;
                            z3 = z2;
                            menuItemColors2 = menuItemColors;
                        }
                        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                        if (recomposeScopeImplEndRestartGroup != null) {
                            recomposeScopeImplEndRestartGroup.block = new ButtonKt$$ExternalSyntheticLambda2(composableLambdaImpl, function0, modifier2, function25, function26, z3, menuItemColors2, paddingValues2, i, i2);
                            return;
                        }
                        return;
                    }
                    i3 |= 196608;
                    z2 = z;
                    i7 = i3 | 113770496;
                    if (gapComposer2.shouldExecute(i7 & 1, (38347923 & i7) != 38347922)) {
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup != null) {
                    }
                }
                function24 = function22;
                i6 = i2 & 32;
                if (i6 != 0) {
                }
                z2 = z;
                i7 = i3 | 113770496;
                if (gapComposer2.shouldExecute(i7 & 1, (38347923 & i7) != 38347922)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                }
            }
            function23 = function2;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            function24 = function22;
            i6 = i2 & 32;
            if (i6 != 0) {
            }
            z2 = z;
            i7 = i3 | 113770496;
            if (gapComposer2.shouldExecute(i7 & 1, (38347923 & i7) != 38347922)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        function23 = function2;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        function24 = function22;
        i6 = i2 & 32;
        if (i6 != 0) {
        }
        z2 = z;
        i7 = i3 | 113770496;
        if (gapComposer2.shouldExecute(i7 & 1, (38347923 & i7) != 38347922)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }

    /* renamed from: ExposedDropdownMenu-kbRbctU, reason: not valid java name */
    public static final void m257ExposedDropdownMenukbRbctU(final ExposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1 exposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1, final boolean z, final Function0 function0, Modifier modifier, ScrollState scrollState, boolean z2, Shape shape, long j, float f, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i) {
        int i2;
        GapComposer gapComposer;
        final Modifier modifier2;
        final ScrollState scrollState2;
        final boolean z3;
        final Shape shape2;
        final long j2;
        final float f2;
        ScrollState scrollStateRememberScrollState;
        Modifier modifier3;
        int i3;
        boolean z4;
        boolean z5;
        Modifier modifier4;
        final boolean z6;
        final ScrollState scrollState3;
        final Modifier modifier5;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-1009281603);
        if ((i & 6) == 0) {
            i2 = (gapComposer2.changed(exposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer2.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gapComposer2.changedInstance(function0) ? 256 : 128;
        }
        int i4 = i2 | 3072;
        if ((i & 24576) == 0) {
            i4 = i2 | 11264;
        }
        int i5 = 196608 | i4;
        if ((1572864 & i) == 0) {
            i5 = 720896 | i4;
        }
        if ((12582912 & i) == 0) {
            i5 |= 4194304;
        }
        int i6 = i5 | 905969664;
        if (gapComposer2.shouldExecute(i6 & 1, (306783379 & i6) != 306783378)) {
            gapComposer2.startDefaults();
            if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                scrollStateRememberScrollState = ImageKt.rememberScrollState(gapComposer2);
                PopupProperties popupProperties = MenuDefaults.DefaultMenuProperties;
                Shape value = ShapesKt.getValue(4, gapComposer2);
                long value2 = ColorSchemeKt.getValue(36, gapComposer2);
                float f3 = MenuDefaults.ShadowElevation;
                shape2 = value;
                modifier3 = Modifier.Companion.$$INSTANCE;
                j2 = value2;
                i3 = i6 & (-33087489);
                f2 = f3;
                z4 = true;
            } else {
                gapComposer2.skipToGroupEnd();
                modifier3 = modifier;
                scrollStateRememberScrollState = scrollState;
                shape2 = shape;
                j2 = j;
                f2 = f;
                i3 = i6 & (-33087489);
                z4 = z2;
            }
            gapComposer2.endDefaults();
            Object objRememberedValue = gapComposer2.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy) {
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = new ParcelableSnapshotMutableState(Unit.INSTANCE, NeverEqualPolicy.INSTANCE);
                gapComposer2.updateRememberedValue(parcelableSnapshotMutableState);
                objRememberedValue = parcelableSnapshotMutableState;
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            Density density = (Density) gapComposer2.consume(CompositionLocalsKt.LocalDensity);
            WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
            int i7 = OffsetKt.current(gapComposer2).statusBars.getInsets$foundation_layout().top;
            if (z) {
                z5 = z4;
                gapComposer2.startReplaceGroup(1558719476);
                Object objRememberedValue2 = gapComposer2.rememberedValue();
                if (objRememberedValue2 == neverEqualPolicy) {
                    modifier4 = modifier3;
                    objRememberedValue2 = new MainActivity$$ExternalSyntheticLambda29(mutableState, (byte) 9);
                    gapComposer2.updateRememberedValue(objRememberedValue2);
                } else {
                    modifier4 = modifier3;
                }
                OnPlatformWindowBoundsChange((Function0) objRememberedValue2, gapComposer2, 6);
                gapComposer2.end(false);
            } else {
                z5 = z4;
                modifier4 = modifier3;
                gapComposer2.startReplaceGroup(1558797317);
                gapComposer2.end(false);
            }
            Object objRememberedValue3 = gapComposer2.rememberedValue();
            if (objRememberedValue3 == neverEqualPolicy) {
                objRememberedValue3 = new MutableTransitionState(Boolean.FALSE);
                gapComposer2.updateRememberedValue(objRememberedValue3);
            }
            final MutableTransitionState mutableTransitionState = (MutableTransitionState) objRememberedValue3;
            ScrollState scrollState4 = scrollStateRememberScrollState;
            mutableTransitionState.targetState$delegate.setValue(Boolean.valueOf(z));
            if (((Boolean) mutableTransitionState.currentState$delegate.getValue()).booleanValue() || ((Boolean) mutableTransitionState.targetState$delegate.getValue()).booleanValue()) {
                gapComposer2.startReplaceGroup(1559089368);
                boolean zChanged = gapComposer2.changed(density) | gapComposer2.changed(i7);
                Object objRememberedValue4 = gapComposer2.rememberedValue();
                if (zChanged || objRememberedValue4 == neverEqualPolicy) {
                    objRememberedValue4 = new ExposedDropdownMenuPositionProvider(density, i7, mutableState);
                    gapComposer2.updateRememberedValue(objRememberedValue4);
                }
                final ExposedDropdownMenuPositionProvider exposedDropdownMenuPositionProvider = (ExposedDropdownMenuPositionProvider) objRememberedValue4;
                ((ExposedDropdownMenuAnchorType) exposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1.$anchorTypeState.getValue()).getClass();
                ((Boolean) exposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1.$alwaysFocusable.getValue()).getClass();
                z6 = z5;
                scrollState3 = scrollState4;
                modifier5 = modifier4;
                AndroidPopup_androidKt.Popup(exposedDropdownMenuPositionProvider, function0, new PopupProperties(!((Boolean) Icons$Filled.rememberAccessibilityServiceState(0, 7, gapComposer2).getValue()).booleanValue() ? 393248 : 393216, true, 1002, (IBinder) null), Expect_jvmKt.rememberComposableLambda(-568374611, new Function2() { // from class: androidx.compose.material3.ExposedDropdownMenuKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Composer composer2 = (Composer) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        byte b = 2;
                        GapComposer gapComposer3 = (GapComposer) composer2;
                        if (gapComposer3.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                            ExposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1 exposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$12 = exposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1;
                            Modifier modifierLayout = RulerKt.layout(modifier5, new LoginScreenKt$$ExternalSyntheticLambda17(z6, exposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$12.$anchorWidth$delegate, exposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$12.$menuMaxHeight$delegate, b));
                            ExposedDropdownMenuPositionProvider exposedDropdownMenuPositionProvider2 = exposedDropdownMenuPositionProvider;
                            boolean zChanged2 = gapComposer3.changed(exposedDropdownMenuPositionProvider2);
                            Object objRememberedValue5 = gapComposer3.rememberedValue();
                            if (zChanged2 || objRememberedValue5 == Composer.Companion.Empty) {
                                objRememberedValue5 = new SliderState$$ExternalSyntheticLambda0((byte) 27, exposedDropdownMenuPositionProvider2);
                                gapComposer3.updateRememberedValue(objRememberedValue5);
                            }
                            MenuKt.m305DropdownMenuContentQj0Zi0g(modifierLayout, mutableTransitionState, (Function0) objRememberedValue5, scrollState3, shape2, j2, f2, composableLambdaImpl, gapComposer3, 0);
                        } else {
                            gapComposer3.skipToGroupEnd();
                        }
                        return Unit.INSTANCE;
                    }
                }, gapComposer2), gapComposer2, ((i3 >> 3) & 112) | 3072, 0);
                gapComposer = gapComposer2;
                gapComposer.end(false);
            } else {
                gapComposer2.startReplaceGroup(1560147429);
                gapComposer2.end(false);
                z6 = z5;
                modifier5 = modifier4;
                scrollState3 = scrollState4;
                gapComposer = gapComposer2;
            }
            modifier2 = modifier5;
            scrollState2 = scrollState3;
            z3 = z6;
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
            modifier2 = modifier;
            scrollState2 = scrollState;
            z3 = z2;
            shape2 = shape;
            j2 = j;
            f2 = f;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.ExposedDropdownMenuKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    CardKt.m257ExposedDropdownMenukbRbctU(exposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1, z, function0, modifier2, scrollState2, z3, shape2, j2, f2, composableLambdaImpl, (Composer) obj, Stack.updateChangedFlags(i | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [androidx.compose.runtime.Composer, androidx.compose.runtime.GapComposer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v9, types: [androidx.compose.runtime.internal.ComposableLambdaImpl] */
    public static final void ExposedDropdownMenuBox(boolean z, Function1 function1, Modifier modifier, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i) {
        Function1 function12;
        Modifier modifier2;
        ComposableLambdaImpl composableLambdaImpl2;
        Object exposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1;
        Object obj;
        final WindowBoundsCalculator windowBoundsCalculator;
        int i2;
        final int i3;
        final MutableState mutableState;
        boolean z2;
        boolean z3 = z;
        ?? r12 = (GapComposer) composer;
        r12.startRestartGroup(1597265892);
        int i4 = i | (r12.changed(z3) ? 4 : 2);
        if (r12.shouldExecute(i4 & 1, (i4 & 1171) != 1170)) {
            Configuration configuration = (Configuration) r12.consume(AndroidCompositionLocals_androidKt.LocalConfiguration);
            View view = (View) r12.consume(AndroidCompositionLocals_androidKt.LocalView);
            boolean zChanged = r12.changed(configuration) | r12.changed(view);
            Object objRememberedValue = r12.rememberedValue();
            Object obj2 = Composer.Companion.Empty;
            if (zChanged || objRememberedValue == obj2) {
                objRememberedValue = new WindowBoundsCalculator(view);
                r12.updateRememberedValue(objRememberedValue);
            }
            WindowBoundsCalculator windowBoundsCalculator2 = (WindowBoundsCalculator) objRememberedValue;
            Density density = (Density) r12.consume(CompositionLocalsKt.LocalDensity);
            int i5 = MenuKt.$r8$clinit;
            int iMo75roundToPx0680j_4 = density.mo75roundToPx0680j_4(48.0f);
            Object objRememberedValue2 = r12.rememberedValue();
            if (objRememberedValue2 == obj2) {
                objRememberedValue2 = Stack.mutableStateOf$default(null);
                r12.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue2;
            Object objRememberedValue3 = r12.rememberedValue();
            if (objRememberedValue3 == obj2) {
                objRememberedValue3 = Fragment$5$$ExternalSyntheticOutline0.m(0, (GapComposer) r12);
            }
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = (ParcelableSnapshotMutableIntState) objRememberedValue3;
            Object objRememberedValue4 = r12.rememberedValue();
            if (objRememberedValue4 == obj2) {
                objRememberedValue4 = Fragment$5$$ExternalSyntheticOutline0.m(0, (GapComposer) r12);
            }
            final ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState2 = (ParcelableSnapshotMutableIntState) objRememberedValue4;
            Object objRememberedValue5 = r12.rememberedValue();
            if (objRememberedValue5 == obj2) {
                objRememberedValue5 = new FocusRequester();
                r12.updateRememberedValue(objRememberedValue5);
            }
            FocusRequester focusRequester = (FocusRequester) objRememberedValue5;
            SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) r12.consume(CompositionLocalsKt.LocalSoftwareKeyboardController);
            String strM373getString2EP1pXo = Icons$Filled.m373getString2EP1pXo(R.string.m3c_dropdown_menu_expanded, r12);
            String strM373getString2EP1pXo2 = Icons$Filled.m373getString2EP1pXo(R.string.m3c_dropdown_menu_collapsed, r12);
            String strM373getString2EP1pXo3 = Icons$Filled.m373getString2EP1pXo(R.string.m3c_dropdown_menu_toggle, r12);
            Object objRememberedValue6 = r12.rememberedValue();
            if (objRememberedValue6 == obj2) {
                objRememberedValue6 = Stack.mutableStateOf$default(new ExposedDropdownMenuAnchorType());
                r12.updateRememberedValue(objRememberedValue6);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue6;
            Object objRememberedValue7 = r12.rememberedValue();
            if (objRememberedValue7 == obj2) {
                objRememberedValue7 = Stack.mutableStateOf$default(Boolean.FALSE);
                r12.updateRememberedValue(objRememberedValue7);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue7;
            int i6 = i4 & 14;
            boolean zChanged2 = (i6 == 4) | r12.changed(windowBoundsCalculator2) | r12.changed(density);
            Object objRememberedValue8 = r12.rememberedValue();
            if (zChanged2 || objRememberedValue8 == obj2) {
                obj = obj2;
                windowBoundsCalculator = windowBoundsCalculator2;
                i2 = i6;
                i3 = iMo75roundToPx0680j_4;
                exposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1 = new ExposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1(focusRequester, z3, mutableState4, strM373getString2EP1pXo, strM373getString2EP1pXo2, strM373getString2EP1pXo3, softwareKeyboardController, mutableState3, function1, parcelableSnapshotMutableIntState, parcelableSnapshotMutableIntState2);
                focusRequester = focusRequester;
                z3 = z3;
                r12.updateRememberedValue(exposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1);
            } else {
                i2 = i6;
                obj = obj2;
                exposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1 = objRememberedValue8;
                i3 = iMo75roundToPx0680j_4;
                windowBoundsCalculator = windowBoundsCalculator2;
            }
            ExposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1 exposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$12 = (ExposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1) exposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$1;
            boolean zChangedInstance = r12.changedInstance(windowBoundsCalculator) | r12.changed(i3);
            Object objRememberedValue9 = r12.rememberedValue();
            if (zChangedInstance || objRememberedValue9 == obj) {
                objRememberedValue9 = new ExposedDropdownMenuKt$$ExternalSyntheticLambda1(windowBoundsCalculator, i3, mutableState2, parcelableSnapshotMutableIntState, parcelableSnapshotMutableIntState2);
                mutableState = mutableState2;
                r12.updateRememberedValue(objRememberedValue9);
            } else {
                mutableState = mutableState2;
            }
            modifier2 = modifier;
            Modifier modifierOnGloballyPositioned = RulerKt.onGloballyPositioned(modifier2, (Function1) objRememberedValue9);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode = Long.hashCode(r12.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = r12.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(r12, modifierOnGloballyPositioned);
            ComposeUiNode.Companion.getClass();
            r12.startReusableNode();
            if (r12.inserting) {
                r12.createNode(LayoutNode.Constructor);
            } else {
                r12.useNode();
            }
            Stack.m390setimpl(r12, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Stack.m390setimpl(r12, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Stack.m390setimpl(r12, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Stack.m389reconcileimpl(r12);
            Stack.m390setimpl(r12, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            ?? r6 = composableLambdaImpl;
            r6.invoke(exposedDropdownMenuKt$ExposedDropdownMenuBox$scope$1$12, r12, 48);
            r12.end(true);
            if (z3) {
                r12.startReplaceGroup(209961187);
                boolean zChangedInstance2 = r12.changedInstance(windowBoundsCalculator) | r12.changed(i3);
                Object objRememberedValue10 = r12.rememberedValue();
                if (zChangedInstance2 || objRememberedValue10 == obj) {
                    objRememberedValue10 = new Function0() { // from class: androidx.compose.material3.ExposedDropdownMenuKt$$ExternalSyntheticLambda2
                        /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
                        @Override // kotlin.jvm.functions.Function0
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object invoke() {
                            int iRoundToInt;
                            View view2 = windowBoundsCalculator.view;
                            Rect rect = new Rect();
                            view2.getWindowVisibleDisplayFrame(rect);
                            int i7 = rect.top;
                            int i8 = rect.bottom;
                            LayoutCoordinates layoutCoordinates = (LayoutCoordinates) mutableState.getValue();
                            androidx.compose.ui.geometry.Rect rectM896Recttz77jQw = (layoutCoordinates == null || !layoutCoordinates.isAttached$1()) ? androidx.compose.ui.geometry.Rect.Zero : IntMath.m896Recttz77jQw(layoutCoordinates.mo608localToWindowMKHz9U(0L), coil3.size.SizeKt.m876toSizeozmzZPI(layoutCoordinates.mo603getSizeYbymL2g()));
                            int i9 = i3;
                            int i10 = i7 + i9;
                            int i11 = i8 - i9;
                            float f = rectM896Recttz77jQw.top;
                            if (f <= i8) {
                                float f2 = rectM896Recttz77jQw.bottom;
                                iRoundToInt = f2 < ((float) i7) ? i11 - i10 : MathKt.roundToInt(Math.max(f - i10, i11 - f2));
                            }
                            parcelableSnapshotMutableIntState2.setIntValue(Math.max(iRoundToInt, 0));
                            return Unit.INSTANCE;
                        }
                    };
                    r12.updateRememberedValue(objRememberedValue10);
                }
                z2 = false;
                OnPlatformWindowBoundsChange((Function0) objRememberedValue10, r12, 0);
                r12.end(false);
            } else {
                z2 = false;
                r12.startReplaceGroup(210294654);
                r12.end(false);
            }
            int i7 = i2;
            if (i7 == 4) {
                z2 = true;
            }
            Object objRememberedValue11 = r12.rememberedValue();
            if (z2 || objRememberedValue11 == obj) {
                objRememberedValue11 = new ThumbnailKt$$ExternalSyntheticLambda1(z3, (Object) focusRequester, (byte) 2);
                r12.updateRememberedValue(objRememberedValue11);
            }
            Stack.SideEffect((Function0) objRememberedValue11, r12);
            Object objRememberedValue12 = r12.rememberedValue();
            if (objRememberedValue12 == obj) {
                function12 = function1;
                objRememberedValue12 = new ParserDslKt$$ExternalSyntheticLambda0(function12, (byte) 1);
                r12.updateRememberedValue(objRememberedValue12);
            } else {
                function12 = function1;
            }
            Icons$Filled.BackHandler(i7, r12, (Function0) objRememberedValue12, z3);
            composableLambdaImpl2 = r6;
        } else {
            function12 = function1;
            modifier2 = modifier;
            composableLambdaImpl2 = composableLambdaImpl;
            r12.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = r12.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new PlayerKt$$ExternalSyntheticLambda84(z3, function12, modifier2, composableLambdaImpl2, i);
        }
    }

    /* renamed from: ExtendedFloatingActionButton-ElI5-7k, reason: not valid java name */
    public static final void m258ExtendedFloatingActionButtonElI57k(ComposableLambdaImpl composableLambdaImpl, final ComposableLambdaImpl composableLambdaImpl2, final Function0 function0, Modifier modifier, boolean z, Shape shape, final long j, final long j2, FloatingActionButtonElevation floatingActionButtonElevation, Composer composer, final int i) {
        ComposableLambdaImpl composableLambdaImpl3;
        Modifier modifier2;
        final boolean z2;
        final Shape shape2;
        final FloatingActionButtonElevation floatingActionButtonElevation2;
        int i2;
        Shape shape3;
        boolean z3;
        FloatingActionButtonElevation floatingActionButtonElevation3;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1161000600);
        int i3 = i | (gapComposer.changedInstance(function0) ? 256 : 128) | 93184 | (gapComposer.changed(j) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (gapComposer.changed(j2) ? 8388608 : 4194304) | 838860800;
        if (gapComposer.shouldExecute(i3 & 1, (306783379 & i3) != 306783378)) {
            gapComposer.startDefaults();
            if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                Shape value = ShapesKt.getValue(7, gapComposer);
                FloatingActionButtonElevation floatingActionButtonElevation4 = new FloatingActionButtonElevation(6.0f, 6.0f, 6.0f, 8.0f);
                i2 = i3 & (-235339777);
                shape3 = value;
                modifier2 = Modifier.Companion.$$INSTANCE;
                z3 = true;
                floatingActionButtonElevation3 = floatingActionButtonElevation4;
            } else {
                gapComposer.skipToGroupEnd();
                i2 = i3 & (-235339777);
                modifier2 = modifier;
                z3 = z;
                shape3 = shape;
                floatingActionButtonElevation3 = floatingActionButtonElevation;
            }
            gapComposer.endDefaults();
            composableLambdaImpl3 = composableLambdaImpl;
            int i4 = ((i2 >> 6) & 14) | 12582960;
            int i5 = i2 >> 9;
            m259FloatingActionButtonXz6DiA(function0, modifier2, shape3, j, j2, floatingActionButtonElevation3, Expect_jvmKt.rememberComposableLambda(632971498, new StringValuesKt$$ExternalSyntheticLambda1(z3, (Object) composableLambdaImpl2, (Object) composableLambdaImpl3, (byte) 2), gapComposer), gapComposer, 1572864 | (i5 & 57344) | i4 | (i5 & 7168), 0);
            shape2 = shape3;
            floatingActionButtonElevation2 = floatingActionButtonElevation3;
            z2 = z3;
        } else {
            composableLambdaImpl3 = composableLambdaImpl;
            gapComposer.skipToGroupEnd();
            modifier2 = modifier;
            z2 = z;
            shape2 = shape;
            floatingActionButtonElevation2 = floatingActionButtonElevation;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            final ComposableLambdaImpl composableLambdaImpl4 = composableLambdaImpl3;
            final Modifier modifier3 = modifier2;
            recomposeScopeImplEndRestartGroup.block = new Function2(composableLambdaImpl2, function0, modifier3, z2, shape2, j, j2, floatingActionButtonElevation2, i) { // from class: androidx.compose.material3.FloatingActionButtonKt$$ExternalSyntheticLambda2
                public final /* synthetic */ ComposableLambdaImpl f$1;
                public final /* synthetic */ Function0 f$2;
                public final /* synthetic */ Modifier f$3;
                public final /* synthetic */ boolean f$4;
                public final /* synthetic */ Shape f$5;
                public final /* synthetic */ long f$6;
                public final /* synthetic */ long f$7;
                public final /* synthetic */ FloatingActionButtonElevation f$8;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(55);
                    CardKt.m258ExtendedFloatingActionButtonElI57k(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, (Composer) obj, iUpdateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void FilledIconButton(Function0 function0, Modifier modifier, boolean z, Shape shape, IconButtonColors iconButtonColors, Composer composer, int i) {
        Function0 function02;
        IconButtonColors iconButtonColors2;
        Shape shape2;
        boolean z2;
        Modifier modifier2;
        int i2;
        ComposableLambdaImpl composableLambdaImpl = QueueKt.f288lambda$1273589771;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(947208840);
        int i3 = (gapComposer.changedInstance(function0) ? 4 : 2) | i | 1456 | (gapComposer.changed(iconButtonColors) ? 16384 : 8192) | 196608;
        boolean z3 = true;
        if (gapComposer.shouldExecute(i3 & 1, (599187 & i3) != 599186)) {
            gapComposer.startDefaults();
            if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                shape = ShapesKt.getValue(6, gapComposer);
                i2 = i3 & (-7169);
                modifier = Modifier.Companion.$$INSTANCE;
            } else {
                gapComposer.skipToGroupEnd();
                i2 = i3 & (-7169);
                z3 = z;
            }
            Modifier modifier3 = modifier;
            Shape shape3 = shape;
            gapComposer.endDefaults();
            function02 = function0;
            SurfaceIconButton(function02, modifier3, z3, shape3, iconButtonColors, null, composableLambdaImpl, gapComposer, (i2 & 14) | 197040 | (57344 & i2) | 14155776);
            iconButtonColors2 = iconButtonColors;
            modifier2 = modifier3;
            z2 = z3;
            shape2 = shape3;
        } else {
            function02 = function0;
            iconButtonColors2 = iconButtonColors;
            gapComposer.skipToGroupEnd();
            shape2 = shape;
            z2 = z;
            modifier2 = modifier;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new MenuKt$$ExternalSyntheticLambda0(function02, modifier2, z2, shape2, iconButtonColors2, i);
        }
    }

    public static final void FilledTonalButton(final Function0 function0, Modifier modifier, boolean z, Shape shape, ButtonColors buttonColors, ButtonElevation buttonElevation, PaddingValues paddingValues, final Function3 function3, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        boolean z2;
        int i4;
        final Shape shape2;
        final ButtonColors buttonColors2;
        final ButtonElevation buttonElevation2;
        final PaddingValues paddingValues2;
        final Modifier modifier3;
        final boolean z3;
        Modifier modifier4;
        int i5;
        Shape shape3;
        boolean z4;
        PaddingValues paddingValues3;
        ButtonElevation buttonElevation3;
        ButtonColors buttonColors3;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-102343472);
        int i6 = i | (gapComposer.changedInstance(function0) ? 4 : 2);
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 = i6 | 48;
            modifier2 = modifier;
        } else {
            modifier2 = modifier;
            i3 = i6 | (gapComposer.changed(modifier2) ? 32 : 16);
        }
        int i8 = i2 & 4;
        if (i8 != 0) {
            i4 = i3 | 384;
            z2 = z;
        } else {
            z2 = z;
            i4 = i3 | (gapComposer.changed(z2) ? 256 : 128);
        }
        int i9 = i4 | 114893824;
        if (gapComposer.shouldExecute(i9 & 1, (306783379 & i9) != 306783378)) {
            gapComposer.startDefaults();
            if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                modifier4 = i7 != 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                boolean z5 = i8 == 0 ? z2 : true;
                PaddingValuesImpl paddingValuesImpl = ButtonDefaults.ContentPadding;
                Shape value = ShapesKt.getValue(6, gapComposer);
                PaddingValuesImpl paddingValuesImpl2 = ButtonDefaults.ContentPadding;
                ButtonColors defaultFilledTonalButtonColors$material3 = ButtonDefaults.getDefaultFilledTonalButtonColors$material3(((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme);
                ButtonElevation buttonElevation4 = new ButtonElevation();
                i5 = i9 & (-523265);
                shape3 = value;
                z4 = z5;
                paddingValues3 = ButtonDefaults.ContentPadding;
                buttonElevation3 = buttonElevation4;
                buttonColors3 = defaultFilledTonalButtonColors$material3;
            } else {
                gapComposer.skipToGroupEnd();
                i5 = i9 & (-523265);
                shape3 = shape;
                buttonElevation3 = buttonElevation;
                paddingValues3 = paddingValues;
                modifier4 = modifier2;
                z4 = z2;
                buttonColors3 = buttonColors;
            }
            gapComposer.endDefaults();
            Button(function0, modifier4, z4, shape3, buttonColors3, buttonElevation3, null, paddingValues3, null, function3, gapComposer, i5 & 2147483646, 0);
            modifier3 = modifier4;
            z3 = z4;
            shape2 = shape3;
            buttonColors2 = buttonColors3;
            buttonElevation2 = buttonElevation3;
            paddingValues2 = paddingValues3;
        } else {
            gapComposer.skipToGroupEnd();
            shape2 = shape;
            buttonColors2 = buttonColors;
            buttonElevation2 = buttonElevation;
            paddingValues2 = paddingValues;
            modifier3 = modifier2;
            z3 = z2;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2(modifier3, z3, shape2, buttonColors2, buttonElevation2, paddingValues2, function3, i, i2) { // from class: androidx.compose.material3.ButtonKt$$ExternalSyntheticLambda8
                public final /* synthetic */ Modifier f$1;
                public final /* synthetic */ short f$11;
                public final /* synthetic */ boolean f$2;
                public final /* synthetic */ Shape f$3;
                public final /* synthetic */ ButtonColors f$4;
                public final /* synthetic */ ButtonElevation f$5;
                public final /* synthetic */ PaddingValues f$7;
                public final /* synthetic */ Function3 f$9;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.f$11 = i2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(805306369);
                    CardKt.FilledTonalButton(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$7, this.f$9, (Composer) obj, iUpdateChangedFlags, this.f$11);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00e9  */
    /* renamed from: FloatingActionButton-X-z6DiA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m259FloatingActionButtonXz6DiA(Function0 function0, Modifier modifier, Shape shape, long j, long j2, FloatingActionButtonElevation floatingActionButtonElevation, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i, int i2) {
        int i3;
        Modifier modifier2;
        Shape value;
        long value2;
        long jM282contentColorForek8zF_U;
        FloatingActionButtonElevation floatingActionButtonElevation2;
        ComposableLambdaImpl composableLambdaImpl2;
        GapComposer gapComposer;
        Modifier modifier3;
        Shape shape2;
        long j3;
        long j4;
        FloatingActionButtonElevation floatingActionButtonElevation3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        Modifier modifier4;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(748201188);
        if ((i & 6) == 0) {
            i3 = (gapComposer2.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= gapComposer2.changed(modifier2) ? 32 : 16;
            }
            if ((i & 384) != 0) {
                if ((i2 & 4) == 0) {
                    value = shape;
                    int i5 = gapComposer2.changed(value) ? 256 : 128;
                    i3 |= i5;
                } else {
                    value = shape;
                }
                i3 |= i5;
            } else {
                value = shape;
            }
            if ((i & 3072) != 0) {
                if ((i2 & 8) == 0) {
                    value2 = j;
                    int i6 = gapComposer2.changed(value2) ? 2048 : 1024;
                    i3 |= i6;
                } else {
                    value2 = j;
                }
                i3 |= i6;
            } else {
                value2 = j;
            }
            if ((i & 24576) != 0) {
                if ((i2 & 16) == 0) {
                    jM282contentColorForek8zF_U = j2;
                    int i7 = gapComposer2.changed(jM282contentColorForek8zF_U) ? 16384 : 8192;
                    i3 |= i7;
                } else {
                    jM282contentColorForek8zF_U = j2;
                }
                i3 |= i7;
            } else {
                jM282contentColorForek8zF_U = j2;
            }
            if ((196608 & i) != 0) {
                if ((i2 & 32) == 0) {
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                    int i8 = gapComposer2.changed(floatingActionButtonElevation2) ? 131072 : 65536;
                    i3 |= i8;
                } else {
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                }
                i3 |= i8;
            } else {
                floatingActionButtonElevation2 = floatingActionButtonElevation;
            }
            if ((i2 & 64) == 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                i3 |= gapComposer2.changed((Object) null) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
            }
            if ((12582912 & i) != 0) {
                composableLambdaImpl2 = composableLambdaImpl;
                i3 |= gapComposer2.changedInstance(composableLambdaImpl2) ? 8388608 : 4194304;
            } else {
                composableLambdaImpl2 = composableLambdaImpl;
            }
            if (gapComposer2.shouldExecute(i3 & 1, (4793491 & i3) == 4793490)) {
                gapComposer = gapComposer2;
                gapComposer.skipToGroupEnd();
                modifier3 = modifier2;
                shape2 = value;
                j3 = value2;
                j4 = jM282contentColorForek8zF_U;
                floatingActionButtonElevation3 = floatingActionButtonElevation2;
            } else {
                gapComposer2.startDefaults();
                if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                    Modifier modifier5 = i4 != 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        value = ShapesKt.getValue(7, gapComposer2);
                    }
                    if ((i2 & 8) != 0) {
                        value2 = ColorSchemeKt.getValue(26, gapComposer2);
                        i3 &= -7169;
                    }
                    if ((i2 & 16) != 0) {
                        jM282contentColorForek8zF_U = ColorSchemeKt.m282contentColorForek8zF_U(value2, gapComposer2);
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        i3 &= -458753;
                        floatingActionButtonElevation2 = new FloatingActionButtonElevation(6.0f, 6.0f, 6.0f, 8.0f);
                    }
                    modifier4 = modifier5;
                } else {
                    gapComposer2.skipToGroupEnd();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        i3 &= -458753;
                    }
                    modifier4 = modifier2;
                }
                Shape shape3 = value;
                long j5 = value2;
                long j6 = jM282contentColorForek8zF_U;
                FloatingActionButtonElevation floatingActionButtonElevation4 = floatingActionButtonElevation2;
                gapComposer2.endDefaults();
                int i9 = i3 << 9;
                gapComposer = gapComposer2;
                m260FloatingActionButtonlFWlFE(function0, getValue(9, gapComposer2), modifier4, shape3, j5, j6, floatingActionButtonElevation4, composableLambdaImpl2, gapComposer, (i3 & 14) | (57344 & i9) | (458752 & i9) | (3670016 & i9) | (29360128 & i9) | (234881024 & i9) | (i9 & 1879048192), (i3 >> 21) & 14);
                modifier3 = modifier4;
                shape2 = shape3;
                j3 = j5;
                j4 = j6;
                floatingActionButtonElevation3 = floatingActionButtonElevation4;
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new FloatingActionButtonKt$$ExternalSyntheticLambda0(function0, modifier3, shape2, j3, j4, floatingActionButtonElevation3, composableLambdaImpl, i, i2, (byte) 1);
                return;
            }
            return;
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i & 384) != 0) {
        }
        if ((i & 3072) != 0) {
        }
        if ((i & 24576) != 0) {
        }
        if ((196608 & i) != 0) {
        }
        if ((i2 & 64) == 0) {
        }
        if ((12582912 & i) != 0) {
        }
        if (gapComposer2.shouldExecute(i3 & 1, (4793491 & i3) == 4793490)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* renamed from: FloatingActionButton-lF-WlFE, reason: not valid java name */
    public static final void m260FloatingActionButtonlFWlFE(final Function0 function0, final TextStyle textStyle, final Modifier modifier, final Shape shape, final long j, final long j2, final FloatingActionButtonElevation floatingActionButtonElevation, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i, final int i2) {
        int i3;
        ComposableLambdaImpl composableLambdaImpl2;
        int i4;
        GapComposer gapComposer;
        int i5;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(121669932);
        if ((i & 6) == 0) {
            i3 = (gapComposer2.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gapComposer2.changed(textStyle) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gapComposer2.changed(56.0f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gapComposer2.changed(56.0f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= gapComposer2.changed(modifier) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= gapComposer2.changed(shape) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= gapComposer2.changed(j) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= gapComposer2.changed(j2) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= gapComposer2.changed(floatingActionButtonElevation) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i3 |= gapComposer2.changed((Object) null) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
        }
        if ((i2 & 6) == 0) {
            composableLambdaImpl2 = composableLambdaImpl;
            i4 = i2 | (gapComposer2.changedInstance(composableLambdaImpl2) ? 4 : 2);
        } else {
            composableLambdaImpl2 = composableLambdaImpl;
            i4 = i2;
        }
        boolean z = true;
        if (gapComposer2.shouldExecute(i3 & 1, ((306783379 & i3) == 306783378 && (i4 & 3) == 2) ? false : true)) {
            gapComposer2.startDefaults();
            if ((i & 1) != 0 && !gapComposer2.getDefaultsInvalid()) {
                gapComposer2.skipToGroupEnd();
            }
            gapComposer2.endDefaults();
            gapComposer2.startReplaceGroup(-282853233);
            Object objRememberedValue = gapComposer2.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy) {
                objRememberedValue = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer2);
            }
            MutableInteractionSourceImpl mutableInteractionSourceImpl = (MutableInteractionSourceImpl) objRememberedValue;
            gapComposer2.end(false);
            Object objRememberedValue2 = gapComposer2.rememberedValue();
            if (objRememberedValue2 == neverEqualPolicy) {
                objRememberedValue2 = new ChipKt$$ExternalSyntheticLambda3((byte) 23);
                gapComposer2.updateRememberedValue(objRememberedValue2);
            }
            Modifier modifierSemantics = SemanticsModifierKt.semantics(modifier, false, (Function1) objRememberedValue2);
            float f = floatingActionButtonElevation.defaultElevation;
            int i6 = i3 >> 21;
            int i7 = i6 & 112;
            boolean zChanged = gapComposer2.changed(mutableInteractionSourceImpl);
            Object objRememberedValue3 = gapComposer2.rememberedValue();
            if (zChanged || objRememberedValue3 == neverEqualPolicy) {
                i5 = i3;
                objRememberedValue3 = new FloatingActionButtonElevationAnimatable(floatingActionButtonElevation.defaultElevation, floatingActionButtonElevation.pressedElevation, floatingActionButtonElevation.hoveredElevation, floatingActionButtonElevation.focusedElevation);
                gapComposer2.updateRememberedValue(objRememberedValue3);
            } else {
                i5 = i3;
            }
            FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable = (FloatingActionButtonElevationAnimatable) objRememberedValue3;
            boolean zChangedInstance = gapComposer2.changedInstance(floatingActionButtonElevationAnimatable);
            if (((i7 ^ 48) <= 32 || !gapComposer2.changed(floatingActionButtonElevation)) && (i6 & 48) != 32) {
                z = false;
            }
            boolean z2 = zChangedInstance | z;
            Object objRememberedValue4 = gapComposer2.rememberedValue();
            if (z2 || objRememberedValue4 == neverEqualPolicy) {
                objRememberedValue4 = new SliderState.AnonymousClass2(floatingActionButtonElevationAnimatable, floatingActionButtonElevation, null, (byte) 15);
                gapComposer2.updateRememberedValue(objRememberedValue4);
            }
            Stack.LaunchedEffect(gapComposer2, floatingActionButtonElevation, (Function2) objRememberedValue4);
            boolean zChanged2 = gapComposer2.changed(mutableInteractionSourceImpl) | gapComposer2.changedInstance(floatingActionButtonElevationAnimatable);
            Object objRememberedValue5 = gapComposer2.rememberedValue();
            if (zChanged2 || objRememberedValue5 == neverEqualPolicy) {
                objRememberedValue5 = new RealImageLoader.AnonymousClass2(mutableInteractionSourceImpl, floatingActionButtonElevationAnimatable, null, (byte) 18);
                gapComposer2.updateRememberedValue(objRememberedValue5);
            }
            Stack.LaunchedEffect(gapComposer2, mutableInteractionSourceImpl, (Function2) objRememberedValue5);
            int i8 = i5 >> 6;
            gapComposer = gapComposer2;
            SurfaceKt.m339Surfaceo_FOJdg(function0, modifierSemantics, false, shape, j, j2, f, ((Dp) floatingActionButtonElevationAnimatable.animatable.internalState.value$delegate.getValue()).value, null, mutableInteractionSourceImpl, Expect_jvmKt.rememberComposableLambda(-1779603465, new ButtonKt$$ExternalSyntheticLambda4(j2, textStyle, composableLambdaImpl2, (byte) 3), gapComposer2), gapComposer, (i5 & 14) | (i8 & 7168) | (57344 & i8) | (i8 & 458752), 260);
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.FloatingActionButtonKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    CardKt.m260FloatingActionButtonlFWlFE(function0, textStyle, modifier, shape, j, j2, floatingActionButtonElevation, composableLambdaImpl, (Composer) obj, Stack.updateChangedFlags(i | 1), Stack.updateChangedFlags(i2));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* renamed from: HorizontalDivider-9IZ8Weo, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m261HorizontalDivider9IZ8Weo(Modifier modifier, float f, long j, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final float f2;
        int i4;
        final Modifier modifier3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        Modifier modifier4;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(75144485);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = i | (gapComposer.changed(modifier2) ? 4 : 2);
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                f2 = f;
                i3 |= gapComposer.changed(f2) ? 32 : 16;
            }
            final long value = j;
            i4 = i3 | (((i2 & 4) == 0 || !gapComposer.changed(value)) ? 128 : 256);
            boolean z = true;
            if (gapComposer.shouldExecute(i4 & 1, (i4 & 147) == 146)) {
                gapComposer.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                gapComposer.startDefaults();
                if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                    modifier4 = i5 != 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                    if (i6 != 0) {
                        f2 = 1.0f;
                    }
                    if ((i2 & 4) != 0) {
                        value = ColorSchemeKt.getValue(24, gapComposer);
                        i4 &= -897;
                    }
                } else {
                    gapComposer.skipToGroupEnd();
                    if ((i2 & 4) != 0) {
                        i4 &= -897;
                    }
                    modifier4 = modifier2;
                }
                gapComposer.endDefaults();
                Modifier modifierM145height3ABfNKs = SizeKt.m145height3ABfNKs(SizeKt.fillMaxWidth(modifier4, 1.0f), f2);
                boolean z2 = (i4 & 112) == 32;
                if ((((i4 & 896) ^ 384) <= 256 || !gapComposer.changed(value)) && (i4 & 384) != 256) {
                    z = false;
                }
                boolean z3 = z2 | z;
                Object objRememberedValue = gapComposer.rememberedValue();
                if (z3 || objRememberedValue == Composer.Companion.Empty) {
                    objRememberedValue = new Function1() { // from class: androidx.compose.material3.DividerKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            DrawScope drawScope = (DrawScope) obj;
                            float f3 = f2;
                            float fMo81toPx0680j_4 = drawScope.mo81toPx0680j_4(f3);
                            float fMo81toPx0680j_42 = drawScope.mo81toPx0680j_4(f3) / 2.0f;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScope.mo556getSizeNHjbRc() >> 32));
                            float fMo81toPx0680j_43 = drawScope.mo81toPx0680j_4(f3) / 2.0f;
                            drawScope.mo535drawLineNGM6Ib0(value, (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) << 32) | (Float.floatToRawIntBits(fMo81toPx0680j_42) & 4294967295L), (Float.floatToRawIntBits(fMo81toPx0680j_43) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), fMo81toPx0680j_4, (496 & 16) != 0 ? 0 : 0, 3);
                            return Unit.INSTANCE;
                        }
                    };
                    gapComposer.updateRememberedValue(objRememberedValue);
                }
                ImageKt.Canvas(0, gapComposer, modifierM145height3ABfNKs, (Function1) objRememberedValue);
                modifier3 = modifier4;
            }
            final float f3 = f2;
            final long j2 = value;
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.DividerKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        CardKt.m261HorizontalDivider9IZ8Weo(modifier3, f3, j2, (Composer) obj, Stack.updateChangedFlags(i | 1), i2);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 48;
        f2 = f;
        final long value2 = j;
        i4 = i3 | (((i2 & 4) == 0 || !gapComposer.changed(value2)) ? 128 : 256);
        boolean z4 = true;
        if (gapComposer.shouldExecute(i4 & 1, (i4 & 147) == 146)) {
        }
        final float f32 = f2;
        final long j22 = value2;
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void IconButton(Function0 function0, Modifier modifier, boolean z, IconButtonColors iconButtonColors, Shape shape, Function2 function2, Composer composer, int i, int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        boolean z2;
        int i5;
        Shape shape2;
        boolean z3;
        IconButtonColors iconButtonColors2;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        IconButtonColors iconButtonColors3;
        Shape value;
        boolean z4;
        Modifier modifier3;
        int i6;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(1413012038);
        if ((i & 6) == 0) {
            i3 = (gapComposer.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= gapComposer.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z2 = z;
                    i3 |= gapComposer.changed(z2) ? 256 : 128;
                }
                if ((i & 3072) == 0) {
                    i3 |= 1024;
                }
                i5 = i3 | 24576;
                if ((196608 & i) == 0) {
                    i5 = 90112 | i3;
                }
                if ((1572864 & i) == 0) {
                    i5 |= gapComposer.changedInstance(function2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                }
                if (gapComposer.shouldExecute(i5 & 1, (599187 & i5) != 599186)) {
                    gapComposer.startDefaults();
                    if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                        Modifier modifier4 = i7 != 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                        boolean z5 = i4 == 0 ? z2 : true;
                        iconButtonColors3 = iconButtonColors(gapComposer);
                        value = ShapesKt.getValue(6, gapComposer);
                        z4 = z5;
                        modifier3 = modifier4;
                        i6 = i5 & (-465921);
                    } else {
                        gapComposer.skipToGroupEnd();
                        i6 = i5 & (-465921);
                        iconButtonColors3 = iconButtonColors;
                        value = shape;
                        modifier3 = modifier2;
                        z4 = z2;
                    }
                    gapComposer.endDefaults();
                    int i8 = i6 << 3;
                    IconButtonImpl(modifier3, function0, z4, value, iconButtonColors3, function2, gapComposer, ((i6 >> 3) & 14) | (i8 & 112) | (i6 & 896) | (i8 & 458752) | (i6 & 3670016));
                    modifier2 = modifier3;
                    z3 = z4;
                    shape2 = value;
                    iconButtonColors2 = iconButtonColors3;
                } else {
                    gapComposer.skipToGroupEnd();
                    shape2 = shape;
                    z3 = z2;
                    iconButtonColors2 = iconButtonColors;
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    recomposeScopeImplEndRestartGroup.block = new IconButtonKt$$ExternalSyntheticLambda7(function0, modifier2, z3, iconButtonColors2, shape2, function2, i, i2);
                    return;
                }
                return;
            }
            i3 |= 384;
            z2 = z;
            if ((i & 3072) == 0) {
            }
            i5 = i3 | 24576;
            if ((196608 & i) == 0) {
            }
            if ((1572864 & i) == 0) {
            }
            if (gapComposer.shouldExecute(i5 & 1, (599187 & i5) != 599186)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 != 0) {
        }
        z2 = z;
        if ((i & 3072) == 0) {
        }
        i5 = i3 | 24576;
        if ((196608 & i) == 0) {
        }
        if ((1572864 & i) == 0) {
        }
        if (gapComposer.shouldExecute(i5 & 1, (599187 & i5) != 599186)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }

    public static final void IconButtonImpl(Modifier modifier, Function0 function0, boolean z, Shape shape, IconButtonColors iconButtonColors, Function2 function2, Composer composer, int i) {
        int i2;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1134296466);
        if ((i & 6) == 0) {
            i2 = (gapComposer.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gapComposer.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gapComposer.changed(shape) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= gapComposer.changed(iconButtonColors) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= gapComposer.changed((Object) null) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= gapComposer.changedInstance(function2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        int i3 = i2;
        if (gapComposer.shouldExecute(i3 & 1, (599187 & i3) != 599186)) {
            gapComposer.startReplaceGroup(976976045);
            Object objRememberedValue = gapComposer.rememberedValue();
            if (objRememberedValue == Composer.Companion.Empty) {
                objRememberedValue = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer);
            }
            MutableInteractionSourceImpl mutableInteractionSourceImpl = (MutableInteractionSourceImpl) objRememberedValue;
            gapComposer.end(false);
            HorizontalAlignmentLine horizontalAlignmentLine = InteractiveComponentSizeKt.MinimumInteractiveTopAlignmentLine;
            Modifier modifierThen = modifier.then(MinimumInteractiveModifier.INSTANCE);
            long jM890DpSizeYgX7TsA = UtilsKt.m890DpSizeYgX7TsA(40.0f, 40.0f);
            FillElement fillElement = SizeKt.FillWholeMaxWidth;
            Modifier modifierThen2 = ImageKt.m45clickableO2vRcR0$default(ImageKt.m39backgroundbw27NRU(ClipKt.clip(SizeKt.m152sizeVpY3zN4(modifierThen, DpSize.m802getWidthD9Ej5fM(jM890DpSizeYgX7TsA), DpSize.m801getHeightD9Ej5fM(jM890DpSizeYgX7TsA)), shape), z ? iconButtonColors.containerColor : iconButtonColors.disabledContainerColor, shape), mutableInteractionSourceImpl, RippleKt.m313rippleOu1YvPQ$default(false, CropImageView.DEFAULT_ASPECT_RATIO, 0L, shape, 247), z, new Role(0), function0, 8).then(new ChildSemanticsNodeElement(new TextKt$$ExternalSyntheticLambda0((byte) 21)));
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierThen2);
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
            Stack.CompositionLocalProvider(Fragment$5$$ExternalSyntheticOutline0.m(z ? iconButtonColors.contentColor : iconButtonColors.disabledContentColor, ContentColorKt.LocalContentColor), function2, gapComposer, ((i3 >> 15) & 112) | 8);
            gapComposer.end(true);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new IconButtonKt$$ExternalSyntheticLambda8(modifier, function0, z, shape, iconButtonColors, function2, i);
        }
    }

    public static final void IconToggleButton(boolean z, Function1 function1, Modifier modifier, boolean z2, IconToggleButtonColors iconToggleButtonColors, Shape shape, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i) {
        boolean z3;
        IconToggleButtonColors iconToggleButtonColors2;
        Shape shape2;
        int i2;
        IconToggleButtonColors iconToggleButtonColors3;
        int i3;
        Shape value;
        boolean z4;
        IconToggleButtonColors iconToggleButtonColors4;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1031402037);
        int i4 = i | (gapComposer.changed(z) ? 4 : 2) | (gapComposer.changedInstance(function1) ? 32 : 16) | (gapComposer.changed(modifier) ? 256 : 128) | 732160;
        if (gapComposer.shouldExecute(i4 & 1, (4793491 & i4) != 4793490)) {
            gapComposer.startDefaults();
            if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                gapComposer.startReplaceGroup(-1355771567);
                long j = ((Color) gapComposer.consume(ContentColorKt.LocalContentColor)).value;
                ColorScheme colorScheme = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme;
                IconToggleButtonColors iconToggleButtonColors5 = colorScheme.defaultIconToggleButtonColorsCached;
                if (iconToggleButtonColors5 == null) {
                    IconToggleButtonColors iconToggleButtonColors6 = new IconToggleButtonColors(j, ColorKt.Color(Color.m485getRedimpl(j), Color.m484getGreenimpl(j), Color.m482getBlueimpl(j), 0.38f, Color.m483getColorSpaceimpl(j)), ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 25));
                    colorScheme.defaultIconToggleButtonColorsCached = iconToggleButtonColors6;
                    iconToggleButtonColors5 = iconToggleButtonColors6;
                }
                long j2 = iconToggleButtonColors5.contentColor;
                if (ULong.m1869equalsimpl0(j2, j)) {
                    gapComposer.end(false);
                    i2 = -3727361;
                    iconToggleButtonColors3 = iconToggleButtonColors5;
                } else {
                    long jColor = ColorKt.Color(Color.m485getRedimpl(j), Color.m484getGreenimpl(j), Color.m482getBlueimpl(j), 0.38f, Color.m483getColorSpaceimpl(j));
                    i2 = -3727361;
                    long j3 = iconToggleButtonColors5.checkedContentColor;
                    if (j == 16) {
                        j = j2;
                    }
                    iconToggleButtonColors3 = new IconToggleButtonColors(j, jColor != 16 ? jColor : iconToggleButtonColors5.disabledContentColor, j3);
                    gapComposer.end(false);
                }
                i3 = i4 & i2;
                value = ShapesKt.getValue(6, gapComposer);
                z4 = true;
                iconToggleButtonColors4 = iconToggleButtonColors3;
            } else {
                gapComposer.skipToGroupEnd();
                i3 = i4 & (-3727361);
                z4 = z2;
                iconToggleButtonColors4 = iconToggleButtonColors;
                value = shape;
            }
            gapComposer.endDefaults();
            IconToggleButtonImpl(z, function1, modifier, z4, iconToggleButtonColors4, value, composableLambdaImpl, gapComposer, i3 & 33554430);
            z3 = z4;
            iconToggleButtonColors2 = iconToggleButtonColors4;
            shape2 = value;
        } else {
            gapComposer.skipToGroupEnd();
            z3 = z2;
            iconToggleButtonColors2 = iconToggleButtonColors;
            shape2 = shape;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new IconButtonKt$$ExternalSyntheticLambda5(z, function1, modifier, z3, iconToggleButtonColors2, shape2, composableLambdaImpl, i);
        }
    }

    public static final void IconToggleButtonImpl(final boolean z, final Function1 function1, final Modifier modifier, final boolean z2, final IconToggleButtonColors iconToggleButtonColors, final Shape shape, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i) {
        int i2;
        GapComposer gapComposer;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1724745099);
        if ((i & 6) == 0) {
            i2 = (gapComposer2.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer2.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gapComposer2.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gapComposer2.changed(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= gapComposer2.changed(iconToggleButtonColors) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= gapComposer2.changed((Object) null) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= gapComposer2.changed(shape) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= gapComposer2.changedInstance(composableLambdaImpl) ? 8388608 : 4194304;
        }
        int i3 = i2;
        if (gapComposer2.shouldExecute(i3 & 1, (i3 & 4793491) != 4793490)) {
            gapComposer2.startDefaults();
            if ((i & 1) != 0 && !gapComposer2.getDefaultsInvalid()) {
                gapComposer2.skipToGroupEnd();
            }
            gapComposer2.endDefaults();
            gapComposer2.startReplaceGroup(1187952688);
            Object objRememberedValue = gapComposer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.Empty) {
                objRememberedValue = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer2);
            }
            MutableInteractionSourceImpl mutableInteractionSourceImpl = (MutableInteractionSourceImpl) objRememberedValue;
            gapComposer2.end(false);
            HorizontalAlignmentLine horizontalAlignmentLine = InteractiveComponentSizeKt.MinimumInteractiveTopAlignmentLine;
            Modifier modifierThen = modifier.then(MinimumInteractiveModifier.INSTANCE);
            long jM890DpSizeYgX7TsA = UtilsKt.m890DpSizeYgX7TsA(40.0f, 40.0f);
            FillElement fillElement = SizeKt.FillWholeMaxWidth;
            Modifier modifierClip = ClipKt.clip(SizeKt.m152sizeVpY3zN4(modifierThen, DpSize.m802getWidthD9Ej5fM(jM890DpSizeYgX7TsA), DpSize.m801getHeightD9Ej5fM(jM890DpSizeYgX7TsA)), shape);
            if (z2 && !z) {
                iconToggleButtonColors.getClass();
            } else {
                iconToggleButtonColors.getClass();
            }
            gapComposer = gapComposer2;
            Modifier modifierM182toggleableO2vRcR0 = SelectableKt.m182toggleableO2vRcR0(ImageKt.m39backgroundbw27NRU(modifierClip, ((Color) Stack.rememberUpdatedState(new Color(0L), gapComposer2).getValue()).value, ColorKt.RectangleShape), z, mutableInteractionSourceImpl, RippleKt.m313rippleOu1YvPQ$default(false, CropImageView.DEFAULT_ASPECT_RATIO, 0L, shape, 247), z2, new Role(1), function1);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierM182toggleableO2vRcR0);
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
            Color color = (Color) Stack.rememberUpdatedState(new Color(!z2 ? iconToggleButtonColors.disabledContentColor : !z ? iconToggleButtonColors.contentColor : iconToggleButtonColors.checkedContentColor), gapComposer).getValue();
            long j = color.value;
            Stack.CompositionLocalProvider(ContentColorKt.LocalContentColor.defaultProvidedValue$runtime(color), composableLambdaImpl, gapComposer, ((i3 >> 18) & 112) | 8);
            gapComposer.end(true);
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.IconButtonKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    CardKt.IconToggleButtonImpl(z, function1, modifier, z2, iconToggleButtonColors, shape, composableLambdaImpl, (Composer) obj, Stack.updateChangedFlags(i | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x029c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:228:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0107  */
    /* renamed from: ModalBottomSheet-YbuCTN8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m262ModalBottomSheetYbuCTN8(final Function0 function0, Modifier modifier, final SheetState sheetState, float f, boolean z, final Shape shape, final long j, long j2, long j3, final ComposableLambdaImpl composableLambdaImpl, Function2 function2, ModalBottomSheetProperties modalBottomSheetProperties, final ComposableLambdaImpl composableLambdaImpl2, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        long j4;
        int i6;
        int i7;
        int i8;
        int i9;
        SheetState sheetState2;
        final float f2;
        final Function2 function22;
        final ModalBottomSheetProperties modalBottomSheetProperties2;
        GapComposer gapComposer;
        final long j5;
        final Modifier modifier3;
        final boolean z2;
        final long j6;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        long jM282contentColorForek8zF_U;
        long jColor;
        Function2 scrollState$$ExternalSyntheticLambda3;
        float f3;
        final long j7;
        final boolean z3;
        ModalBottomSheetProperties modalBottomSheetProperties3;
        int i10;
        Function2 function23;
        Modifier modifier4;
        int i11;
        long j8;
        int i12;
        boolean z4;
        boolean zChangedInstance;
        Object objRememberedValue;
        float f4;
        int i13;
        boolean z5;
        boolean zChangedInstance2;
        Object objRememberedValue2;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1904798512);
        if ((i & 6) == 0) {
            i4 = (gapComposer2.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i14 = i3 & 2;
        if (i14 != 0) {
            i4 |= 48;
        } else {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i4 |= gapComposer2.changed(modifier2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i4 |= gapComposer2.changed(sheetState) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 == 0) {
                i4 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    i4 |= gapComposer2.changed(f) ? 2048 : 1024;
                }
                int i15 = i4 | 24576;
                if ((i & 196608) == 0) {
                    i15 |= gapComposer2.changed(shape) ? 131072 : 65536;
                }
                if ((i & 1572864) == 0) {
                    i15 |= gapComposer2.changed(j) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                }
                if ((i & 12582912) == 0) {
                    j4 = j2;
                    i15 |= ((i3 & 128) == 0 && gapComposer2.changed(j4)) ? 8388608 : 4194304;
                } else {
                    j4 = j2;
                }
                if ((i & 100663296) == 0) {
                    i15 |= gapComposer2.changed(CropImageView.DEFAULT_ASPECT_RATIO) ? 67108864 : 33554432;
                }
                if ((805306368 & i) == 0) {
                    i6 = i15 | (((i3 & 512) == 0 && gapComposer2.changed(j3)) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE);
                } else {
                    i6 = i15;
                }
                if ((i2 & 6) == 0) {
                    i7 = i2 | (gapComposer2.changedInstance(composableLambdaImpl) ? 4 : 2);
                } else {
                    i7 = i2;
                }
                if ((i2 & 48) == 0) {
                    i7 |= ((i3 & 2048) == 0 && gapComposer2.changedInstance(function2)) ? 32 : 16;
                }
                int i16 = i7;
                i8 = i3 & 4096;
                if (i8 == 0) {
                    if ((i2 & 384) == 0) {
                        i16 |= gapComposer2.changed(modalBottomSheetProperties) ? 256 : 128;
                    }
                    int i17 = i16;
                    if ((i2 & 3072) == 0) {
                        i17 |= gapComposer2.changedInstance(composableLambdaImpl2) ? 2048 : 1024;
                    }
                    i9 = i17;
                    boolean z6 = true;
                    if (gapComposer2.shouldExecute(i6 & 1, (i6 & 306783379) == 306783378 || (i9 & 1171) != 1170)) {
                        sheetState2 = sheetState;
                        gapComposer2.skipToGroupEnd();
                        f2 = f;
                        function22 = function2;
                        modalBottomSheetProperties2 = modalBottomSheetProperties;
                        gapComposer = gapComposer2;
                        j5 = j4;
                        modifier3 = modifier2;
                        z2 = z;
                        j6 = j3;
                    } else {
                        gapComposer2.startDefaults();
                        if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                            if (i14 != 0) {
                                modifier2 = Modifier.Companion.$$INSTANCE;
                            }
                            float f5 = i5 != 0 ? 640.0f : f;
                            if ((i3 & 128) != 0) {
                                jM282contentColorForek8zF_U = ColorSchemeKt.m282contentColorForek8zF_U(j, gapComposer2);
                                i6 &= -29360129;
                            } else {
                                jM282contentColorForek8zF_U = j4;
                            }
                            if ((i3 & 512) != 0) {
                                long value = ColorSchemeKt.getValue(29, gapComposer2);
                                jColor = ColorKt.Color(Color.m485getRedimpl(value), Color.m484getGreenimpl(value), Color.m482getBlueimpl(value), 0.32f, Color.m483getColorSpaceimpl(value));
                                i6 &= -1879048193;
                            } else {
                                jColor = j3;
                            }
                            if ((i3 & 2048) != 0) {
                                scrollState$$ExternalSyntheticLambda3 = new ScrollState$$ExternalSyntheticLambda3((byte) 16);
                                i9 &= -113;
                            } else {
                                scrollState$$ExternalSyntheticLambda3 = function2;
                            }
                            if (i8 != 0) {
                                f3 = f5;
                                modalBottomSheetProperties3 = new ModalBottomSheetProperties();
                                j7 = jM282contentColorForek8zF_U;
                                z3 = true;
                            } else {
                                f3 = f5;
                                j7 = jM282contentColorForek8zF_U;
                                z3 = true;
                                modalBottomSheetProperties3 = modalBottomSheetProperties;
                            }
                            long j9 = jColor;
                            i10 = i9;
                            function23 = scrollState$$ExternalSyntheticLambda3;
                            modifier4 = modifier2;
                            i11 = i6;
                            j8 = j9;
                        } else {
                            gapComposer2.skipToGroupEnd();
                            if ((i3 & 128) != 0) {
                                i6 &= -29360129;
                            }
                            if ((i3 & 512) != 0) {
                                i6 &= -1879048193;
                            }
                            if ((i3 & 2048) != 0) {
                                i9 &= -113;
                            }
                            f3 = f;
                            z3 = z;
                            modalBottomSheetProperties3 = modalBottomSheetProperties;
                            i10 = i9;
                            j7 = j4;
                            modifier4 = modifier2;
                            i11 = i6;
                            j8 = j3;
                            function23 = function2;
                        }
                        gapComposer2.endDefaults();
                        final Function2 function24 = function23;
                        Object objRememberedValue3 = gapComposer2.rememberedValue();
                        final ModalBottomSheetProperties modalBottomSheetProperties4 = modalBottomSheetProperties3;
                        Object obj = Composer.Companion.Empty;
                        if (objRememberedValue3 == obj) {
                            objRememberedValue3 = Stack.createCompositionCoroutineScope(gapComposer2);
                            gapComposer2.updateRememberedValue(objRememberedValue3);
                        }
                        CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue3;
                        int i18 = (i11 & 896) ^ 384;
                        final Modifier modifier5 = modifier4;
                        if (i18 <= 256 || !gapComposer2.changed(sheetState)) {
                            i12 = i10;
                            if ((i11 & 384) != 256) {
                                z4 = false;
                            }
                            int i19 = i11 & 14;
                            zChangedInstance = z4 | gapComposer2.changedInstance(coroutineScope) | (i19 != 4);
                            objRememberedValue = gapComposer2.rememberedValue();
                            if (!zChangedInstance || objRememberedValue == obj) {
                                f4 = f3;
                                objRememberedValue = new BottomSheetKt$$ExternalSyntheticLambda5(sheetState, coroutineScope, function0, (byte) 2);
                                gapComposer2.updateRememberedValue(objRememberedValue);
                            } else {
                                f4 = f3;
                            }
                            final Function0 function02 = (Function0) objRememberedValue;
                            if (i18 > 256 || !gapComposer2.changed(sheetState)) {
                                i13 = i18;
                                if ((i11 & 384) != 256) {
                                    z5 = false;
                                }
                                zChangedInstance2 = z5 | gapComposer2.changedInstance(coroutineScope) | (i19 == 4);
                                objRememberedValue2 = gapComposer2.rememberedValue();
                                if (zChangedInstance2 || objRememberedValue2 == obj) {
                                    objRememberedValue2 = new BottomSheetKt$$ExternalSyntheticLambda5(sheetState, coroutineScope, function0, (byte) 3);
                                    gapComposer2.updateRememberedValue(objRememberedValue2);
                                }
                                Function0 function03 = (Function0) objRememberedValue2;
                                final float f6 = f4;
                                final long j10 = j8;
                                int i20 = i11;
                                int i21 = i13;
                                sheetState2 = sheetState;
                                m263ModalBottomSheetDialogsW7UJKQ(function03, j7, modalBottomSheetProperties4, Expect_jvmKt.rememberComposableLambda(-1328793519, new Function2() { // from class: androidx.compose.material3.ModalBottomSheetKt$$ExternalSyntheticLambda8
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj2, Object obj3) {
                                        Composer composer2 = (Composer) obj2;
                                        int iIntValue = ((Integer) obj3).intValue();
                                        GapComposer gapComposer3 = (GapComposer) composer2;
                                        if (gapComposer3.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                                            FillElement fillElement = SizeKt.FillWholeMaxSize;
                                            Object objRememberedValue4 = gapComposer3.rememberedValue();
                                            Object obj4 = Composer.Companion.Empty;
                                            if (objRememberedValue4 == obj4) {
                                                objRememberedValue4 = new ChipKt$$ExternalSyntheticLambda3((byte) 27);
                                                gapComposer3.updateRememberedValue(objRememberedValue4);
                                            }
                                            Modifier modifierSemantics = SemanticsModifierKt.semantics(fillElement, false, (Function1) objRememberedValue4);
                                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                                            int iHashCode = Long.hashCode(gapComposer3.compositeKeyHashCode);
                                            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer3.currentCompositionLocalScope();
                                            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer3, modifierSemantics);
                                            ComposeUiNode.Companion.getClass();
                                            gapComposer3.startReusableNode();
                                            if (gapComposer3.inserting) {
                                                gapComposer3.createNode(LayoutNode.Constructor);
                                            } else {
                                                gapComposer3.useNode();
                                            }
                                            Stack.m390setimpl(gapComposer3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                            Stack.m390setimpl(gapComposer3, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                            Stack.m390setimpl(gapComposer3, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                                            Stack.m389reconcileimpl(gapComposer3);
                                            Stack.m390setimpl(gapComposer3, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                                            SheetState sheetState3 = sheetState;
                                            boolean zChanged = gapComposer3.changed(sheetState3);
                                            Object objRememberedValue5 = gapComposer3.rememberedValue();
                                            if (zChanged || objRememberedValue5 == obj4) {
                                                objRememberedValue5 = new SheetWindowInsets(sheetState3);
                                                gapComposer3.updateRememberedValue(objRememberedValue5);
                                            }
                                            SheetWindowInsets sheetWindowInsets = (SheetWindowInsets) objRememberedValue5;
                                            Object objRememberedValue6 = gapComposer3.rememberedValue();
                                            if (objRememberedValue6 == obj4) {
                                                objRememberedValue6 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ModalBottomSheetKt$$ExternalSyntheticLambda3(sheetState3, (byte) 0));
                                                gapComposer3.updateRememberedValue(objRememberedValue6);
                                            }
                                            AnimateAsState animateAsStateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(((Boolean) ((State) objRememberedValue6).getValue()).booleanValue() ? 1.0f : CropImageView.DEFAULT_ASPECT_RATIO, CardKt.m272valueyDoVZcs(3, gapComposer3), "ScrimAlphaAnimation", gapComposer3, 3072, 20);
                                            String strM373getString2EP1pXo = Icons$Filled.m373getString2EP1pXo(R.string.close_sheet, gapComposer3);
                                            modalBottomSheetProperties4.getClass();
                                            boolean zChanged2 = gapComposer3.changed(animateAsStateAnimateFloatAsState);
                                            Object objRememberedValue7 = gapComposer3.rememberedValue();
                                            if (zChanged2 || objRememberedValue7 == obj4) {
                                                objRememberedValue7 = new MainActivity$$ExternalSyntheticLambda22(animateAsStateAnimateFloatAsState, (byte) 3);
                                                gapComposer3.updateRememberedValue(objRememberedValue7);
                                            }
                                            ScrimKt.m319ScrimyrwZFoE(strM373getString2EP1pXo, null, function02, (Function0) objRememberedValue7, j10, gapComposer3, 0);
                                            CardKt.m253BottomSheetjyqLk6I(OffsetKt.consumeWindowInsets(BoxScopeInstance.INSTANCE.align(modifier5, Alignment.Companion.TopCenter), sheetWindowInsets), sheetState3, function0, f6, z3, composableLambdaImpl, function24, shape, j, j7, CropImageView.DEFAULT_ASPECT_RATIO, composableLambdaImpl2, gapComposer3, 0);
                                            gapComposer3.end(true);
                                        } else {
                                            gapComposer3.skipToGroupEnd();
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }, gapComposer2), gapComposer2, ((i20 >> 18) & 112) | 3072 | (i12 & 896));
                                if (sheetState2.anchoredDraggableState.getAnchors().hasPositionFor(SheetValue.Expanded)) {
                                    gapComposer2.startReplaceGroup(748547058);
                                    gapComposer2.end(false);
                                } else {
                                    gapComposer2.startReplaceGroup(748189566);
                                    if ((i21 <= 256 || !gapComposer2.changed(sheetState2)) && (i20 & 384) != 256) {
                                        z6 = false;
                                    }
                                    Object objRememberedValue4 = gapComposer2.rememberedValue();
                                    if (z6 || objRememberedValue4 == obj) {
                                        objRememberedValue4 = new BottomSheetKt$BottomSheetImpl$6$1$1$1$1(sheetState2, null, (byte) 7);
                                        gapComposer2.updateRememberedValue(objRememberedValue4);
                                    }
                                    Stack.LaunchedEffect(gapComposer2, sheetState2, (Function2) objRememberedValue4);
                                    gapComposer2.end(false);
                                }
                                gapComposer = gapComposer2;
                                f2 = f6;
                                z2 = z3;
                                function22 = function24;
                                long j11 = j7;
                                modalBottomSheetProperties2 = modalBottomSheetProperties4;
                                modifier3 = modifier5;
                                j6 = j10;
                                j5 = j11;
                            } else {
                                i13 = i18;
                            }
                            z5 = true;
                            zChangedInstance2 = z5 | gapComposer2.changedInstance(coroutineScope) | (i19 == 4);
                            objRememberedValue2 = gapComposer2.rememberedValue();
                            if (zChangedInstance2) {
                                objRememberedValue2 = new BottomSheetKt$$ExternalSyntheticLambda5(sheetState, coroutineScope, function0, (byte) 3);
                                gapComposer2.updateRememberedValue(objRememberedValue2);
                                Function0 function032 = (Function0) objRememberedValue2;
                                final float f62 = f4;
                                final long j102 = j8;
                                int i202 = i11;
                                int i212 = i13;
                                sheetState2 = sheetState;
                                m263ModalBottomSheetDialogsW7UJKQ(function032, j7, modalBottomSheetProperties4, Expect_jvmKt.rememberComposableLambda(-1328793519, new Function2() { // from class: androidx.compose.material3.ModalBottomSheetKt$$ExternalSyntheticLambda8
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj2, Object obj3) {
                                        Composer composer2 = (Composer) obj2;
                                        int iIntValue = ((Integer) obj3).intValue();
                                        GapComposer gapComposer3 = (GapComposer) composer2;
                                        if (gapComposer3.shouldExecute(iIntValue & 1, (iIntValue & 3) != 2)) {
                                            FillElement fillElement = SizeKt.FillWholeMaxSize;
                                            Object objRememberedValue42 = gapComposer3.rememberedValue();
                                            Object obj4 = Composer.Companion.Empty;
                                            if (objRememberedValue42 == obj4) {
                                                objRememberedValue42 = new ChipKt$$ExternalSyntheticLambda3((byte) 27);
                                                gapComposer3.updateRememberedValue(objRememberedValue42);
                                            }
                                            Modifier modifierSemantics = SemanticsModifierKt.semantics(fillElement, false, (Function1) objRememberedValue42);
                                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                                            int iHashCode = Long.hashCode(gapComposer3.compositeKeyHashCode);
                                            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer3.currentCompositionLocalScope();
                                            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer3, modifierSemantics);
                                            ComposeUiNode.Companion.getClass();
                                            gapComposer3.startReusableNode();
                                            if (gapComposer3.inserting) {
                                                gapComposer3.createNode(LayoutNode.Constructor);
                                            } else {
                                                gapComposer3.useNode();
                                            }
                                            Stack.m390setimpl(gapComposer3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                            Stack.m390setimpl(gapComposer3, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                            Stack.m390setimpl(gapComposer3, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
                                            Stack.m389reconcileimpl(gapComposer3);
                                            Stack.m390setimpl(gapComposer3, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
                                            SheetState sheetState3 = sheetState;
                                            boolean zChanged = gapComposer3.changed(sheetState3);
                                            Object objRememberedValue5 = gapComposer3.rememberedValue();
                                            if (zChanged || objRememberedValue5 == obj4) {
                                                objRememberedValue5 = new SheetWindowInsets(sheetState3);
                                                gapComposer3.updateRememberedValue(objRememberedValue5);
                                            }
                                            SheetWindowInsets sheetWindowInsets = (SheetWindowInsets) objRememberedValue5;
                                            Object objRememberedValue6 = gapComposer3.rememberedValue();
                                            if (objRememberedValue6 == obj4) {
                                                objRememberedValue6 = SnapshotStateKt__DerivedStateKt.derivedStateOf(new ModalBottomSheetKt$$ExternalSyntheticLambda3(sheetState3, (byte) 0));
                                                gapComposer3.updateRememberedValue(objRememberedValue6);
                                            }
                                            AnimateAsState animateAsStateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(((Boolean) ((State) objRememberedValue6).getValue()).booleanValue() ? 1.0f : CropImageView.DEFAULT_ASPECT_RATIO, CardKt.m272valueyDoVZcs(3, gapComposer3), "ScrimAlphaAnimation", gapComposer3, 3072, 20);
                                            String strM373getString2EP1pXo = Icons$Filled.m373getString2EP1pXo(R.string.close_sheet, gapComposer3);
                                            modalBottomSheetProperties4.getClass();
                                            boolean zChanged2 = gapComposer3.changed(animateAsStateAnimateFloatAsState);
                                            Object objRememberedValue7 = gapComposer3.rememberedValue();
                                            if (zChanged2 || objRememberedValue7 == obj4) {
                                                objRememberedValue7 = new MainActivity$$ExternalSyntheticLambda22(animateAsStateAnimateFloatAsState, (byte) 3);
                                                gapComposer3.updateRememberedValue(objRememberedValue7);
                                            }
                                            ScrimKt.m319ScrimyrwZFoE(strM373getString2EP1pXo, null, function02, (Function0) objRememberedValue7, j102, gapComposer3, 0);
                                            CardKt.m253BottomSheetjyqLk6I(OffsetKt.consumeWindowInsets(BoxScopeInstance.INSTANCE.align(modifier5, Alignment.Companion.TopCenter), sheetWindowInsets), sheetState3, function0, f62, z3, composableLambdaImpl, function24, shape, j, j7, CropImageView.DEFAULT_ASPECT_RATIO, composableLambdaImpl2, gapComposer3, 0);
                                            gapComposer3.end(true);
                                        } else {
                                            gapComposer3.skipToGroupEnd();
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }, gapComposer2), gapComposer2, ((i202 >> 18) & 112) | 3072 | (i12 & 896));
                                if (sheetState2.anchoredDraggableState.getAnchors().hasPositionFor(SheetValue.Expanded)) {
                                }
                                gapComposer = gapComposer2;
                                f2 = f62;
                                z2 = z3;
                                function22 = function24;
                                long j112 = j7;
                                modalBottomSheetProperties2 = modalBottomSheetProperties4;
                                modifier3 = modifier5;
                                j6 = j102;
                                j5 = j112;
                            }
                        } else {
                            i12 = i10;
                        }
                        z4 = true;
                        int i192 = i11 & 14;
                        zChangedInstance = z4 | gapComposer2.changedInstance(coroutineScope) | (i192 != 4);
                        objRememberedValue = gapComposer2.rememberedValue();
                        if (zChangedInstance) {
                            f4 = f3;
                            objRememberedValue = new BottomSheetKt$$ExternalSyntheticLambda5(sheetState, coroutineScope, function0, (byte) 2);
                            gapComposer2.updateRememberedValue(objRememberedValue);
                            final Function0 function022 = (Function0) objRememberedValue;
                            if (i18 > 256) {
                                i13 = i18;
                                if ((i11 & 384) != 256) {
                                    z5 = true;
                                }
                                zChangedInstance2 = z5 | gapComposer2.changedInstance(coroutineScope) | (i192 == 4);
                                objRememberedValue2 = gapComposer2.rememberedValue();
                                if (zChangedInstance2) {
                                }
                            }
                        }
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup == null) {
                        final SheetState sheetState3 = sheetState2;
                        recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.ModalBottomSheetKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                ((Integer) obj3).getClass();
                                int iUpdateChangedFlags = Stack.updateChangedFlags(i | 1);
                                int iUpdateChangedFlags2 = Stack.updateChangedFlags(i2);
                                CardKt.m262ModalBottomSheetYbuCTN8(function0, modifier3, sheetState3, f2, z2, shape, j, j5, j6, composableLambdaImpl, function22, modalBottomSheetProperties2, composableLambdaImpl2, (Composer) obj2, iUpdateChangedFlags, iUpdateChangedFlags2, i3);
                                return Unit.INSTANCE;
                            }
                        };
                        return;
                    }
                    return;
                }
                i16 |= 384;
                int i172 = i16;
                if ((i2 & 3072) == 0) {
                }
                i9 = i172;
                boolean z62 = true;
                if (gapComposer2.shouldExecute(i6 & 1, (i6 & 306783379) == 306783378 || (i9 & 1171) != 1170)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup == null) {
                }
            }
            int i152 = i4 | 24576;
            if ((i & 196608) == 0) {
            }
            if ((i & 1572864) == 0) {
            }
            if ((i & 12582912) == 0) {
            }
            if ((i & 100663296) == 0) {
            }
            if ((805306368 & i) == 0) {
            }
            if ((i2 & 6) == 0) {
            }
            if ((i2 & 48) == 0) {
            }
            int i162 = i7;
            i8 = i3 & 4096;
            if (i8 == 0) {
            }
            int i1722 = i162;
            if ((i2 & 3072) == 0) {
            }
            i9 = i1722;
            boolean z622 = true;
            if (gapComposer2.shouldExecute(i6 & 1, (i6 & 306783379) == 306783378 || (i9 & 1171) != 1170)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        if ((i & 384) == 0) {
        }
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        int i1522 = i4 | 24576;
        if ((i & 196608) == 0) {
        }
        if ((i & 1572864) == 0) {
        }
        if ((i & 12582912) == 0) {
        }
        if ((i & 100663296) == 0) {
        }
        if ((805306368 & i) == 0) {
        }
        if ((i2 & 6) == 0) {
        }
        if ((i2 & 48) == 0) {
        }
        int i1622 = i7;
        i8 = i3 & 4096;
        if (i8 == 0) {
        }
        int i17222 = i1622;
        if ((i2 & 3072) == 0) {
        }
        i9 = i17222;
        boolean z6222 = true;
        if (gapComposer2.shouldExecute(i6 & 1, (i6 & 306783379) == 306783378 || (i9 & 1171) != 1170)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* renamed from: ModalBottomSheetDialog-sW7UJKQ, reason: not valid java name */
    public static final void m263ModalBottomSheetDialogsW7UJKQ(final Function0 function0, final long j, final ModalBottomSheetProperties modalBottomSheetProperties, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i) {
        int i2;
        ModalBottomSheetProperties modalBottomSheetProperties2;
        final LayoutDirection layoutDirection;
        byte b;
        byte b2;
        byte b3;
        Object obj;
        long j2 = j;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-85756322);
        if ((i & 6) == 0) {
            i2 = (gapComposer.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer.changed(j2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            modalBottomSheetProperties2 = modalBottomSheetProperties;
            i2 |= gapComposer.changed(modalBottomSheetProperties2) ? 256 : 128;
        } else {
            modalBottomSheetProperties2 = modalBottomSheetProperties;
        }
        if ((i & 3072) == 0) {
            i2 |= gapComposer.changedInstance(composableLambdaImpl) ? 2048 : 1024;
        }
        int i3 = i2;
        if (gapComposer.shouldExecute(i3 & 1, (i3 & 1171) != 1170)) {
            gapComposer.startDefaults();
            if ((i & 1) != 0 && !gapComposer.getDefaultsInvalid()) {
                gapComposer.skipToGroupEnd();
            }
            gapComposer.endDefaults();
            View view = (View) gapComposer.consume(AndroidCompositionLocals_androidKt.LocalView);
            Density density = (Density) gapComposer.consume(CompositionLocalsKt.LocalDensity);
            LayoutDirection layoutDirection2 = (LayoutDirection) gapComposer.consume(CompositionLocalsKt.LocalLayoutDirection);
            GapComposer.CompositionContextImpl compositionContextImplRememberCompositionContext = Stack.rememberCompositionContext(gapComposer);
            MutableState mutableStateRememberUpdatedState = Stack.rememberUpdatedState(composableLambdaImpl, gapComposer);
            Object[] objArr = new Object[0];
            Object objRememberedValue = gapComposer.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            Object obj2 = objRememberedValue;
            if (objRememberedValue == neverEqualPolicy) {
                TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = new TextKt$$ExternalSyntheticLambda3((byte) 6);
                gapComposer.updateRememberedValue(textKt$$ExternalSyntheticLambda3);
                obj2 = textKt$$ExternalSyntheticLambda3;
            }
            UUID uuid = (UUID) SaverKt.rememberSaveable(objArr, (Function0) obj2, gapComposer, 48);
            boolean zChanged = gapComposer.changed(view) | gapComposer.changed(density);
            Object objRememberedValue2 = gapComposer.rememberedValue();
            if (zChanged || objRememberedValue2 == neverEqualPolicy) {
                layoutDirection = layoutDirection2;
                b = 1;
                b2 = 0;
                ModalBottomSheetDialogWrapper modalBottomSheetDialogWrapper = new ModalBottomSheetDialogWrapper(function0, modalBottomSheetProperties2, j2, view, layoutDirection, density, uuid);
                j2 = j2;
                ComposableLambdaImpl composableLambdaImpl2 = new ComposableLambdaImpl(true, 1379699857, new SongMenuKt$$ExternalSyntheticLambda37(mutableStateRememberUpdatedState, b));
                ModalBottomSheetDialogLayout modalBottomSheetDialogLayout = modalBottomSheetDialogWrapper.dialogLayout;
                modalBottomSheetDialogLayout.setParentCompositionContext(compositionContextImplRememberCompositionContext);
                modalBottomSheetDialogLayout.content$delegate.setValue(composableLambdaImpl2);
                modalBottomSheetDialogLayout.shouldCreateCompositionOnAttachedToWindow = true;
                modalBottomSheetDialogLayout.createComposition();
                gapComposer.updateRememberedValue(modalBottomSheetDialogWrapper);
                objRememberedValue2 = modalBottomSheetDialogWrapper;
            } else {
                layoutDirection = layoutDirection2;
                b = 1;
                b2 = 0;
            }
            final ModalBottomSheetDialogWrapper modalBottomSheetDialogWrapper2 = (ModalBottomSheetDialogWrapper) objRememberedValue2;
            boolean zChangedInstance = gapComposer.changedInstance(modalBottomSheetDialogWrapper2);
            Object objRememberedValue3 = gapComposer.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == neverEqualPolicy) {
                b3 = 4;
                TextKt$$ExternalSyntheticLambda2 textKt$$ExternalSyntheticLambda2 = new TextKt$$ExternalSyntheticLambda2(b3, modalBottomSheetDialogWrapper2);
                gapComposer.updateRememberedValue(textKt$$ExternalSyntheticLambda2);
                obj = textKt$$ExternalSyntheticLambda2;
            } else {
                b3 = 4;
                obj = objRememberedValue3;
            }
            Stack.DisposableEffect(modalBottomSheetDialogWrapper2, (Function1) obj, gapComposer);
            int i4 = ((i3 & 14) == b3 ? b : b2) | (gapComposer.changedInstance(modalBottomSheetDialogWrapper2) ? 1 : 0) | ((i3 & 896) == 256 ? b : b2);
            if ((((i3 & 112) ^ 48) <= 32 || !gapComposer.changed(j2)) && (i3 & 48) != 32) {
                b = b2;
            }
            int i5 = i4 | b | (gapComposer.changed(layoutDirection.ordinal()) ? 1 : 0);
            Object objRememberedValue4 = gapComposer.rememberedValue();
            if (i5 != 0 || objRememberedValue4 == neverEqualPolicy) {
                final long j3 = j2;
                Function0 function02 = new Function0() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        modalBottomSheetDialogWrapper2.m306updateParameters9LQNqLg(function0, modalBottomSheetProperties, j3, layoutDirection);
                        return Unit.INSTANCE;
                    }
                };
                gapComposer.updateRememberedValue(function02);
                objRememberedValue4 = function02;
            }
            Stack.SideEffect((Function0) objRememberedValue4, gapComposer);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.ModalBottomSheet_androidKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    CardKt.m263ModalBottomSheetDialogsW7UJKQ(function0, j, modalBottomSheetProperties, composableLambdaImpl, (Composer) obj3, Stack.updateChangedFlags(i | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* renamed from: NavigationRail-qi6gXK8, reason: not valid java name */
    public static final void m264NavigationRailqi6gXK8(final long j, long j2, WindowInsets windowInsets, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i) {
        int i2;
        final long j3;
        final WindowInsets windowInsets2;
        WindowInsets limitInsets;
        int i3;
        long j4;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(331386280);
        int i4 = i & 6;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        if (i4 == 0) {
            i2 = (gapComposer.changed(companion) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer.changed(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= 128;
        }
        int i5 = i2 | 3072;
        if ((i & 24576) == 0) {
            i5 = i2 | 11264;
        }
        if ((196608 & i) == 0) {
            i5 |= gapComposer.changedInstance(composableLambdaImpl) ? 131072 : 65536;
        }
        if (gapComposer.shouldExecute(i5 & 1, (74899 & i5) != 74898)) {
            gapComposer.startDefaults();
            if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                long jM282contentColorForek8zF_U = ColorSchemeKt.m282contentColorForek8zF_U(j, gapComposer);
                WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
                limitInsets = new LimitInsets(new UnionInsets(OffsetKt.current(gapComposer).systemBars, OffsetKt.current(gapComposer).displayCutout), 57);
                i3 = i5 & (-58241);
                j4 = jM282contentColorForek8zF_U;
            } else {
                gapComposer.skipToGroupEnd();
                i3 = i5 & (-58241);
                j4 = j2;
                limitInsets = windowInsets;
            }
            gapComposer.endDefaults();
            SurfaceKt.m337SurfaceT9BRK9s(companion, null, j, j4, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, Expect_jvmKt.rememberComposableLambda(-812545661, new ButtonKt$$ExternalSyntheticLambda1(limitInsets, composableLambdaImpl, (byte) 20), gapComposer), gapComposer, 12582912 | (i3 & 14) | ((i3 << 3) & 896), 114);
            j3 = j4;
            windowInsets2 = limitInsets;
        } else {
            gapComposer.skipToGroupEnd();
            j3 = j2;
            windowInsets2 = windowInsets;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    CardKt.m264NavigationRailqi6gXK8(j, j3, windowInsets2, composableLambdaImpl, (Composer) obj, Stack.updateChangedFlags(i | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void NavigationRailItem(final boolean z, final Function0 function0, final ComposableLambdaImpl composableLambdaImpl, Modifier modifier, boolean z2, boolean z3, NavigationRailItemColors navigationRailItemColors, final MutableInteractionSourceImpl mutableInteractionSourceImpl, Composer composer, final int i) {
        GapComposer gapComposer;
        final Modifier modifier2;
        final boolean z4;
        final boolean z5;
        final NavigationRailItemColors navigationRailItemColors2;
        NavigationRailItemColors navigationRailItemColors3;
        boolean z6;
        boolean z7;
        NavigationRailItemColors navigationRailItemColors4;
        Modifier modifier3;
        MutableInteractionSourceImpl mutableInteractionSourceImpl2;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-1620317701);
        byte b = 4;
        int i2 = i | (gapComposer2.changed(z) ? 4 : 2) | (gapComposer2.changedInstance(function0) ? 32 : 16) | 5991424;
        if (gapComposer2.shouldExecute(i2 & 1, (38347923 & i2) != 38347922)) {
            gapComposer2.startDefaults();
            if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                ColorScheme colorScheme = ((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).colorScheme;
                NavigationRailItemColors navigationRailItemColors5 = colorScheme.defaultNavigationRailItemColorsCached;
                if (navigationRailItemColors5 == null) {
                    long jM284fromToken_Htp75A = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 14);
                    long jM284fromToken_Htp75A2 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 30);
                    long jM284fromToken_Htp75A3 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 31);
                    long jM284fromToken_Htp75A4 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 18);
                    long jM284fromToken_Htp75A5 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 18);
                    long jM284fromToken_Htp75A6 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 18);
                    long jColor = ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A6), Color.m484getGreenimpl(jM284fromToken_Htp75A6), Color.m482getBlueimpl(jM284fromToken_Htp75A6), 0.38f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A6));
                    long jM284fromToken_Htp75A7 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 18);
                    navigationRailItemColors3 = new NavigationRailItemColors(jM284fromToken_Htp75A, jM284fromToken_Htp75A2, jM284fromToken_Htp75A3, jM284fromToken_Htp75A4, jM284fromToken_Htp75A5, jColor, ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A7), Color.m484getGreenimpl(jM284fromToken_Htp75A7), Color.m482getBlueimpl(jM284fromToken_Htp75A7), 0.38f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A7)));
                    colorScheme.defaultNavigationRailItemColorsCached = navigationRailItemColors3;
                } else {
                    navigationRailItemColors3 = navigationRailItemColors5;
                }
                z6 = true;
                z7 = true;
                navigationRailItemColors4 = navigationRailItemColors3;
                modifier3 = Modifier.Companion.$$INSTANCE;
            } else {
                gapComposer2.skipToGroupEnd();
                modifier3 = modifier;
                z6 = z2;
                z7 = z3;
                navigationRailItemColors4 = navigationRailItemColors;
            }
            gapComposer2.endDefaults();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (mutableInteractionSourceImpl == null) {
                gapComposer2.startReplaceGroup(253276704);
                Object objRememberedValue = gapComposer2.rememberedValue();
                if (objRememberedValue == neverEqualPolicy) {
                    objRememberedValue = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer2);
                }
                gapComposer2.end(false);
                mutableInteractionSourceImpl2 = (MutableInteractionSourceImpl) objRememberedValue;
            } else {
                gapComposer2.startReplaceGroup(1947832215);
                gapComposer2.end(false);
                mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
            }
            boolean z8 = z7;
            ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(206057749, new LibraryKt$$ExternalSyntheticLambda6(navigationRailItemColors4, z, z6, m272valueyDoVZcs(3, gapComposer2), z8, composableLambdaImpl), gapComposer2);
            gapComposer2.startReplaceGroup(254194272);
            gapComposer2.end(false);
            boolean z9 = z6;
            Modifier modifier4 = modifier3;
            MutableInteractionSourceImpl mutableInteractionSourceImpl3 = mutableInteractionSourceImpl2;
            NavigationRailItemColors navigationRailItemColors6 = navigationRailItemColors4;
            Modifier modifierM157widthInVpY3zN4$default = SizeKt.m157widthInVpY3zN4$default(SizeKt.m144defaultMinSizeVpY3zN4$default(SelectableKt.m181selectableO2vRcR0(modifier4, z, mutableInteractionSourceImpl3, null, z9, new Role(4), function0), CropImageView.DEFAULT_ASPECT_RATIO, 56.0f, 1), 80.0f, CropImageView.DEFAULT_ASPECT_RATIO, 2);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, true);
            int iHashCode = Long.hashCode(gapComposer2.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer2.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer2, modifierM157widthInVpY3zN4$default);
            ComposeUiNode.Companion.getClass();
            gapComposer2.startReusableNode();
            if (gapComposer2.inserting) {
                gapComposer2.createNode(LayoutNode.Constructor);
            } else {
                gapComposer2.useNode();
            }
            Stack.m390setimpl(gapComposer2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            Stack.m390setimpl(gapComposer2, persistentCompositionLocalHashMapCurrentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            Stack.m390setimpl(gapComposer2, Integer.valueOf(iHashCode), ComposeUiNode.Companion.SetCompositeKeyHash);
            Stack.m389reconcileimpl(gapComposer2);
            Stack.m390setimpl(gapComposer2, modifierMaterializeModifier, ComposeUiNode.Companion.SetModifier);
            AnimateAsState animateAsStateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(z ? 1.0f : 0.0f, m272valueyDoVZcs(3, gapComposer2), null, gapComposer2, 0, 28);
            AnimateAsState animateAsStateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(z ? 1.0f : 0.0f, m272valueyDoVZcs(1, gapComposer2), null, gapComposer2, 0, 28);
            Density density = (Density) gapComposer2.consume(CompositionLocalsKt.LocalDensity);
            boolean zChanged = gapComposer2.changed(density);
            Object objRememberedValue2 = gapComposer2.rememberedValue();
            if (zChanged || objRememberedValue2 == neverEqualPolicy) {
                objRememberedValue2 = new SheetDefaultsKt$$ExternalSyntheticLambda0(density, (byte) 2);
                gapComposer2.updateRememberedValue(objRememberedValue2);
            }
            Function0 function02 = (Function0) objRememberedValue2;
            boolean zChanged2 = gapComposer2.changed(mutableInteractionSourceImpl3) | gapComposer2.changed(function02);
            Object objRememberedValue3 = gapComposer2.rememberedValue();
            if (zChanged2 || objRememberedValue3 == neverEqualPolicy) {
                objRememberedValue3 = new MappedInteractionSource(mutableInteractionSourceImpl3, function02);
                gapComposer2.updateRememberedValue(objRememberedValue3);
            }
            gapComposer2.startReplaceGroup(-1825440690);
            Shape value = ShapesKt.getValue(6, gapComposer2);
            gapComposer2.end(false);
            ComposableLambdaImpl composableLambdaImplRememberComposableLambda2 = Expect_jvmKt.rememberComposableLambda(455696046, new ButtonKt$$ExternalSyntheticLambda1(value, (MappedInteractionSource) objRememberedValue3, (byte) 21), gapComposer2);
            ComposableLambdaImpl composableLambdaImplRememberComposableLambda3 = Expect_jvmKt.rememberComposableLambda(2137606782, new MainActivity$$ExternalSyntheticLambda9((Object) animateAsStateAnimateFloatAsState, (Object) navigationRailItemColors6, (Object) value, (byte) 7), gapComposer2);
            boolean zChanged3 = gapComposer2.changed(animateAsStateAnimateFloatAsState);
            Object objRememberedValue4 = gapComposer2.rememberedValue();
            if (zChanged3 || objRememberedValue4 == neverEqualPolicy) {
                objRememberedValue4 = new MainActivity$$ExternalSyntheticLambda22(animateAsStateAnimateFloatAsState, b);
                gapComposer2.updateRememberedValue(objRememberedValue4);
            }
            Function0 function03 = (Function0) objRememberedValue4;
            boolean zChanged4 = gapComposer2.changed(animateAsStateAnimateFloatAsState2);
            Object objRememberedValue5 = gapComposer2.rememberedValue();
            if (zChanged4 || objRememberedValue5 == neverEqualPolicy) {
                objRememberedValue5 = new MainActivity$$ExternalSyntheticLambda22(animateAsStateAnimateFloatAsState2, (byte) 5);
                gapComposer2.updateRememberedValue(objRememberedValue5);
            }
            NavigationRailItemLayout(composableLambdaImplRememberComposableLambda2, composableLambdaImplRememberComposableLambda3, composableLambdaImplRememberComposableLambda, null, z8, function03, (Function0) objRememberedValue5, gapComposer2, 25014);
            gapComposer = gapComposer2;
            gapComposer.end(true);
            z5 = z8;
            z4 = z9;
            navigationRailItemColors2 = navigationRailItemColors6;
            modifier2 = modifier4;
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
            modifier2 = modifier;
            z4 = z2;
            z5 = z3;
            navigationRailItemColors2 = navigationRailItemColors;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2(z, function0, composableLambdaImpl, modifier2, z4, z5, navigationRailItemColors2, mutableInteractionSourceImpl, i) { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda8
                public final /* synthetic */ boolean f$0;
                public final /* synthetic */ Function0 f$1;
                public final /* synthetic */ ComposableLambdaImpl f$2;
                public final /* synthetic */ Modifier f$3;
                public final /* synthetic */ boolean f$4;
                public final /* synthetic */ boolean f$6;
                public final /* synthetic */ NavigationRailItemColors f$7;
                public final /* synthetic */ MutableInteractionSourceImpl f$8;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(100663681);
                    CardKt.NavigationRailItem(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$6, this.f$7, this.f$8, (Composer) obj, iUpdateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void NavigationRailItemLayout(ComposableLambdaImpl composableLambdaImpl, ComposableLambdaImpl composableLambdaImpl2, ComposableLambdaImpl composableLambdaImpl3, Function2 function2, boolean z, Function0 function0, final Function0 function02, Composer composer, int i) {
        int i2;
        Function2 function22;
        Function2 function23;
        boolean z2;
        boolean z3;
        final Function2 function24 = function2;
        final boolean z4 = z;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-759267492);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = (gapComposer.changedInstance(composableLambdaImpl) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer.changedInstance(composableLambdaImpl2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gapComposer.changedInstance(composableLambdaImpl3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gapComposer.changedInstance(function24) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= gapComposer.changed(z4) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= gapComposer.changedInstance(function0) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= gapComposer.changedInstance(function02) ? 1048576 : 524288;
        }
        if (gapComposer.shouldExecute(i2 & 1, (599187 & i2) != 599186)) {
            MainActivity$$ExternalSyntheticLambda44 mainActivity$$ExternalSyntheticLambda44 = new MainActivity$$ExternalSyntheticLambda44(b);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierLayout = RulerKt.layout(companion, mainActivity$$ExternalSyntheticLambda44);
            int i3 = 57344 & i2;
            boolean z5 = ((i2 & 7168) == 2048) | ((3670016 & i2) == 1048576) | (i3 == 16384);
            Object objRememberedValue = gapComposer.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (z5 || objRememberedValue == neverEqualPolicy) {
                objRememberedValue = new MeasurePolicy() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItemLayout$1$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* renamed from: measure-3p2s80s */
                    public final MeasureResult mo13measure3p2s80s(MeasureScope measureScope, List list, long j) {
                        Placeable placeableMo598measureBRTryo0;
                        Object obj;
                        final Placeable placeableMo598measureBRTryo02;
                        List list2 = list;
                        float fFloatValue = ((Number) function02.invoke()).floatValue();
                        final float f = fFloatValue < CropImageView.DEFAULT_ASPECT_RATIO ? 0.0f : fFloatValue;
                        long jM777copyZbe2FdA$default = Constraints.m777copyZbe2FdA$default(0, 0, 0, 0, 10, j);
                        int size = list2.size();
                        int i4 = 0;
                        while (true) {
                            String str = "Collection contains no element matching the predicate.";
                            if (i4 >= size) {
                                throw Fragment$5$$ExternalSyntheticOutline0.m$1("Collection contains no element matching the predicate.");
                            }
                            Measurable measurable = (Measurable) list2.get(i4);
                            if (Intrinsics.areEqual(RulerKt.getLayoutId(measurable), "icon")) {
                                final Placeable placeableMo598measureBRTryo03 = measurable.mo598measureBRTryo0(jM777copyZbe2FdA$default);
                                int iMo75roundToPx0680j_4 = measureScope.mo75roundToPx0680j_4(32.0f) + placeableMo598measureBRTryo03.width;
                                int iRoundToInt = MathKt.roundToInt(iMo75roundToPx0680j_4 * f);
                                Function2 function25 = function24;
                                int iMo75roundToPx0680j_42 = measureScope.mo75roundToPx0680j_4(((function25 == null ? 16.0f : 4.0f) * 2.0f) + CropImageView.DEFAULT_ASPECT_RATIO) + placeableMo598measureBRTryo03.height;
                                int size2 = list2.size();
                                int i5 = 0;
                                while (i5 < size2) {
                                    int i6 = size2;
                                    Measurable measurable2 = (Measurable) list2.get(i5);
                                    String str2 = str;
                                    int i7 = i5;
                                    if (Intrinsics.areEqual(RulerKt.getLayoutId(measurable2), "indicatorRipple")) {
                                        if (!((iMo75roundToPx0680j_4 >= 0) & (iMo75roundToPx0680j_42 >= 0))) {
                                            InlineClassHelperKt.throwIllegalArgumentException("width and height must be >= 0");
                                        }
                                        final Placeable placeableMo598measureBRTryo04 = measurable2.mo598measureBRTryo0(ConstraintsKt.createConstraints(iMo75roundToPx0680j_4, iMo75roundToPx0680j_4, iMo75roundToPx0680j_42, iMo75roundToPx0680j_42));
                                        int size3 = list2.size();
                                        int i8 = 0;
                                        while (true) {
                                            placeableMo598measureBRTryo0 = null;
                                            if (i8 >= size3) {
                                                obj = null;
                                                break;
                                            }
                                            obj = list2.get(i8);
                                            int i9 = size3;
                                            if (Intrinsics.areEqual(RulerKt.getLayoutId((Measurable) obj), "indicator")) {
                                                break;
                                            }
                                            i8++;
                                            size3 = i9;
                                        }
                                        Measurable measurable3 = (Measurable) obj;
                                        if (measurable3 != null) {
                                            if (!((iRoundToInt >= 0) & (iMo75roundToPx0680j_42 >= 0))) {
                                                InlineClassHelperKt.throwIllegalArgumentException("width and height must be >= 0");
                                            }
                                            placeableMo598measureBRTryo02 = measurable3.mo598measureBRTryo0(ConstraintsKt.createConstraints(iRoundToInt, iRoundToInt, iMo75roundToPx0680j_42, iMo75roundToPx0680j_42));
                                        } else {
                                            placeableMo598measureBRTryo02 = null;
                                        }
                                        if (function25 != null) {
                                            int size4 = list2.size();
                                            int i10 = 0;
                                            while (i10 < size4) {
                                                Measurable measurable4 = (Measurable) list2.get(i10);
                                                if (Intrinsics.areEqual(RulerKt.getLayoutId(measurable4), "label")) {
                                                    placeableMo598measureBRTryo0 = measurable4.mo598measureBRTryo0(jM777copyZbe2FdA$default);
                                                } else {
                                                    i10++;
                                                    list2 = list;
                                                }
                                            }
                                            throw Fragment$5$$ExternalSyntheticOutline0.m$1(str2);
                                        }
                                        final Placeable placeable = placeableMo598measureBRTryo0;
                                        EmptyMap emptyMap = EmptyMap.INSTANCE;
                                        if (function25 == null) {
                                            final int iM792constrainWidthK40F9xA = ConstraintsKt.m792constrainWidthK40F9xA(Math.max(placeableMo598measureBRTryo03.width, Math.max(placeableMo598measureBRTryo04.width, placeableMo598measureBRTryo02 != null ? placeableMo598measureBRTryo02.width : 0)), j);
                                            final int iM791constrainHeightK40F9xA = ConstraintsKt.m791constrainHeightK40F9xA(measureScope.mo75roundToPx0680j_4(56.0f), j);
                                            final int i11 = (iM792constrainWidthK40F9xA - placeableMo598measureBRTryo03.width) / 2;
                                            final int i12 = (iM791constrainHeightK40F9xA - placeableMo598measureBRTryo03.height) / 2;
                                            final int i13 = (iM792constrainWidthK40F9xA - placeableMo598measureBRTryo04.width) / 2;
                                            final int i14 = (iM791constrainHeightK40F9xA - placeableMo598measureBRTryo04.height) / 2;
                                            final Placeable placeable2 = placeableMo598measureBRTryo02;
                                            return measureScope.layout(iM792constrainWidthK40F9xA, iM791constrainHeightK40F9xA, emptyMap, new Function1() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda14
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj2) {
                                                    Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj2;
                                                    Placeable placeable3 = placeable2;
                                                    if (placeable3 != null) {
                                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable3, (iM792constrainWidthK40F9xA - placeable3.width) / 2, (iM791constrainHeightK40F9xA - placeable3.height) / 2);
                                                    }
                                                    Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo598measureBRTryo03, i11, i12);
                                                    Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo598measureBRTryo04, i13, i14);
                                                    return Unit.INSTANCE;
                                                }
                                            });
                                        }
                                        placeable.getClass();
                                        float fMo81toPx0680j_4 = measureScope.mo81toPx0680j_4(4.0f) + measureScope.mo81toPx0680j_4(4.0f) + placeableMo598measureBRTryo03.height + placeable.height;
                                        float fM785getMinHeightimpl = (Constraints.m785getMinHeightimpl(j) - fMo81toPx0680j_4) / 2.0f;
                                        float fMo81toPx0680j_42 = measureScope.mo81toPx0680j_4(4.0f);
                                        final float f2 = fM785getMinHeightimpl < fMo81toPx0680j_42 ? fMo81toPx0680j_42 : fM785getMinHeightimpl;
                                        float f3 = (f2 * 2.0f) + fMo81toPx0680j_4;
                                        final boolean z6 = z4;
                                        final float f4 = (1.0f - f) * ((z6 ? f2 : (f3 - placeableMo598measureBRTryo03.height) / 2.0f) - f2);
                                        final float fMo81toPx0680j_43 = measureScope.mo81toPx0680j_4(4.0f) + measureScope.mo81toPx0680j_4(4.0f) + f2 + placeableMo598measureBRTryo03.height;
                                        final int iM792constrainWidthK40F9xA2 = ConstraintsKt.m792constrainWidthK40F9xA(Math.max(placeableMo598measureBRTryo03.width, Math.max(placeable.width, placeableMo598measureBRTryo02 != null ? placeableMo598measureBRTryo02.width : 0)), j);
                                        final int i15 = (iM792constrainWidthK40F9xA2 - placeable.width) / 2;
                                        final int i16 = (iM792constrainWidthK40F9xA2 - placeableMo598measureBRTryo03.width) / 2;
                                        final int i17 = (iM792constrainWidthK40F9xA2 - placeableMo598measureBRTryo04.width) / 2;
                                        final float fMo81toPx0680j_44 = f2 - measureScope.mo81toPx0680j_4(4.0f);
                                        return measureScope.layout(iM792constrainWidthK40F9xA2, MathKt.roundToInt(f3), emptyMap, new Function1() { // from class: androidx.compose.material3.NavigationRailKt$$ExternalSyntheticLambda13
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj2) {
                                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj2;
                                                Placeable placeable3 = placeableMo598measureBRTryo02;
                                                float f5 = f4;
                                                float f6 = f2;
                                                if (placeable3 != null) {
                                                    Placeable.PlacementScope.placeRelative$default(placementScope, placeable3, (iM792constrainWidthK40F9xA2 - placeable3.width) / 2, MathKt.roundToInt((f6 - (placementScope.getDensity() * 4.0f)) + f5));
                                                }
                                                if (z6 || f != CropImageView.DEFAULT_ASPECT_RATIO) {
                                                    Placeable.PlacementScope.placeRelative$default(placementScope, placeable, i15, MathKt.roundToInt(fMo81toPx0680j_43 + f5));
                                                }
                                                Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo598measureBRTryo03, i16, MathKt.roundToInt(f6 + f5));
                                                Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo598measureBRTryo04, i17, MathKt.roundToInt(fMo81toPx0680j_44 + f5));
                                                return Unit.INSTANCE;
                                            }
                                        });
                                    }
                                    i5 = i7 + 1;
                                    str = str2;
                                    size2 = i6;
                                    list2 = list;
                                }
                                throw Fragment$5$$ExternalSyntheticOutline0.m$1(str);
                            }
                            i4++;
                            list2 = list;
                        }
                    }
                };
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objRememberedValue;
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierLayout);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            boolean z6 = gapComposer.inserting;
            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
            if (z6) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer.useNode();
            }
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = ComposeUiNode.Companion.SetMeasurePolicy;
            Stack.m390setimpl(gapComposer, measurePolicy, updater$$ExternalSyntheticLambda0);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda02);
            Integer numValueOf = Integer.valueOf(iHashCode);
            int i4 = i2;
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Stack.m390setimpl(gapComposer, numValueOf, updater$$ExternalSyntheticLambda03);
            Stack.m389reconcileimpl(gapComposer);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetModifier;
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier, updater$$ExternalSyntheticLambda04);
            composableLambdaImpl.invoke(gapComposer, Integer.valueOf(i4 & 14));
            composableLambdaImpl2.invoke(gapComposer, Integer.valueOf((i4 >> 3) & 14));
            Modifier modifierLayoutId = RulerKt.layoutId(companion, "icon");
            BiasAlignment biasAlignment = Alignment.Companion.TopStart;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, modifierLayoutId);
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
            Fragment$5$$ExternalSyntheticOutline0.m((i4 >> 6) & 14, composableLambdaImpl3, gapComposer, true);
            if (function2 != null) {
                gapComposer.startReplaceGroup(773116085);
                Modifier modifierLayoutId2 = RulerKt.layoutId(companion, "label");
                boolean z7 = (i3 == 16384) | ((i4 & 458752) == 131072);
                Object objRememberedValue2 = gapComposer.rememberedValue();
                if (z7 || objRememberedValue2 == neverEqualPolicy) {
                    z4 = z;
                    z3 = false;
                    objRememberedValue2 = new NavigationRailKt$$ExternalSyntheticLambda10((byte) 0, function0, z4);
                    gapComposer.updateRememberedValue(objRememberedValue2);
                } else {
                    z4 = z;
                    z3 = false;
                }
                Modifier modifierGraphicsLayer = ColorKt.graphicsLayer(modifierLayoutId2, (Function1) objRememberedValue2);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, z3);
                int iHashCode3 = Long.hashCode(gapComposer.compositeKeyHashCode);
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer.currentCompositionLocalScope();
                Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer, modifierGraphicsLayer);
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
                Function2 function25 = function2;
                function25.invoke(gapComposer, Integer.valueOf((i4 >> 9) & 14));
                z2 = true;
                gapComposer.end(true);
                gapComposer.end(false);
                function23 = function25;
            } else {
                function23 = function2;
                z4 = z;
                z2 = true;
                gapComposer.startReplaceGroup(773387087);
                gapComposer.end(false);
            }
            gapComposer.end(z2);
            function22 = function23;
        } else {
            gapComposer.skipToGroupEnd();
            function22 = function24;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new IconButtonKt$$ExternalSyntheticLambda4(composableLambdaImpl, composableLambdaImpl2, composableLambdaImpl3, function22, z4, function0, function02, i);
        }
    }

    public static final void OnPlatformWindowBoundsChange(Function0 function0, Composer composer, int i) {
        int i2;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1646555525);
        if ((i & 6) == 0) {
            i2 = (gapComposer.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b = 1;
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 3) != 2)) {
            SoftKeyboardListener((View) gapComposer.consume(AndroidCompositionLocals_androidKt.LocalView), (Density) gapComposer.consume(CompositionLocalsKt.LocalDensity), function0, gapComposer, (i2 << 6) & 896);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new BoxKt$$ExternalSyntheticLambda0(function0, i, b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void OutlinedButton(Function0 function0, Modifier modifier, boolean z, Shape shape, ButtonColors buttonColors, BorderStroke borderStroke, PaddingValues paddingValues, Function3 function3, Composer composer, int i, int i2) {
        int i3;
        int i4;
        boolean z2;
        Shape value;
        ButtonColors defaultOutlinedButtonColors$material3;
        BorderStroke borderStrokeM38BorderStrokecXLIe8U;
        int i5;
        PaddingValues paddingValues2;
        int i6;
        GapComposer gapComposer;
        Modifier modifier2;
        boolean z3;
        Shape shape2;
        ButtonColors buttonColors2;
        BorderStroke borderStroke2;
        PaddingValues paddingValues3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        Modifier modifier3;
        long jColor;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(399974542);
        if ((i & 6) == 0) {
            i3 = (gapComposer2.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                i3 |= gapComposer2.changed(modifier) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else {
                if ((i & 384) == 0) {
                    z2 = z;
                    i3 |= gapComposer2.changed(z2) ? 256 : 128;
                }
                if ((i & 3072) == 0) {
                    if ((i2 & 8) == 0) {
                        value = shape;
                        int i8 = gapComposer2.changed(value) ? 2048 : 1024;
                        i3 |= i8;
                    } else {
                        value = shape;
                    }
                    i3 |= i8;
                } else {
                    value = shape;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        defaultOutlinedButtonColors$material3 = buttonColors;
                        int i9 = gapComposer2.changed(defaultOutlinedButtonColors$material3) ? 16384 : 8192;
                        i3 |= i9;
                    } else {
                        defaultOutlinedButtonColors$material3 = buttonColors;
                    }
                    i3 |= i9;
                } else {
                    defaultOutlinedButtonColors$material3 = buttonColors;
                }
                int i10 = i3 | 196608;
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        borderStrokeM38BorderStrokecXLIe8U = borderStroke;
                        int i11 = gapComposer2.changed(borderStrokeM38BorderStrokecXLIe8U) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                        i10 |= i11;
                    } else {
                        borderStrokeM38BorderStrokecXLIe8U = borderStroke;
                    }
                    i10 |= i11;
                } else {
                    borderStrokeM38BorderStrokecXLIe8U = borderStroke;
                }
                i5 = i2 & 128;
                if (i5 == 0) {
                    if ((12582912 & i) == 0) {
                        paddingValues2 = paddingValues;
                        i10 |= gapComposer2.changed(paddingValues2) ? 8388608 : 4194304;
                    }
                    i6 = i10 | 100663296;
                    if ((805306368 & i) == 0) {
                        i6 |= gapComposer2.changedInstance(function3) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
                    }
                    if (gapComposer2.shouldExecute(i6 & 1, (306783379 & i6) == 306783378)) {
                        gapComposer = gapComposer2;
                        gapComposer.skipToGroupEnd();
                        modifier2 = modifier;
                        z3 = z2;
                        shape2 = value;
                        buttonColors2 = defaultOutlinedButtonColors$material3;
                        borderStroke2 = borderStrokeM38BorderStrokecXLIe8U;
                        paddingValues3 = paddingValues2;
                    } else {
                        gapComposer2.startDefaults();
                        if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                            Modifier modifier4 = i7 != 0 ? Modifier.Companion.$$INSTANCE : modifier;
                            if (i4 != 0) {
                                z2 = true;
                            }
                            if ((i2 & 8) != 0) {
                                PaddingValuesImpl paddingValuesImpl = ButtonDefaults.ContentPadding;
                                i6 &= -7169;
                                value = ShapesKt.getValue(6, gapComposer2);
                            }
                            if ((i2 & 16) != 0) {
                                PaddingValuesImpl paddingValuesImpl2 = ButtonDefaults.ContentPadding;
                                i6 &= -57345;
                                defaultOutlinedButtonColors$material3 = ButtonDefaults.getDefaultOutlinedButtonColors$material3(((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).colorScheme);
                            }
                            if ((i2 & 64) != 0) {
                                PaddingValuesImpl paddingValuesImpl3 = ButtonDefaults.ContentPadding;
                                if (z2) {
                                    gapComposer2.startReplaceGroup(-112362814);
                                    jColor = ColorSchemeKt.getValue(24, gapComposer2);
                                    gapComposer2.end(false);
                                } else {
                                    gapComposer2.startReplaceGroup(-112275208);
                                    long value2 = ColorSchemeKt.getValue(24, gapComposer2);
                                    jColor = ColorKt.Color(Color.m485getRedimpl(value2), Color.m484getGreenimpl(value2), Color.m482getBlueimpl(value2), 0.1f, Color.m483getColorSpaceimpl(value2));
                                    gapComposer2.end(false);
                                }
                                i6 &= -3670017;
                                borderStrokeM38BorderStrokecXLIe8U = ImageKt.m38BorderStrokecXLIe8U(jColor, 1.0f);
                            }
                            if (i5 != 0) {
                                paddingValues2 = ButtonDefaults.ContentPadding;
                            }
                            modifier3 = modifier4;
                        } else {
                            gapComposer2.skipToGroupEnd();
                            if ((i2 & 8) != 0) {
                                i6 &= -7169;
                            }
                            if ((i2 & 16) != 0) {
                                i6 &= -57345;
                            }
                            if ((i2 & 64) != 0) {
                                i6 &= -3670017;
                            }
                            modifier3 = modifier;
                        }
                        Shape shape3 = value;
                        ButtonColors buttonColors3 = defaultOutlinedButtonColors$material3;
                        BorderStroke borderStroke3 = borderStrokeM38BorderStrokecXLIe8U;
                        PaddingValues paddingValues4 = paddingValues2;
                        boolean z4 = z2;
                        gapComposer2.endDefaults();
                        gapComposer = gapComposer2;
                        Button(function0, modifier3, z4, shape3, buttonColors3, null, borderStroke3, paddingValues4, null, function3, gapComposer, i6 & 2147483646, 0);
                        modifier2 = modifier3;
                        z3 = z4;
                        shape2 = shape3;
                        buttonColors2 = buttonColors3;
                        borderStroke2 = borderStroke3;
                        paddingValues3 = paddingValues4;
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup == null) {
                        recomposeScopeImplEndRestartGroup.block = new ButtonKt$$ExternalSyntheticLambda2(function0, modifier2, z3, shape2, buttonColors2, borderStroke2, paddingValues3, function3, i, i2);
                        return;
                    }
                    return;
                }
                i10 |= 12582912;
                paddingValues2 = paddingValues;
                i6 = i10 | 100663296;
                if ((805306368 & i) == 0) {
                }
                if (gapComposer2.shouldExecute(i6 & 1, (306783379 & i6) == 306783378)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup == null) {
                }
            }
            z2 = z;
            if ((i & 3072) == 0) {
            }
            if ((i & 24576) == 0) {
            }
            int i102 = i3 | 196608;
            if ((1572864 & i) == 0) {
            }
            i5 = i2 & 128;
            if (i5 == 0) {
            }
            paddingValues2 = paddingValues;
            i6 = i102 | 100663296;
            if ((805306368 & i) == 0) {
            }
            if (gapComposer2.shouldExecute(i6 & 1, (306783379 & i6) == 306783378)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
            }
        }
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        z2 = z;
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        int i1022 = i3 | 196608;
        if ((1572864 & i) == 0) {
        }
        i5 = i2 & 128;
        if (i5 == 0) {
        }
        paddingValues2 = paddingValues;
        i6 = i1022 | 100663296;
        if ((805306368 & i) == 0) {
        }
        if (gapComposer2.shouldExecute(i6 & 1, (306783379 & i6) == 306783378)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void OutlinedCard(Modifier modifier, Shape shape, CardColors cardColors, CardElevation cardElevation, BorderStroke borderStroke, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i, int i2) {
        Shape value;
        int i3;
        CardColors cardColors2;
        CardElevation cardElevation2;
        BorderStroke borderStroke2;
        Shape shape2;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        CardColors cardColors3;
        BorderStroke borderStroke3;
        Shape shape3;
        int i4;
        CardElevation cardElevation3;
        CardColors cardColors4;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1945643296);
        if ((i2 & 2) == 0) {
            value = shape;
            int i5 = gapComposer.changed(value) ? 32 : 16;
            i3 = i | i5 | 9344;
            if (gapComposer.shouldExecute(i3 & 1, (74899 & i3) == 74898)) {
                gapComposer.skipToGroupEnd();
                cardColors2 = cardColors;
                cardElevation2 = cardElevation;
                borderStroke2 = borderStroke;
                shape2 = value;
            } else {
                gapComposer.startDefaults();
                if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                    if ((i2 & 2) != 0) {
                        value = ShapesKt.getValue(12, gapComposer);
                        i3 &= -113;
                    }
                    ColorScheme colorScheme = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme;
                    CardColors cardColors5 = colorScheme.defaultOutlinedCardColorsCached;
                    if (cardColors5 == null) {
                        long jM284fromToken_Htp75A = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 34);
                        long jM281contentColorFor4WTKRHQ = ColorSchemeKt.m281contentColorFor4WTKRHQ(colorScheme, ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 34));
                        long jM284fromToken_Htp75A2 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 34);
                        long jM281contentColorFor4WTKRHQ2 = ColorSchemeKt.m281contentColorFor4WTKRHQ(colorScheme, ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 34));
                        cardColors3 = new CardColors(jM284fromToken_Htp75A, jM281contentColorFor4WTKRHQ, jM284fromToken_Htp75A2, ColorKt.Color(Color.m485getRedimpl(jM281contentColorFor4WTKRHQ2), Color.m484getGreenimpl(jM281contentColorFor4WTKRHQ2), Color.m482getBlueimpl(jM281contentColorFor4WTKRHQ2), 0.38f, Color.m483getColorSpaceimpl(jM281contentColorFor4WTKRHQ2)));
                        colorScheme.defaultOutlinedCardColorsCached = cardColors3;
                    } else {
                        cardColors3 = cardColors5;
                    }
                    CardElevation cardElevation4 = new CardElevation(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 6.0f);
                    gapComposer.startReplaceGroup(2106917102);
                    long value2 = ColorSchemeKt.getValue(24, gapComposer);
                    gapComposer.end(false);
                    boolean zChanged = gapComposer.changed(value2);
                    Object objRememberedValue = gapComposer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                        objRememberedValue = ImageKt.m38BorderStrokecXLIe8U(value2, 1.0f);
                        gapComposer.updateRememberedValue(objRememberedValue);
                    }
                    borderStroke3 = (BorderStroke) objRememberedValue;
                    int i6 = i3 & (-65409);
                    shape3 = value;
                    i4 = i6;
                    cardElevation3 = cardElevation4;
                    cardColors4 = cardColors3;
                } else {
                    gapComposer.skipToGroupEnd();
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                    }
                    int i7 = i3 & (-65409);
                    shape3 = value;
                    i4 = i7;
                    cardColors4 = cardColors;
                    cardElevation3 = cardElevation;
                    borderStroke3 = borderStroke;
                }
                gapComposer.endDefaults();
                Card(modifier, shape3, cardColors4, cardElevation3, borderStroke3, composableLambdaImpl, gapComposer, i4 & 524286, 0);
                shape2 = shape3;
                cardColors2 = cardColors4;
                cardElevation2 = cardElevation3;
                borderStroke2 = borderStroke3;
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                recomposeScopeImplEndRestartGroup.block = new CardKt$$ExternalSyntheticLambda0(modifier, shape2, cardColors2, cardElevation2, borderStroke2, composableLambdaImpl, i, i2);
                return;
            }
            return;
        }
        value = shape;
        i3 = i | i5 | 9344;
        if (gapComposer.shouldExecute(i3 & 1, (74899 & i3) == 74898)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }

    public static final void OutlinedIconButton(Function0 function0, Modifier modifier, boolean z, Shape shape, IconButtonColors iconButtonColors, BorderStroke borderStroke, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i) {
        Modifier modifier2;
        boolean z2;
        Shape shape2;
        IconButtonColors iconButtonColors2;
        BorderStroke borderStroke2;
        float f;
        IconButtonColors iconButtonColors3;
        ProvidableCompositionLocal providableCompositionLocal;
        int i2;
        BorderStroke borderStroke3;
        IconButtonColors iconButtonColors4;
        Shape shape3;
        Modifier modifier3;
        boolean z3;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1481353380);
        int i3 = i | (gapComposer.changedInstance(function0) ? 4 : 2) | 1648048;
        if (gapComposer.shouldExecute(i3 & 1, (4793491 & i3) != 4793490)) {
            gapComposer.startDefaults();
            if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                Shape value = ShapesKt.getValue(6, gapComposer);
                gapComposer.startReplaceGroup(1591384183);
                ProvidableCompositionLocal providableCompositionLocal2 = ContentColorKt.LocalContentColor;
                long j = ((Color) gapComposer.consume(providableCompositionLocal2)).value;
                ColorScheme colorScheme = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme;
                IconButtonColors iconButtonColors5 = colorScheme.defaultOutlinedIconButtonColorsCached;
                if (iconButtonColors5 == null) {
                    iconButtonColors3 = new IconButtonColors(0L, j, 0L, ColorKt.Color(Color.m485getRedimpl(j), Color.m484getGreenimpl(j), Color.m482getBlueimpl(j), 0.38f, Color.m483getColorSpaceimpl(j)));
                    colorScheme.defaultOutlinedIconButtonColorsCached = iconButtonColors3;
                    f = 0.38f;
                } else {
                    f = 0.38f;
                    iconButtonColors3 = iconButtonColors5;
                }
                if (ULong.m1869equalsimpl0(iconButtonColors3.contentColor, j)) {
                    gapComposer.end(false);
                    providableCompositionLocal = providableCompositionLocal2;
                } else {
                    IconButtonColors iconButtonColorsM289copyjRlVdoo = iconButtonColors3.m289copyjRlVdoo(iconButtonColors3.containerColor, j, iconButtonColors3.disabledContainerColor, ColorKt.Color(Color.m485getRedimpl(j), Color.m484getGreenimpl(j), Color.m482getBlueimpl(j), f, Color.m483getColorSpaceimpl(j)));
                    gapComposer.end(false);
                    providableCompositionLocal = providableCompositionLocal2;
                    iconButtonColors3 = iconButtonColorsM289copyjRlVdoo;
                }
                long j2 = ((Color) gapComposer.consume(providableCompositionLocal)).value;
                boolean zChanged = gapComposer.changed(j2);
                Object objRememberedValue = gapComposer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.Companion.Empty) {
                    objRememberedValue = ImageKt.m38BorderStrokecXLIe8U(j2, 1.0f);
                    gapComposer.updateRememberedValue(objRememberedValue);
                }
                i2 = i3 & (-523265);
                borderStroke3 = (BorderStroke) objRememberedValue;
                iconButtonColors4 = iconButtonColors3;
                shape3 = value;
                modifier3 = Modifier.Companion.$$INSTANCE;
                z3 = true;
            } else {
                gapComposer.skipToGroupEnd();
                i2 = i3 & (-523265);
                modifier3 = modifier;
                z3 = z;
                shape3 = shape;
                iconButtonColors4 = iconButtonColors;
                borderStroke3 = borderStroke;
            }
            gapComposer.endDefaults();
            SurfaceIconButton(function0, modifier3, z3, shape3, iconButtonColors4, borderStroke3, composableLambdaImpl, gapComposer, i2 & 33554430);
            modifier2 = modifier3;
            z2 = z3;
            shape2 = shape3;
            iconButtonColors2 = iconButtonColors4;
            borderStroke2 = borderStroke3;
        } else {
            gapComposer.skipToGroupEnd();
            modifier2 = modifier;
            z2 = z;
            shape2 = shape;
            iconButtonColors2 = iconButtonColors;
            borderStroke2 = borderStroke;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new IconButtonKt$$ExternalSyntheticLambda1(function0, modifier2, z2, shape2, iconButtonColors2, borderStroke2, composableLambdaImpl, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* renamed from: SmallFloatingActionButton-X-z6DiA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m265SmallFloatingActionButtonXz6DiA(Function0 function0, Modifier modifier, Shape shape, long j, long j2, FloatingActionButtonElevation floatingActionButtonElevation, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i, int i2) {
        Shape value;
        long value2;
        long jM282contentColorForek8zF_U;
        FloatingActionButtonElevation floatingActionButtonElevation2;
        int i3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(26608441);
        int i4 = i | (gapComposer.changedInstance(function0) ? 4 : 2);
        if ((i & 48) == 0) {
            i4 |= gapComposer.changed(modifier) ? 32 : 16;
        }
        if ((i2 & 4) == 0) {
            value = shape;
            int i5 = gapComposer.changed(value) ? 256 : 128;
            int i6 = i4 | i5;
            if ((i2 & 8) != 0) {
                value2 = j;
                int i7 = gapComposer.changed(value2) ? 2048 : 1024;
                int i8 = i6 | i7;
                if ((i2 & 16) == 0) {
                    jM282contentColorForek8zF_U = j2;
                    int i9 = gapComposer.changed(jM282contentColorForek8zF_U) ? 16384 : 8192;
                    int i10 = i8 | i9;
                    if ((i2 & 32) != 0) {
                        floatingActionButtonElevation2 = floatingActionButtonElevation;
                        int i11 = gapComposer.changed(floatingActionButtonElevation2) ? 131072 : 65536;
                        i3 = i10 | i11 | 1572864;
                        if (gapComposer.shouldExecute(i3 & 1, (4793491 & i3) != 4793490)) {
                            gapComposer.startDefaults();
                            if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                                if ((i2 & 4) != 0) {
                                    value = ShapesKt.getValue(12, gapComposer);
                                    i3 &= -897;
                                }
                                if ((i2 & 8) != 0) {
                                    value2 = ColorSchemeKt.getValue(26, gapComposer);
                                    i3 &= -7169;
                                }
                                if ((i2 & 16) != 0) {
                                    jM282contentColorForek8zF_U = ColorSchemeKt.m282contentColorForek8zF_U(value2, gapComposer);
                                    i3 &= -57345;
                                }
                                if ((i2 & 32) != 0) {
                                    floatingActionButtonElevation2 = new FloatingActionButtonElevation(6.0f, 6.0f, 6.0f, 8.0f);
                                    i3 &= -458753;
                                }
                                Shape shape2 = value;
                                int i12 = i3;
                                FloatingActionButtonElevation floatingActionButtonElevation3 = floatingActionButtonElevation2;
                                long j3 = jM282contentColorForek8zF_U;
                                long j4 = value2;
                                gapComposer.endDefaults();
                                m259FloatingActionButtonXz6DiA(function0, SizeKt.m154sizeInqDBjuR0$default(modifier, 40.0f, 40.0f, CropImageView.DEFAULT_ASPECT_RATIO, 12), shape2, j4, j3, floatingActionButtonElevation3, composableLambdaImpl, gapComposer, i12 & 33554318, 0);
                                value = shape2;
                                value2 = j4;
                                jM282contentColorForek8zF_U = j3;
                                floatingActionButtonElevation2 = floatingActionButtonElevation3;
                            } else {
                                gapComposer.skipToGroupEnd();
                                if ((i2 & 4) != 0) {
                                    i3 &= -897;
                                }
                                if ((i2 & 8) != 0) {
                                    i3 &= -7169;
                                }
                                if ((i2 & 16) != 0) {
                                    i3 &= -57345;
                                }
                                if ((i2 & 32) != 0) {
                                    i3 &= -458753;
                                }
                                Shape shape22 = value;
                                int i122 = i3;
                                FloatingActionButtonElevation floatingActionButtonElevation32 = floatingActionButtonElevation2;
                                long j32 = jM282contentColorForek8zF_U;
                                long j42 = value2;
                                gapComposer.endDefaults();
                                m259FloatingActionButtonXz6DiA(function0, SizeKt.m154sizeInqDBjuR0$default(modifier, 40.0f, 40.0f, CropImageView.DEFAULT_ASPECT_RATIO, 12), shape22, j42, j32, floatingActionButtonElevation32, composableLambdaImpl, gapComposer, i122 & 33554318, 0);
                                value = shape22;
                                value2 = j42;
                                jM282contentColorForek8zF_U = j32;
                                floatingActionButtonElevation2 = floatingActionButtonElevation32;
                            }
                        } else {
                            gapComposer.skipToGroupEnd();
                        }
                        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                        if (recomposeScopeImplEndRestartGroup != null) {
                            recomposeScopeImplEndRestartGroup.block = new FloatingActionButtonKt$$ExternalSyntheticLambda0(function0, modifier, value, value2, jM282contentColorForek8zF_U, floatingActionButtonElevation2, composableLambdaImpl, i, i2, (byte) 0);
                            return;
                        }
                        return;
                    }
                    floatingActionButtonElevation2 = floatingActionButtonElevation;
                    i3 = i10 | i11 | 1572864;
                    if (gapComposer.shouldExecute(i3 & 1, (4793491 & i3) != 4793490)) {
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup != null) {
                    }
                } else {
                    jM282contentColorForek8zF_U = j2;
                }
                int i102 = i8 | i9;
                if ((i2 & 32) != 0) {
                }
                i3 = i102 | i11 | 1572864;
                if (gapComposer.shouldExecute(i3 & 1, (4793491 & i3) != 4793490)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                }
            } else {
                value2 = j;
            }
            int i82 = i6 | i7;
            if ((i2 & 16) == 0) {
            }
            int i1022 = i82 | i9;
            if ((i2 & 32) != 0) {
            }
            i3 = i1022 | i11 | 1572864;
            if (gapComposer.shouldExecute(i3 & 1, (4793491 & i3) != 4793490)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        } else {
            value = shape;
        }
        int i62 = i4 | i5;
        if ((i2 & 8) != 0) {
        }
        int i822 = i62 | i7;
        if ((i2 & 16) == 0) {
        }
        int i10222 = i822 | i9;
        if ((i2 & 32) != 0) {
        }
        i3 = i10222 | i11 | 1572864;
        if (gapComposer.shouldExecute(i3 & 1, (4793491 & i3) != 4793490)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }

    public static final void SoftKeyboardListener(View view, Density density, Function0 function0, Composer composer, int i) {
        int i2;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1319522472);
        if ((i & 6) == 0) {
            i2 = (gapComposer.changedInstance(view) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer.changed(density) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gapComposer.changedInstance(function0) ? 256 : 128;
        }
        if (gapComposer.shouldExecute(i2 & 1, (i2 & 147) != 146)) {
            boolean zChangedInstance = gapComposer.changedInstance(view) | ((i2 & 896) == 256);
            Object objRememberedValue = gapComposer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.Empty) {
                objRememberedValue = new ZIndexNode$$ExternalSyntheticLambda0((Object) view, (Object) function0, (byte) 10);
                gapComposer.updateRememberedValue(objRememberedValue);
            }
            Stack.DisposableEffect(view, density, (Function1) objRememberedValue, gapComposer);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new TimePickerKt$$ExternalSyntheticLambda0((byte) 8, i, (Object) view, (Object) density, (Object) function0);
        }
    }

    public static final void SurfaceIconButton(Function0 function0, Modifier modifier, boolean z, Shape shape, IconButtonColors iconButtonColors, BorderStroke borderStroke, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i) {
        Function0 function02;
        int i2;
        GapComposer gapComposer;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-171935091);
        if ((i & 6) == 0) {
            function02 = function0;
            i2 = (gapComposer2.changedInstance(function02) ? 4 : 2) | i;
        } else {
            function02 = function0;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer2.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gapComposer2.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gapComposer2.changed(shape) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= gapComposer2.changed(iconButtonColors) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= gapComposer2.changed(borderStroke) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= gapComposer2.changed((Object) null) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= gapComposer2.changedInstance(composableLambdaImpl) ? 8388608 : 4194304;
        }
        if (gapComposer2.shouldExecute(i2 & 1, (4793491 & i2) != 4793490)) {
            Object objRememberedValue = gapComposer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.Empty) {
                objRememberedValue = new ChipKt$$ExternalSyntheticLambda3((byte) 24);
                gapComposer2.updateRememberedValue(objRememberedValue);
            }
            int i3 = i2 & 8078;
            int i4 = i2 << 9;
            gapComposer = gapComposer2;
            SurfaceKt.m339Surfaceo_FOJdg(function02, SemanticsModifierKt.semantics(modifier, false, (Function1) objRememberedValue), z, shape, z ? iconButtonColors.containerColor : iconButtonColors.disabledContainerColor, z ? iconButtonColors.contentColor : iconButtonColors.disabledContentColor, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, borderStroke, null, Expect_jvmKt.rememberComposableLambda(669231714, new CardKt$$ExternalSyntheticLambda1(composableLambdaImpl, (byte) 5), gapComposer2), gapComposer, i3 | (i4 & 234881024) | (i4 & 1879048192), 192);
        } else {
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new IconButtonKt$$ExternalSyntheticLambda4(function0, modifier, z, shape, iconButtonColors, borderStroke, composableLambdaImpl, i);
        }
    }

    public static final void Switch(final boolean z, final Function1 function1, final Modifier modifier, final Function2 function2, final boolean z2, final SwitchColors switchColors, Composer composer, final int i) {
        int i2;
        Modifier modifier2;
        Function2 function22;
        long j;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-263339167);
        if ((i & 6) == 0) {
            i2 = (gapComposer.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            modifier2 = modifier;
            i2 |= gapComposer.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        if ((i & 3072) == 0) {
            function22 = function2;
            i2 |= gapComposer.changedInstance(function22) ? 2048 : 1024;
        } else {
            function22 = function2;
        }
        if ((i & 24576) == 0) {
            i2 |= gapComposer.changed(z2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= gapComposer.changed(switchColors) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= gapComposer.changed((Object) null) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if (gapComposer.shouldExecute(i2 & 1, (599187 & i2) != 599186)) {
            gapComposer.startDefaults();
            if ((i & 1) != 0 && !gapComposer.getDefaultsInvalid()) {
                gapComposer.skipToGroupEnd();
            }
            gapComposer.endDefaults();
            Shape value = ShapesKt.getValue(6, gapComposer);
            Shape value2 = ShapesKt.getValue(6, gapComposer);
            long j2 = z2 ? z ? switchColors.checkedThumbColor : switchColors.uncheckedThumbColor : z ? switchColors.disabledCheckedThumbColor : switchColors.disabledUncheckedThumbColor;
            long j3 = z2 ? z ? switchColors.checkedIconColor : switchColors.uncheckedIconColor : z ? switchColors.disabledCheckedIconColor : switchColors.disabledUncheckedIconColor;
            long j4 = z2 ? z ? switchColors.checkedTrackColor : switchColors.uncheckedTrackColor : z ? switchColors.disabledCheckedTrackColor : switchColors.disabledUncheckedTrackColor;
            long j5 = 0;
            if (z2) {
                if (!z) {
                    j = switchColors.uncheckedBorderColor;
                    j5 = j;
                }
                m266SwitchImplgcAW8lQ(modifier2, function1, z, z2, function22, value, value2, j2, j3, j4, j5, gapComposer, ((i2 >> 6) & 14) | (i2 & 112) | ((i2 << 6) & 896) | ((i2 >> 3) & 7168) | ((i2 << 3) & 57344), (i2 >> 15) & 112);
            } else {
                if (!z) {
                    j = switchColors.disabledUncheckedBorderColor;
                    j5 = j;
                }
                m266SwitchImplgcAW8lQ(modifier2, function1, z, z2, function22, value, value2, j2, j3, j4, j5, gapComposer, ((i2 >> 6) & 14) | (i2 & 112) | ((i2 << 6) & 896) | ((i2 >> 3) & 7168) | ((i2 << 3) & 57344), (i2 >> 15) & 112);
            }
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.SwitchKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    CardKt.Switch(z, function1, modifier, function2, z2, switchColors, (Composer) obj, Stack.updateChangedFlags(i | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* renamed from: SwitchImpl-gcAW8lQ, reason: not valid java name */
    public static final void m266SwitchImplgcAW8lQ(final Modifier modifier, final Function1 function1, final boolean z, final boolean z2, Function2 function2, final Shape shape, final Shape shape2, long j, long j2, long j3, final long j4, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        final Function2 function22;
        GapComposer gapComposer;
        long j5;
        long j6;
        long j7;
        Modifier.Companion companion;
        boolean z3;
        boolean z4;
        MutableInteractionSourceImpl mutableInteractionSourceImpl;
        Modifier modifierM182toggleableO2vRcR0;
        long j8 = j;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(366684679);
        if ((i & 6) == 0) {
            i3 = (gapComposer2.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gapComposer2.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gapComposer2.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= gapComposer2.changed(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= gapComposer2.changedInstance(function2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= gapComposer2.changed(shape) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= gapComposer2.changed(shape2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= gapComposer2.changed(j8) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= gapComposer2.changed(j2) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i3 |= gapComposer2.changed(j3) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
        }
        int i5 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | (gapComposer2.changed(j4) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= gapComposer2.changed((Object) null) ? 32 : 16;
        }
        if (gapComposer2.shouldExecute(i5 & 1, ((i5 & 306783379) == 306783378 && (i4 & 19) == 18) ? false : true)) {
            gapComposer2.startReplaceGroup(1801881012);
            Object objRememberedValue = gapComposer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.Empty) {
                objRememberedValue = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer2);
            }
            MutableInteractionSourceImpl mutableInteractionSourceImpl2 = (MutableInteractionSourceImpl) objRememberedValue;
            gapComposer2.end(false);
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            if (function1 != null) {
                HorizontalAlignmentLine horizontalAlignmentLine = InteractiveComponentSizeKt.MinimumInteractiveTopAlignmentLine;
                mutableInteractionSourceImpl = mutableInteractionSourceImpl2;
                j6 = j3;
                j7 = j4;
                companion = companion2;
                z3 = false;
                gapComposer = gapComposer2;
                z4 = z;
                modifierM182toggleableO2vRcR0 = SelectableKt.m182toggleableO2vRcR0(MinimumInteractiveModifier.INSTANCE, z4, mutableInteractionSourceImpl, null, z2, new Role(2), function1);
            } else {
                j6 = j3;
                j7 = j4;
                companion = companion2;
                z3 = false;
                gapComposer = gapComposer2;
                z4 = z;
                mutableInteractionSourceImpl = mutableInteractionSourceImpl2;
                modifierM182toggleableO2vRcR0 = companion;
            }
            ((RippleThemeConfiguration) gapComposer.consume(RippleKt.LocalRippleThemeConfiguration)).getClass();
            Modifier modifierThen = modifier.then(modifierM182toggleableO2vRcR0);
            BiasAlignment biasAlignment = Alignment.Companion.Center;
            Modifier modifierThen2 = ImageKt.m39backgroundbw27NRU(ImageKt.m42borderxT4_qwU(SizeKt.m149requiredSizeVpY3zN4(SizeKt.wrapContentSize$default(modifierThen)), 2.0f, j7, shape2), j6, shape2).then(companion);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, z3);
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierThen2);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            boolean z5 = gapComposer.inserting;
            TextKt$$ExternalSyntheticLambda3 textKt$$ExternalSyntheticLambda3 = LayoutNode.Constructor;
            if (z5) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer.useNode();
            }
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda0 = ComposeUiNode.Companion.SetMeasurePolicy;
            Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda0);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda02 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope, updater$$ExternalSyntheticLambda02);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda03 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Stack.m390setimpl(gapComposer, numValueOf, updater$$ExternalSyntheticLambda03);
            Stack.m389reconcileimpl(gapComposer);
            Updater$$ExternalSyntheticLambda0 updater$$ExternalSyntheticLambda04 = ComposeUiNode.Companion.SetModifier;
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier, updater$$ExternalSyntheticLambda04);
            j8 = j;
            Modifier modifierM39backgroundbw27NRU = ImageKt.m39backgroundbw27NRU(IndicationKt.indication(BoxScopeInstance.INSTANCE.align(companion, Alignment.Companion.CenterStart).then(new ThumbElement(mutableInteractionSourceImpl, z4, m272valueyDoVZcs(1, gapComposer))), mutableInteractionSourceImpl, RippleKt.m313rippleOu1YvPQ$default(false, 20.0f, 0L, null, 220)), j8, shape);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, modifierM39backgroundbw27NRU);
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(textKt$$ExternalSyntheticLambda3);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy2, updater$$ExternalSyntheticLambda0);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
            if (function2 != null) {
                gapComposer.startReplaceGroup(317113342);
                j5 = j2;
                function22 = function2;
                Stack.CompositionLocalProvider(Fragment$5$$ExternalSyntheticOutline0.m(j5, ContentColorKt.LocalContentColor), function22, gapComposer, ((i5 >> 9) & 112) | 8);
                gapComposer.end(false);
            } else {
                function22 = function2;
                j5 = j2;
                gapComposer.startReplaceGroup(317283439);
                gapComposer.end(false);
            }
            gapComposer.end(true);
            gapComposer.end(true);
        } else {
            function22 = function2;
            gapComposer = gapComposer2;
            j5 = j2;
            j6 = j3;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            final long j9 = j8;
            final long j10 = j6;
            final long j11 = j5;
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.SwitchKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iUpdateChangedFlags = Stack.updateChangedFlags(i | 1);
                    int iUpdateChangedFlags2 = Stack.updateChangedFlags(i2);
                    CardKt.m266SwitchImplgcAW8lQ(modifier, function1, z, z2, function22, shape, shape2, j9, j11, j10, j4, (Composer) obj, iUpdateChangedFlags, iUpdateChangedFlags2);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TextButton(final Function0 function0, Modifier modifier, boolean z, Shape shape, ButtonColors buttonColors, PaddingValues paddingValues, final Function3 function3, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        boolean z2;
        int i5;
        ButtonColors buttonColors2;
        int i6;
        final Shape shape2;
        final PaddingValues paddingValues2;
        final Modifier modifier3;
        final boolean z3;
        final ButtonColors buttonColors3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        Modifier modifier4;
        int i7;
        ButtonColors defaultTextButtonColors$material3;
        PaddingValues paddingValues3;
        ButtonColors buttonColors4;
        Shape shape3;
        boolean z4;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1061374109);
        if ((i & 6) == 0) {
            i3 = i | (gapComposer.changedInstance(function0) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= gapComposer.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 == 0) {
                i5 = i3 | 384;
                z2 = z;
            } else {
                z2 = z;
                i5 = i3 | (gapComposer.changed(z2) ? 256 : 128);
            }
            int i9 = i5 | 1024;
            if ((i2 & 16) != 0) {
                buttonColors2 = buttonColors;
                int i10 = gapComposer.changed(buttonColors2) ? 16384 : 8192;
                i6 = i9 | i10 | 115015680;
                if (gapComposer.shouldExecute(i6 & 1, (306783379 & i6) != 306783378)) {
                    gapComposer.startDefaults();
                    if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                        modifier4 = i8 != 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                        boolean z5 = i4 == 0 ? z2 : true;
                        PaddingValuesImpl paddingValuesImpl = ButtonDefaults.ContentPadding;
                        Shape value = ShapesKt.getValue(6, gapComposer);
                        int i11 = i6 & (-7169);
                        if ((i2 & 16) != 0) {
                            PaddingValuesImpl paddingValuesImpl2 = ButtonDefaults.ContentPadding;
                            defaultTextButtonColors$material3 = ButtonDefaults.getDefaultTextButtonColors$material3(((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme);
                            i7 = i6 & (-64513);
                        } else {
                            i7 = i11;
                            defaultTextButtonColors$material3 = buttonColors2;
                        }
                        paddingValues3 = ButtonDefaults.TextButtonContentPadding;
                        buttonColors4 = defaultTextButtonColors$material3;
                        shape3 = value;
                        z4 = z5;
                    } else {
                        gapComposer.skipToGroupEnd();
                        int i12 = i6 & (-7169);
                        if ((i2 & 16) != 0) {
                            i12 = i6 & (-64513);
                        }
                        shape3 = shape;
                        paddingValues3 = paddingValues;
                        i7 = i12;
                        modifier4 = modifier2;
                        z4 = z2;
                        buttonColors4 = buttonColors2;
                    }
                    gapComposer.endDefaults();
                    Button(function0, modifier4, z4, shape3, buttonColors4, null, null, paddingValues3, null, function3, gapComposer, i7 & 2147483646, 0);
                    modifier3 = modifier4;
                    z3 = z4;
                    shape2 = shape3;
                    buttonColors3 = buttonColors4;
                    paddingValues2 = paddingValues3;
                } else {
                    gapComposer.skipToGroupEnd();
                    shape2 = shape;
                    paddingValues2 = paddingValues;
                    modifier3 = modifier2;
                    z3 = z2;
                    buttonColors3 = buttonColors2;
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                    recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.ButtonKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            CardKt.TextButton(function0, modifier3, z3, shape2, buttonColors3, paddingValues2, function3, (Composer) obj, Stack.updateChangedFlags(i | 1), i2);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            buttonColors2 = buttonColors;
            i6 = i9 | i10 | 115015680;
            if (gapComposer.shouldExecute(i6 & 1, (306783379 & i6) != 306783378)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        int i92 = i5 | 1024;
        if ((i2 & 16) != 0) {
        }
        i6 = i92 | i10 | 115015680;
        if (gapComposer.shouldExecute(i6 & 1, (306783379 & i6) != 306783378)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }

    public static final void TriStateCheckbox(int i, CheckboxColors checkboxColors, Composer composer, Modifier modifier, ToggleableState toggleableState, Function0 function0, boolean z) {
        CheckboxColors checkboxColors2;
        int i2;
        boolean z2;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1608358065);
        int i3 = (gapComposer.changed(toggleableState.ordinal()) ? 4 : 2) | i | (gapComposer.changedInstance(function0) ? 32 : 16) | 208256;
        if (gapComposer.shouldExecute(i3 & 1, (74899 & i3) != 74898)) {
            gapComposer.startDefaults();
            if ((i & 1) == 0 || gapComposer.getDefaultsInvalid()) {
                checkboxColors = colors(gapComposer);
                i2 = i3 & (-57345);
                modifier = Modifier.Companion.$$INSTANCE;
                z2 = true;
            } else {
                gapComposer.skipToGroupEnd();
                i2 = i3 & (-57345);
                z2 = z;
            }
            CheckboxColors checkboxColors3 = checkboxColors;
            Modifier modifier2 = modifier;
            gapComposer.endDefaults();
            CheckboxImpl(((i2 << 6) & 896) | 221238 | ((i2 << 15) & 3670016) | 12582912, checkboxColors3, gapComposer, modifier2, toggleableState, function0, z2);
            checkboxColors2 = checkboxColors3;
            modifier = modifier2;
            z = z2;
        } else {
            gapComposer.skipToGroupEnd();
            checkboxColors2 = checkboxColors;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new MenuKt$$ExternalSyntheticLambda0(i, checkboxColors2, modifier, toggleableState, function0, z);
        }
    }

    public static final float calculateSheetPredictiveBackScaleX(ReusableGraphicsLayerScope reusableGraphicsLayerScope, float f) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (reusableGraphicsLayerScope.size >> 32));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == CropImageView.DEFAULT_ASPECT_RATIO) {
            return 1.0f;
        }
        return 1.0f - (LifecyclesKt.lerp(CropImageView.DEFAULT_ASPECT_RATIO, Math.min(reusableGraphicsLayerScope.graphicsDensity.getDensity() * 48.0f, fIntBitsToFloat), f) / fIntBitsToFloat);
    }

    public static final float calculateSheetPredictiveBackScaleY(ReusableGraphicsLayerScope reusableGraphicsLayerScope, float f) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (reusableGraphicsLayerScope.size & 4294967295L));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == CropImageView.DEFAULT_ASPECT_RATIO) {
            return 1.0f;
        }
        return 1.0f - (LifecyclesKt.lerp(CropImageView.DEFAULT_ASPECT_RATIO, Math.min(reusableGraphicsLayerScope.graphicsDensity.getDensity() * 24.0f, fIntBitsToFloat), f) / fIntBitsToFloat);
    }

    /* renamed from: cardColors-ro_MJ88, reason: not valid java name */
    public static CardColors m267cardColorsro_MJ88(long j, long j2, Composer composer, int i) {
        long j3 = j;
        long jM282contentColorForek8zF_U = (i & 2) != 0 ? ColorSchemeKt.m282contentColorForek8zF_U(j3, composer) : j2;
        long jColor = ColorKt.Color(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, ColorSpaces.Unspecified);
        long jColor2 = ColorKt.Color(Color.m485getRedimpl(jM282contentColorForek8zF_U), Color.m484getGreenimpl(jM282contentColorForek8zF_U), Color.m482getBlueimpl(jM282contentColorForek8zF_U), 0.38f, Color.m483getColorSpaceimpl(jM282contentColorForek8zF_U));
        CardColors defaultCardColors$material3 = getDefaultCardColors$material3(((MaterialTheme$Values) ((GapComposer) composer).consume(MaterialThemeKt._localMaterialTheme)).colorScheme);
        if (j3 == 16) {
            j3 = defaultCardColors$material3.containerColor;
        }
        long j4 = j3;
        if (jM282contentColorForek8zF_U == 16) {
            jM282contentColorForek8zF_U = defaultCardColors$material3.contentColor;
        }
        long j5 = jM282contentColorForek8zF_U;
        if (jColor == 16) {
            jColor = defaultCardColors$material3.disabledContainerColor;
        }
        long j6 = jColor;
        if (jColor2 == 16) {
            jColor2 = defaultCardColors$material3.disabledContentColor;
        }
        return new CardColors(j4, j5, j6, jColor2);
    }

    /* renamed from: cardElevation-aqJV_2Y, reason: not valid java name */
    public static CardElevation m268cardElevationaqJV_2Y(float f) {
        return new CardElevation(f, 1.0f, 6.0f);
    }

    public static CheckboxColors colors(Composer composer) {
        ColorScheme colorScheme = ((MaterialTheme$Values) ((GapComposer) composer).consume(MaterialThemeKt._localMaterialTheme)).colorScheme;
        CheckboxColors checkboxColors = colorScheme.defaultCheckboxColorsCached;
        if (checkboxColors != null) {
            return checkboxColors;
        }
        int i = CheckboxTokens.$r8$clinit;
        long jM284fromToken_Htp75A = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 9);
        long jM284fromToken_Htp75A2 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 34);
        long jM284fromToken_Htp75A3 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 25);
        long jM284fromToken_Htp75A4 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 17);
        long jColor = ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A4), Color.m484getGreenimpl(jM284fromToken_Htp75A4), Color.m482getBlueimpl(jM284fromToken_Htp75A4), 0.38f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A4));
        long jM284fromToken_Htp75A5 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 17);
        long jColor2 = ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A5), Color.m484getGreenimpl(jM284fromToken_Htp75A5), Color.m482getBlueimpl(jM284fromToken_Htp75A5), 0.38f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A5));
        long jM284fromToken_Htp75A6 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 25);
        long jM284fromToken_Htp75A7 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 18);
        long jM284fromToken_Htp75A8 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 17);
        long jColor3 = ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A8), Color.m484getGreenimpl(jM284fromToken_Htp75A8), Color.m482getBlueimpl(jM284fromToken_Htp75A8), 0.38f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A8));
        long jM284fromToken_Htp75A9 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 17);
        long jColor4 = ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A9), Color.m484getGreenimpl(jM284fromToken_Htp75A9), Color.m482getBlueimpl(jM284fromToken_Htp75A9), 0.38f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A9));
        long jM284fromToken_Htp75A10 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 17);
        CheckboxColors checkboxColors2 = new CheckboxColors(jM284fromToken_Htp75A, jM284fromToken_Htp75A3, jColor, jColor2, jM284fromToken_Htp75A6, jM284fromToken_Htp75A7, jColor3, jColor4, ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A10), Color.m484getGreenimpl(jM284fromToken_Htp75A10), Color.m482getBlueimpl(jM284fromToken_Htp75A10), 0.38f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A10)), jM284fromToken_Htp75A2);
        colorScheme.defaultCheckboxColorsCached = checkboxColors2;
        return checkboxColors2;
    }

    public static final void drawStopIndicator_EgI2THU$drawIndicator(DrawScope drawScope, int i, long j, float f, float f2) {
        if (i == 1) {
            float f3 = f / 2.0f;
            float fIntBitsToFloat = (Float.intBitsToFloat((int) (drawScope.mo556getSizeNHjbRc() >> 32)) - f3) - f2;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (drawScope.mo556getSizeNHjbRc() & 4294967295L)) / 2.0f;
            DrawScope.m543drawCircleVaOC9Bg$default(drawScope, j, f3, (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (4294967295L & Float.floatToRawIntBits(fIntBitsToFloat2)), null, 0, 120);
            return;
        }
        float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (drawScope.mo556getSizeNHjbRc() >> 32)) - f) - f2;
        float fIntBitsToFloat4 = (Float.intBitsToFloat((int) (drawScope.mo556getSizeNHjbRc() & 4294967295L)) - f) / 2.0f;
        DrawScope.m550drawRectnJ9OG0$default(drawScope, j, (Float.floatToRawIntBits(fIntBitsToFloat3) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat4) & 4294967295L), (Float.floatToRawIntBits(f) << 32) | (4294967295L & Float.floatToRawIntBits(f)), CropImageView.DEFAULT_ASPECT_RATIO, 0, 120);
    }

    public static final TonalPalette dynamicTonalPalette(Context context) throws Throwable {
        TypedArray typedArray;
        long jM271setLuminanceDxMtmZc;
        Resources.Theme theme = context.getTheme();
        if (theme == null) {
            theme = context.getResources().newTheme();
        }
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(R.style.mc3_palette, R$styleable.mc3_palette);
        try {
            long color = typedArrayObtainStyledAttributes.getColor(28, 0) << 32;
            typedArrayObtainStyledAttributes.getColor(38, 0);
            typedArrayObtainStyledAttributes.getColor(37, 0);
            long color2 = typedArrayObtainStyledAttributes.getColor(36, 0) << 32;
            long color3 = typedArrayObtainStyledAttributes.getColor(35, 0) << 32;
            typedArrayObtainStyledAttributes.getColor(34, 0);
            typedArrayObtainStyledAttributes.getColor(33, 0);
            typedArrayObtainStyledAttributes.getColor(32, 0);
            long color4 = typedArrayObtainStyledAttributes.getColor(31, 0) << 32;
            long color5 = typedArrayObtainStyledAttributes.getColor(30, 0) << 32;
            long color6 = typedArrayObtainStyledAttributes.getColor(29, 0) << 32;
            long color7 = typedArrayObtainStyledAttributes.getColor(27, 0) << 32;
            typedArrayObtainStyledAttributes.getColor(26, 0);
            long color8 = typedArrayObtainStyledAttributes.getColor(41, 0) << 32;
            typedArrayObtainStyledAttributes.getColor(51, 0);
            typedArrayObtainStyledAttributes.getColor(50, 0);
            long color9 = typedArrayObtainStyledAttributes.getColor(49, 0) << 32;
            long color10 = typedArrayObtainStyledAttributes.getColor(48, 0) << 32;
            typedArrayObtainStyledAttributes.getColor(47, 0);
            typedArrayObtainStyledAttributes.getColor(46, 0);
            typedArrayObtainStyledAttributes.getColor(45, 0);
            long color11 = typedArrayObtainStyledAttributes.getColor(44, 0) << 32;
            long color12 = typedArrayObtainStyledAttributes.getColor(43, 0) << 32;
            long color13 = typedArrayObtainStyledAttributes.getColor(42, 0) << 32;
            long color14 = typedArrayObtainStyledAttributes.getColor(40, 0) << 32;
            typedArrayObtainStyledAttributes.getColor(39, 0);
            long color15 = typedArrayObtainStyledAttributes.getColor(54, 0) << 32;
            typedArrayObtainStyledAttributes.getColor(64, 0);
            typedArrayObtainStyledAttributes.getColor(63, 0);
            long color16 = typedArrayObtainStyledAttributes.getColor(62, 0) << 32;
            long color17 = typedArrayObtainStyledAttributes.getColor(61, 0) << 32;
            typedArrayObtainStyledAttributes.getColor(60, 0);
            typedArrayObtainStyledAttributes.getColor(59, 0);
            typedArrayObtainStyledAttributes.getColor(58, 0);
            long color18 = typedArrayObtainStyledAttributes.getColor(57, 0) << 32;
            long color19 = typedArrayObtainStyledAttributes.getColor(56, 0) << 32;
            long color20 = typedArrayObtainStyledAttributes.getColor(55, 0) << 32;
            long color21 = typedArrayObtainStyledAttributes.getColor(53, 0) << 32;
            typedArrayObtainStyledAttributes.getColor(52, 0);
            typedArrayObtainStyledAttributes.getColor(2, 0);
            typedArrayObtainStyledAttributes.getColor(12, 0);
            m271setLuminanceDxMtmZc(typedArrayObtainStyledAttributes.getColor(5, 0) << 32, 98.0f);
            m271setLuminanceDxMtmZc(typedArrayObtainStyledAttributes.getColor(5, 0) << 32, 96.0f);
            typedArrayObtainStyledAttributes.getColor(11, 0);
            m271setLuminanceDxMtmZc(typedArrayObtainStyledAttributes.getColor(5, 0) << 32, 94.0f);
            m271setLuminanceDxMtmZc(typedArrayObtainStyledAttributes.getColor(5, 0) << 32, 92.0f);
            typedArrayObtainStyledAttributes.getColor(10, 0);
            m271setLuminanceDxMtmZc(typedArrayObtainStyledAttributes.getColor(5, 0) << 32, 87.0f);
            typedArrayObtainStyledAttributes.getColor(9, 0);
            typedArrayObtainStyledAttributes.getColor(8, 0);
            typedArrayObtainStyledAttributes.getColor(7, 0);
            typedArrayObtainStyledAttributes.getColor(6, 0);
            typedArrayObtainStyledAttributes.getColor(5, 0);
            typedArrayObtainStyledAttributes.getColor(4, 0);
            m271setLuminanceDxMtmZc(typedArrayObtainStyledAttributes.getColor(5, 0) << 32, 24.0f);
            m271setLuminanceDxMtmZc(typedArrayObtainStyledAttributes.getColor(5, 0) << 32, 22.0f);
            typedArrayObtainStyledAttributes.getColor(3, 0);
            m271setLuminanceDxMtmZc(typedArrayObtainStyledAttributes.getColor(5, 0) << 32, 17.0f);
            m271setLuminanceDxMtmZc(typedArrayObtainStyledAttributes.getColor(5, 0) << 32, 12.0f);
            typedArrayObtainStyledAttributes.getColor(1, 0);
            m271setLuminanceDxMtmZc(typedArrayObtainStyledAttributes.getColor(5, 0) << 32, 6.0f);
            m271setLuminanceDxMtmZc(typedArrayObtainStyledAttributes.getColor(5, 0) << 32, 4.0f);
            typedArrayObtainStyledAttributes.getColor(0, 0);
            long color22 = typedArrayObtainStyledAttributes.getColor(15, 0) << 32;
            typedArrayObtainStyledAttributes.getColor(25, 0);
            long jM271setLuminanceDxMtmZc2 = m271setLuminanceDxMtmZc(typedArrayObtainStyledAttributes.getColor(18, 0) << 32, 98.0f);
            long jM271setLuminanceDxMtmZc3 = m271setLuminanceDxMtmZc(typedArrayObtainStyledAttributes.getColor(18, 0) << 32, 96.0f);
            long color23 = typedArrayObtainStyledAttributes.getColor(24, 0) << 32;
            long jM271setLuminanceDxMtmZc4 = m271setLuminanceDxMtmZc(typedArrayObtainStyledAttributes.getColor(18, 0) << 32, 94.0f);
            long jM271setLuminanceDxMtmZc5 = m271setLuminanceDxMtmZc(typedArrayObtainStyledAttributes.getColor(18, 0) << 32, 92.0f);
            long color24 = typedArrayObtainStyledAttributes.getColor(23, 0) << 32;
            long jM271setLuminanceDxMtmZc6 = m271setLuminanceDxMtmZc(typedArrayObtainStyledAttributes.getColor(18, 0) << 32, 87.0f);
            long color25 = typedArrayObtainStyledAttributes.getColor(22, 0) << 32;
            typedArrayObtainStyledAttributes.getColor(21, 0);
            long color26 = typedArrayObtainStyledAttributes.getColor(20, 0) << 32;
            long color27 = typedArrayObtainStyledAttributes.getColor(19, 0) << 32;
            typedArrayObtainStyledAttributes.getColor(18, 0);
            long color28 = typedArrayObtainStyledAttributes.getColor(17, 0) << 32;
            typedArray = typedArrayObtainStyledAttributes;
            try {
                jM271setLuminanceDxMtmZc = m271setLuminanceDxMtmZc(typedArrayObtainStyledAttributes.getColor(18, 0) << 32, 24.0f);
            } catch (Throwable th) {
                th = th;
            }
            try {
                long jM271setLuminanceDxMtmZc7 = m271setLuminanceDxMtmZc(typedArray.getColor(18, 0) << 32, 22.0f);
                long color29 = typedArray.getColor(16, 0) << 32;
                long jM271setLuminanceDxMtmZc8 = m271setLuminanceDxMtmZc(typedArray.getColor(18, 0) << 32, 17.0f);
                long jM271setLuminanceDxMtmZc9 = m271setLuminanceDxMtmZc(typedArray.getColor(18, 0) << 32, 12.0f);
                long color30 = typedArray.getColor(14, 0) << 32;
                long jM271setLuminanceDxMtmZc10 = m271setLuminanceDxMtmZc(typedArray.getColor(18, 0) << 32, 6.0f);
                long jM271setLuminanceDxMtmZc11 = m271setLuminanceDxMtmZc(typedArray.getColor(18, 0) << 32, 4.0f);
                long color31 = typedArray.getColor(13, 0) << 32;
                typedArray = typedArray;
                TonalPalette tonalPalette = new TonalPalette(color22, jM271setLuminanceDxMtmZc2, jM271setLuminanceDxMtmZc3, color23, jM271setLuminanceDxMtmZc4, jM271setLuminanceDxMtmZc5, color24, jM271setLuminanceDxMtmZc6, color25, color26, color27, color28, jM271setLuminanceDxMtmZc, jM271setLuminanceDxMtmZc7, color29, jM271setLuminanceDxMtmZc8, jM271setLuminanceDxMtmZc9, color30, jM271setLuminanceDxMtmZc10, jM271setLuminanceDxMtmZc11, color31, color, color2, color3, color4, color5, color6, color7, color8, color9, color10, color11, color12, color13, color14, color15, color16, color17, color18, color19, color20, color21);
                typedArray.recycle();
                return tonalPalette;
            } catch (Throwable th2) {
                th = th2;
                typedArray = typedArray;
                typedArray.recycle();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            typedArray = typedArrayObtainStyledAttributes;
        }
    }

    /* renamed from: fromToken-bmhGWGE, reason: not valid java name */
    public static final FiniteAnimationSpec m269fromTokenbmhGWGE(MotionScheme motionScheme, int i) {
        return i == 0 ? motionScheme.defaultSpatialSpec() : i == 1 ? motionScheme.fastSpatialSpec() : i == 2 ? motionScheme.slowSpatialSpec() : i == 3 ? motionScheme.defaultEffectsSpec() : i == 4 ? motionScheme.fastEffectsSpec() : i == 5 ? motionScheme.slowEffectsSpec() : motionScheme.defaultSpatialSpec();
    }

    public static ColorScheme getColorScheme(Composer composer) {
        return ((MaterialTheme$Values) ((GapComposer) composer).consume(MaterialThemeKt._localMaterialTheme)).colorScheme;
    }

    public static CardColors getDefaultCardColors$material3(ColorScheme colorScheme) {
        CardColors cardColors = colorScheme.defaultCardColorsCached;
        if (cardColors != null) {
            return cardColors;
        }
        long jM284fromToken_Htp75A = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 38);
        long jM281contentColorFor4WTKRHQ = ColorSchemeKt.m281contentColorFor4WTKRHQ(colorScheme, ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 38));
        long jM284fromToken_Htp75A2 = ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 43);
        long jM489compositeOverOWjLjI = ColorKt.m489compositeOverOWjLjI(ColorKt.Color(Color.m485getRedimpl(jM284fromToken_Htp75A2), Color.m484getGreenimpl(jM284fromToken_Htp75A2), Color.m482getBlueimpl(jM284fromToken_Htp75A2), 0.38f, Color.m483getColorSpaceimpl(jM284fromToken_Htp75A2)), ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 38));
        long jM281contentColorFor4WTKRHQ2 = ColorSchemeKt.m281contentColorFor4WTKRHQ(colorScheme, ColorSchemeKt.m284fromToken_Htp75A(colorScheme, 38));
        CardColors cardColors2 = new CardColors(jM284fromToken_Htp75A, jM281contentColorFor4WTKRHQ, jM489compositeOverOWjLjI, ColorKt.Color(Color.m485getRedimpl(jM281contentColorFor4WTKRHQ2), Color.m484getGreenimpl(jM281contentColorFor4WTKRHQ2), Color.m482getBlueimpl(jM281contentColorFor4WTKRHQ2), 0.38f, Color.m483getColorSpaceimpl(jM281contentColorFor4WTKRHQ2)));
        colorScheme.defaultCardColorsCached = cardColors2;
        return cardColors2;
    }

    public static Typography getTypography(Composer composer) {
        return ((MaterialTheme$Values) ((GapComposer) composer).consume(MaterialThemeKt._localMaterialTheme)).typography;
    }

    public static final TextStyle getValue(int i, Composer composer) {
        Typography typography = ((MaterialTheme$Values) ((GapComposer) composer).consume(MaterialThemeKt._localMaterialTheme)).typography;
        return i == 3 ? typography.displayLarge : i == 4 ? typography.displayMedium : i == 5 ? typography.displaySmall : i == 6 ? typography.headlineLarge : i == 7 ? typography.headlineMedium : i == 8 ? typography.headlineSmall : i == 12 ? typography.titleLarge : i == 13 ? typography.titleMedium : i == 14 ? typography.titleSmall : i == 0 ? typography.bodyLarge : i == 1 ? typography.bodyMedium : i == 2 ? typography.bodySmall : i == 9 ? typography.labelLarge : i == 10 ? typography.labelMedium : i == 11 ? typography.labelSmall : i == 18 ? typography.displayLargeEmphasized : i == 19 ? typography.displayMediumEmphasized : i == 20 ? typography.displaySmallEmphasized : i == 21 ? typography.headlineLargeEmphasized : i == 22 ? typography.headlineMediumEmphasized : i == 23 ? typography.headlineSmallEmphasized : i == 27 ? typography.titleLargeEmphasized : i == 28 ? typography.titleMediumEmphasized : i == 29 ? typography.titleSmallEmphasized : i == 15 ? typography.bodyLargeEmphasized : i == 16 ? typography.bodyMediumEmphasized : i == 17 ? typography.bodySmallEmphasized : i == 24 ? typography.labelLargeEmphasized : i == 25 ? typography.labelMediumEmphasized : i == 26 ? typography.labelSmallEmphasized : typography.bodyLarge;
    }

    public static IconButtonColors iconButtonColors(Composer composer) {
        IconButtonColors iconButtonColors;
        GapComposer gapComposer = (GapComposer) composer;
        long j = ((Color) gapComposer.consume(ContentColorKt.LocalContentColor)).value;
        ColorScheme colorScheme = ((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme;
        IconButtonColors iconButtonColors2 = colorScheme.defaultIconButtonColorsCached;
        if (iconButtonColors2 == null) {
            iconButtonColors = new IconButtonColors(0L, j, 0L, ColorKt.Color(Color.m485getRedimpl(j), Color.m484getGreenimpl(j), Color.m482getBlueimpl(j), 0.38f, Color.m483getColorSpaceimpl(j)));
            colorScheme.defaultIconButtonColorsCached = iconButtonColors;
        } else {
            iconButtonColors = iconButtonColors2;
        }
        if (ULong.m1869equalsimpl0(iconButtonColors.contentColor, j)) {
            return iconButtonColors;
        }
        return iconButtonColors.m289copyjRlVdoo(iconButtonColors.containerColor, j, iconButtonColors.disabledContainerColor, ColorKt.Color(Color.m485getRedimpl(j), Color.m484getGreenimpl(j), Color.m482getBlueimpl(j), 0.38f, Color.m483getColorSpaceimpl(j)));
    }

    /* renamed from: isEnterMinusSpacebar-ZmokQxo, reason: not valid java name */
    public static final boolean m270isEnterMinusSpacebarZmokQxo(KeyEvent keyEvent) {
        long jM580getKeyZmokQxo = Key.m580getKeyZmokQxo(keyEvent);
        return Key.m579equalsimpl0(jM580getKeyZmokQxo, 98784247808L) || Key.m579equalsimpl0(jM580getKeyZmokQxo, 283467841536L) || Key.m579equalsimpl0(jM580getKeyZmokQxo, 687194767360L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x021b, code lost:
    
        if (r39 > 100.01d) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x021f, code lost:
    
        if (r43 > 100.01d) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0223, code lost:
    
        if (r0 <= 100.01d) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0226, code lost:
    
        r0 = (androidx.compose.material3.internal.colorUtil.CamUtils.delinearized(r0) & 255) | ((((androidx.compose.material3.internal.colorUtil.CamUtils.delinearized(r39) & 255) << 16) | (-16777216)) | ((androidx.compose.material3.internal.colorUtil.CamUtils.delinearized(r43) & 255) << 8));
     */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0550 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x054a A[SYNTHETIC] */
    /* renamed from: setLuminance-DxMtmZc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long m271setLuminanceDxMtmZc(long j, float f) {
        char c;
        int iIntFromLstar;
        float f2;
        float f3;
        double d;
        int i;
        double[] dArr;
        double d2;
        int i2;
        int iCeil;
        double dFloor;
        double[] dArr2;
        double[] dArr3;
        double d3 = f;
        if ((d3 < 1.0E-4d) || (d3 > 99.9999d)) {
            return CamUtils.argbFromLstar(d3) << 32;
        }
        CamColor camColorFromInt = CamUtils.fromInt(ColorKt.m498toArgb8_81llA(j));
        float f4 = camColorFromInt.mHue;
        float f5 = camColorFromInt.mChroma;
        Frame frame = Frame.Default;
        double d4 = 0.0d;
        if (Intrinsics.areEqual(frame, frame)) {
            double d5 = f4;
            double d6 = f5;
            double[] dArr4 = CamUtils.Y_FROM_LINRGB;
            if (d6 < 1.0E-4d || d3 < 1.0E-4d || d3 > 99.9999d) {
                c = ' ';
                iIntFromLstar = CamUtils.argbFromLstar(d3);
            } else {
                double d7 = d5 % 360.0d;
                if (d7 < 0.0d) {
                    d7 += 360.0d;
                }
                double radians = Math.toRadians(d7);
                double dPow = (d3 > 8.0d ? Math.pow((d3 + 16.0d) / 116.0d, 3.0d) : d3 / 903.2962962962963d) * 100.0d;
                double dSqrt = Math.sqrt(dPow) * 11.0d;
                c = ' ';
                double dPow2 = 1.0d / Math.pow(1.64d - Math.pow(0.29d, frame.n), 0.73d);
                double dCos = (Math.cos(radians + 2.0d) + 3.8d) * 0.25d * 3846.153846153846d * frame.nc * frame.ncb;
                double dSin = Math.sin(radians);
                double dCos2 = Math.cos(radians);
                int i3 = 0;
                while (true) {
                    d = d4;
                    i = 8;
                    if (i3 >= 5) {
                        dArr = dArr4;
                        d2 = dPow;
                        i2 = 1;
                        break;
                    }
                    double d8 = dPow2;
                    double d9 = dSqrt / 100.0d;
                    double d10 = d6;
                    double dPow3 = Math.pow(((d6 == d || dSqrt == d) ? d : d6 / Math.sqrt(d9)) * d8, 1.1111111111111112d);
                    i2 = 1;
                    dArr = dArr4;
                    d2 = dPow;
                    double dPow4 = (Math.pow(d9, (1.0d / frame.c) / frame.z) * frame.aw) / frame.nbb;
                    double d11 = (((0.305d + dPow4) * 23.0d) * dPow3) / (((dPow3 * 108.0d) * dSin) + (((11.0d * dPow3) * dCos2) + (23.0d * dCos)));
                    double d12 = d11 * dCos2;
                    double d13 = d11 * dSin;
                    double d14 = dPow4 * 460.0d;
                    double d15 = ((288.0d * d13) + ((451.0d * d12) + d14)) / 1403.0d;
                    double dM = IntIntPair$$ExternalSyntheticOutline0.m(d13, 261.0d, d14 - (891.0d * d12), 1403.0d);
                    double dM2 = IntIntPair$$ExternalSyntheticOutline0.m(d13, 6300.0d, d14 - (d12 * 220.0d), 1403.0d);
                    double dInverseChromaticAdaptation = CamUtils.inverseChromaticAdaptation(d15);
                    double dInverseChromaticAdaptation2 = CamUtils.inverseChromaticAdaptation(dM);
                    double dInverseChromaticAdaptation3 = CamUtils.inverseChromaticAdaptation(dM2);
                    double[][] dArr5 = CamUtils.LINRGB_FROM_SCALED_DISCOUNT;
                    double[] dArr6 = dArr5[0];
                    double d16 = (dArr6[2] * dInverseChromaticAdaptation3) + (dArr6[1] * dInverseChromaticAdaptation2) + (dArr6[0] * dInverseChromaticAdaptation);
                    double[] dArr7 = dArr5[1];
                    double d17 = (dArr7[2] * dInverseChromaticAdaptation3) + (dArr7[1] * dInverseChromaticAdaptation2) + (dArr7[0] * dInverseChromaticAdaptation);
                    double[] dArr8 = dArr5[2];
                    double d18 = (dInverseChromaticAdaptation3 * dArr8[2]) + (dInverseChromaticAdaptation2 * dArr8[1]) + (dInverseChromaticAdaptation * dArr8[0]);
                    if (d16 < d || d17 < d || d18 < d) {
                        break;
                    }
                    double d19 = (dArr[2] * d18) + (dArr[1] * d17) + (dArr[0] * d16);
                    if (d19 <= d) {
                        break;
                    }
                    if (i3 == 4) {
                        break;
                    }
                    double d20 = d19 - d2;
                    if (Math.abs(d20) < 0.002d) {
                        break;
                    }
                    dSqrt -= (d20 * dSqrt) / (2.0d * d19);
                    i3++;
                    dArr4 = dArr;
                    d4 = d;
                    dPow2 = d8;
                    d6 = d10;
                    dPow = d2;
                }
                iIntFromLstar = 0;
                if (iIntFromLstar == 0) {
                    double[] dArr9 = new double[3];
                    dArr9[0] = -1.0d;
                    dArr9[i2] = -1.0d;
                    dArr9[2] = -1.0d;
                    double[] dArr10 = dArr9;
                    int i4 = i2;
                    boolean z = false;
                    int i5 = 0;
                    double d21 = d;
                    double d22 = d21;
                    while (i5 < 12) {
                        double d23 = dArr[0];
                        double d24 = dArr[i2];
                        double d25 = dArr[2];
                        double d26 = i5 % 4 <= i2 ? d : 100.0d;
                        double d27 = i5 % 2 == 0 ? d : 100.0d;
                        if (i5 < 4) {
                            double dM3 = IntIntPair$$ExternalSyntheticOutline0.m(d27, d25, d2 - (d24 * d26), d23);
                            dArr2 = CamUtils.isBounded(dM3) ? new double[]{dM3, d26, d27} : new double[]{-1.0d, -1.0d, -1.0d};
                        } else if (i5 < i) {
                            double dM4 = IntIntPair$$ExternalSyntheticOutline0.m(d26, d25, d2 - (d27 * d23), d24);
                            double d28 = d26;
                            if (CamUtils.isBounded(dM4)) {
                                dArr3 = new double[]{d27, dM4, d28};
                                dArr2 = dArr3;
                            } else {
                                dArr2 = new double[]{-1.0d, -1.0d, -1.0d};
                            }
                        } else {
                            double d29 = d26;
                            double dM5 = IntIntPair$$ExternalSyntheticOutline0.m(d27, d24, d2 - (d29 * d23), d25);
                            if (CamUtils.isBounded(dM5)) {
                                dArr3 = new double[]{d29, d27, dM5};
                                dArr2 = dArr3;
                            } else {
                                dArr2 = new double[]{-1.0d, -1.0d, -1.0d};
                            }
                        }
                        if (dArr2[0] >= d) {
                            double dHueOf = CamUtils.hueOf(dArr2);
                            if (!z) {
                                dArr9 = dArr2;
                                dArr10 = dArr9;
                                d21 = dHueOf;
                                d22 = d21;
                                z = true;
                            } else if (i4 != 0 || CamUtils.areInCyclicOrder(d21, dHueOf, d22)) {
                                double d30 = d21;
                                d21 = d30;
                                if (CamUtils.areInCyclicOrder(d30, radians, dHueOf)) {
                                    dArr10 = dArr2;
                                    i4 = 0;
                                    d22 = dHueOf;
                                } else {
                                    dArr9 = dArr2;
                                    i4 = 0;
                                    d21 = dHueOf;
                                }
                            }
                        }
                        i5++;
                        i = 8;
                        i2 = 1;
                    }
                    double[][] dArr11 = {dArr9, dArr10};
                    double[] dArr12 = dArr11[0];
                    double dHueOf2 = CamUtils.hueOf(dArr12);
                    double[] dArr13 = dArr11[1];
                    for (int i6 = 0; i6 < 3; i6++) {
                        double d31 = dArr12[i6];
                        double d32 = dArr13[i6];
                        if (d31 != d32) {
                            if (d31 < d32) {
                                iCeil = (int) Math.floor(CamUtils.trueDelinearized(d31) - 0.5d);
                                dFloor = Math.ceil(CamUtils.trueDelinearized(dArr13[i6]) - 0.5d);
                            } else {
                                iCeil = (int) Math.ceil(CamUtils.trueDelinearized(d31) - 0.5d);
                                dFloor = Math.floor(CamUtils.trueDelinearized(dArr13[i6]) - 0.5d);
                            }
                            int i7 = (int) dFloor;
                            double d33 = dHueOf2;
                            for (int i8 = 0; i8 < 8 && Math.abs(i7 - iCeil) > 1.0d; i8++) {
                                int iFloor = (int) Math.floor((iCeil + i7) / 2.0d);
                                double d34 = CamUtils.CRITICAL_PLANES[iFloor];
                                double d35 = dArr12[i6];
                                double d36 = dArr13[i6];
                                if (d36 != d35) {
                                    d36 = (d34 - d35) / (d36 - d35);
                                }
                                double d37 = dArr12[0];
                                double d38 = ((dArr13[0] - d37) * d36) + d37;
                                double d39 = dArr12[1];
                                double d40 = ((dArr13[1] - d39) * d36) + d39;
                                double d41 = dArr12[2];
                                double[] dArr14 = {d38, d40, ((dArr13[2] - d41) * d36) + d41};
                                double dHueOf3 = CamUtils.hueOf(dArr14);
                                if (CamUtils.areInCyclicOrder(d33, radians, dHueOf3)) {
                                    i7 = iFloor;
                                    dArr13 = dArr14;
                                } else {
                                    iCeil = iFloor;
                                    dArr12 = dArr14;
                                    d33 = dHueOf3;
                                }
                            }
                            dHueOf2 = d33;
                        }
                    }
                    iIntFromLstar = ((CamUtils.delinearized((dArr12[0] + dArr13[0]) / 2.0d) & 255) << 16) | (-16777216) | ((CamUtils.delinearized((dArr12[1] + dArr13[1]) / 2.0d) & 255) << 8) | (CamUtils.delinearized((dArr12[2] + dArr13[2]) / 2.0d) & 255);
                }
            }
        } else {
            c = ' ';
            if (f5 < 1.0d || Math.round(f) <= 0.0d || Math.round(f) >= 100.0d) {
                iIntFromLstar = CamUtils.intFromLstar(f);
            } else {
                float f6 = CropImageView.DEFAULT_ASPECT_RATIO;
                float fMin = f4 < CropImageView.DEFAULT_ASPECT_RATIO ? 0.0f : Math.min(360.0f, f4);
                float f7 = 0.0f;
                float f8 = f5;
                CamColor camColor = null;
                boolean z2 = true;
                while (true) {
                    if (Math.abs(f7 - f5) >= 0.4000000059604645d) {
                        float f9 = 1000.0f;
                        float f10 = f6;
                        float f11 = f10;
                        float f12 = 1000.0f;
                        float f13 = 100.0f;
                        CamColor camColor2 = null;
                        while (true) {
                            float f14 = f9;
                            if (Math.abs(f11 - f13) <= 0.009999999776482582d) {
                                f2 = 2.0f;
                                break;
                            }
                            float f15 = ((f13 - f11) / 2.0f) + f11;
                            int iViewed = CamUtils.fromJch(f15, f8, fMin).viewed(Frame.Default);
                            float fLinearized = CamUtils.linearized((iViewed >> 16) & 255);
                            float fLinearized2 = CamUtils.linearized((iViewed >> 8) & 255);
                            f2 = 2.0f;
                            float fLinearized3 = CamUtils.linearized(iViewed & 255);
                            double d42 = fLinearized;
                            double[] dArr15 = CamUtils.SRGB_TO_XYZ[1];
                            float f16 = ((float) ((fLinearized3 * dArr15[2]) + ((fLinearized2 * dArr15[1]) + (d42 * dArr15[0])))) / 100.0f;
                            float fCbrt = f16 <= 0.008856452f ? f16 * 903.2963f : (((float) Math.cbrt(f16)) * 116.0f) - 16.0f;
                            float fAbs = (float) Math.abs(f - fCbrt);
                            if (fAbs < 0.2f) {
                                CamColor camColorFromInt2 = CamUtils.fromInt(iViewed);
                                CamColor camColorFromJch = CamUtils.fromJch(camColorFromInt2.mJ, camColorFromInt2.mChroma, fMin);
                                float f17 = camColorFromInt2.mJstar - camColorFromJch.mJstar;
                                f3 = fCbrt;
                                float f18 = camColorFromInt2.mAstar - camColorFromJch.mAstar;
                                float f19 = camColorFromInt2.mBstar - camColorFromJch.mBstar;
                                float fPow = (float) (Math.pow(Math.sqrt((f19 * f19) + (f18 * f18) + (f17 * f17)), 0.63d) * 1.41d);
                                if (fPow <= 1.0f) {
                                    f12 = fPow;
                                    camColor2 = camColorFromInt2;
                                    f9 = fAbs;
                                }
                                if (f9 != f10 && f12 == f10) {
                                    break;
                                }
                                if (f3 >= f) {
                                    f11 = f15;
                                } else {
                                    f13 = f15;
                                }
                            } else {
                                f3 = fCbrt;
                            }
                            f9 = f14;
                            if (f9 != f10) {
                            }
                            if (f3 >= f) {
                            }
                        }
                        CamColor camColor3 = camColor2;
                        if (!z2) {
                            if (camColor3 == null) {
                                f5 = f8;
                            } else {
                                camColor = camColor3;
                                f7 = f8;
                            }
                            f8 = ((f5 - f7) / f2) + f7;
                            f6 = f10;
                        } else {
                            if (camColor3 != null) {
                                iIntFromLstar = camColor3.viewed(frame);
                                break;
                            }
                            f8 = ((f5 - f7) / f2) + f7;
                            f6 = f10;
                            z2 = false;
                        }
                    } else {
                        iIntFromLstar = camColor == null ? CamUtils.intFromLstar(f) : camColor.viewed(frame);
                    }
                }
            }
        }
        return iIntFromLstar << c;
    }

    /* renamed from: value-yDoVZcs, reason: not valid java name */
    public static final FiniteAnimationSpec m272valueyDoVZcs(int i, Composer composer) {
        return m269fromTokenbmhGWGE(((MaterialTheme$Values) ((GapComposer) composer).consume(MaterialThemeKt._localMaterialTheme)).motionScheme, i);
    }

    public static final void TextButton(Function0 function0, ButtonShapes buttonShapes, Modifier modifier, boolean z, ButtonColors buttonColors, PaddingValues paddingValues, Composer composer, int i) {
        Modifier modifier2;
        boolean z2;
        ButtonColors buttonColors2;
        PaddingValues paddingValues2;
        int i2;
        Modifier modifier3;
        PaddingValues paddingValues3;
        ButtonColors buttonColors3;
        ComposableLambdaImpl composableLambdaImpl = DialogKt.lambda$42143121;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1700001512);
        int i3 = i | (gapComposer.changedInstance(function0) ? 4 : 2) | (gapComposer.changed(buttonShapes) ? 32 : 16) | 106638720;
        boolean z3 = true;
        if (gapComposer.shouldExecute(i3 & 1, (306783379 & i3) != 306783378)) {
            gapComposer.startDefaults();
            if ((i & 1) != 0 && !gapComposer.getDefaultsInvalid()) {
                gapComposer.skipToGroupEnd();
                i2 = i3 & (-29417473);
                modifier3 = modifier;
                z3 = z;
                buttonColors3 = buttonColors;
                paddingValues3 = paddingValues;
            } else {
                PaddingValuesImpl paddingValuesImpl = ButtonDefaults.ContentPadding;
                ButtonColors defaultTextButtonColors$material3 = ButtonDefaults.getDefaultTextButtonColors$material3(((MaterialTheme$Values) gapComposer.consume(MaterialThemeKt._localMaterialTheme)).colorScheme);
                PaddingValuesImpl paddingValuesImplM248contentPaddingFor8Feqmps$default = ButtonDefaults.m248contentPaddingFor8Feqmps$default(ButtonDefaults.m250getMinHeightD9Ej5fM());
                i2 = i3 & (-29417473);
                modifier3 = Modifier.Companion.$$INSTANCE;
                paddingValues3 = paddingValuesImplM248contentPaddingFor8Feqmps$default;
                buttonColors3 = defaultTextButtonColors$material3;
            }
            gapComposer.endDefaults();
            Button(function0, buttonShapes, modifier3, z3, buttonColors3, null, paddingValues3, composableLambdaImpl, gapComposer, i2 & 2147483646, 0);
            modifier2 = modifier3;
            z2 = z3;
            buttonColors2 = buttonColors3;
            paddingValues2 = paddingValues3;
        } else {
            gapComposer.skipToGroupEnd();
            modifier2 = modifier;
            z2 = z;
            buttonColors2 = buttonColors;
            paddingValues2 = paddingValues;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new ButtonKt$$ExternalSyntheticLambda6(function0, buttonShapes, modifier2, z2, buttonColors2, paddingValues2, i);
        }
    }

    public static final void Card(Function0 function0, Modifier modifier, boolean z, Shape shape, CardColors cardColors, CardElevation cardElevation, BorderStroke borderStroke, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i) {
        ComposableLambdaImpl composableLambdaImpl2;
        GapComposer gapComposer;
        boolean z2;
        Shape shape2;
        CardElevation cardElevation2;
        int i2;
        CardElevation cardElevation3;
        Shape shape3;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(2136075085);
        int i3 = i | (gapComposer2.changedInstance(function0) ? 4 : 2) | 1408 | (gapComposer2.changed(cardColors) ? 16384 : 8192) | 65536 | (gapComposer2.changed(borderStroke) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | 12582912;
        boolean z3 = true;
        if (gapComposer2.shouldExecute(i3 & 1, (38347923 & i3) != 38347922)) {
            gapComposer2.startDefaults();
            if ((i & 1) != 0 && !gapComposer2.getDefaultsInvalid()) {
                gapComposer2.skipToGroupEnd();
                z3 = z;
                shape3 = shape;
                i2 = i3 & (-465921);
                cardElevation3 = cardElevation;
            } else {
                Shape value = ShapesKt.getValue(12, gapComposer2);
                i2 = i3 & (-465921);
                cardElevation3 = new CardElevation(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, 6.0f);
                shape3 = value;
            }
            gapComposer2.endDefaults();
            gapComposer2.startReplaceGroup(1577873102);
            Object objRememberedValue = gapComposer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.Empty) {
                objRememberedValue = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer2);
            }
            MutableInteractionSourceImpl mutableInteractionSourceImpl = (MutableInteractionSourceImpl) objRememberedValue;
            gapComposer2.end(false);
            long j = z3 ? cardColors.containerColor : cardColors.disabledContainerColor;
            long j2 = z3 ? cardColors.contentColor : cardColors.disabledContentColor;
            float f = ((Dp) cardElevation3.shadowElevation$material3(z3, mutableInteractionSourceImpl, gapComposer2, 6).getValue()).value;
            CardElevation cardElevation4 = cardElevation3;
            composableLambdaImpl2 = composableLambdaImpl;
            gapComposer = gapComposer2;
            SurfaceKt.m339Surfaceo_FOJdg(function0, modifier, z3, shape3, j, j2, CropImageView.DEFAULT_ASPECT_RATIO, f, borderStroke, mutableInteractionSourceImpl, Expect_jvmKt.rememberComposableLambda(-1347531112, new CardKt$$ExternalSyntheticLambda1(composableLambdaImpl2, (byte) 3), gapComposer2), gapComposer, (i2 & 8190) | ((i2 << 6) & 234881024), 64);
            cardElevation2 = cardElevation4;
            z2 = z3;
            shape2 = shape3;
        } else {
            composableLambdaImpl2 = composableLambdaImpl;
            gapComposer = gapComposer2;
            gapComposer.skipToGroupEnd();
            z2 = z;
            shape2 = shape;
            cardElevation2 = cardElevation;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new CardKt$$ExternalSyntheticLambda4(function0, modifier, z2, shape2, cardColors, cardElevation2, borderStroke, composableLambdaImpl2, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Button(final Function0 function0, Modifier modifier, boolean z, Shape shape, ButtonColors buttonColors, ButtonElevation buttonElevation, BorderStroke borderStroke, PaddingValues paddingValues, MutableInteractionSourceImpl mutableInteractionSourceImpl, final Function3 function3, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        boolean z2;
        Shape value;
        ButtonColors defaultButtonColors$material3;
        ButtonElevation buttonElevation2;
        int i5;
        BorderStroke borderStroke2;
        int i6;
        PaddingValues paddingValues2;
        int i7;
        int i8;
        int i9;
        int i10;
        GapComposer gapComposer;
        final Modifier modifier2;
        final boolean z3;
        final Shape shape2;
        final ButtonColors buttonColors2;
        final ButtonElevation buttonElevation3;
        final BorderStroke borderStroke3;
        final PaddingValues paddingValues3;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        PaddingValues paddingValues4;
        boolean z4;
        Shape shape3;
        BorderStroke borderStroke4;
        int i11;
        MutableInteractionSourceImpl mutableInteractionSourceImpl2;
        ButtonElevation buttonElevation4;
        NeverEqualPolicy neverEqualPolicy;
        MutableInteractionSourceImpl mutableInteractionSourceImpl3;
        Object objRememberedValue;
        ButtonElevation buttonElevation5;
        ButtonElevation buttonElevation6;
        int i12;
        ButtonElevation buttonElevation7;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(-1310015664);
        if ((i & 6) == 0) {
            i3 = (gapComposer2.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i13 = i2 & 2;
        if (i13 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                i3 |= gapComposer2.changed(modifier) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else {
                if ((i & 384) == 0) {
                    z2 = z;
                    i3 |= gapComposer2.changed(z2) ? 256 : 128;
                }
                if ((i & 3072) == 0) {
                    if ((i2 & 8) == 0) {
                        value = shape;
                        int i14 = gapComposer2.changed(value) ? 2048 : 1024;
                        i3 |= i14;
                    } else {
                        value = shape;
                    }
                    i3 |= i14;
                } else {
                    value = shape;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        defaultButtonColors$material3 = buttonColors;
                        int i15 = gapComposer2.changed(defaultButtonColors$material3) ? 16384 : 8192;
                        i3 |= i15;
                    } else {
                        defaultButtonColors$material3 = buttonColors;
                    }
                    i3 |= i15;
                } else {
                    defaultButtonColors$material3 = buttonColors;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        ButtonElevation buttonElevation8 = buttonElevation;
                        boolean zChanged = gapComposer2.changed(buttonElevation8);
                        buttonElevation6 = buttonElevation8;
                        if (zChanged) {
                            i12 = 131072;
                            buttonElevation7 = buttonElevation8;
                        }
                        i3 |= i12;
                        buttonElevation2 = buttonElevation7;
                    } else {
                        buttonElevation6 = buttonElevation;
                    }
                    i12 = 65536;
                    buttonElevation7 = buttonElevation6;
                    i3 |= i12;
                    buttonElevation2 = buttonElevation7;
                } else {
                    buttonElevation2 = buttonElevation;
                }
                i5 = i2 & 64;
                if (i5 != 0) {
                    i3 |= 1572864;
                } else {
                    if ((1572864 & i) == 0) {
                        borderStroke2 = borderStroke;
                        i3 |= gapComposer2.changed(borderStroke2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                    }
                    i6 = i2 & 128;
                    if (i6 != 0) {
                        if ((12582912 & i) == 0) {
                            paddingValues2 = paddingValues;
                            i3 |= gapComposer2.changed(paddingValues2) ? 8388608 : 4194304;
                        }
                        int i16 = i3;
                        i7 = i2 & 256;
                        if (i7 != 0) {
                            i9 = i16 | 100663296;
                            i8 = i7;
                        } else if ((i & 100663296) == 0) {
                            i8 = i7;
                            i9 = i16 | (gapComposer2.changed(mutableInteractionSourceImpl) ? 67108864 : 33554432);
                        } else {
                            i8 = i7;
                            i9 = i16;
                        }
                        if ((i & 805306368) == 0) {
                            i9 |= gapComposer2.changedInstance(function3) ? 536870912 : WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
                        }
                        i10 = i9;
                        if (gapComposer2.shouldExecute(i10 & 1, (i10 & 306783379) != 306783378)) {
                            gapComposer2.startDefaults();
                            AnimationState animationStateShadowElevation$material3 = null;
                            if ((i & 1) != 0 && !gapComposer2.getDefaultsInvalid()) {
                                gapComposer2.skipToGroupEnd();
                                if ((i2 & 8) != 0) {
                                    i10 &= -7169;
                                }
                                if ((i2 & 16) != 0) {
                                    i10 &= -57345;
                                }
                                if ((i2 & 32) != 0) {
                                    i10 &= -458753;
                                }
                                modifier2 = modifier;
                                shape3 = value;
                                borderStroke4 = borderStroke2;
                                paddingValues4 = paddingValues2;
                                z4 = z2;
                                buttonElevation5 = buttonElevation2;
                            } else {
                                modifier2 = i13 != 0 ? Modifier.Companion.$$INSTANCE : modifier;
                                if (i4 != 0) {
                                    z2 = true;
                                }
                                if ((i2 & 8) != 0) {
                                    PaddingValuesImpl paddingValuesImpl = ButtonDefaults.ContentPadding;
                                    value = ShapesKt.getValue(6, gapComposer2);
                                    i10 &= -7169;
                                }
                                if ((i2 & 16) != 0) {
                                    PaddingValuesImpl paddingValuesImpl2 = ButtonDefaults.ContentPadding;
                                    defaultButtonColors$material3 = ButtonDefaults.getDefaultButtonColors$material3(((MaterialTheme$Values) gapComposer2.consume(MaterialThemeKt._localMaterialTheme)).colorScheme);
                                    i10 &= -57345;
                                }
                                ButtonElevation buttonElevation9 = buttonElevation2;
                                if ((i2 & 32) != 0) {
                                    PaddingValuesImpl paddingValuesImpl3 = ButtonDefaults.ContentPadding;
                                    i10 &= -458753;
                                    buttonElevation9 = new ButtonElevation();
                                }
                                if (i5 != 0) {
                                    borderStroke2 = null;
                                }
                                paddingValues4 = i6 != 0 ? ButtonDefaults.ContentPadding : paddingValues2;
                                z4 = z2;
                                if (i8 != 0) {
                                    shape3 = value;
                                    borderStroke4 = borderStroke2;
                                    i11 = i10;
                                    mutableInteractionSourceImpl2 = null;
                                    buttonElevation4 = buttonElevation9;
                                    gapComposer2.endDefaults();
                                    neverEqualPolicy = Composer.Companion.Empty;
                                    if (mutableInteractionSourceImpl2 != null) {
                                        gapComposer2.startReplaceGroup(1691726283);
                                        Object objRememberedValue2 = gapComposer2.rememberedValue();
                                        if (objRememberedValue2 == neverEqualPolicy) {
                                            objRememberedValue2 = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer2);
                                        }
                                        mutableInteractionSourceImpl3 = (MutableInteractionSourceImpl) objRememberedValue2;
                                        gapComposer2.end(false);
                                    } else {
                                        gapComposer2.startReplaceGroup(-499618164);
                                        gapComposer2.end(false);
                                        mutableInteractionSourceImpl3 = mutableInteractionSourceImpl2;
                                    }
                                    long j = !z4 ? defaultButtonColors$material3.containerColor : defaultButtonColors$material3.disabledContainerColor;
                                    long j2 = !z4 ? defaultButtonColors$material3.contentColor : defaultButtonColors$material3.disabledContentColor;
                                    if (buttonElevation4 != null) {
                                        gapComposer2.startReplaceGroup(1691909926);
                                        gapComposer2.end(false);
                                        mutableInteractionSourceImpl = mutableInteractionSourceImpl2;
                                    } else {
                                        gapComposer2.startReplaceGroup(-499611589);
                                        mutableInteractionSourceImpl = mutableInteractionSourceImpl2;
                                        animationStateShadowElevation$material3 = buttonElevation4.shadowElevation$material3(z4, mutableInteractionSourceImpl3, gapComposer2, ((i11 >> 9) & 896) | ((i11 >> 6) & 14));
                                        gapComposer2.end(false);
                                    }
                                    AnimationState animationState = animationStateShadowElevation$material3;
                                    float f = animationState == null ? ((Dp) animationState.value$delegate.getValue()).value : CropImageView.DEFAULT_ASPECT_RATIO;
                                    objRememberedValue = gapComposer2.rememberedValue();
                                    if (objRememberedValue == neverEqualPolicy) {
                                        objRememberedValue = new ChipKt$$ExternalSyntheticLambda3((byte) 19);
                                        gapComposer2.updateRememberedValue(objRememberedValue);
                                    }
                                    long j3 = j2;
                                    gapComposer = gapComposer2;
                                    SurfaceKt.m339Surfaceo_FOJdg(function0, SemanticsModifierKt.semantics(modifier2, false, (Function1) objRememberedValue), z4, shape3, j, j3, CropImageView.DEFAULT_ASPECT_RATIO, f, borderStroke4, mutableInteractionSourceImpl3, Expect_jvmKt.rememberComposableLambda(-535639973, new ButtonKt$$ExternalSyntheticLambda4(j3, paddingValues4, function3, (byte) 2), gapComposer2), gapComposer, (i11 & 8078) | (234881024 & (i11 << 6)), 64);
                                    buttonColors2 = defaultButtonColors$material3;
                                    buttonElevation3 = buttonElevation4;
                                    paddingValues3 = paddingValues4;
                                    z3 = z4;
                                    shape2 = shape3;
                                    borderStroke3 = borderStroke4;
                                } else {
                                    shape3 = value;
                                    borderStroke4 = borderStroke2;
                                    buttonElevation5 = buttonElevation9;
                                }
                            }
                            i11 = i10;
                            mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                            buttonElevation4 = buttonElevation5;
                            gapComposer2.endDefaults();
                            neverEqualPolicy = Composer.Companion.Empty;
                            if (mutableInteractionSourceImpl2 != null) {
                            }
                            long j4 = !z4 ? defaultButtonColors$material3.containerColor : defaultButtonColors$material3.disabledContainerColor;
                            if (!z4) {
                            }
                            if (buttonElevation4 != null) {
                            }
                            AnimationState animationState2 = animationStateShadowElevation$material3;
                            float f2 = animationState2 == null ? ((Dp) animationState2.value$delegate.getValue()).value : CropImageView.DEFAULT_ASPECT_RATIO;
                            objRememberedValue = gapComposer2.rememberedValue();
                            if (objRememberedValue == neverEqualPolicy) {
                            }
                            long j32 = j2;
                            gapComposer = gapComposer2;
                            SurfaceKt.m339Surfaceo_FOJdg(function0, SemanticsModifierKt.semantics(modifier2, false, (Function1) objRememberedValue), z4, shape3, j4, j32, CropImageView.DEFAULT_ASPECT_RATIO, f2, borderStroke4, mutableInteractionSourceImpl3, Expect_jvmKt.rememberComposableLambda(-535639973, new ButtonKt$$ExternalSyntheticLambda4(j32, paddingValues4, function3, (byte) 2), gapComposer2), gapComposer, (i11 & 8078) | (234881024 & (i11 << 6)), 64);
                            buttonColors2 = defaultButtonColors$material3;
                            buttonElevation3 = buttonElevation4;
                            paddingValues3 = paddingValues4;
                            z3 = z4;
                            shape2 = shape3;
                            borderStroke3 = borderStroke4;
                        } else {
                            gapComposer = gapComposer2;
                            gapComposer.skipToGroupEnd();
                            modifier2 = modifier;
                            z3 = z2;
                            shape2 = value;
                            buttonColors2 = defaultButtonColors$material3;
                            buttonElevation3 = buttonElevation2;
                            borderStroke3 = borderStroke2;
                            paddingValues3 = paddingValues2;
                        }
                        final MutableInteractionSourceImpl mutableInteractionSourceImpl4 = mutableInteractionSourceImpl;
                        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                        if (recomposeScopeImplEndRestartGroup != null) {
                            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.ButtonKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    CardKt.Button(function0, modifier2, z3, shape2, buttonColors2, buttonElevation3, borderStroke3, paddingValues3, mutableInteractionSourceImpl4, function3, (Composer) obj, Stack.updateChangedFlags(i | 1), i2);
                                    return Unit.INSTANCE;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    i3 |= 12582912;
                    paddingValues2 = paddingValues;
                    int i162 = i3;
                    i7 = i2 & 256;
                    if (i7 != 0) {
                    }
                    if ((i & 805306368) == 0) {
                    }
                    i10 = i9;
                    if (gapComposer2.shouldExecute(i10 & 1, (i10 & 306783379) != 306783378)) {
                    }
                    final MutableInteractionSourceImpl mutableInteractionSourceImpl42 = mutableInteractionSourceImpl;
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup != null) {
                    }
                }
                borderStroke2 = borderStroke;
                i6 = i2 & 128;
                if (i6 != 0) {
                }
                paddingValues2 = paddingValues;
                int i1622 = i3;
                i7 = i2 & 256;
                if (i7 != 0) {
                }
                if ((i & 805306368) == 0) {
                }
                i10 = i9;
                if (gapComposer2.shouldExecute(i10 & 1, (i10 & 306783379) != 306783378)) {
                }
                final MutableInteractionSourceImpl mutableInteractionSourceImpl422 = mutableInteractionSourceImpl;
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                }
            }
            z2 = z;
            if ((i & 3072) == 0) {
            }
            if ((i & 24576) == 0) {
            }
            if ((196608 & i) == 0) {
            }
            i5 = i2 & 64;
            if (i5 != 0) {
            }
            borderStroke2 = borderStroke;
            i6 = i2 & 128;
            if (i6 != 0) {
            }
            paddingValues2 = paddingValues;
            int i16222 = i3;
            i7 = i2 & 256;
            if (i7 != 0) {
            }
            if ((i & 805306368) == 0) {
            }
            i10 = i9;
            if (gapComposer2.shouldExecute(i10 & 1, (i10 & 306783379) != 306783378)) {
            }
            final MutableInteractionSourceImpl mutableInteractionSourceImpl4222 = mutableInteractionSourceImpl;
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        }
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        z2 = z;
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        if ((196608 & i) == 0) {
        }
        i5 = i2 & 64;
        if (i5 != 0) {
        }
        borderStroke2 = borderStroke;
        i6 = i2 & 128;
        if (i6 != 0) {
        }
        paddingValues2 = paddingValues;
        int i162222 = i3;
        i7 = i2 & 256;
        if (i7 != 0) {
        }
        if ((i & 805306368) == 0) {
        }
        i10 = i9;
        if (gapComposer2.shouldExecute(i10 & 1, (i10 & 306783379) != 306783378)) {
        }
        final MutableInteractionSourceImpl mutableInteractionSourceImpl42222 = mutableInteractionSourceImpl;
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }
}
