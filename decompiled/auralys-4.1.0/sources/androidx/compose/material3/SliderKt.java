package androidx.compose.material3;

import android.view.KeyEvent;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.foundation.HoverableElement;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeElement;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.SliderState;
import androidx.compose.material3.internal.AccessibilityUtilKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.Updater$$ExternalSyntheticLambda0;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.Expect_jvmKt;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierElement;
import androidx.compose.ui.input.pointer.PointerIcon;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.RulerKt;
import androidx.compose.ui.layout.VerticalAlignmentLine;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.ProgressBarRangeInfo;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.room.InvalidationTracker$createFlow$2;
import coil3.RealImageLoader;
import coil3.util.LifecyclesKt;
import com.metrolist.music.db.DatabaseDao_Impl;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.utils.io.ByteChannelKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.ClosedFloatRange;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.AwaitKt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class SliderKt {
    public static final VerticalAlignmentLine CornerSizeAlignmentLine = new VerticalAlignmentLine(SliderKt$CornerSizeAlignmentLine$1.INSTANCE);

    /* JADX WARN: Removed duplicated region for block: B:106:0x0152 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Slider(final float f, final Function1 function1, Modifier modifier, boolean z, final ClosedFloatRange closedFloatRange, int i, SliderColors sliderColors, MutableInteractionSourceImpl mutableInteractionSourceImpl, Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        boolean z2;
        int i6;
        int i7;
        SliderColors sliderColorsColors;
        int i8;
        final MutableInteractionSourceImpl mutableInteractionSourceImpl2;
        final Modifier modifier3;
        final boolean z3;
        final int i9;
        final SliderColors sliderColors2;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        int i10;
        int i11;
        int i12;
        boolean z4;
        Object objRememberedValue;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-202044027);
        if ((i2 & 6) == 0) {
            i4 = (gapComposer.changed(f) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= gapComposer.changedInstance(function1) ? 32 : 16;
        }
        int i13 = i3 & 4;
        if (i13 != 0) {
            i4 |= 384;
        } else {
            if ((i2 & 384) == 0) {
                modifier2 = modifier;
                i4 |= gapComposer.changed(modifier2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 == 0) {
                i4 |= 3072;
            } else {
                if ((i2 & 3072) == 0) {
                    z2 = z;
                    i4 |= gapComposer.changed(z2) ? 2048 : 1024;
                }
                int i14 = i4 | (gapComposer.changed(closedFloatRange) ? 16384 : 8192);
                i6 = i3 & 32;
                if (i6 != 0) {
                    i14 |= 196608;
                } else {
                    if ((196608 & i2) == 0) {
                        i7 = i;
                        i14 |= gapComposer.changed(i7) ? 131072 : 65536;
                    }
                    int i15 = i14 | 1572864;
                    if ((i3 & 128) != 0) {
                        sliderColorsColors = sliderColors;
                        int i16 = gapComposer.changed(sliderColorsColors) ? 8388608 : 4194304;
                        i8 = i15 | i16 | 100663296;
                        boolean z5 = true;
                        if (gapComposer.shouldExecute(i8 & 1, (i8 & 38347923) != 38347922)) {
                            gapComposer.startDefaults();
                            int i17 = i2 & 1;
                            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
                            if (i17 == 0 || gapComposer.getDefaultsInvalid()) {
                                modifier3 = i13 != 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                                if (i5 != 0) {
                                    z2 = true;
                                }
                                if (i6 != 0) {
                                    i7 = 0;
                                }
                                if ((i3 & 128) != 0) {
                                    SliderDefaults sliderDefaults = SliderDefaults.INSTANCE;
                                    i10 = i8 & (-29360129);
                                    sliderColorsColors = SliderDefaults.colors(gapComposer);
                                } else {
                                    i10 = i8;
                                }
                                Object objRememberedValue2 = gapComposer.rememberedValue();
                                if (objRememberedValue2 == neverEqualPolicy) {
                                    objRememberedValue2 = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer);
                                }
                                mutableInteractionSourceImpl2 = (MutableInteractionSourceImpl) objRememberedValue2;
                                i11 = i10;
                            } else {
                                gapComposer.skipToGroupEnd();
                                if ((i3 & 128) != 0) {
                                    mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                                    i11 = i8 & (-29360129);
                                    modifier3 = modifier2;
                                } else {
                                    mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                                    modifier3 = modifier2;
                                    z3 = z2;
                                    i12 = i7;
                                    sliderColors2 = sliderColorsColors;
                                    i11 = i8;
                                    gapComposer.endDefaults();
                                    boolean z6 = (i11 & 458752) != 131072;
                                    if ((((57344 & i11) ^ 24576) > 16384 || !gapComposer.changed(closedFloatRange)) && (i11 & 24576) != 16384) {
                                        z5 = false;
                                    }
                                    z4 = z6 | z5;
                                    objRememberedValue = gapComposer.rememberedValue();
                                    if (z4 || objRememberedValue == neverEqualPolicy) {
                                        objRememberedValue = new SliderState(f, i12, closedFloatRange);
                                        gapComposer.updateRememberedValue(objRememberedValue);
                                    }
                                    SliderState sliderState = (SliderState) objRememberedValue;
                                    int i18 = i12;
                                    sliderState.onValueChangeFinishedInternal = null;
                                    sliderState.onValueChangeInternal = function1;
                                    sliderState.setValue(f);
                                    byte b = 0;
                                    ComposableLambdaImpl composableLambdaImplRememberComposableLambda = Expect_jvmKt.rememberComposableLambda(-1835235136, new SliderKt$$ExternalSyntheticLambda0(mutableInteractionSourceImpl2, sliderColors2, z3, b), gapComposer);
                                    ComposableLambdaImpl composableLambdaImplRememberComposableLambda2 = Expect_jvmKt.rememberComposableLambda(308249025, new SliderKt$$ExternalSyntheticLambda1(z3, sliderColors2, b), gapComposer);
                                    int i19 = i11 >> 3;
                                    Slider(sliderState, modifier3, z3, function1, null, sliderColors2, mutableInteractionSourceImpl2, composableLambdaImplRememberComposableLambda, composableLambdaImplRememberComposableLambda2, gapComposer, ((i11 << 6) & 7168) | (i19 & 112) | 113246208 | (i19 & 896) | 24576 | ((i11 >> 6) & 458752) | 1572864, 0);
                                    i9 = i18;
                                }
                            }
                            z3 = z2;
                            i12 = i7;
                            sliderColors2 = sliderColorsColors;
                            gapComposer.endDefaults();
                            if ((i11 & 458752) != 131072) {
                            }
                            if (((57344 & i11) ^ 24576) > 16384) {
                                z5 = false;
                                z4 = z6 | z5;
                                objRememberedValue = gapComposer.rememberedValue();
                                if (z4) {
                                    objRememberedValue = new SliderState(f, i12, closedFloatRange);
                                    gapComposer.updateRememberedValue(objRememberedValue);
                                    SliderState sliderState2 = (SliderState) objRememberedValue;
                                    int i182 = i12;
                                    sliderState2.onValueChangeFinishedInternal = null;
                                    sliderState2.onValueChangeInternal = function1;
                                    sliderState2.setValue(f);
                                    byte b2 = 0;
                                    ComposableLambdaImpl composableLambdaImplRememberComposableLambda3 = Expect_jvmKt.rememberComposableLambda(-1835235136, new SliderKt$$ExternalSyntheticLambda0(mutableInteractionSourceImpl2, sliderColors2, z3, b2), gapComposer);
                                    ComposableLambdaImpl composableLambdaImplRememberComposableLambda22 = Expect_jvmKt.rememberComposableLambda(308249025, new SliderKt$$ExternalSyntheticLambda1(z3, sliderColors2, b2), gapComposer);
                                    int i192 = i11 >> 3;
                                    Slider(sliderState2, modifier3, z3, function1, null, sliderColors2, mutableInteractionSourceImpl2, composableLambdaImplRememberComposableLambda3, composableLambdaImplRememberComposableLambda22, gapComposer, ((i11 << 6) & 7168) | (i192 & 112) | 113246208 | (i192 & 896) | 24576 | ((i11 >> 6) & 458752) | 1572864, 0);
                                    i9 = i182;
                                }
                            } else {
                                z5 = false;
                                z4 = z6 | z5;
                                objRememberedValue = gapComposer.rememberedValue();
                                if (z4) {
                                }
                            }
                        } else {
                            gapComposer.skipToGroupEnd();
                            mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                            modifier3 = modifier2;
                            z3 = z2;
                            i9 = i7;
                            sliderColors2 = sliderColorsColors;
                        }
                        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                        if (recomposeScopeImplEndRestartGroup != null) {
                            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.SliderKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    SliderKt.Slider(f, function1, modifier3, z3, closedFloatRange, i9, sliderColors2, mutableInteractionSourceImpl2, (Composer) obj, Stack.updateChangedFlags(i2 | 1), i3);
                                    return Unit.INSTANCE;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    sliderColorsColors = sliderColors;
                    i8 = i15 | i16 | 100663296;
                    boolean z52 = true;
                    if (gapComposer.shouldExecute(i8 & 1, (i8 & 38347923) != 38347922)) {
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup != null) {
                    }
                }
                i7 = i;
                int i152 = i14 | 1572864;
                if ((i3 & 128) != 0) {
                }
                i8 = i152 | i16 | 100663296;
                boolean z522 = true;
                if (gapComposer.shouldExecute(i8 & 1, (i8 & 38347923) != 38347922)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                }
            }
            z2 = z;
            int i142 = i4 | (gapComposer.changed(closedFloatRange) ? 16384 : 8192);
            i6 = i3 & 32;
            if (i6 != 0) {
            }
            i7 = i;
            int i1522 = i142 | 1572864;
            if ((i3 & 128) != 0) {
            }
            i8 = i1522 | i16 | 100663296;
            boolean z5222 = true;
            if (gapComposer.shouldExecute(i8 & 1, (i8 & 38347923) != 38347922)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        z2 = z;
        int i1422 = i4 | (gapComposer.changed(closedFloatRange) ? 16384 : 8192);
        i6 = i3 & 32;
        if (i6 != 0) {
        }
        i7 = i;
        int i15222 = i1422 | 1572864;
        if ((i3 & 128) != 0) {
        }
        i8 = i15222 | i16 | 100663296;
        boolean z52222 = true;
        if (gapComposer.shouldExecute(i8 & 1, (i8 & 38347923) != 38347922)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }

    public static final void SliderImpl(Modifier modifier, final SliderState sliderState, final boolean z, Function1 function1, Function0 function0, final MutableInteractionSourceImpl mutableInteractionSourceImpl, Function3 function3, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i) {
        int i2;
        GapComposer gapComposer;
        ComposableLambdaImpl composableLambdaImpl2;
        boolean z2;
        Modifier suspendPointerInputElement;
        Orientation orientation;
        Function3 function32 = function3;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1457062396);
        if ((i & 6) == 0) {
            i2 = (gapComposer2.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer2.changedInstance(sliderState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gapComposer2.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gapComposer2.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= gapComposer2.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= gapComposer2.changed(mutableInteractionSourceImpl) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= gapComposer2.changedInstance(function32) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= gapComposer2.changedInstance(composableLambdaImpl) ? 8388608 : 4194304;
        }
        int i3 = i2;
        if (gapComposer2.shouldExecute(i3 & 1, (i3 & 4793491) != 4793490)) {
            if (function1 != null) {
                sliderState.onValueChangeInternal = function1;
            }
            if (function0 != null) {
                sliderState.onValueChangeFinishedInternal = function0;
            }
            sliderState.isRtl = gapComposer2.consume(CompositionLocalsKt.LocalLayoutDirection) == LayoutDirection.Rtl;
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = sliderState.valueState$delegate;
            int i4 = i3 >> 15;
            MutableState mutableStateCollectIsFocusedAsState = DatabaseDao_Impl.AnonymousClass17.collectIsFocusedAsState(mutableInteractionSourceImpl, gapComposer2, i4 & 14);
            Boolean bool = (Boolean) mutableStateCollectIsFocusedAsState.getValue();
            bool.getClass();
            sliderState.isFocused$delegate.setValue(bool);
            if (sliderState.orientation == Orientation.Horizontal && sliderState.isRtl) {
                z2 = true;
            } else {
                sliderState.isVertical();
                z2 = false;
            }
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            if (z) {
                PointerInputEventHandler pointerInputEventHandler = new PointerInputEventHandler() { // from class: androidx.compose.material3.SliderKt$sliderTapModifier$1
                    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
                        Object objCoroutineScope = AwaitKt.coroutineScope(new RealImageLoader.AnonymousClass2(pointerInputScope, mutableInteractionSourceImpl, sliderState, null, (byte) 19, false), continuation);
                        return objCoroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objCoroutineScope : Unit.INSTANCE;
                    }
                };
                PointerEvent pointerEvent = SuspendingPointerInputFilterKt.EmptyPointerEvent;
                suspendPointerInputElement = new SuspendPointerInputElement(sliderState, mutableInteractionSourceImpl, pointerInputEventHandler, 4);
            } else {
                suspendPointerInputElement = companion;
            }
            Orientation orientation2 = sliderState.orientation;
            boolean zBooleanValue = ((Boolean) sliderState.isDragging$delegate.getValue()).booleanValue();
            SliderState sliderState2 = sliderState.draggableState;
            boolean zChangedInstance = gapComposer2.changedInstance(sliderState);
            Object objRememberedValue = gapComposer2.rememberedValue();
            Object obj = Composer.Companion.Empty;
            if (zChangedInstance || objRememberedValue == obj) {
                orientation = orientation2;
                objRememberedValue = new InvalidationTracker$createFlow$2(sliderState, null, (byte) 2);
                gapComposer2.updateRememberedValue(objRememberedValue);
            } else {
                orientation = orientation2;
            }
            gapComposer = gapComposer2;
            byte b = 0;
            Modifier modifierDraggable$default = DraggableKt.draggable$default(companion, sliderState2, orientation, z, mutableInteractionSourceImpl, zBooleanValue, (Function3) objRememberedValue, z2, 32);
            final boolean z3 = z2;
            boolean zIsVertical = sliderState.isVertical();
            SliderComponents sliderComponents = SliderComponents.THUMB;
            Modifier modifierWrapContentHeight$default = zIsVertical ? SizeKt.wrapContentHeight$default(RulerKt.layoutId(companion, sliderComponents)) : SizeKt.wrapContentWidth$default(RulerKt.layoutId(companion, sliderComponents), 3);
            ((RippleThemeConfiguration) gapComposer.consume(RippleKt.LocalRippleThemeConfiguration)).getClass();
            gapComposer.startReplaceGroup(-1886324954);
            gapComposer.end(false);
            Density density = (Density) gapComposer.consume(CompositionLocalsKt.LocalDensity);
            HorizontalAlignmentLine horizontalAlignmentLine = InteractiveComponentSizeKt.MinimumInteractiveTopAlignmentLine;
            Modifier modifierSemantics = SemanticsModifierKt.semantics(modifier.then(MinimumInteractiveModifier.INSTANCE).then(new SizeElement(sliderState.isVertical() ? 16.0f : 4.0f, (12 & 2) != 0 ? Float.NaN : sliderState.isVertical() ? 4.0f : 16.0f, (12 & 4) != 0 ? Float.NaN : CropImageView.DEFAULT_ASPECT_RATIO, (12 & 8) != 0 ? Float.NaN : CropImageView.DEFAULT_ASPECT_RATIO, false)), false, new SliderKt$$ExternalSyntheticLambda8(z, sliderState, b));
            boolean zIsVertical2 = sliderState.isVertical();
            ClosedFloatRange closedFloatRange = sliderState.trackRange;
            Modifier modifierThen = modifierSemantics.then(zIsVertical2 ? AccessibilityUtilKt.IncreaseVerticalSemanticsBounds : AccessibilityUtilKt.IncreaseHorizontalSemanticsBounds);
            final float floatValue = parcelableSnapshotMutableFloatState.getFloatValue();
            final ClosedFloatRange closedFloatRange2 = new ClosedFloatRange(closedFloatRange._start, closedFloatRange._endInclusive);
            final int i5 = sliderState.steps;
            Modifier modifierFocusable = ImageKt.focusable(SemanticsModifierKt.semantics(modifierThen, true, new Function1() { // from class: androidx.compose.foundation.ProgressSemanticsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    Float fValueOf = Float.valueOf(floatValue);
                    ClosedFloatRange closedFloatRange3 = closedFloatRange2;
                    SemanticsPropertiesKt.setProgressBarRangeInfo((SemanticsPropertyReceiver) obj2, new ProgressBarRangeInfo(((Number) UuidKt.coerceIn(fValueOf, closedFloatRange3)).floatValue(), closedFloatRange3, i5));
                    return Unit.INSTANCE;
                }
            }), z, mutableInteractionSourceImpl);
            final int i6 = sliderState.steps;
            final ClosedFloatRange closedFloatRange3 = sliderState.trackRange;
            final float floatValue2 = parcelableSnapshotMutableFloatState.getFloatValue();
            boolean zChangedInstance2 = gapComposer.changedInstance(sliderState);
            Object objRememberedValue2 = gapComposer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == obj) {
                objRememberedValue2 = new SliderKt$$ExternalSyntheticLambda5(sliderState, (byte) 0);
                gapComposer.updateRememberedValue(objRememberedValue2);
            }
            final Function1 function12 = (Function1) objRememberedValue2;
            Modifier modifier2 = modifierWrapContentHeight$default;
            final Function0 function02 = sliderState.onValueChangeFinishedInternal;
            final boolean zIsVertical3 = sliderState.isVertical();
            if (i6 < 0) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$1("steps should be >= 0");
                return;
            }
            Modifier modifierThen2 = Key.onKeyEvent(modifierFocusable, new Function1() { // from class: androidx.compose.material3.SliderKt$slideOnKeyEvents$2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    KeyEvent keyEvent = ((androidx.compose.ui.input.key.KeyEvent) obj2).nativeKeyEvent;
                    if (!z) {
                        return Boolean.FALSE;
                    }
                    int iM581getTypeZmokQxo = Key.m581getTypeZmokQxo(keyEvent);
                    boolean z4 = zIsVertical3;
                    if (iM581getTypeZmokQxo != 2) {
                        if (iM581getTypeZmokQxo != 1) {
                            return Boolean.FALSE;
                        }
                        Function0 function03 = function02;
                        if (z4) {
                            long keyCode = keyEvent.getKeyCode() << 32;
                            if (!Key.m579equalsimpl0(keyCode, 81604378624L) && !Key.m579equalsimpl0(keyCode, -4294967300294967296L) && !Key.m579equalsimpl0(keyCode, 85899345920L) && !Key.m579equalsimpl0(keyCode, -4294967304589934592L) && !Key.m579equalsimpl0(keyCode, 523986010112L) && !Key.m579equalsimpl0(keyCode, -4294967317474836480L) && !Key.m579equalsimpl0(keyCode, 528280977408L) && !Key.m579equalsimpl0(keyCode, -4294967321769803776L) && !Key.m579equalsimpl0(keyCode, 395136991232L) && !Key.m579equalsimpl0(keyCode, -4294967326064771072L) && !Key.m579equalsimpl0(keyCode, 399431958528L) && !Key.m579equalsimpl0(keyCode, -4294967330359738368L)) {
                                return Boolean.FALSE;
                            }
                            if (function03 != null) {
                                function03.invoke();
                            }
                            return Boolean.TRUE;
                        }
                        long keyCode2 = keyEvent.getKeyCode() << 32;
                        if (!Key.m579equalsimpl0(keyCode2, 94489280512L) && !Key.m579equalsimpl0(keyCode2, -4294967313179869184L) && !Key.m579equalsimpl0(keyCode2, 90194313216L) && !Key.m579equalsimpl0(keyCode2, -4294967308884901888L) && !Key.m579equalsimpl0(keyCode2, 523986010112L) && !Key.m579equalsimpl0(keyCode2, -4294967317474836480L) && !Key.m579equalsimpl0(keyCode2, 528280977408L) && !Key.m579equalsimpl0(keyCode2, -4294967321769803776L) && !Key.m579equalsimpl0(keyCode2, 395136991232L) && !Key.m579equalsimpl0(keyCode2, -4294967326064771072L) && !Key.m579equalsimpl0(keyCode2, 399431958528L) && !Key.m579equalsimpl0(keyCode2, -4294967330359738368L)) {
                            return Boolean.FALSE;
                        }
                        if (function03 != null) {
                            function03.invoke();
                        }
                        return Boolean.TRUE;
                    }
                    ClosedFloatRange closedFloatRange4 = closedFloatRange3;
                    float f = closedFloatRange4._endInclusive;
                    float f2 = closedFloatRange4._start;
                    float fAbs = Math.abs(f - f2);
                    int i7 = i6;
                    float f3 = fAbs / (i7 > 0 ? i7 + 1 : 100);
                    int i8 = z3 ? -1 : 1;
                    boolean zM579equalsimpl0 = Key.m579equalsimpl0(keyEvent.getKeyCode() << 32, 523986010112L);
                    Function1 function13 = function12;
                    if (zM579equalsimpl0 || Key.m579equalsimpl0(keyEvent.getKeyCode() << 32, -4294967317474836480L)) {
                        function13.invoke(Float.valueOf(f2));
                        return Boolean.TRUE;
                    }
                    if (Key.m579equalsimpl0(keyEvent.getKeyCode() << 32, 528280977408L) || Key.m579equalsimpl0(keyEvent.getKeyCode() << 32, -4294967321769803776L)) {
                        function13.invoke(Float.valueOf(closedFloatRange4._endInclusive));
                        return Boolean.TRUE;
                    }
                    float f4 = floatValue2;
                    if (z4) {
                        long keyCode3 = keyEvent.getKeyCode() << 32;
                        if (Key.m579equalsimpl0(keyCode3, 81604378624L) || Key.m579equalsimpl0(keyCode3, -4294967300294967296L)) {
                            function13.invoke(UuidKt.coerceIn(Float.valueOf(f4 - (i8 * f3)), closedFloatRange4));
                            return Boolean.TRUE;
                        }
                        if (Key.m579equalsimpl0(keyCode3, 85899345920L) || Key.m579equalsimpl0(keyCode3, -4294967304589934592L)) {
                            function13.invoke(UuidKt.coerceIn(Float.valueOf((i8 * f3) + f4), closedFloatRange4));
                            return Boolean.TRUE;
                        }
                        if (Key.m579equalsimpl0(keyCode3, 395136991232L) || Key.m579equalsimpl0(keyCode3, -4294967326064771072L)) {
                            function13.invoke(UuidKt.coerceIn(Float.valueOf(f4 - ((UuidKt.coerceIn(r6 / 10, 1, 10) * i8) * f3)), closedFloatRange4));
                            return Boolean.TRUE;
                        }
                        if (!Key.m579equalsimpl0(keyCode3, 399431958528L) && !Key.m579equalsimpl0(keyCode3, -4294967330359738368L)) {
                            return Boolean.FALSE;
                        }
                        function13.invoke(UuidKt.coerceIn(Float.valueOf((UuidKt.coerceIn(r6 / 10, 1, 10) * i8 * f3) + f4), closedFloatRange4));
                        return Boolean.TRUE;
                    }
                    long keyCode4 = keyEvent.getKeyCode() << 32;
                    if (Key.m579equalsimpl0(keyCode4, 94489280512L) || Key.m579equalsimpl0(keyCode4, -4294967313179869184L)) {
                        function13.invoke(UuidKt.coerceIn(Float.valueOf((i8 * f3) + f4), closedFloatRange4));
                        return Boolean.TRUE;
                    }
                    if (Key.m579equalsimpl0(keyCode4, 90194313216L) || Key.m579equalsimpl0(keyCode4, -4294967308884901888L)) {
                        function13.invoke(UuidKt.coerceIn(Float.valueOf(f4 - (i8 * f3)), closedFloatRange4));
                        return Boolean.TRUE;
                    }
                    if (Key.m579equalsimpl0(keyCode4, 395136991232L) || Key.m579equalsimpl0(keyCode4, -4294967326064771072L)) {
                        function13.invoke(UuidKt.coerceIn(Float.valueOf((UuidKt.coerceIn(r6 / 10, 1, 10) * f3) + f4), closedFloatRange4));
                        return Boolean.TRUE;
                    }
                    if (!Key.m579equalsimpl0(keyCode4, 399431958528L) && !Key.m579equalsimpl0(keyCode4, -4294967330359738368L)) {
                        return Boolean.FALSE;
                    }
                    function13.invoke(UuidKt.coerceIn(Float.valueOf(f4 - (UuidKt.coerceIn(r6 / 10, 1, 10) * f3)), closedFloatRange4));
                    return Boolean.TRUE;
                }
            }).then(suspendPointerInputElement).then(modifierDraggable$default);
            boolean zChanged = gapComposer.changed(false) | gapComposer.changed(mutableStateCollectIsFocusedAsState) | gapComposer.changedInstance(sliderState);
            Object objRememberedValue3 = gapComposer.rememberedValue();
            if (zChanged || objRememberedValue3 == obj) {
                objRememberedValue3 = new SliderKt$SliderImpl$3$1(sliderState, mutableStateCollectIsFocusedAsState);
                gapComposer.updateRememberedValue(objRememberedValue3);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objRememberedValue3;
            int iHashCode = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier = ZIndexModifierKt.materializeModifier(gapComposer, modifierThen2);
            ComposeUiNode.Companion.getClass();
            gapComposer.startReusableNode();
            boolean z4 = gapComposer.inserting;
            Function0 function03 = LayoutNode.Constructor;
            if (z4) {
                gapComposer.createNode(function03);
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
            Modifier modifierThen3 = modifier2.then(companion);
            boolean zChanged2 = gapComposer.changed(false) | gapComposer.changed(mutableStateCollectIsFocusedAsState) | gapComposer.changed(density) | gapComposer.changedInstance(sliderState);
            Object objRememberedValue4 = gapComposer.rememberedValue();
            if (zChanged2 || objRememberedValue4 == obj) {
                objRememberedValue4 = new SliderKt$$ExternalSyntheticLambda5(density, sliderState, mutableStateCollectIsFocusedAsState);
                gapComposer.updateRememberedValue(objRememberedValue4);
            }
            Modifier modifierOnSizeChanged = RulerKt.onSizeChanged(modifierThen3, (Function1) objRememberedValue4);
            BiasAlignment biasAlignment = Alignment.Companion.TopStart;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int iHashCode2 = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope2 = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier2 = ZIndexModifierKt.materializeModifier(gapComposer, modifierOnSizeChanged);
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(function03);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy, updater$$ExternalSyntheticLambda0);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope2, updater$$ExternalSyntheticLambda02);
            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode2, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier2, updater$$ExternalSyntheticLambda04);
            int i7 = (i3 >> 3) & 14;
            function32 = function3;
            function32.invoke(sliderState, gapComposer, Integer.valueOf((i4 & 112) | i7));
            gapComposer.end(true);
            Modifier modifierLayoutId = RulerKt.layoutId(companion, SliderComponents.TRACK);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int iHashCode3 = Long.hashCode(gapComposer.compositeKeyHashCode);
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMapCurrentCompositionLocalScope3 = gapComposer.currentCompositionLocalScope();
            Modifier modifierMaterializeModifier3 = ZIndexModifierKt.materializeModifier(gapComposer, modifierLayoutId);
            gapComposer.startReusableNode();
            if (gapComposer.inserting) {
                gapComposer.createNode(function03);
            } else {
                gapComposer.useNode();
            }
            Stack.m390setimpl(gapComposer, measurePolicyMaybeCachedBoxMeasurePolicy2, updater$$ExternalSyntheticLambda0);
            Stack.m390setimpl(gapComposer, persistentCompositionLocalHashMapCurrentCompositionLocalScope3, updater$$ExternalSyntheticLambda02);
            IntIntPair$$ExternalSyntheticOutline0.m(iHashCode3, gapComposer, updater$$ExternalSyntheticLambda03, gapComposer);
            Stack.m390setimpl(gapComposer, modifierMaterializeModifier3, updater$$ExternalSyntheticLambda04);
            composableLambdaImpl2 = composableLambdaImpl;
            composableLambdaImpl2.invoke(sliderState, gapComposer, Integer.valueOf(((i3 >> 18) & 112) | i7));
            gapComposer.end(true);
            gapComposer.end(true);
        } else {
            gapComposer = gapComposer2;
            composableLambdaImpl2 = composableLambdaImpl;
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new MenuKt$$ExternalSyntheticLambda1(modifier, sliderState, z, function1, function0, mutableInteractionSourceImpl, function32, composableLambdaImpl2, i);
        }
    }

    /* renamed from: ThumbContent-9LiSoMs, reason: not valid java name */
    public static final void m336ThumbContent9LiSoMs(final MutableInteractionSourceImpl mutableInteractionSourceImpl, final Modifier modifier, final SliderColors sliderColors, final boolean z, final long j, Composer composer, final int i) {
        int i2;
        long jFloatToRawIntBits;
        GapComposer gapComposer = (GapComposer) composer;
        gapComposer.startRestartGroup(-1844845435);
        if ((i & 6) == 0) {
            i2 = (gapComposer.changed(mutableInteractionSourceImpl) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= gapComposer.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= gapComposer.changed(sliderColors) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= gapComposer.changed(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= gapComposer.changed(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= gapComposer.changed(false) ? 131072 : 65536;
        }
        if (gapComposer.shouldExecute(i2 & 1, (74899 & i2) != 74898)) {
            Object objRememberedValue = gapComposer.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer.Companion.Empty;
            if (objRememberedValue == neverEqualPolicy) {
                objRememberedValue = Fragment$5$$ExternalSyntheticOutline0.m(gapComposer);
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) objRememberedValue;
            boolean z2 = (i2 & 14) == 4;
            Object objRememberedValue2 = gapComposer.rememberedValue();
            if (z2 || objRememberedValue2 == neverEqualPolicy) {
                objRememberedValue2 = new SliderState.AnonymousClass2(mutableInteractionSourceImpl, snapshotStateList, null, (byte) 18);
                gapComposer.updateRememberedValue(objRememberedValue2);
            }
            Stack.LaunchedEffect(gapComposer, mutableInteractionSourceImpl, (Function2) objRememberedValue2);
            if (snapshotStateList.isEmpty()) {
                jFloatToRawIntBits = j;
            } else {
                float fM802getWidthD9Ej5fM = DpSize.m802getWidthD9Ej5fM(j) / 2.0f;
                float fM801getHeightD9Ej5fM = CropImageView.DEFAULT_ASPECT_RATIO;
                float fM802getWidthD9Ej5fM2 = fM802getWidthD9Ej5fM + CropImageView.DEFAULT_ASPECT_RATIO;
                if ((2 & 1) != 0) {
                    fM802getWidthD9Ej5fM2 = DpSize.m802getWidthD9Ej5fM(j);
                }
                if ((2 & 2) != 0) {
                    fM801getHeightD9Ej5fM = DpSize.m801getHeightD9Ej5fM(j);
                }
                jFloatToRawIntBits = (Float.floatToRawIntBits(fM801getHeightD9Ej5fM) & 4294967295L) | (Float.floatToRawIntBits(fM802getWidthD9Ej5fM2) << 32);
            }
            FillElement fillElement = SizeKt.FillWholeMaxWidth;
            Modifier modifierThen = SizeKt.m152sizeVpY3zN4(modifier, DpSize.m802getWidthD9Ej5fM(j), DpSize.m801getHeightD9Ej5fM(j)).then(new HoverableElement(mutableInteractionSourceImpl));
            PointerIcon.Companion.getClass();
            Modifier modifierThen2 = modifierThen.then(new PointerHoverIconModifierElement(PointerIconKt.pointerIconHand));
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
            OffsetKt.Spacer(gapComposer, ImageKt.m39backgroundbw27NRU(SizeKt.m152sizeVpY3zN4(Modifier.Companion.$$INSTANCE, DpSize.m802getWidthD9Ej5fM(jFloatToRawIntBits), DpSize.m801getHeightD9Ej5fM(jFloatToRawIntBits)), z ? sliderColors.thumbColor : sliderColors.disabledThumbColor, ShapesKt.getValue(6, gapComposer)));
            gapComposer.end(true);
        } else {
            gapComposer.skipToGroupEnd();
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
            recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.SliderKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    SliderKt.m336ThumbContent9LiSoMs(mutableInteractionSourceImpl, modifier, sliderColors, z, j, (Composer) obj, Stack.updateChangedFlags(i | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final float snapValueToTick(float f, float f2, float f3, float[] fArr) {
        Float fValueOf;
        if (fArr.length == 0) {
            fValueOf = null;
        } else {
            float f4 = fArr[0];
            int i = 1;
            int length = fArr.length - 1;
            if (length == 0) {
                fValueOf = Float.valueOf(f4);
            } else {
                float fAbs = Math.abs(LifecyclesKt.lerp(f2, f3, f4) - f);
                if (1 <= length) {
                    while (true) {
                        float f5 = fArr[i];
                        float fAbs2 = Math.abs(LifecyclesKt.lerp(f2, f3, f5) - f);
                        if (Float.compare(fAbs, fAbs2) > 0) {
                            f4 = f5;
                            fAbs = fAbs2;
                        }
                        if (i == length) {
                            break;
                        }
                        i++;
                    }
                }
                fValueOf = Float.valueOf(f4);
            }
        }
        return fValueOf != null ? LifecyclesKt.lerp(f2, f3, fValueOf.floatValue()) : f;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Slider(SliderState sliderState, Modifier modifier, boolean z, Function1 function1, Function0 function0, SliderColors sliderColors, MutableInteractionSourceImpl mutableInteractionSourceImpl, Function3 function3, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i, int i2) {
        int i3;
        Function1 function12;
        int i4;
        Function0 function02;
        SliderColors sliderColorsColors;
        int i5;
        MutableInteractionSourceImpl mutableInteractionSourceImpl2;
        int i6;
        Function3 function3RememberComposableLambda;
        int i7;
        Function1 function13;
        Function0 function03;
        GapComposer gapComposer;
        SliderColors sliderColors2;
        MutableInteractionSourceImpl mutableInteractionSourceImpl3;
        Function3 function32;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(1063586191);
        if ((i & 6) == 0) {
            i3 = (gapComposer2.changedInstance(sliderState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= gapComposer2.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= gapComposer2.changed(z) ? 256 : 128;
        }
        int i8 = i2 & 8;
        if (i8 != 0) {
            i3 |= 3072;
        } else {
            if ((i & 3072) == 0) {
                function12 = function1;
                i3 |= gapComposer2.changedInstance(function12) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else {
                if ((i & 24576) == 0) {
                    function02 = function0;
                    i3 |= gapComposer2.changedInstance(function02) ? 16384 : 8192;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        sliderColorsColors = sliderColors;
                        int i9 = gapComposer2.changed(sliderColorsColors) ? 131072 : 65536;
                        i3 |= i9;
                    } else {
                        sliderColorsColors = sliderColors;
                    }
                    i3 |= i9;
                } else {
                    sliderColorsColors = sliderColors;
                }
                i5 = i2 & 64;
                if (i5 != 0) {
                    i3 |= 1572864;
                } else {
                    if ((1572864 & i) == 0) {
                        mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                        i3 |= gapComposer2.changed(mutableInteractionSourceImpl2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
                    }
                    i6 = i2 & 128;
                    if (i6 != 0) {
                        if ((12582912 & i) == 0) {
                            function3RememberComposableLambda = function3;
                            i3 |= gapComposer2.changedInstance(function3RememberComposableLambda) ? 8388608 : 4194304;
                        }
                        int i10 = i3;
                        if ((i & 100663296) == 0) {
                            i7 = i10 | (gapComposer2.changedInstance(composableLambdaImpl) ? 67108864 : 33554432);
                        } else {
                            i7 = i10;
                        }
                        byte b = 1;
                        if (gapComposer2.shouldExecute(i7 & 1, (i7 & 38347923) != 38347922)) {
                            gapComposer2.startDefaults();
                            if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                                if (i8 != 0) {
                                    function12 = null;
                                }
                                if (i4 != 0) {
                                    function02 = null;
                                }
                                if ((i2 & 32) != 0) {
                                    SliderDefaults sliderDefaults = SliderDefaults.INSTANCE;
                                    i7 &= -458753;
                                    sliderColorsColors = SliderDefaults.colors(gapComposer2);
                                }
                                if (i5 != 0) {
                                    Object objRememberedValue = gapComposer2.rememberedValue();
                                    if (objRememberedValue == Composer.Companion.Empty) {
                                        objRememberedValue = IntIntPair$$ExternalSyntheticOutline0.m(gapComposer2);
                                    }
                                    mutableInteractionSourceImpl2 = (MutableInteractionSourceImpl) objRememberedValue;
                                }
                                if (i6 != 0) {
                                    function3RememberComposableLambda = Expect_jvmKt.rememberComposableLambda(-1018759489, new SliderKt$$ExternalSyntheticLambda0(mutableInteractionSourceImpl2, sliderColorsColors, z, b), gapComposer2);
                                }
                            } else {
                                gapComposer2.skipToGroupEnd();
                                if ((i2 & 32) != 0) {
                                    i7 &= -458753;
                                }
                            }
                            Function1 function14 = function12;
                            Function0 function04 = function02;
                            SliderColors sliderColors3 = sliderColorsColors;
                            MutableInteractionSourceImpl mutableInteractionSourceImpl4 = mutableInteractionSourceImpl2;
                            Function3 function33 = function3RememberComposableLambda;
                            int i11 = i7;
                            gapComposer2.endDefaults();
                            if (sliderState.steps >= 0) {
                                int i12 = i11 >> 3;
                                SliderImpl(modifier, sliderState, z, function14, function04, mutableInteractionSourceImpl4, function33, composableLambdaImpl, gapComposer2, (i11 & 57344) | (i12 & 14) | ((i11 << 3) & 112) | (i11 & 896) | (i11 & 7168) | (458752 & i12) | (3670016 & i12) | (i12 & 29360128));
                                mutableInteractionSourceImpl3 = mutableInteractionSourceImpl4;
                                gapComposer = gapComposer2;
                                function03 = function04;
                                function32 = function33;
                                sliderColors2 = sliderColors3;
                                function13 = function14;
                            } else {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$1("steps should be >= 0");
                                return;
                            }
                        } else {
                            gapComposer2.skipToGroupEnd();
                            function13 = function12;
                            function03 = function02;
                            gapComposer = gapComposer2;
                            sliderColors2 = sliderColorsColors;
                            mutableInteractionSourceImpl3 = mutableInteractionSourceImpl2;
                            function32 = function3RememberComposableLambda;
                        }
                        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                        if (recomposeScopeImplEndRestartGroup != null) {
                            recomposeScopeImplEndRestartGroup.block = new SliderKt$$ExternalSyntheticLambda4(sliderState, modifier, z, function13, function03, sliderColors2, mutableInteractionSourceImpl3, function32, composableLambdaImpl, i, i2);
                            return;
                        }
                        return;
                    }
                    i3 |= 12582912;
                    function3RememberComposableLambda = function3;
                    int i102 = i3;
                    if ((i & 100663296) == 0) {
                    }
                    byte b2 = 1;
                    if (gapComposer2.shouldExecute(i7 & 1, (i7 & 38347923) != 38347922)) {
                    }
                    recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                    if (recomposeScopeImplEndRestartGroup != null) {
                    }
                }
                mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                i6 = i2 & 128;
                if (i6 != 0) {
                }
                function3RememberComposableLambda = function3;
                int i1022 = i3;
                if ((i & 100663296) == 0) {
                }
                byte b22 = 1;
                if (gapComposer2.shouldExecute(i7 & 1, (i7 & 38347923) != 38347922)) {
                }
                recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
                if (recomposeScopeImplEndRestartGroup != null) {
                }
            }
            function02 = function0;
            if ((196608 & i) == 0) {
            }
            i5 = i2 & 64;
            if (i5 != 0) {
            }
            mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
            i6 = i2 & 128;
            if (i6 != 0) {
            }
            function3RememberComposableLambda = function3;
            int i10222 = i3;
            if ((i & 100663296) == 0) {
            }
            byte b222 = 1;
            if (gapComposer2.shouldExecute(i7 & 1, (i7 & 38347923) != 38347922)) {
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup != null) {
            }
        }
        function12 = function1;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        function02 = function0;
        if ((196608 & i) == 0) {
        }
        i5 = i2 & 64;
        if (i5 != 0) {
        }
        mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
        i6 = i2 & 128;
        if (i6 != 0) {
        }
        function3RememberComposableLambda = function3;
        int i102222 = i3;
        if ((i & 100663296) == 0) {
        }
        byte b2222 = 1;
        if (gapComposer2.shouldExecute(i7 & 1, (i7 & 38347923) != 38347922)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup != null) {
        }
    }
}
