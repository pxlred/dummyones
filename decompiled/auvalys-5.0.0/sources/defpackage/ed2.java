package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ed2 {
    public static final int[] j;
    public final int a;
    public final int b;
    public final o53 c;
    public final int[] d;
    public final int e;
    public final int[] f;
    public final int[] g;
    public final int[] h;
    public final int i;

    static {
        int[] iArr = {0, 8, 2, 10, 12, 4, 14, 6, 3, 11, 1, 9, 15, 7, 13, 5};
        ArrayList arrayList = new ArrayList(16);
        for (int i = 0; i < 16; i++) {
            arrayList.add(Integer.valueOf(k75.m0((((iArr[i] + 0.5f) / 16.0f) - 0.5f) * 256.0f)));
        }
        j = i81.r1(arrayList);
    }

    public ed2(int i, int i2, int i3, int i4, float f, o53 o53Var, float f2, float f3, float f4, float f5) {
        float fA;
        o53Var.getClass();
        this.a = i;
        this.b = i2;
        this.c = o53Var;
        this.d = new int[i * i2];
        this.e = Math.min(i, i2) >= 1000 ? 1 : 0;
        this.f = new int[256];
        this.g = new int[256];
        this.h = new int[256];
        double radians = Math.toRadians(f3);
        float f6 = -((float) Math.cos(radians));
        float f7 = -((float) Math.sin(radians));
        float f8 = 0.5f;
        float fSqrt = ((float) Math.sqrt((i4 * i4) + (i3 * i3))) * 0.5f;
        float f9 = 0.42f * f2;
        float fPow = (float) Math.pow(2.0d, ((f9 * f6) / fSqrt) / f);
        float[] fArr = new float[1025];
        int i5 = 0;
        while (i5 < 1025) {
            fArr[i5] = (float) Math.pow(2.0d, ((float) Math.pow(i5 / 1024.0f, 1.350000023841858d)) * (-0.84f) * f4);
            i5++;
            f8 = f8;
            f9 = f9;
            f6 = f6;
        }
        float f10 = f6;
        float f11 = f8;
        float f12 = f9;
        float f13 = 2.0f;
        float f14 = this.a / 2.0f;
        int i6 = this.b;
        float f15 = i6 / 2.0f;
        float f16 = f5 * f;
        int i7 = 0;
        while (i7 < i6) {
            float f17 = f13;
            float f18 = i7;
            float f19 = f14;
            float fPow2 = (float) Math.pow(2.0d, (((((f18 / f) - (i4 / f17)) * f7) + ((0.0f - (i3 / f17)) * f10)) * f12) / fSqrt);
            if (f18 >= f16) {
                float f20 = this.b - f16;
                fA = v62.A((f18 - f16) / (f20 < 1.0f ? 1.0f : f20), 0.0f, 1.0f);
            } else {
                fA = 0.0f;
            }
            float f21 = 1.0f - (((3.0f - (fA * f17)) * (fA * fA)) * 0.16f);
            float f22 = (f18 - f15) / f15;
            float f23 = f22 * f22;
            int i8 = this.a;
            int i9 = i7 * i8;
            int i10 = 0;
            while (i10 < i8) {
                int i11 = i8;
                float f24 = (i10 - f19) / f19;
                float f25 = ((f24 * f24) + f23) * f11;
                this.d[i9 + i10] = k75.m0(fPow2 * f21 * fArr[(int) ((f25 > 1.0f ? 1.0f : f25) * 1024.0f)] * 4096.0f);
                fPow2 *= fPow;
                i10++;
                i8 = i11;
            }
            i7++;
            f13 = f17;
            f14 = f19;
        }
        HashMap map = fd2.a;
        dd2 dd2VarF = fd2.f(this.c);
        for (int i12 = 0; i12 < 256; i12++) {
            this.f[i12] = k75.m0(dd2VarF.a[i12] * 255.0f * 16.0f);
            this.g[i12] = k75.m0(dd2VarF.b[i12] * 255.0f * 16.0f);
            this.h[i12] = k75.m0(dd2VarF.c[i12] * 255.0f * 16.0f);
        }
        this.i = k75.m0(dd2VarF.d * 256.0f);
    }

    public final void a(Bitmap bitmap, float f, int i) {
        int i2;
        int i3;
        boolean z;
        int i4;
        int i5;
        int i6;
        int i7;
        ed2 ed2Var = this;
        int iM0 = k75.m0(15.0f * f * 256.0f);
        int i8 = 32;
        int[] iArr = new int[ed2Var.a * 32];
        boolean z2 = ed2Var.c != o53.Y;
        int i9 = 0;
        while (true) {
            int i10 = ed2Var.b;
            if (i9 >= i10) {
                return;
            }
            int iMin = Math.min(i8, i10 - i9);
            int i11 = ed2Var.a;
            bitmap.getPixels(iArr, 0, i11, 0, i9, i11, iMin);
            int i12 = 0;
            while (true) {
                i2 = ed2Var.a;
                if (i12 < iMin) {
                    int i13 = i9 + i12;
                    int i14 = (i13 & 3) * 4;
                    int i15 = i12 * i2;
                    int i16 = i13 * i2;
                    int i17 = 0;
                    while (i17 < i2) {
                        int i18 = i15 + i17;
                        int i19 = iArr[i18];
                        if (z2) {
                            i3 = iM0;
                            int i20 = ed2Var.f[(i19 >> 16) & 255];
                            int i21 = ed2Var.g[(i19 >> 8) & 255];
                            z = z2;
                            int i22 = ed2Var.h[i19 & 255];
                            int i23 = ed2Var.i;
                            if (i23 != 256) {
                                int i24 = ((i22 * 19) + ((i21 * 183) + (i20 * 54))) >> 8;
                                int i25 = (((i20 - i24) * i23) >> 8) + i24;
                                int i26 = (((i21 - i24) * i23) >> 8) + i24;
                                int i27 = i24 + (((i22 - i24) * i23) >> 8);
                                i5 = i26;
                                i4 = i25;
                                i6 = i27;
                            } else {
                                i5 = i21;
                                i4 = i20;
                                i6 = i22;
                            }
                        } else {
                            i3 = iM0;
                            z = z2;
                            i4 = ((i19 >> 16) & 255) << 4;
                            i5 = ((i19 >> 8) & 255) << 4;
                            i6 = (i19 & 255) << 4;
                        }
                        int i28 = i4;
                        int i29 = ed2Var.d[i16 + i17];
                        int i30 = j[i14 + (i17 & 3)] + 128;
                        if (i3 != 0) {
                            int i31 = ed2Var.e;
                            int i32 = (1013904223 * i) + ((i13 >> i31) * 668265263) + ((i17 >> i31) * 374761393);
                            int i33 = (i32 ^ (i32 >>> 13)) * 1274126177;
                            i30 += ((((i33 ^ (i33 >>> 16)) & 65535) - 32768) * i3) >> 15;
                        }
                        int i34 = (((i28 * i29) >> 8) + i30) >> 8;
                        int i35 = (((i5 * i29) >> 8) + i30) >> 8;
                        int i36 = (((i6 * i29) >> 8) + i30) >> 8;
                        if (i34 < 0) {
                            i34 = 0;
                            i7 = 255;
                        } else {
                            i7 = 255;
                            if (i34 > 255) {
                                i34 = 255;
                            }
                        }
                        if (i35 < 0) {
                            i35 = 0;
                        } else if (i35 > i7) {
                            i35 = i7;
                        }
                        if (i36 < 0) {
                            i7 = 0;
                        } else if (i36 <= i7) {
                            i7 = i36;
                        }
                        iArr[i18] = (i34 << 16) | ((-16777216) & i19) | (i35 << 8) | i7;
                        i17++;
                        ed2Var = this;
                        iM0 = i3;
                        z2 = z;
                    }
                    i12++;
                    ed2Var = this;
                }
            }
            bitmap.setPixels(iArr, 0, i2, 0, i9, i2, iMin);
            i9 += iMin;
            ed2Var = this;
            i8 = 32;
        }
    }
}
