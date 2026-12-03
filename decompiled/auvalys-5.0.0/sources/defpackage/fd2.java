package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fd2 {
    public static final HashMap a = new HashMap();
    public static final float[] b;

    static {
        float[] fArr = {0.0f, 8.0f, 2.0f, 10.0f, 12.0f, 4.0f, 14.0f, 6.0f, 3.0f, 11.0f, 1.0f, 9.0f, 15.0f, 7.0f, 13.0f, 5.0f};
        ArrayList arrayList = new ArrayList(16);
        for (int i = 0; i < 16; i++) {
            arrayList.add(Float.valueOf(((fArr[i] + 0.5f) / 16.0f) - 0.5f));
        }
        b = i81.p1(arrayList);
    }

    public static void a(Bitmap bitmap, float f, float f2, int i) {
        if (f <= 0.01f) {
            return;
        }
        int iMax = Math.max(2, bitmap.getWidth() / i);
        int iMax2 = Math.max(2, bitmap.getHeight() / i);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iMax, iMax2, true);
        bitmapCreateScaledBitmap.getClass();
        int i2 = iMax * iMax2;
        int[] iArr = new int[i2];
        bitmapCreateScaledBitmap.getPixels(iArr, 0, iMax, 0, 0, iMax, iMax2);
        int i3 = 0;
        boolean z = false;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            int i4 = iArr[i3];
            float fA = v62.A((((((i4 & 255) * 0.0722f) + ((((i4 >> 8) & 255) * 0.7152f) + (((i4 >> 16) & 255) * 0.2126f))) / 255.0f) - 0.86f) / 0.14f, 0.0f, 1.0f);
            if (fA > 0.0f) {
                z = true;
            }
            float f3 = fA * 255.0f;
            iArr[i3] = k75.m0(f3 * 0.6f) | (v62.B(k75.m0(f3), 0, 255) << 16) | (-16777216) | (k75.m0(0.78f * f3) << 8);
            i3++;
        }
        if (!z) {
            bitmapCreateScaledBitmap.recycle();
            return;
        }
        bitmapCreateScaledBitmap.setPixels(iArr, 0, iMax, 0, 0, iMax, iMax2);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCopy = bitmapCreateScaledBitmap.copy(config, true);
        x33 x33Var = x33.a;
        bitmapCopy.getClass();
        float f4 = i;
        x33.a(Math.max(1, k75.m0(((8.0f * f2) / f4) / 1.7f)), bitmapCopy);
        x33.a(Math.max(1, k75.m0(((24.0f * f2) / f4) / 1.7f)), bitmapCreateScaledBitmap);
        float f5 = 1.6f * f;
        float f6 = (f5 * 0.4f) / 0.4f;
        if (f6 > 1.0f) {
            f6 = 1.0f;
        }
        int iM0 = k75.m0(255.0f * f6 * 0.55f);
        float f7 = f5 * 0.25f;
        int iM02 = k75.m0(255.0f * (f7 <= 1.0f ? f7 : 1.0f));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax2, config);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-16777216);
        Paint paint = new Paint();
        paint.setAlpha(iM0);
        PorterDuff.Mode mode = PorterDuff.Mode.SCREEN;
        paint.setXfermode(new PorterDuffXfermode(mode));
        canvas.drawBitmap(bitmapCopy, 0.0f, 0.0f, paint);
        Paint paint2 = new Paint();
        paint2.setAlpha(iM02);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        canvas.drawBitmap(bitmapCreateScaledBitmap, 0.0f, 0.0f, paint2);
        Canvas canvas2 = new Canvas(bitmap);
        Paint paint3 = new Paint(2);
        paint3.setXfermode(new PorterDuffXfermode(mode));
        canvas2.drawBitmap(bitmapCreateBitmap, (Rect) null, new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight()), paint3);
        bitmapCreateBitmap.recycle();
        bitmapCopy.recycle();
        bitmapCreateScaledBitmap.recycle();
    }

    public static void b(Canvas canvas, float f, float f2, float f3, int i, float f4, float f5) {
        int i2 = i;
        float f6 = f4;
        if (f5 != 0.0f) {
            canvas.save();
            canvas.rotate(f5, f, f2);
            b(canvas, f, f2, f3, i, f4, 0.0f);
            canvas.restore();
            return;
        }
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SCREEN));
        float fMax = 2.2f * Math.max(2.0f, 0.16f * f3);
        x33 x33Var = x33.a;
        float f7 = f;
        float f8 = f2;
        paint.setShader(new RadialGradient(f, f2, fMax, new int[]{x33.r(f6, -1), x33.r(0.5f * f6, i2), x33.r(0.0f, i2)}, new float[]{0.0f, 0.35f, 1.0f}, Shader.TileMode.CLAMP));
        canvas.drawCircle(f7, f8, fMax, paint);
        float fMax2 = Math.max(1.2f, 0.045f * f3);
        float[] fArr = {20.0f, 110.0f, 200.0f, 290.0f};
        int i3 = 0;
        int i4 = 0;
        while (i4 < 4) {
            int i5 = i2;
            float f9 = fMax2;
            Paint paint2 = paint;
            c(f7, f8, paint2, i5, canvas, fArr[i4], f3, f9, f6);
            i4++;
            paint = paint2;
            fMax2 = f9;
            f7 = f;
            f8 = f2;
            i2 = i;
            f6 = f4;
        }
        Paint paint3 = paint;
        float f10 = fMax2;
        Paint paint4 = paint3;
        float[] fArr2 = {65.0f, 155.0f, 245.0f, 335.0f};
        while (i3 < 4) {
            c(f, f2, paint4, i, canvas, fArr2[i3], f3 * 0.42f, f10 * 0.6f, f4 * 0.7f);
            i3++;
            paint4 = paint4;
        }
    }

    public static final void c(float f, float f2, Paint paint, int i, Canvas canvas, float f3, float f4, float f5, float f6) {
        double radians = Math.toRadians(f3);
        float fCos = (float) Math.cos(radians);
        float fSin = (float) Math.sin(radians);
        float f7 = (fCos * f4) + f;
        float f8 = (fSin * f4) + f2;
        float f9 = ((-fSin) * f5) / 2.0f;
        float f10 = (fCos * f5) / 2.0f;
        Path path = new Path();
        path.moveTo(f + f9, f2 + f10);
        path.lineTo(f7, f8);
        path.lineTo(f - f9, f2 - f10);
        path.close();
        x33 x33Var = x33.a;
        paint.setShader(new LinearGradient(f, f2, f7, f8, new int[]{x33.r(f6, -1), x33.r(f6 * 0.55f, i), x33.r(0.0f, i)}, new float[]{0.0f, 0.45f, 1.0f}, Shader.TileMode.CLAMP));
        canvas.drawPath(path, paint);
    }

    public static void d(Canvas canvas, float f, float f2, float f3, int i, float f4) {
        if (f4 <= 0.005f) {
            return;
        }
        Paint paint = new Paint(1);
        x33 x33Var = x33.a;
        paint.setShader(new RadialGradient(f, f2, f3, new int[]{x33.r(f4, i), x33.r(f4 * 0.45f, i), x33.r(0.0f, i)}, new float[]{0.0f, 0.45f, 1.0f}, Shader.TileMode.CLAMP));
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SCREEN));
        canvas.drawCircle(f, f2, f3, paint);
    }

    public static void e(Bitmap bitmap, int i, int i2, float f, o53 o53Var, float f2, float f3, float f4, float f5) {
        int i3 = i;
        int i4 = i2;
        o53Var.getClass();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        dd2 dd2VarF = f(o53Var);
        float f6 = dd2VarF.d;
        double radians = Math.toRadians(f3);
        float f7 = -((float) Math.cos(radians));
        float f8 = -((float) Math.sin(radians));
        float f9 = 0.5f;
        float fSqrt = ((float) Math.sqrt((i4 * i4) + (i3 * i3))) * 0.5f;
        float f10 = f2 * 0.42f;
        long j = 4611686018427387904L;
        float fPow = (float) Math.pow(2.0d, ((f10 * f7) / fSqrt) / f);
        float[] fArr = new float[1025];
        int i5 = 0;
        for (int i6 = 1025; i5 < i6; i6 = 1025) {
            int i7 = i5;
            fArr[i7] = (float) Math.pow(2.0d, ((float) Math.pow(i5 / 1024.0f, 1.350000023841858d)) * (-0.84f) * f4);
            j = 4611686018427387904L;
            i5 = i7 + 1;
        }
        float f11 = width / 2.0f;
        float f12 = height;
        float f13 = f12 / 2.0f;
        float f14 = f5 * f;
        int[] iArr = new int[width * 32];
        int i8 = 0;
        while (i8 < height) {
            int iMin = Math.min(32, height - i8);
            float[] fArr2 = fArr;
            float f15 = f12;
            int[] iArr2 = iArr;
            float f16 = fPow;
            float f17 = f7;
            float f18 = f8;
            float f19 = f9;
            bitmap.getPixels(iArr2, 0, width, 0, i8, width, iMin);
            int i9 = 0;
            while (i9 < iMin) {
                int i10 = i8 + i9;
                float f20 = i10;
                float fA = 0.0f;
                int i11 = i8;
                float fPow2 = (float) Math.pow(2.0d, (((((f20 / f) - (i4 / 2.0f)) * f18) + ((0.0f - (i3 / 2.0f)) * f17)) * f10) / fSqrt);
                float f21 = 1.0f;
                if (f20 >= f14) {
                    float f22 = f20 - f14;
                    float f23 = f15 - f14;
                    if (f23 < 1.0f) {
                        f23 = 1.0f;
                    }
                    fA = v62.A(f22 / f23, 0.0f, 1.0f);
                }
                float f24 = 1.0f - (((3.0f - (fA * 2.0f)) * (fA * fA)) * 0.16f);
                float f25 = (f20 - f13) / f13;
                float f26 = f25 * f25;
                int i12 = i9 * width;
                int i13 = (i10 & 3) * 4;
                float f27 = fPow2;
                int i14 = 0;
                while (i14 < width) {
                    int i15 = i12 + i14;
                    float f28 = f21;
                    int i16 = iArr2[i15];
                    int i17 = i16 >>> 24;
                    float fB = dd2VarF.a[(i16 >> 16) & 255];
                    int i18 = i13;
                    float fB2 = dd2VarF.b[(i16 >> 8) & 255];
                    int[] iArr3 = iArr2;
                    float fB3 = dd2VarF.c[i16 & 255];
                    if (f6 != f28) {
                        float f29 = (0.0722f * fB3) + (0.7152f * fB2) + (0.2126f * fB);
                        fB = wl1.b(fB, f29, f6, f29);
                        fB2 = wl1.b(fB2, f29, f6, f29);
                        fB3 = wl1.b(fB3, f29, f6, f29);
                    }
                    float f30 = (i14 - f11) / f11;
                    float f31 = ((f30 * f30) + f26) * f19;
                    if (f31 > f28) {
                        f31 = f28;
                    }
                    float f32 = f27 * f24 * fArr2[(int) (f31 * 1024.0f)];
                    float f33 = b[i18 + (i14 & 3)];
                    int iB = v62.B(k75.m0((fB * f32 * 255.0f) + f33), 0, 255);
                    iArr3[i15] = (v62.B(k75.m0(((fB2 * f32) * 255.0f) + f33), 0, 255) << 8) | (i17 << 24) | (iB << 16) | v62.B(k75.m0((fB3 * f32 * 255.0f) + f33), 0, 255);
                    f27 *= f16;
                    i14++;
                    f26 = f26;
                    f21 = f28;
                    iArr2 = iArr3;
                    i13 = i18;
                }
                i9++;
                i3 = i;
                i4 = i2;
                i8 = i11;
            }
            bitmap.setPixels(iArr2, 0, width, 0, i8, width, iMin);
            i8 += iMin;
            i3 = i;
            i4 = i2;
            f9 = f19;
            iArr = iArr2;
            fPow = f16;
            f7 = f17;
            f12 = f15;
            fArr = fArr2;
            f8 = f18;
        }
    }

    public static dd2 f(o53 o53Var) {
        dd2 dd2Var;
        g76 g76Var;
        float f;
        float f2;
        HashMap map = a;
        synchronized (map) {
            try {
                Object dd2Var2 = map.get(o53Var);
                if (dd2Var2 == null) {
                    int iOrdinal = o53Var.ordinal();
                    float f3 = 1.0f;
                    if (iOrdinal == 0) {
                        g76Var = new g76(Float.valueOf(0.0f), Float.valueOf(1.0f));
                    } else if (iOrdinal == 1) {
                        g76Var = new g76(Float.valueOf(0.2f), Float.valueOf(0.97f));
                    } else if (iOrdinal == 2) {
                        g76Var = new g76(Float.valueOf(0.16f), Float.valueOf(0.93f));
                    } else if (iOrdinal == 3) {
                        g76Var = new g76(Float.valueOf(0.3f), Float.valueOf(1.06f));
                    } else {
                        if (iOrdinal != 4) {
                            throw new id1();
                        }
                        g76Var = new g76(Float.valueOf(0.06f), Float.valueOf(0.86f));
                    }
                    float fFloatValue = ((Number) g76Var.X).floatValue();
                    float fFloatValue2 = ((Number) g76Var.Y).floatValue();
                    float[] fArr = new float[256];
                    float[] fArr2 = new float[256];
                    float[] fArr3 = new float[256];
                    int i = 0;
                    while (i < 256) {
                        float f4 = i / 255.0f;
                        float f5 = f4 * f4;
                        float f6 = ((((3.0f - (2.0f * f4)) * f5) - f4) * 1.6f * fFloatValue) + f4;
                        float f7 = f3 - f4;
                        float f8 = f7 * f7;
                        int iOrdinal2 = o53Var.ordinal();
                        if (iOrdinal2 == 0) {
                            f = f6;
                            f2 = f;
                        } else if (iOrdinal2 == 1) {
                            float f9 = (0.05f * f5) + f6;
                            float f10 = (0.015f * f5) + f6;
                            f2 = f6 - (f5 * 0.045f);
                            f = f10;
                            f6 = f9;
                        } else if (iOrdinal2 == 2) {
                            float f11 = f6 - (0.035f * f5);
                            f2 = (f5 * 0.055f) + f6;
                            f6 = f11;
                            f = f6;
                        } else if (iOrdinal2 == 3) {
                            f2 = (0.085f * f8) + f6;
                            f = f6 - (f8 * 0.02f);
                            f6 = (0.045f * f8) + f6;
                        } else {
                            if (iOrdinal2 != 4) {
                                throw new id1();
                            }
                            f6 = (f6 * 0.92f) + 0.05f;
                            f = (0.015f * f8) + f6;
                            f2 = f6 - (f8 * 0.005f);
                        }
                        fArr[i] = f6;
                        fArr2[i] = f;
                        fArr3[i] = f2;
                        i++;
                        f3 = 1.0f;
                    }
                    dd2Var2 = new dd2(fArr, fArr2, fArr3, fFloatValue2);
                    map.put(o53Var, dd2Var2);
                }
                dd2Var = (dd2) dd2Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dd2Var;
    }
}
