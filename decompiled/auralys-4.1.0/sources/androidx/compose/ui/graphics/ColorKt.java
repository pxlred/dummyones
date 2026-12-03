package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.util.DisplayMetrics;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.colorspace.Illuminant;
import androidx.compose.ui.graphics.colorspace.Oklab;
import androidx.compose.ui.graphics.colorspace.Rgb;
import androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda0;
import androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda1;
import androidx.compose.ui.graphics.colorspace.TransferParameters;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.unit.IntRect;
import coil3.util.LifecyclesKt;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.function.DoubleUnaryOperator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class ColorKt {
    public static final RectangleShapeKt$RectangleShape$1 RectangleShape = new RectangleShapeKt$RectangleShape$1();
    public static Method inorderBarrierMethod;
    public static boolean orderMethodsFetched;
    public static Method reorderBarrierMethod;
    public static ReusableGraphicsLayerScope reusableGraphicsLayerScope;

    /* renamed from: ActualLinearGradientShader-VjE6UOU, reason: not valid java name */
    public static final android.graphics.LinearGradient m487ActualLinearGradientShaderVjE6UOU(long j, long j2, List list, List list2) {
        validateColorStops(list, list2);
        if (Build.VERSION.SDK_INT >= 29) {
            return GradientColorLongVerifier.INSTANCE.m504createLinearGradientColorLongVjE6UOU(j, j2, toPlatformLongArray(list), list2 != null ? CollectionsKt.toFloatArray(list2) : null, 0);
        }
        return new android.graphics.LinearGradient(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), makeTransparentColors(list), makeTransparentStops(list2, list), m497toAndroidTileMode0vamqd0(0));
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long Color(float f, float f2, float f3, float f4, ColorSpace colorSpace) {
        int i;
        int i2;
        int i3;
        float minValue;
        float maxValue;
        int i4;
        int i5;
        int i6;
        int i7;
        float minValue2;
        float maxValue2;
        int i8;
        int i9;
        int i10;
        boolean zIsSrgb = colorSpace.isSrgb();
        float f5 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (zIsSrgb) {
            float f6 = f4 < CropImageView.DEFAULT_ASPECT_RATIO ? 0.0f : f4;
            if (f6 > 1.0f) {
                f6 = 1.0f;
            }
            int i11 = ((int) ((f6 * 255.0f) + 0.5f)) << 24;
            float f7 = f < CropImageView.DEFAULT_ASPECT_RATIO ? 0.0f : f;
            if (f7 > 1.0f) {
                f7 = 1.0f;
            }
            int i12 = i11 | (((int) ((f7 * 255.0f) + 0.5f)) << 16);
            float f8 = f2 < CropImageView.DEFAULT_ASPECT_RATIO ? 0.0f : f2;
            if (f8 > 1.0f) {
                f8 = 1.0f;
            }
            int i13 = i12 | (((int) ((f8 * 255.0f) + 0.5f)) << 8);
            if (f3 >= CropImageView.DEFAULT_ASPECT_RATIO) {
                f5 = f3;
            }
            return (i13 | ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 255.0f) + 0.5f))) << 32;
        }
        int i14 = colorSpace.id;
        if (i14 == -1) {
            InlineClassHelperKt.throwIllegalArgumentException("Unknown color space, please use a color space in ColorSpaces");
        }
        float minValue3 = colorSpace.getMinValue(0);
        float maxValue3 = colorSpace.getMaxValue(0);
        if (f >= minValue3) {
            minValue3 = f;
        }
        if (minValue3 <= maxValue3) {
            maxValue3 = minValue3;
        }
        int iFloatToRawIntBits = Float.floatToRawIntBits(maxValue3);
        int i15 = iFloatToRawIntBits >>> 31;
        int i16 = (iFloatToRawIntBits >>> 23) & 255;
        int i17 = iFloatToRawIntBits & 8388607;
        if (i16 == 255) {
            i2 = i17 != 0 ? 512 : 0;
            i = 31;
        } else {
            i = i16 - 112;
            if (i >= 31) {
                i2 = 0;
                i = 49;
            } else if (i > 0) {
                int i18 = i17 >> 13;
                if ((iFloatToRawIntBits & 4096) != 0) {
                    i3 = (((i << 10) | i18) + 1) | (i15 << 15);
                    short s = (short) i3;
                    minValue = colorSpace.getMinValue(1);
                    maxValue = colorSpace.getMaxValue(1);
                    if (f2 >= minValue) {
                        minValue = f2;
                    }
                    if (minValue <= maxValue) {
                        maxValue = minValue;
                    }
                    int iFloatToRawIntBits2 = Float.floatToRawIntBits(maxValue);
                    int i19 = iFloatToRawIntBits2 >>> 31;
                    i4 = (iFloatToRawIntBits2 >>> 23) & 255;
                    int i20 = iFloatToRawIntBits2 & 8388607;
                    if (i4 != 255) {
                        i6 = i20 != 0 ? 512 : 0;
                        i5 = 31;
                    } else {
                        i5 = i4 - 112;
                        if (i5 >= 31) {
                            i6 = 0;
                            i5 = 49;
                        } else if (i5 > 0) {
                            int i21 = i20 >> 13;
                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                i7 = (((i5 << 10) | i21) + 1) | (i19 << 15);
                                short s2 = (short) i7;
                                minValue2 = colorSpace.getMinValue(2);
                                maxValue2 = colorSpace.getMaxValue(2);
                                if (f3 >= minValue2) {
                                    minValue2 = f3;
                                }
                                if (minValue2 <= maxValue2) {
                                    maxValue2 = minValue2;
                                }
                                int iFloatToRawIntBits3 = Float.floatToRawIntBits(maxValue2);
                                int i22 = iFloatToRawIntBits3 >>> 31;
                                i8 = (iFloatToRawIntBits3 >>> 23) & 255;
                                int i23 = 8388607 & iFloatToRawIntBits3;
                                if (i8 == 255) {
                                    i9 = i23 != 0 ? 512 : 0;
                                    i = 31;
                                } else {
                                    int i24 = i8 - 112;
                                    if (i24 >= 31) {
                                        i9 = 0;
                                        i = 49;
                                    } else if (i24 > 0) {
                                        int i25 = i23 >> 13;
                                        if ((iFloatToRawIntBits3 & 4096) != 0) {
                                            i10 = (((i24 << 10) | i25) + 1) | (i22 << 15);
                                            short s3 = (short) i10;
                                            if (f4 >= CropImageView.DEFAULT_ASPECT_RATIO) {
                                                f5 = f4;
                                            }
                                            return (i14 & 63) | ((s & 65535) << 48) | ((s2 & 65535) << 32) | ((65535 & s3) << 16) | ((((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6);
                                        }
                                        i9 = i25;
                                        i = i24;
                                    } else if (i24 >= -10) {
                                        int i26 = (i23 | 8388608) >> (1 - i24);
                                        if ((i26 & 4096) != 0) {
                                            i26 += 8192;
                                        }
                                        i9 = i26 >> 13;
                                    } else {
                                        i9 = 0;
                                    }
                                }
                                i10 = i9 | (i22 << 15) | (i << 10);
                                short s32 = (short) i10;
                                if (f4 >= CropImageView.DEFAULT_ASPECT_RATIO) {
                                }
                                return (i14 & 63) | ((s & 65535) << 48) | ((s2 & 65535) << 32) | ((65535 & s32) << 16) | ((((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6);
                            }
                            i6 = i21;
                        } else if (i5 >= -10) {
                            int i27 = (i20 | 8388608) >> (1 - i5);
                            if ((i27 & 4096) != 0) {
                                i27 += 8192;
                            }
                            i6 = i27 >> 13;
                            i5 = 0;
                        } else {
                            i6 = 0;
                            i5 = 0;
                        }
                    }
                    i7 = i6 | (i19 << 15) | (i5 << 10);
                    short s22 = (short) i7;
                    minValue2 = colorSpace.getMinValue(2);
                    maxValue2 = colorSpace.getMaxValue(2);
                    if (f3 >= minValue2) {
                    }
                    if (minValue2 <= maxValue2) {
                    }
                    int iFloatToRawIntBits32 = Float.floatToRawIntBits(maxValue2);
                    int i222 = iFloatToRawIntBits32 >>> 31;
                    i8 = (iFloatToRawIntBits32 >>> 23) & 255;
                    int i232 = 8388607 & iFloatToRawIntBits32;
                    if (i8 == 255) {
                    }
                    i10 = i9 | (i222 << 15) | (i << 10);
                    short s322 = (short) i10;
                    if (f4 >= CropImageView.DEFAULT_ASPECT_RATIO) {
                    }
                    return (i14 & 63) | ((s & 65535) << 48) | ((s22 & 65535) << 32) | ((65535 & s322) << 16) | ((((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6);
                }
                i2 = i18;
            } else if (i >= -10) {
                int i28 = (i17 | 8388608) >> (1 - i);
                if ((i28 & 4096) != 0) {
                    i28 += 8192;
                }
                i2 = i28 >> 13;
                i = 0;
            } else {
                i2 = 0;
                i = 0;
            }
        }
        i3 = i2 | (i15 << 15) | (i << 10);
        short s4 = (short) i3;
        minValue = colorSpace.getMinValue(1);
        maxValue = colorSpace.getMaxValue(1);
        if (f2 >= minValue) {
        }
        if (minValue <= maxValue) {
        }
        int iFloatToRawIntBits22 = Float.floatToRawIntBits(maxValue);
        int i192 = iFloatToRawIntBits22 >>> 31;
        i4 = (iFloatToRawIntBits22 >>> 23) & 255;
        int i202 = iFloatToRawIntBits22 & 8388607;
        if (i4 != 255) {
        }
        i7 = i6 | (i192 << 15) | (i5 << 10);
        short s222 = (short) i7;
        minValue2 = colorSpace.getMinValue(2);
        maxValue2 = colorSpace.getMaxValue(2);
        if (f3 >= minValue2) {
        }
        if (minValue2 <= maxValue2) {
        }
        int iFloatToRawIntBits322 = Float.floatToRawIntBits(maxValue2);
        int i2222 = iFloatToRawIntBits322 >>> 31;
        i8 = (iFloatToRawIntBits322 >>> 23) & 255;
        int i2322 = 8388607 & iFloatToRawIntBits322;
        if (i8 == 255) {
        }
        i10 = i9 | (i2222 << 15) | (i << 10);
        short s3222 = (short) i10;
        if (f4 >= CropImageView.DEFAULT_ASPECT_RATIO) {
        }
        return (i14 & 63) | ((s4 & 65535) << 48) | ((s222 & 65535) << 32) | ((65535 & s3222) << 16) | ((((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6);
    }

    public static long Color$default(int i, int i2, int i3) {
        return (((((i & 255) << 16) | (-16777216)) | ((i2 & 255) << 8)) | (i3 & 255)) << 32;
    }

    /* renamed from: ImageBitmap-x__-hDU$default, reason: not valid java name */
    public static AndroidImageBitmap m488ImageBitmapx__hDU$default(int i, int i2, int i3, int i4) {
        android.graphics.ColorSpace rgb;
        Rgb rgb2;
        byte b;
        ColorSpace.Rgb.TransferParameters transferParameters;
        android.graphics.ColorSpace rgb3;
        android.graphics.ColorSpace colorSpaceObtainAndroidColorSpace;
        int i5 = (i4 & 4) != 0 ? 0 : i3;
        Rgb rgb4 = ColorSpaces.Srgb;
        m499toBitmapConfig1JJdX4A(i5);
        Bitmap.Config configM499toBitmapConfig1JJdX4A = m499toBitmapConfig1JJdX4A(i5);
        if (Intrinsics.areEqual(rgb4, rgb4)) {
            rgb = android.graphics.ColorSpace.get(ColorSpace.Named.SRGB);
        } else if (Intrinsics.areEqual(rgb4, ColorSpaces.Aces)) {
            rgb = android.graphics.ColorSpace.get(ColorSpace.Named.ACES);
        } else if (Intrinsics.areEqual(rgb4, ColorSpaces.Acescg)) {
            rgb = android.graphics.ColorSpace.get(ColorSpace.Named.ACESCG);
        } else if (Intrinsics.areEqual(rgb4, ColorSpaces.AdobeRgb)) {
            rgb = android.graphics.ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        } else if (Intrinsics.areEqual(rgb4, ColorSpaces.Bt2020)) {
            rgb = android.graphics.ColorSpace.get(ColorSpace.Named.BT2020);
        } else if (Intrinsics.areEqual(rgb4, ColorSpaces.Bt709)) {
            rgb = android.graphics.ColorSpace.get(ColorSpace.Named.BT709);
        } else if (Intrinsics.areEqual(rgb4, ColorSpaces.CieLab)) {
            rgb = android.graphics.ColorSpace.get(ColorSpace.Named.CIE_LAB);
        } else if (Intrinsics.areEqual(rgb4, ColorSpaces.CieXyz)) {
            rgb = android.graphics.ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        } else if (Intrinsics.areEqual(rgb4, ColorSpaces.DciP3)) {
            rgb = android.graphics.ColorSpace.get(ColorSpace.Named.DCI_P3);
        } else if (Intrinsics.areEqual(rgb4, ColorSpaces.DisplayP3)) {
            rgb = android.graphics.ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        } else if (Intrinsics.areEqual(rgb4, ColorSpaces.ExtendedSrgb)) {
            rgb = android.graphics.ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        } else if (Intrinsics.areEqual(rgb4, ColorSpaces.LinearExtendedSrgb)) {
            rgb = android.graphics.ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        } else if (Intrinsics.areEqual(rgb4, ColorSpaces.LinearSrgb)) {
            rgb = android.graphics.ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        } else if (Intrinsics.areEqual(rgb4, ColorSpaces.Ntsc1953)) {
            rgb = android.graphics.ColorSpace.get(ColorSpace.Named.NTSC_1953);
        } else if (Intrinsics.areEqual(rgb4, ColorSpaces.ProPhotoRgb)) {
            rgb = android.graphics.ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        } else {
            if (!Intrinsics.areEqual(rgb4, ColorSpaces.SmpteC)) {
                int i6 = Build.VERSION.SDK_INT;
                if (i6 >= 34 && (colorSpaceObtainAndroidColorSpace = ColorSpaceVerificationHelperV34.obtainAndroidColorSpace(rgb4)) != null) {
                    rgb3 = colorSpaceObtainAndroidColorSpace;
                } else if (i6 < 36 || (rgb = ColorSpaceVerificationHelperV36.obtainAndroidColorSpace(rgb4)) == null) {
                    if (rgb4 != null) {
                        String str = rgb4.name;
                        float[] xyz$ui_graphics = rgb4.whitePoint.toXyz$ui_graphics();
                        TransferParameters transferParameters2 = rgb4.transferParameters;
                        if (transferParameters2 != null) {
                            rgb2 = rgb4;
                            b = 0;
                            transferParameters = new ColorSpace.Rgb.TransferParameters(transferParameters2.a, transferParameters2.b, transferParameters2.c, transferParameters2.d, transferParameters2.e, transferParameters2.f, transferParameters2.gamma);
                        } else {
                            rgb2 = rgb4;
                            b = 0;
                            transferParameters = null;
                        }
                        Rgb rgb5 = rgb2;
                        float[] fArr = rgb5.transform;
                        if (transferParameters != null) {
                            ColorSpace.Rgb rgb6 = new ColorSpace.Rgb(str, rgb5.primaries, xyz$ui_graphics, transferParameters);
                            if (Float.isNaN(fArr[b]) || Arrays.equals(rgb6.getTransform(), fArr)) {
                                rgb3 = rgb6;
                            } else {
                                rgb = new ColorSpace.Rgb(str, fArr, transferParameters);
                            }
                        } else {
                            float[] fArr2 = rgb5.primaries;
                            final Rgb$$ExternalSyntheticLambda0 rgb$$ExternalSyntheticLambda0 = rgb5.oetf;
                            final byte b2 = b;
                            DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: androidx.compose.ui.graphics.ColorSpaceVerificationHelper$$ExternalSyntheticLambda0
                                @Override // java.util.function.DoubleUnaryOperator
                                public final double applyAsDouble(double d) {
                                    byte b3 = b2;
                                    Function1 function1 = rgb$$ExternalSyntheticLambda0;
                                    switch (b3) {
                                    }
                                    return ((Number) function1.invoke(Double.valueOf(d))).doubleValue();
                                }
                            };
                            final Rgb$$ExternalSyntheticLambda0 rgb$$ExternalSyntheticLambda02 = rgb5.eotf;
                            final byte b3 = 1;
                            rgb3 = new ColorSpace.Rgb(str, fArr2, xyz$ui_graphics, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: androidx.compose.ui.graphics.ColorSpaceVerificationHelper$$ExternalSyntheticLambda0
                                @Override // java.util.function.DoubleUnaryOperator
                                public final double applyAsDouble(double d) {
                                    byte b32 = b3;
                                    Function1 function1 = rgb$$ExternalSyntheticLambda02;
                                    switch (b32) {
                                    }
                                    return ((Number) function1.invoke(Double.valueOf(d))).doubleValue();
                                }
                            }, rgb5.min, rgb5.max);
                        }
                    } else {
                        rgb = android.graphics.ColorSpace.get(ColorSpace.Named.SRGB);
                    }
                }
                return new AndroidImageBitmap(Bitmap.createBitmap((DisplayMetrics) null, i, i2, configM499toBitmapConfig1JJdX4A, true, rgb3));
            }
            rgb = android.graphics.ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        rgb3 = rgb;
        return new AndroidImageBitmap(Bitmap.createBitmap((DisplayMetrics) null, i, i2, configM499toBitmapConfig1JJdX4A, true, rgb3));
    }

    public static final AndroidPaint Paint() {
        return new AndroidPaint(new Paint(7));
    }

    public static final long TransformOrigin(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long UncheckedColor(float f, float f2, float f3, float f4, androidx.compose.ui.graphics.colorspace.ColorSpace colorSpace) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        if (colorSpace.isSrgb()) {
            return ((((((int) ((f4 * 255.0f) + 0.5f)) << 24) | (((int) ((f * 255.0f) + 0.5f)) << 16)) | (((int) ((f2 * 255.0f) + 0.5f)) << 8)) | ((int) ((255.0f * f3) + 0.5f))) << 32;
        }
        int iFloatToRawIntBits = Float.floatToRawIntBits(f);
        int i10 = iFloatToRawIntBits >>> 31;
        int i11 = (iFloatToRawIntBits >>> 23) & 255;
        int i12 = iFloatToRawIntBits & 8388607;
        int i13 = 49;
        int i14 = 0;
        if (i11 == 255) {
            i2 = i12 != 0 ? 512 : 0;
            i = 31;
        } else {
            i = i11 - 112;
            if (i >= 31) {
                i = 49;
                i2 = 0;
            } else if (i > 0) {
                int i15 = i12 >> 13;
                if ((iFloatToRawIntBits & 4096) != 0) {
                    i3 = (((i << 10) | i15) + 1) | (i10 << 15);
                    short s = (short) i3;
                    int iFloatToRawIntBits2 = Float.floatToRawIntBits(f2);
                    int i16 = iFloatToRawIntBits2 >>> 31;
                    i4 = (iFloatToRawIntBits2 >>> 23) & 255;
                    int i17 = iFloatToRawIntBits2 & 8388607;
                    if (i4 != 255) {
                        i6 = i17 != 0 ? 512 : 0;
                        i5 = 31;
                    } else {
                        i5 = i4 - 112;
                        if (i5 >= 31) {
                            i5 = 49;
                            i6 = 0;
                        } else if (i5 > 0) {
                            int i18 = i17 >> 13;
                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                i7 = (((i5 << 10) | i18) + 1) | (i16 << 15);
                                short s2 = (short) i7;
                                int iFloatToRawIntBits3 = Float.floatToRawIntBits(f3);
                                int i19 = iFloatToRawIntBits3 >>> 31;
                                i8 = (iFloatToRawIntBits3 >>> 23) & 255;
                                int i20 = 8388607 & iFloatToRawIntBits3;
                                if (i8 != 255) {
                                    int i21 = i8 - 112;
                                    if (i21 < 31) {
                                        if (i21 > 0) {
                                            i14 = i20 >> 13;
                                            if ((iFloatToRawIntBits3 & 4096) != 0) {
                                                i9 = (((i21 << 10) | i14) + 1) | (i19 << 15);
                                            } else {
                                                i13 = i21;
                                            }
                                        } else if (i21 >= -10) {
                                            int i22 = (i20 | 8388608) >> (1 - i21);
                                            if ((i22 & 4096) != 0) {
                                                i22 += 8192;
                                            }
                                            i13 = 0;
                                            i14 = i22 >> 13;
                                        } else {
                                            i13 = 0;
                                        }
                                    }
                                    return ((((short) i9) & 65535) << 16) | ((s & 65535) << 48) | ((s2 & 65535) << 32) | ((((int) ((Math.max(CropImageView.DEFAULT_ASPECT_RATIO, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6) | (colorSpace.id & 63);
                                }
                                i14 = i20 == 0 ? 0 : 512;
                                i13 = 31;
                                i9 = (i19 << 15) | (i13 << 10) | i14;
                                return ((((short) i9) & 65535) << 16) | ((s & 65535) << 48) | ((s2 & 65535) << 32) | ((((int) ((Math.max(CropImageView.DEFAULT_ASPECT_RATIO, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6) | (colorSpace.id & 63);
                            }
                            i6 = i18;
                        } else if (i5 >= -10) {
                            int i23 = (i17 | 8388608) >> (1 - i5);
                            if ((i23 & 4096) != 0) {
                                i23 += 8192;
                            }
                            i6 = i23 >> 13;
                            i5 = 0;
                        } else {
                            i6 = 0;
                            i5 = 0;
                        }
                    }
                    i7 = i6 | (i16 << 15) | (i5 << 10);
                    short s22 = (short) i7;
                    int iFloatToRawIntBits32 = Float.floatToRawIntBits(f3);
                    int i192 = iFloatToRawIntBits32 >>> 31;
                    i8 = (iFloatToRawIntBits32 >>> 23) & 255;
                    int i202 = 8388607 & iFloatToRawIntBits32;
                    if (i8 != 255) {
                    }
                    i9 = (i192 << 15) | (i13 << 10) | i14;
                    return ((((short) i9) & 65535) << 16) | ((s & 65535) << 48) | ((s22 & 65535) << 32) | ((((int) ((Math.max(CropImageView.DEFAULT_ASPECT_RATIO, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6) | (colorSpace.id & 63);
                }
                i2 = i15;
            } else if (i >= -10) {
                int i24 = (i12 | 8388608) >> (1 - i);
                if ((i24 & 4096) != 0) {
                    i24 += 8192;
                }
                i2 = i24 >> 13;
                i = 0;
            } else {
                i2 = 0;
                i = 0;
            }
        }
        i3 = i2 | (i10 << 15) | (i << 10);
        short s3 = (short) i3;
        int iFloatToRawIntBits22 = Float.floatToRawIntBits(f2);
        int i162 = iFloatToRawIntBits22 >>> 31;
        i4 = (iFloatToRawIntBits22 >>> 23) & 255;
        int i172 = iFloatToRawIntBits22 & 8388607;
        if (i4 != 255) {
        }
        i7 = i6 | (i162 << 15) | (i5 << 10);
        short s222 = (short) i7;
        int iFloatToRawIntBits322 = Float.floatToRawIntBits(f3);
        int i1922 = iFloatToRawIntBits322 >>> 31;
        i8 = (iFloatToRawIntBits322 >>> 23) & 255;
        int i2022 = 8388607 & iFloatToRawIntBits322;
        if (i8 != 255) {
        }
        i9 = (i1922 << 15) | (i13 << 10) | i14;
        return ((((short) i9) & 65535) << 16) | ((s3 & 65535) << 48) | ((s222 & 65535) << 32) | ((((int) ((Math.max(CropImageView.DEFAULT_ASPECT_RATIO, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6) | (colorSpace.id & 63);
    }

    public static final void addOutline(AndroidPath androidPath, ColorKt colorKt) {
        if (colorKt instanceof Outline$Rectangle) {
            AndroidPath.addRect$default(androidPath, ((Outline$Rectangle) colorKt).rect);
            return;
        }
        if (colorKt instanceof Outline$Rounded) {
            AndroidPath.addRoundRect$default(androidPath, ((Outline$Rounded) colorKt).roundRect);
        } else if (colorKt instanceof Outline$Generic) {
            AndroidPath.m469addPathUv8p0NA$default(androidPath, ((Outline$Generic) colorKt).path);
        } else {
            PathKt$$ExternalSyntheticBUOutline0.m$1();
        }
    }

    public static final Bitmap asAndroidBitmap(ImageBitmap imageBitmap) {
        if (imageBitmap instanceof AndroidImageBitmap) {
            return ((AndroidImageBitmap) imageBitmap).bitmap;
        }
        PathKt$$ExternalSyntheticBUOutline0.m$2("Unable to obtain android.graphics.Bitmap");
        return null;
    }

    /* renamed from: compositeOver--OWjLjI, reason: not valid java name */
    public static final long m489compositeOverOWjLjI(long j, long j2) {
        float f;
        float f2;
        long jM479convertvNxB06k = Color.m479convertvNxB06k(j, Color.m483getColorSpaceimpl(j2));
        float fM481getAlphaimpl = Color.m481getAlphaimpl(j2);
        float fM481getAlphaimpl2 = Color.m481getAlphaimpl(jM479convertvNxB06k);
        float f3 = 1.0f - fM481getAlphaimpl2;
        float f4 = (fM481getAlphaimpl * f3) + fM481getAlphaimpl2;
        float fM485getRedimpl = Color.m485getRedimpl(jM479convertvNxB06k);
        float fM485getRedimpl2 = Color.m485getRedimpl(j2);
        float f5 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (f4 == CropImageView.DEFAULT_ASPECT_RATIO) {
            f = 0.0f;
        } else {
            f = (((fM485getRedimpl2 * fM481getAlphaimpl) * f3) + (fM485getRedimpl * fM481getAlphaimpl2)) / f4;
        }
        float fM484getGreenimpl = Color.m484getGreenimpl(jM479convertvNxB06k);
        float fM484getGreenimpl2 = Color.m484getGreenimpl(j2);
        if (f4 == CropImageView.DEFAULT_ASPECT_RATIO) {
            f2 = 0.0f;
        } else {
            f2 = (((fM484getGreenimpl2 * fM481getAlphaimpl) * f3) + (fM484getGreenimpl * fM481getAlphaimpl2)) / f4;
        }
        float fM482getBlueimpl = Color.m482getBlueimpl(jM479convertvNxB06k);
        float fM482getBlueimpl2 = Color.m482getBlueimpl(j2);
        if (f4 != CropImageView.DEFAULT_ASPECT_RATIO) {
            f5 = (((fM482getBlueimpl2 * fM481getAlphaimpl) * f3) + (fM482getBlueimpl * fM481getAlphaimpl2)) / f4;
        }
        return UncheckedColor(f, f2, f5, f4, Color.m483getColorSpaceimpl(j2));
    }

    /* renamed from: drawOutline-wDX37Ww$default, reason: not valid java name */
    public static void m490drawOutlinewDX37Ww$default(DrawScope drawScope, ColorKt colorKt, long j) {
        if (colorKt instanceof Outline$Rectangle) {
            Rect rect = ((Outline$Rectangle) colorKt).rect;
            float f = rect.left;
            float f2 = rect.top;
            drawScope.mo539drawRectnJ9OG0(j, (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32), size(rect), 1.0f, 3);
            return;
        }
        boolean z = colorKt instanceof Outline$Rounded;
        Fill fill = Fill.INSTANCE;
        if (!z) {
            if (colorKt instanceof Outline$Generic) {
                drawScope.mo537drawPathLG529CI(((Outline$Generic) colorKt).path, j, 1.0f, fill);
                return;
            } else {
                PathKt$$ExternalSyntheticBUOutline0.m$1();
                return;
            }
        }
        Outline$Rounded outline$Rounded = (Outline$Rounded) colorKt;
        AndroidPath androidPath = outline$Rounded.roundRectPath;
        if (androidPath != null) {
            drawScope.mo537drawPathLG529CI(androidPath, j, 1.0f, fill);
            return;
        }
        RoundRect roundRect = outline$Rounded.roundRect;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (roundRect.bottomLeftCornerRadius >> 32));
        float f3 = roundRect.left;
        float f4 = roundRect.top;
        long jFloatToRawIntBits = (Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L);
        float width = roundRect.getWidth();
        float height = roundRect.getHeight();
        drawScope.mo541drawRoundRectuAw5IA(j, jFloatToRawIntBits, (Float.floatToRawIntBits(width) << 32) | (Float.floatToRawIntBits(height) & 4294967295L), (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), fill);
    }

    public static void enableZ(android.graphics.Canvas canvas, boolean z) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method method;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            CanvasZHelper.enableZ(canvas, z);
            return;
        }
        if (!orderMethodsFetched) {
            try {
                if (i == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    reorderBarrierMethod = (Method) declaredMethod.invoke(android.graphics.Canvas.class, "insertReorderBarrier", new Class[0]);
                    inorderBarrierMethod = (Method) declaredMethod.invoke(android.graphics.Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    reorderBarrierMethod = android.graphics.Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    inorderBarrierMethod = android.graphics.Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = reorderBarrierMethod;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = inorderBarrierMethod;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            orderMethodsFetched = true;
        }
        if (z) {
            try {
                Method method4 = reorderBarrierMethod;
                if (method4 != null) {
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z || (method = inorderBarrierMethod) == null) {
            return;
        }
        method.invoke(canvas, null);
    }

    public static final Paint getNativePaint(AndroidPaint androidPaint) {
        if (androidPaint == null) {
            InlineClassHelperKt.throwIllegalArgumentException("Extracting native reference is only supported from androidx.compose.ui.graphics.AndroidPaint instances but received " + Reflection.getOrCreateKotlinClass(androidPaint.getClass()).getQualifiedName());
        }
        return androidPaint.internalPaint;
    }

    public static final Modifier graphicsLayer(Modifier modifier, Function1 function1) {
        return modifier.then(new BlockGraphicsLayerElement(function1));
    }

    /* renamed from: isIdentity-58bKbWc, reason: not valid java name */
    public static final boolean m492isIdentity58bKbWc(float[] fArr) {
        return fArr.length >= 16 && fArr[0] == 1.0f && fArr[1] == CropImageView.DEFAULT_ASPECT_RATIO && fArr[2] == CropImageView.DEFAULT_ASPECT_RATIO && fArr[3] == CropImageView.DEFAULT_ASPECT_RATIO && fArr[4] == CropImageView.DEFAULT_ASPECT_RATIO && fArr[5] == 1.0f && fArr[6] == CropImageView.DEFAULT_ASPECT_RATIO && fArr[7] == CropImageView.DEFAULT_ASPECT_RATIO && fArr[8] == CropImageView.DEFAULT_ASPECT_RATIO && fArr[9] == CropImageView.DEFAULT_ASPECT_RATIO && fArr[10] == 1.0f && fArr[11] == CropImageView.DEFAULT_ASPECT_RATIO && fArr[12] == CropImageView.DEFAULT_ASPECT_RATIO && fArr[13] == CropImageView.DEFAULT_ASPECT_RATIO && fArr[14] == CropImageView.DEFAULT_ASPECT_RATIO && fArr[15] == 1.0f;
    }

    /* renamed from: lerp-jxsXWHM, reason: not valid java name */
    public static final long m493lerpjxsXWHM(long j, long j2, float f) {
        Oklab oklab = ColorSpaces.Oklab;
        long jM479convertvNxB06k = Color.m479convertvNxB06k(j, oklab);
        long jM479convertvNxB06k2 = Color.m479convertvNxB06k(j2, oklab);
        float fM481getAlphaimpl = Color.m481getAlphaimpl(jM479convertvNxB06k);
        float fM485getRedimpl = Color.m485getRedimpl(jM479convertvNxB06k);
        float fM484getGreenimpl = Color.m484getGreenimpl(jM479convertvNxB06k);
        float fM482getBlueimpl = Color.m482getBlueimpl(jM479convertvNxB06k);
        float fM481getAlphaimpl2 = Color.m481getAlphaimpl(jM479convertvNxB06k2);
        float fM485getRedimpl2 = Color.m485getRedimpl(jM479convertvNxB06k2);
        float fM484getGreenimpl2 = Color.m484getGreenimpl(jM479convertvNxB06k2);
        float fM482getBlueimpl2 = Color.m482getBlueimpl(jM479convertvNxB06k2);
        if (f < CropImageView.DEFAULT_ASPECT_RATIO) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        return Color.m479convertvNxB06k(UncheckedColor(LifecyclesKt.lerp(fM485getRedimpl, fM485getRedimpl2, f), LifecyclesKt.lerp(fM484getGreenimpl, fM484getGreenimpl2, f), LifecyclesKt.lerp(fM482getBlueimpl, fM482getBlueimpl2, f), LifecyclesKt.lerp(fM481getAlphaimpl, fM481getAlphaimpl2, f), oklab), Color.m483getColorSpaceimpl(j2));
    }

    /* renamed from: luminance-8_81llA, reason: not valid java name */
    public static final float m494luminance8_81llA(long j) {
        androidx.compose.ui.graphics.colorspace.ColorSpace colorSpaceM483getColorSpaceimpl = Color.m483getColorSpaceimpl(j);
        if (!Illuminant.m527equalsimpl0(colorSpaceM483getColorSpaceimpl.model, 12884901888L)) {
            InlineClassHelperKt.throwIllegalArgumentException("The specified color must be encoded in an RGB color space. The supplied color space is ".concat(Illuminant.m528toStringimpl(colorSpaceM483getColorSpaceimpl.model)));
        }
        Rgb$$ExternalSyntheticLambda1 rgb$$ExternalSyntheticLambda1 = ((Rgb) colorSpaceM483getColorSpaceimpl).eotfFunc;
        double dInvoke = rgb$$ExternalSyntheticLambda1.invoke(Color.m485getRedimpl(j));
        float fInvoke = (float) ((rgb$$ExternalSyntheticLambda1.invoke(Color.m482getBlueimpl(j)) * 0.0722d) + (rgb$$ExternalSyntheticLambda1.invoke(Color.m484getGreenimpl(j)) * 0.7152d) + (dInvoke * 0.2126d));
        if (fInvoke < CropImageView.DEFAULT_ASPECT_RATIO) {
            fInvoke = 0.0f;
        }
        if (fInvoke > 1.0f) {
            return 1.0f;
        }
        return fInvoke;
    }

    public static final int[] makeTransparentColors(List list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = m498toArgb8_81llA(((Color) list.get(i)).value);
        }
        return iArr;
    }

    public static final float[] makeTransparentStops(List list, List list2) {
        if (list != null) {
            return CollectionsKt.toFloatArray(list);
        }
        return null;
    }

    /* renamed from: setFrom-EL8BTi8, reason: not valid java name */
    public static final void m495setFromEL8BTi8(android.graphics.Matrix matrix, float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        float f10 = fArr[12];
        float f11 = fArr[13];
        float f12 = fArr[15];
        fArr[0] = f;
        fArr[1] = f5;
        fArr[2] = f10;
        fArr[3] = f2;
        fArr[4] = f6;
        fArr[5] = f11;
        fArr[6] = f4;
        fArr[7] = f8;
        fArr[8] = f12;
        matrix.setValues(fArr);
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        fArr[3] = f4;
        fArr[4] = f5;
        fArr[5] = f6;
        fArr[6] = f7;
        fArr[7] = f8;
        fArr[8] = f9;
    }

    /* renamed from: setFrom-tU-YjHk, reason: not valid java name */
    public static final void m496setFromtUYjHk(android.graphics.Matrix matrix, float[] fArr) {
        matrix.getValues(fArr);
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        fArr[0] = f;
        fArr[1] = f4;
        fArr[2] = 0.0f;
        fArr[3] = f7;
        fArr[4] = f2;
        fArr[5] = f5;
        fArr[6] = 0.0f;
        fArr[7] = f8;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f3;
        fArr[13] = f6;
        fArr[14] = 0.0f;
        fArr[15] = f9;
    }

    public static final long size(Rect rect) {
        float f = rect.right - rect.left;
        float f2 = rect.bottom - rect.top;
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final android.graphics.Rect toAndroidRect(IntRect intRect) {
        return new android.graphics.Rect(intRect.left, intRect.top, intRect.right, intRect.bottom);
    }

    public static final RectF toAndroidRectF(Rect rect) {
        return new RectF(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: toAndroidTileMode-0vamqd0, reason: not valid java name */
    public static final Shader.TileMode m497toAndroidTileMode0vamqd0(int i) {
        return i == 0 ? Shader.TileMode.CLAMP : i == 1 ? Shader.TileMode.REPEAT : i == 2 ? Shader.TileMode.MIRROR : i == 3 ? Build.VERSION.SDK_INT >= 31 ? TileModeVerificationHelper.getFrameworkTileModeDecal() : Shader.TileMode.CLAMP : Shader.TileMode.CLAMP;
    }

    /* renamed from: toArgb-8_81llA, reason: not valid java name */
    public static final int m498toArgb8_81llA(long j) {
        return (int) (Color.m479convertvNxB06k(j, ColorSpaces.Srgb) >>> 32);
    }

    /* renamed from: toBitmapConfig-1JJdX4A, reason: not valid java name */
    public static final Bitmap.Config m499toBitmapConfig1JJdX4A(int i) {
        return i == 0 ? Bitmap.Config.ARGB_8888 : i == 1 ? Bitmap.Config.ALPHA_8 : i == 2 ? Bitmap.Config.RGB_565 : i == 3 ? Bitmap.Config.RGBA_F16 : i == 4 ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    /* renamed from: toColorLong-8_81llA, reason: not valid java name */
    public static final long m500toColorLong8_81llA(long j) {
        long j2 = 63 & j;
        int i = (int) j2;
        return i <= 15 ? j : i == ColorSpaces.Unspecified.id ? m498toArgb8_81llA(j) : ((i == ColorSpaces.Bt2020Hlg.id || i == ColorSpaces.Bt2020Pq.id) && Build.VERSION.SDK_INT < 34) ? m498toArgb8_81llA(j) : (i != ColorSpaces.Oklab.id || Build.VERSION.SDK_INT >= 36) ? (j & (-64)) | (j2 - 1) : m498toArgb8_81llA(j);
    }

    public static final Rect toComposeRect(RectF rectF) {
        return new Rect(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public static final long[] toPlatformLongArray(List list) {
        int size = list.size();
        long[] jArr = new long[size];
        for (int i = 0; i < size; i++) {
            jArr[i] = m503toSupportedColorLong8_81llA(((Color) list.get(i)).value);
        }
        return jArr;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m501toStringimpl(int i) {
        return i == 0 ? "Clear" : i == 1 ? "Src" : i == 2 ? "Dst" : i == 3 ? "SrcOver" : i == 4 ? "DstOver" : i == 5 ? "SrcIn" : i == 6 ? "DstIn" : i == 7 ? "SrcOut" : i == 8 ? "DstOut" : i == 9 ? "SrcAtop" : i == 10 ? "DstAtop" : i == 11 ? "Xor" : i == 12 ? "Plus" : i == 13 ? "Modulate" : i == 14 ? "Screen" : i == 15 ? "Overlay" : i == 16 ? "Darken" : i == 17 ? "Lighten" : i == 18 ? "ColorDodge" : i == 19 ? "ColorBurn" : i == 20 ? "HardLight" : i == 21 ? "Softlight" : i == 22 ? "Difference" : i == 23 ? "Exclusion" : i == 24 ? "Multiply" : i == 25 ? "Hue" : i == 26 ? "Saturation" : i == 27 ? "Color" : i == 28 ? "Luminosity" : "Unknown";
    }

    /* renamed from: toString-impl$1, reason: not valid java name */
    public static String m502toStringimpl$1(int i) {
        return i == 0 ? "Clamp" : i == 1 ? "Repeated" : i == 2 ? "Mirror" : i == 3 ? "Decal" : "Unknown";
    }

    /* renamed from: toSupportedColorLong-8_81llA, reason: not valid java name */
    public static final long m503toSupportedColorLong8_81llA(long j) {
        int i = (int) (63 & j);
        return (i == ColorSpaces.Oklab.id || i == ColorSpaces.CieXyz.id || i == ColorSpaces.CieLab.id) ? m500toColorLong8_81llA(Color.m479convertvNxB06k(j, ColorSpaces.Srgb)) : m500toColorLong8_81llA(j);
    }

    public static final void validateColorStops(List list, List list2) {
        if (list2 == null) {
            if (list.size() >= 2) {
                return;
            }
            _UtilJvmKt$$ExternalSyntheticLambda0.m$1("colors must have length of at least 2 if colorStops is omitted.");
        } else {
            if (list.size() == list2.size()) {
                return;
            }
            _UtilJvmKt$$ExternalSyntheticLambda0.m$1("colors and colorStops arguments must have equal length.");
        }
    }

    public static final int writeValidRootInUnitRange(float f, float[] fArr, int i) {
        float f2 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (f >= CropImageView.DEFAULT_ASPECT_RATIO) {
            f2 = f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        if (Math.abs(f2 - f) > 1.05E-6f) {
            f2 = Float.NaN;
        }
        fArr[i] = f2;
        return !Float.isNaN(f2) ? 1 : 0;
    }

    public abstract Rect getBounds();
}
