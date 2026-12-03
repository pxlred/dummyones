package androidx.compose.material3.internal;

import android.graphics.Path;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPathMeasure;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.emoji2.text.EmojiProcessor;
import com.metrolist.music.ui.player.MiniPlayerKt$NewMiniPlayer$2$1$1$4$1;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.StandaloneCoroutine;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class DeterminateLinearWavyProgressNode$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ DeterminateLinearWavyProgressNode f$0;

    public /* synthetic */ DeterminateLinearWavyProgressNode$$ExternalSyntheticLambda0(DeterminateLinearWavyProgressNode determinateLinearWavyProgressNode, byte b) {
        this.$r8$classId = b;
        this.f$0 = determinateLinearWavyProgressNode;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c0  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        byte b;
        DeterminateLinearWavyProgressNode determinateLinearWavyProgressNode;
        LayoutNodeDrawScope layoutNodeDrawScope;
        float f;
        char c;
        float fMax;
        float f2;
        float f3;
        boolean z;
        float f4;
        float f5;
        byte b2 = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        DeterminateLinearWavyProgressNode determinateLinearWavyProgressNode2 = this.f$0;
        switch (b2) {
            case 0:
                byte b3 = 2;
                CacheDrawScope cacheDrawScope = (CacheDrawScope) obj;
                float fFloatValue = ((Number) determinateLinearWavyProgressNode2.progress.invoke()).floatValue();
                if (fFloatValue < CropImageView.DEFAULT_ASPECT_RATIO) {
                    fFloatValue = CropImageView.DEFAULT_ASPECT_RATIO;
                }
                float fFloatValue2 = ((Number) determinateLinearWavyProgressNode2.amplitude.invoke(Float.valueOf(fFloatValue > 1.0f ? 1.0f : fFloatValue))).floatValue();
                float f6 = fFloatValue2 < CropImageView.DEFAULT_ASPECT_RATIO ? 0.0f : fFloatValue2;
                float f7 = f6 > 1.0f ? 1.0f : f6;
                Animatable animatableAnimatable$default = determinateLinearWavyProgressNode2.amplitudeAnimatable;
                if (animatableAnimatable$default == null) {
                    animatableAnimatable$default = ArcSplineKt.Animatable$default(f7);
                    determinateLinearWavyProgressNode2.amplitudeAnimatable = animatableAnimatable$default;
                }
                if (determinateLinearWavyProgressNode2.isAttached && ((Number) animatableAnimatable$default.targetValue$delegate.getValue()).floatValue() != f7) {
                    StandaloneCoroutine standaloneCoroutine = determinateLinearWavyProgressNode2.amplitudeAnimationJob;
                    if (standaloneCoroutine != null) {
                        b = 1;
                        if (standaloneCoroutine.isCompleted()) {
                        }
                    } else {
                        b = 1;
                    }
                    determinateLinearWavyProgressNode2.amplitudeAnimationJob = AwaitKt.launch$default(determinateLinearWavyProgressNode2.getCoroutineScope(), null, null, new MiniPlayerKt$NewMiniPlayer$2$1$1$4$1(animatableAnimatable$default, f7, null, b), 3);
                }
                return cacheDrawScope.onDrawWithContent(new DeterminateLinearWavyProgressNode$$ExternalSyntheticLambda0(determinateLinearWavyProgressNode2, b3));
            case 1:
                determinateLinearWavyProgressNode2.waveOffset.setFloatValue(((Number) ((Animatable) obj).getValue()).floatValue() % 1.0f);
                return unit;
            default:
                LayoutNodeDrawScope layoutNodeDrawScope2 = (LayoutNodeDrawScope) obj;
                Animatable animatable = determinateLinearWavyProgressNode2.amplitudeAnimatable;
                LinearProgressDrawingCache linearProgressDrawingCache = determinateLinearWavyProgressNode2.progressDrawingCache;
                float fFloatValue3 = animatable != null ? ((Number) animatable.getValue()).floatValue() : 0.0f;
                long jMo556getSizeNHjbRc = layoutNodeDrawScope2.canvasDrawScope.mo556getSizeNHjbRc();
                float f8 = determinateLinearWavyProgressNode2.wavelength;
                CanvasDrawScope canvasDrawScope = layoutNodeDrawScope2.canvasDrawScope;
                float fMo81toPx0680j_4 = layoutNodeDrawScope2.mo81toPx0680j_4(f8);
                float[] progressFractions = determinateLinearWavyProgressNode2.getProgressFractions();
                float floatValue = fFloatValue3 > CropImageView.DEFAULT_ASPECT_RATIO ? determinateLinearWavyProgressNode2.waveOffset.getFloatValue() : 0.0f;
                float fMo81toPx0680j_42 = layoutNodeDrawScope2.mo81toPx0680j_4(determinateLinearWavyProgressNode2.gapSize);
                Stroke stroke = determinateLinearWavyProgressNode2.stroke;
                Stroke stroke2 = determinateLinearWavyProgressNode2.trackStroke;
                float f9 = 1.0f;
                AndroidPathMeasure androidPathMeasure = linearProgressDrawingCache.pathMeasure;
                AndroidPath androidPath = linearProgressDrawingCache.trackPathToDraw;
                if (linearProgressDrawingCache.currentProgressFractions == null) {
                    linearProgressDrawingCache.currentProgressFractions = new float[progressFractions.length];
                    int length = progressFractions.length / 2;
                    layoutNodeDrawScope = layoutNodeDrawScope2;
                    AndroidPath[] androidPathArr = new AndroidPath[length];
                    determinateLinearWavyProgressNode = determinateLinearWavyProgressNode2;
                    for (int i = 0; i < length; i++) {
                        androidPathArr[i] = AndroidPath_androidKt.Path();
                    }
                    linearProgressDrawingCache.progressPathsToDraw = androidPathArr;
                } else {
                    determinateLinearWavyProgressNode = determinateLinearWavyProgressNode2;
                    layoutNodeDrawScope = layoutNodeDrawScope2;
                }
                AndroidPath androidPath2 = linearProgressDrawingCache.fullProgressPath;
                float f10 = fFloatValue3;
                if (Size.m447equalsimpl0(linearProgressDrawingCache.currentSize, jMo556getSizeNHjbRc) && linearProgressDrawingCache.currentWavelength == fMo81toPx0680j_4 && Intrinsics.areEqual(linearProgressDrawingCache.currentStroke, stroke) && Intrinsics.areEqual(linearProgressDrawingCache.currentTrackStroke, stroke2) && linearProgressDrawingCache.currentIndicatorTrackGapSize == fMo81toPx0680j_42) {
                    float f11 = linearProgressDrawingCache.currentAmplitude;
                    if ((f11 != CropImageView.DEFAULT_ASPECT_RATIO && f10 != CropImageView.DEFAULT_ASPECT_RATIO) || (f11 == CropImageView.DEFAULT_ASPECT_RATIO && f10 == CropImageView.DEFAULT_ASPECT_RATIO)) {
                        z = false;
                        f = 2.0f;
                        c = ' ';
                    }
                } else {
                    float f12 = fMo81toPx0680j_42;
                    f = 2.0f;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jMo556getSizeNHjbRc & 4294967295L));
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jMo556getSizeNHjbRc >> 32));
                    int i2 = stroke.cap;
                    float f13 = stroke.width;
                    if (!(i2 == 0 && stroke2.cap == 0) && fIntBitsToFloat <= fIntBitsToFloat2) {
                        c = ' ';
                        fMax = Math.max(f13 / 2.0f, stroke2.width / 2.0f);
                    } else {
                        c = ' ';
                        fMax = 0.0f;
                    }
                    linearProgressDrawingCache.currentStrokeCapWidth = fMax;
                    androidPath2.rewind();
                    androidPath2.moveTo(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
                    if (f10 == CropImageView.DEFAULT_ASPECT_RATIO) {
                        androidPath2.lineTo(fIntBitsToFloat2, CropImageView.DEFAULT_ASPECT_RATIO);
                        f2 = fIntBitsToFloat;
                        f3 = 0.0f;
                    } else {
                        float f14 = fMo81toPx0680j_4 / 2.0f;
                        float f15 = fIntBitsToFloat - f13;
                        float f16 = (fMo81toPx0680j_4 * 2.0f) + fIntBitsToFloat2;
                        float f17 = f14;
                        float f18 = f14 / 2.0f;
                        while (f17 <= f16) {
                            androidPath2.internalPath.quadTo(f18, f15, f17, CropImageView.DEFAULT_ASPECT_RATIO);
                            f17 += f14;
                            f18 += f14;
                            f15 *= -1.0f;
                            f12 = f12;
                            fIntBitsToFloat = fIntBitsToFloat;
                        }
                        f2 = fIntBitsToFloat;
                        f3 = CropImageView.DEFAULT_ASPECT_RATIO;
                    }
                    float f19 = f12;
                    androidPath2.m472translatek4lQ0M((Float.floatToRawIntBits(f3) << c) | (Float.floatToRawIntBits(f2 / 2.0f) & 4294967295L));
                    androidPathMeasure.setPath(androidPath2);
                    float length2 = androidPathMeasure.internalPathMeasure.getLength();
                    Rect bounds = androidPath2.getBounds();
                    linearProgressDrawingCache.progressPathScale = length2 / ((bounds.right - bounds.left) + 1.0E-8f);
                    linearProgressDrawingCache.currentSize = jMo556getSizeNHjbRc;
                    linearProgressDrawingCache.currentWavelength = fMo81toPx0680j_4;
                    linearProgressDrawingCache.currentStroke = stroke;
                    linearProgressDrawingCache.currentTrackStroke = stroke2;
                    linearProgressDrawingCache.currentIndicatorTrackGapSize = f19;
                    z = true;
                }
                if (Size.m447equalsimpl0(linearProgressDrawingCache.currentSize, 9205357640488583168L)) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$1("updateDrawPaths was called before updateFullPaths");
                } else {
                    AndroidPath[] androidPathArr2 = linearProgressDrawingCache.progressPathsToDraw;
                    androidPathArr2.getClass();
                    if (androidPathArr2.length == progressFractions.length / 2) {
                        if (z || !Arrays.equals(linearProgressDrawingCache.currentProgressFractions, progressFractions) || linearProgressDrawingCache.currentAmplitude != f10 || linearProgressDrawingCache.currentWaveOffset != floatValue) {
                            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (linearProgressDrawingCache.currentSize >> c));
                            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (linearProgressDrawingCache.currentSize & 4294967295L)) / f;
                            float fMin = linearProgressDrawingCache.currentIndicatorTrackGapSize;
                            float f20 = fIntBitsToFloat3 - linearProgressDrawingCache.currentStrokeCapWidth;
                            androidPath.rewind();
                            androidPath.moveTo(f20, fIntBitsToFloat4);
                            AndroidPath[] androidPathArr3 = linearProgressDrawingCache.progressPathsToDraw;
                            androidPathArr3.getClass();
                            int length3 = androidPathArr3.length;
                            int i3 = 0;
                            boolean z2 = false;
                            while (i3 < length3) {
                                AndroidPath[] androidPathArr4 = linearProgressDrawingCache.progressPathsToDraw;
                                androidPathArr4.getClass();
                                androidPathArr4[i3].rewind();
                                int i4 = i3 * 2;
                                float f21 = progressFractions[i4];
                                float f22 = progressFractions[i4 + 1];
                                float f23 = f21 * fIntBitsToFloat3;
                                float f24 = f22 * fIntBitsToFloat3;
                                if (i3 == 0) {
                                    float f25 = linearProgressDrawingCache.currentStrokeCapWidth;
                                    fMin = f24 < f25 ? CropImageView.DEFAULT_ASPECT_RATIO : Math.min(f24 - f25, linearProgressDrawingCache.currentIndicatorTrackGapSize);
                                    z2 = f24 >= linearProgressDrawingCache.currentStrokeCapWidth;
                                }
                                float f26 = fIntBitsToFloat3;
                                float f27 = linearProgressDrawingCache.currentStrokeCapWidth;
                                float f28 = f26 - f27;
                                float f29 = f24 < f27 ? f27 : f24;
                                if (f29 > f28) {
                                    f29 = f28;
                                }
                                if (f23 >= f27) {
                                    f27 = f23;
                                }
                                if (f27 <= f28) {
                                    f28 = f27;
                                }
                                if (Math.abs(f22 - f21) > CropImageView.DEFAULT_ASPECT_RATIO) {
                                    float f30 = f10 == CropImageView.DEFAULT_ASPECT_RATIO ? CropImageView.DEFAULT_ASPECT_RATIO : linearProgressDrawingCache.currentWavelength * floatValue;
                                    float f31 = linearProgressDrawingCache.progressPathScale;
                                    f5 = fMin;
                                    AndroidPath[] androidPathArr5 = linearProgressDrawingCache.progressPathsToDraw;
                                    androidPathArr5.getClass();
                                    androidPathMeasure.getSegment((f28 + f30) * f31, f31 * (f29 + f30), androidPathArr5[i3]);
                                    AndroidPath[] androidPathArr6 = linearProgressDrawingCache.progressPathsToDraw;
                                    androidPathArr6.getClass();
                                    AndroidPath androidPath3 = androidPathArr6[i3];
                                    float[] fArrM507constructorimpl$default = Matrix.m507constructorimpl$default();
                                    Matrix.m514translateimpl(fArrM507constructorimpl$default, f30 > CropImageView.DEFAULT_ASPECT_RATIO ? -f30 : CropImageView.DEFAULT_ASPECT_RATIO, (f9 - f10) * fIntBitsToFloat4);
                                    if (f10 == f9) {
                                        f4 = f10;
                                    } else {
                                        f4 = f10;
                                        Matrix.m512scaleimpl(fArrM507constructorimpl$default, f9, f4);
                                    }
                                    android.graphics.Matrix matrix = androidPath3.mMatrix;
                                    if (matrix == null) {
                                        matrix = new android.graphics.Matrix();
                                        androidPath3.mMatrix = matrix;
                                    }
                                    ColorKt.m495setFromEL8BTi8(matrix, fArrM507constructorimpl$default);
                                    Path path = androidPath3.internalPath;
                                    android.graphics.Matrix matrix2 = androidPath3.mMatrix;
                                    matrix2.getClass();
                                    path.transform(matrix2);
                                } else {
                                    f4 = f10;
                                    f5 = fMin;
                                }
                                float f32 = z2 ? (linearProgressDrawingCache.currentStrokeCapWidth * f) + f5 : f5;
                                float f33 = f29 + f32;
                                if (f20 > f33) {
                                    androidPath.lineTo(Math.max(linearProgressDrawingCache.currentStrokeCapWidth, f33), fIntBitsToFloat4);
                                }
                                if (f24 > f23) {
                                    float fMax2 = Math.max(linearProgressDrawingCache.currentStrokeCapWidth, f28 - f32);
                                    androidPath.moveTo(fMax2, fIntBitsToFloat4);
                                    f20 = fMax2;
                                }
                                i3++;
                                f10 = f4;
                                fIntBitsToFloat3 = f26;
                                fMin = f5;
                                f9 = 1.0f;
                            }
                            float f34 = f10;
                            float f35 = linearProgressDrawingCache.currentStrokeCapWidth;
                            if (f20 > f35) {
                                androidPath.lineTo(f35, fIntBitsToFloat4);
                            }
                            float[] fArr = linearProgressDrawingCache.currentProgressFractions;
                            fArr.getClass();
                            ArraysKt.copyInto$default(progressFractions, fArr, 14);
                            linearProgressDrawingCache.currentAmplitude = f34;
                            linearProgressDrawingCache.currentWaveOffset = floatValue;
                        }
                        float f36 = layoutNodeDrawScope.getLayoutDirection() == LayoutDirection.Ltr ? CropImageView.DEFAULT_ASPECT_RATIO : 180.0f;
                        long jMo555getCenterF1C5BW0 = canvasDrawScope.mo555getCenterF1C5BW0();
                        EmojiProcessor emojiProcessor = canvasDrawScope.drawContext;
                        long jM831getSizeNHjbRc = emojiProcessor.m831getSizeNHjbRc();
                        emojiProcessor.getCanvas().save();
                        try {
                            ((DrawResult) emojiProcessor.mSpanFactory).m402rotateUv8p0NA(jMo555getCenterF1C5BW0, f36);
                            DeterminateLinearWavyProgressNode determinateLinearWavyProgressNode3 = determinateLinearWavyProgressNode;
                            LayoutNodeDrawScope layoutNodeDrawScope3 = layoutNodeDrawScope;
                            DrawScope.m548drawPathLG529CI$default(layoutNodeDrawScope3, androidPath, determinateLinearWavyProgressNode3.trackColor, CropImageView.DEFAULT_ASPECT_RATIO, determinateLinearWavyProgressNode3.trackStroke, 52);
                            AndroidPath[] androidPathArr7 = linearProgressDrawingCache.progressPathsToDraw;
                            if (androidPathArr7 != null) {
                                for (AndroidPath androidPath4 : androidPathArr7) {
                                    DrawScope.m548drawPathLG529CI$default(layoutNodeDrawScope3, androidPath4, determinateLinearWavyProgressNode3.color, CropImageView.DEFAULT_ASPECT_RATIO, determinateLinearWavyProgressNode3.stroke, 52);
                                }
                            }
                            Icons$Filled.m372drawStopIndicatorVnkRyUA(layoutNodeDrawScope3, determinateLinearWavyProgressNode3.getProgressFractions()[1], canvasDrawScope.mo556getSizeNHjbRc(), determinateLinearWavyProgressNode3.stopSize, linearProgressDrawingCache.currentStrokeCapWidth, determinateLinearWavyProgressNode3.trackStroke, determinateLinearWavyProgressNode3.color);
                            IntIntPair$$ExternalSyntheticOutline0.m(emojiProcessor, jM831getSizeNHjbRc);
                            return unit;
                        } catch (Throwable th) {
                            IntIntPair$$ExternalSyntheticOutline0.m(emojiProcessor, jM831getSizeNHjbRc);
                            throw th;
                        }
                    }
                    int length4 = progressFractions.length / 2;
                    AndroidPath[] androidPathArr8 = linearProgressDrawingCache.progressPathsToDraw;
                    androidPathArr8.getClass();
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$1((Object) IntIntPair$$ExternalSyntheticOutline0.m(length4, "the given progress fraction pairs do not match the expected number of progress paths to draw. updateDrawPaths called with ", " pairs, while there are ", androidPathArr8.length, " expected progress paths."));
                }
                return null;
        }
    }
}
