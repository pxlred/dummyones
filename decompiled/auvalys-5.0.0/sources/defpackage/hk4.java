package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import java.util.LinkedHashMap;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class hk4 {
    public static final LinkedHashMap a = new LinkedHashMap();

    public static void a(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        int i4 = (i3 * 2) + 1;
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = i5 * i;
            int i7 = -i3;
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            if (i7 <= i3) {
                while (true) {
                    int i11 = iArr[v62.B(i7, 0, i - 1) + i6];
                    i8 += (i11 >> 16) & 255;
                    i9 += (i11 >> 8) & 255;
                    i10 += i11 & 255;
                    if (i7 == i3) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            for (int i12 = 0; i12 < i; i12++) {
                iArr2[i6 + i12] = ((i8 / i4) << 16) | (-16777216) | ((i9 / i4) << 8) | (i10 / i4);
                int i13 = i - 1;
                int i14 = iArr[v62.B(i12 - i3, 0, i13) + i6];
                int i15 = iArr[v62.B(i12 + i3 + 1, 0, i13) + i6];
                i8 += ((i15 >> 16) & 255) - ((i14 >> 16) & 255);
                i9 += ((i15 >> 8) & 255) - ((i14 >> 8) & 255);
                i10 += (i15 & 255) - (i14 & 255);
            }
        }
        for (int i16 = 0; i16 < i; i16++) {
            int i17 = -i3;
            int i18 = 0;
            int i19 = 0;
            int i20 = 0;
            if (i17 <= i3) {
                while (true) {
                    int i21 = iArr2[(v62.B(i17, 0, i2 - 1) * i) + i16];
                    i18 += (i21 >> 16) & 255;
                    i19 += (i21 >> 8) & 255;
                    i20 += i21 & 255;
                    if (i17 == i3) {
                        break;
                    } else {
                        i17++;
                    }
                }
            }
            for (int i22 = 0; i22 < i2; i22++) {
                iArr[(i22 * i) + i16] = ((i18 / i4) << 16) | (-16777216) | ((i19 / i4) << 8) | (i20 / i4);
                int i23 = i2 - 1;
                int i24 = iArr2[(v62.B(i22 - i3, 0, i23) * i) + i16];
                int i25 = iArr2[(v62.B(i22 + i3 + 1, 0, i23) * i) + i16];
                i18 += ((i25 >> 16) & 255) - ((i24 >> 16) & 255);
                i19 += ((i25 >> 8) & 255) - ((i24 >> 8) & 255);
                i20 += (i25 & 255) - (i24 & 255);
            }
        }
    }

    public static Bitmap b(gk4 gk4Var, boolean z) {
        float f;
        float f2;
        int[] iArr;
        float f3;
        float f4;
        float f5;
        float f6;
        int[] iArr2 = gk4Var.a;
        int i = gk4Var.c;
        int i2 = gk4Var.b;
        int i3 = z ? -1 : -15461862;
        float f7 = gk4Var.f;
        float f8 = 2.0f;
        if (z) {
            float fA = um2.a(f7, 0.55f, -0.35000002f, 0.0f, 1.0f);
            f = ((3.0f - (fA * 2.0f)) * fA * fA * 0.26f) + 0.34f;
        } else {
            float fA2 = um2.a(f7, 0.55f, 0.3f, 0.0f, 1.0f);
            f = ((3.0f - (fA2 * 2.0f)) * fA2 * fA2 * 0.38f) + 0.3f;
        }
        float f9 = ((i3 >> 16) & 255) * f;
        float f10 = ((i3 >> 8) & 255) * f;
        float f11 = (i3 & 255) * f;
        float f12 = 1.0f - f;
        int length = iArr2.length;
        int i4 = 0;
        while (i4 < length) {
            int i5 = iArr2[i4];
            iArr2[i4] = (((int) ((((i5 >> 16) & 255) * f12) + f9)) << 16) | (-16777216) | (((int) ((((i5 >> 8) & 255) * f12) + f10)) << 8) | ((int) (((i5 & 255) * f12) + f11));
            i4++;
            f8 = f8;
        }
        float f13 = f8;
        float f14 = gk4Var.e;
        float f15 = gk4Var.d;
        float f16 = z ? 0.2f : 0.15f;
        if (f14 >= 1.0f) {
            int[] iArr3 = new int[iArr2.length];
            int i6 = i2 - 1;
            float f17 = i6 / f13;
            int i7 = i - 1;
            float f18 = i7 / f13;
            float f19 = i2 / f13;
            float f20 = i / f13;
            float fA3 = v62.A(f15, 0.0f, Math.min(f19, f20));
            float f21 = 0.7f * f14;
            float f22 = 0.0f;
            for (int i8 = 0; i8 < i; i8++) {
                int i9 = 0;
                while (i9 < i2) {
                    float f23 = fA3;
                    float f24 = i9;
                    float f25 = f24 - f17;
                    float f26 = i8;
                    float f27 = f26 - f18;
                    float fAbs = Math.abs(f25) - (f19 - f23);
                    float fAbs2 = Math.abs(f27) - (f20 - f23);
                    if (fAbs <= f22 || fAbs2 <= f22) {
                        f2 = f26;
                        iArr = iArr2;
                        if (fAbs > fAbs2) {
                            f3 = f23 - fAbs;
                            f5 = f22;
                            f4 = 1.0f;
                        } else {
                            f3 = f23 - fAbs2;
                            f4 = f22;
                            f5 = 1.0f;
                        }
                    } else {
                        f2 = f26;
                        iArr = iArr2;
                        float fSqrt = (float) Math.sqrt((fAbs2 * fAbs2) + (fAbs * fAbs));
                        if (fSqrt < 1.0E-4f) {
                            fSqrt = 1.0E-4f;
                        }
                        float f28 = f23 - fSqrt;
                        f5 = fAbs2 / fSqrt;
                        f4 = fAbs / fSqrt;
                        f3 = f28;
                    }
                    if (f25 < f22) {
                        f4 = -f4;
                    }
                    if (f27 < f22) {
                        f5 = -f5;
                    }
                    int i10 = (i8 * i2) + i9;
                    if (f3 >= f14) {
                        iArr3[i10] = iArr[i10];
                        f6 = f14;
                    } else {
                        float f29 = f4;
                        f6 = f14;
                        float fA4 = 1.0f - v62.A(f3 / f14, f22, 1.0f);
                        float f30 = f6 * 1.6f * fA4 * fA4;
                        int i11 = iArr[(v62.B(k75.m0(f2 - (f30 * f5)), 0, i7) * i2) + v62.B(k75.m0(f24 - (f29 * f30)), 0, i6)];
                        f22 = 0.0f;
                        if (f3 < f21) {
                            if (f3 < 0.0f) {
                                f3 = 0.0f;
                            }
                            float f31 = 1.0f - (f3 / f21);
                            float f32 = f16 * f31 * f31;
                            int i12 = (int) (((255 - r4) * f32) + ((i11 >> 16) & 255));
                            int i13 = (i11 >> 8) & 255;
                            i11 = ((int) (((255 - r0) * f32) + (i11 & 255))) | (((int) (((255 - i13) * f32) + i13)) << 8) | (i12 << 16) | (-16777216);
                        }
                        iArr3[i10] = i11;
                    }
                    i9++;
                    fA3 = f23;
                    iArr2 = iArr;
                    f14 = f6;
                }
            }
            iArr2 = iArr3;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr2, i2, i, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        return bitmapCreateBitmap;
    }

    public static fk4 c(Bitmap bitmap, uw3 uw3Var, ew3 ew3Var, boolean z) {
        fk4 fk4Var;
        ew3Var.getClass();
        int iIdentityHashCode = System.identityHashCode(bitmap);
        int iM0 = k75.m0(uw3Var.c);
        int iM02 = k75.m0(uw3Var.d);
        int iM03 = k75.m0(uw3Var.i);
        int iM04 = k75.m0(uw3Var.o);
        int iM05 = k75.m0(uw3Var.e);
        int iM06 = k75.m0(uw3Var.p);
        float f = ew3Var.e;
        StringBuilder sb = new StringBuilder();
        sb.append(iIdentityHashCode);
        sb.append("|");
        sb.append(iM0);
        sb.append("x");
        sb.append(iM02);
        wl1.s(iM03, iM04, "|", "x", sb);
        wl1.s(iM05, iM06, "|", "|", sb);
        sb.append("|");
        sb.append(f);
        sb.append("|");
        sb.append(z);
        String string = sb.toString();
        LinkedHashMap linkedHashMap = a;
        synchronized (linkedHashMap) {
            fk4Var = (fk4) linkedHashMap.get(string);
        }
        if (fk4Var != null) {
            return fk4Var;
        }
        gk4 gk4VarD = d(bitmap, uw3Var, ew3Var, uw3Var.c, uw3Var.d, uw3Var.e);
        gk4 gk4VarD2 = d(bitmap, uw3Var, ew3Var, uw3Var.i, uw3Var.o, uw3Var.p);
        float f2 = (gk4VarD.g + gk4VarD2.g) / 2.0f;
        boolean z2 = false;
        if (!z ? f2 > 0.32f : f2 > 0.62f) {
            z2 = true;
        }
        fk4 fk4Var2 = new fk4(b(gk4VarD, z2), b(gk4VarD2, z2), z2);
        synchronized (linkedHashMap) {
            linkedHashMap.put(string, fk4Var2);
            while (true) {
                LinkedHashMap linkedHashMap2 = a;
                if (linkedHashMap2.size() > 4) {
                    Set setKeySet = linkedHashMap2.keySet();
                    setKeySet.getClass();
                    linkedHashMap2.remove(i81.I0(setKeySet));
                }
            }
        }
        return fk4Var2;
    }

    public static gk4 d(Bitmap bitmap, uw3 uw3Var, ew3 ew3Var, float f, float f2, float f3) {
        float f4 = uw3Var.b;
        float f5 = 2.0f;
        int iM0 = k75.m0(f / 2.0f);
        if (iM0 < 8) {
            iM0 = 8;
        }
        int iM02 = k75.m0(f2 / 2.0f);
        int i = iM02 >= 8 ? iM02 : 8;
        int iMax = Math.max(iM0, i);
        float f6 = 0.5f;
        if (iMax > 720) {
            f6 = 0.5f * (720.0f / iMax);
            iM0 = (iM0 * 720) / iMax;
            i = (i * 720) / iMax;
        }
        int i2 = iM0;
        int i3 = i;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        int i4 = 0;
        if (bitmap == null || bitmap.isRecycled()) {
            canvas.drawColor(-10919814);
        } else {
            float f7 = i2;
            float f8 = i3;
            float fMax = Math.max(f7 / bitmap.getWidth(), f8 / bitmap.getHeight());
            int iB = v62.B(k75.m0(f7 / fMax), 1, bitmap.getWidth());
            int iB2 = v62.B(k75.m0(f8 / fMax), 1, bitmap.getHeight());
            Rect rect = new Rect((bitmap.getWidth() - iB) / 2, (bitmap.getHeight() - iB2) / 2, (bitmap.getWidth() + iB) / 2, (bitmap.getHeight() + iB2) / 2);
            Paint paint = new Paint(2);
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.5f);
            paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            canvas.drawBitmap(bitmap, rect, new Rect(0, 0, i2, i3), paint);
        }
        int i5 = i2 * i3;
        int[] iArr = new int[i5];
        bitmapCreateBitmap.getPixels(iArr, 0, i2, 0, 0, i2, i3);
        bitmapCreateBitmap.recycle();
        int iB3 = v62.B(k75.m0(((ew3Var.e / 100.0f) + 0.3f) * Math.min(1.0f, (f2 / f4) / 72.0f) * 18.0f * f4 * f6 * 0.85f), 1, 48);
        int[] iArr2 = new int[i5];
        for (int i6 = 0; i6 < 3; i6++) {
            a(i2, i3, iB3, iArr, iArr2);
        }
        double d = 0.0d;
        int i7 = 0;
        double dE = 0.0d;
        while (i4 < i5) {
            int i8 = iArr[i4];
            d += (((i8 & 255) * 0.114d) + ((((i8 >> 8) & 255) * 0.587d) + (((i8 >> 16) & 255) * 0.299d))) / 255.0d;
            dE += (s55.E(Color.blue(i8)) * 0.0722f) + (s55.E(Color.green(i8)) * 0.7152f) + (s55.E(Color.red(i8)) * 0.2126f);
            i7++;
            i4 += 5;
            i5 = i5;
            f5 = f5;
            f4 = f4;
        }
        float fMin = Math.min(f4 * 24.0f * f6, i3 / 3.0f);
        float f9 = f3 * f6;
        float fMin2 = Math.min(i2, i3) / f5;
        if (f9 > fMin2) {
            f9 = fMin2;
        }
        double d2 = i7;
        return new gk4(iArr, i2, i3, f9, fMin, (float) (d / d2), (float) (dE / d2));
    }
}
