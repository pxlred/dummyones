package androidx.compose.material3;

import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.internal.AccessibilityUtilKt;
import androidx.compose.material3.internal.Icons$Filled;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.GapComposer;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Stack;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.unit.Density;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.websocket.WebSocketDeflateExtensionKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class WavyProgressIndicatorKt {
    public static final TweenSpec IncreasingAmplitudeAnimationSpec = ArcSplineKt.tween$default(CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION, 0, new CubicBezierEasing(0.2f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), 2);
    public static final TweenSpec DecreasingAmplitudeAnimationSpec = ArcSplineKt.tween$default(CropImageView.DEFAULT_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION, 0, new CubicBezierEasing(0.3f, CropImageView.DEFAULT_ASPECT_RATIO, 0.8f, 0.15f), 2);

    /* JADX WARN: Removed duplicated region for block: B:129:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00da  */
    /* renamed from: LinearWavyProgressIndicator-1YwxWKA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m364LinearWavyProgressIndicator1YwxWKA(final Function0 function0, Modifier modifier, long j, long j2, Stroke stroke, Stroke stroke2, float f, float f2, Function1 function1, float f3, float f4, Composer composer, final int i, final int i2) {
        int i3;
        long value;
        long value2;
        int i4;
        int i5;
        int i6;
        Function1 function12;
        float f5;
        Modifier modifier2;
        final long j3;
        final long j4;
        final Function1 function13;
        final float f6;
        final float f7;
        final float f8;
        final Stroke stroke3;
        final Stroke stroke4;
        GapComposer gapComposer;
        final float f9;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup;
        int i7;
        Function1 function14;
        float f10;
        float f11;
        float f12;
        Function1 function15;
        long j5;
        int i8;
        Stroke stroke5 = stroke;
        Stroke stroke6 = stroke2;
        GapComposer gapComposer2 = (GapComposer) composer;
        gapComposer2.startRestartGroup(2019304030);
        if ((i & 6) == 0) {
            i3 = (gapComposer2.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 4) == 0) {
            value = j;
            int i9 = gapComposer2.changed(value) ? 256 : 128;
            int i10 = i3 | i9;
            if ((i & 3072) != 0) {
                if ((i2 & 8) == 0) {
                    value2 = j2;
                    int i11 = gapComposer2.changed(value2) ? 2048 : 1024;
                    i10 |= i11;
                } else {
                    value2 = j2;
                }
                i10 |= i11;
            } else {
                value2 = j2;
            }
            if ((i2 & 16) != 0) {
                i4 = 8192;
            } else {
                if ((32768 & i) == 0 ? gapComposer2.changed(stroke5) : gapComposer2.changedInstance(stroke5)) {
                    i4 = 16384;
                }
            }
            int i12 = i10 | i4;
            if ((i2 & 32) != 0) {
                i5 = 65536;
            } else {
                if ((262144 & i) == 0 ? gapComposer2.changed(stroke6) : gapComposer2.changedInstance(stroke6)) {
                    i5 = 131072;
                }
            }
            i6 = i12 | i5 | 4718592;
            if ((100663296 & i) != 0) {
                if ((i2 & 256) == 0) {
                    function12 = function1;
                    int i13 = gapComposer2.changedInstance(function12) ? 67108864 : 33554432;
                    i6 |= i13;
                } else {
                    function12 = function1;
                }
                i6 |= i13;
            } else {
                function12 = function1;
            }
            if ((805306368 & i) != 0) {
                if ((i2 & 512) == 0) {
                    f5 = f3;
                    if (gapComposer2.changed(f5)) {
                        i8 = 536870912;
                    }
                    i6 |= i8;
                } else {
                    f5 = f3;
                }
                i8 = WebSocketDeflateExtensionKt.MAX_INFLATED_FRAME_SIZE;
                i6 |= i8;
            } else {
                f5 = f3;
            }
            if (gapComposer2.shouldExecute(i6 & 1, (306783379 & i6) == 306783378)) {
                modifier2 = modifier;
                gapComposer2.skipToGroupEnd();
                j3 = value;
                j4 = value2;
                function13 = function12;
                f6 = f5;
                f7 = f;
                f8 = f2;
                stroke3 = stroke5;
                stroke4 = stroke6;
                gapComposer = gapComposer2;
                f9 = f4;
            } else {
                gapComposer2.startDefaults();
                if ((i & 1) == 0 || gapComposer2.getDefaultsInvalid()) {
                    if ((i2 & 4) != 0) {
                        float f13 = WavyProgressIndicatorDefaults.LinearDeterminateWavelength;
                        value = ColorSchemeKt.getValue(25, gapComposer2);
                        i6 &= -897;
                    }
                    if ((i2 & 8) != 0) {
                        float f14 = WavyProgressIndicatorDefaults.LinearDeterminateWavelength;
                        value2 = ColorSchemeKt.getValue(31, gapComposer2);
                        i6 &= -7169;
                    }
                    if ((i2 & 16) != 0) {
                        float f15 = WavyProgressIndicatorDefaults.LinearDeterminateWavelength;
                        i6 &= -57345;
                        stroke5 = new Stroke(((Density) gapComposer2.consume(CompositionLocalsKt.LocalDensity)).mo81toPx0680j_4(4.0f), CropImageView.DEFAULT_ASPECT_RATIO, 1, 0, 26);
                    }
                    if ((i2 & 32) != 0) {
                        float f16 = WavyProgressIndicatorDefaults.LinearDeterminateWavelength;
                        stroke6 = new Stroke(((Density) gapComposer2.consume(CompositionLocalsKt.LocalDensity)).mo81toPx0680j_4(4.0f), CropImageView.DEFAULT_ASPECT_RATIO, 1, 0, 26);
                        i6 &= -458753;
                    }
                    float f17 = WavyProgressIndicatorDefaults.LinearIndicatorTrackGapSize;
                    float f18 = WavyProgressIndicatorDefaults.LinearTrackStopIndicatorSize;
                    i7 = i6 & (-33030145);
                    if ((i2 & 256) != 0) {
                        function14 = WavyProgressIndicatorDefaults.indicatorAmplitude;
                        i7 = i6 & (-267911169);
                    } else {
                        function14 = function12;
                    }
                    if ((i2 & 512) != 0) {
                        f10 = WavyProgressIndicatorDefaults.LinearDeterminateWavelength;
                        i7 &= -1879048193;
                    } else {
                        f10 = f5;
                    }
                    f7 = f17;
                    f8 = f18;
                    f11 = f10;
                    f12 = f11;
                    stroke4 = stroke6;
                    function15 = function14;
                    j5 = value;
                    j4 = value2;
                } else {
                    gapComposer2.skipToGroupEnd();
                    if ((i2 & 4) != 0) {
                        i6 &= -897;
                    }
                    if ((i2 & 8) != 0) {
                        i6 &= -7169;
                    }
                    if ((i2 & 16) != 0) {
                        i6 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        i6 &= -458753;
                    }
                    int i14 = i6 & (-33030145);
                    if ((i2 & 256) != 0) {
                        i14 = i6 & (-267911169);
                    }
                    if ((i2 & 512) != 0) {
                        i14 &= -1879048193;
                    }
                    f12 = f4;
                    j5 = value;
                    j4 = value2;
                    i7 = i14;
                    stroke4 = stroke6;
                    function15 = function12;
                    f11 = f5;
                    f7 = f;
                    f8 = f2;
                }
                stroke3 = stroke5;
                gapComposer2.endDefaults();
                modifier2 = modifier;
                Modifier modifierThen = modifier2.then(AccessibilityUtilKt.IncreaseVerticalSemanticsBounds);
                Function1 function16 = function15;
                long j6 = j5;
                boolean z = (i7 & 14) == 4;
                Object objRememberedValue = gapComposer2.rememberedValue();
                if (z || objRememberedValue == Composer.Companion.Empty) {
                    objRememberedValue = new AppBarKt$$ExternalSyntheticLambda8(function0, (byte) 8);
                    gapComposer2.updateRememberedValue(objRememberedValue);
                }
                j3 = j6;
                OffsetKt.Spacer(gapComposer2, Icons$Filled.m374linearWavyProgressIndicatorbMBChCs(ClipKt.clipToBounds(SizeKt.m152sizeVpY3zN4(SemanticsModifierKt.semantics(modifierThen, true, (Function1) objRememberedValue), WavyProgressIndicatorDefaults.LinearContainerWidth, WavyProgressIndicatorDefaults.LinearContainerHeight)), function0, function16, j3, j4, stroke3, stroke4, f7, f8, f11, f12));
                gapComposer = gapComposer2;
                f9 = f12;
                f6 = f11;
                function13 = function16;
            }
            recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                final Modifier modifier3 = modifier2;
                recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.WavyProgressIndicatorKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iUpdateChangedFlags = Stack.updateChangedFlags(i | 1);
                        WavyProgressIndicatorKt.m364LinearWavyProgressIndicator1YwxWKA(function0, modifier3, j3, j4, stroke3, stroke4, f7, f8, function13, f6, f9, (Composer) obj, iUpdateChangedFlags, i2);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        value = j;
        int i102 = i3 | i9;
        if ((i & 3072) != 0) {
        }
        if ((i2 & 16) != 0) {
        }
        int i122 = i102 | i4;
        if ((i2 & 32) != 0) {
        }
        i6 = i122 | i5 | 4718592;
        if ((100663296 & i) != 0) {
        }
        if ((805306368 & i) != 0) {
        }
        if (gapComposer2.shouldExecute(i6 & 1, (306783379 & i6) == 306783378)) {
        }
        recomposeScopeImplEndRestartGroup = gapComposer.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
        }
    }
}
