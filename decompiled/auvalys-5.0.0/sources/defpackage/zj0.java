package defpackage;

import android.graphics.Color;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zj0 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public /* synthetic */ zj0(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
    }

    public static zj0 a(int i) {
        nv9 nv9Var = nv9.k;
        float fH = yd5.H(Color.red(i));
        float fH2 = yd5.H(Color.green(i));
        float fH3 = yd5.H(Color.blue(i));
        float[][] fArr = yd5.e;
        float[] fArr2 = fArr[0];
        float f = (fArr2[2] * fH3) + (fArr2[1] * fH2) + (fArr2[0] * fH);
        float[] fArr3 = fArr[1];
        float f2 = (fArr3[2] * fH3) + (fArr3[1] * fH2) + (fArr3[0] * fH);
        float[] fArr4 = fArr[2];
        float f3 = (fH3 * fArr4[2]) + (fH2 * fArr4[1]) + (fH * fArr4[0]);
        float[][] fArr5 = yd5.b;
        float[] fArr6 = fArr5[0];
        float f4 = (fArr6[2] * f3) + (fArr6[1] * f2) + (fArr6[0] * f);
        float[] fArr7 = fArr5[1];
        float f5 = (fArr7[2] * f3) + (fArr7[1] * f2) + (fArr7[0] * f);
        float[] fArr8 = fArr5[2];
        float f6 = (f3 * fArr8[2]) + (f2 * fArr8[1]) + (f * fArr8[0]);
        float[] fArr9 = nv9Var.g;
        float f7 = nv9Var.i;
        float f8 = nv9Var.d;
        float f9 = nv9Var.a;
        float f10 = fArr9[0] * f4;
        float f11 = fArr9[1] * f5;
        float f12 = fArr9[2] * f6;
        float f13 = nv9Var.h;
        float fPow = (float) Math.pow((Math.abs(f10) * f13) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow((Math.abs(f11) * f13) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow((Math.abs(f12) * f13) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f10) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f11) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f12) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d = fSignum3;
        float f14 = ((float) (((fSignum2 * (-12.0d)) + (fSignum * 11.0d)) + d)) / 11.0f;
        float f15 = ((float) ((fSignum + fSignum2) - (d * 2.0d))) / 9.0f;
        float f16 = fSignum2 * 20.0f;
        float f17 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f16)) / 20.0f;
        float f18 = (((fSignum * 40.0f) + f16) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f15, f14)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f19 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f18 * nv9Var.b) / f9, nv9Var.j * f8)) * 100.0f;
        Math.sqrt(fPow4 / 100.0f);
        float f20 = f9 + 4.0f;
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, nv9Var.f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos((((((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * nv9Var.e) * nv9Var.c) * ((float) Math.sqrt((f15 * f15) + (f14 * f14)))) / (f17 + 0.305f), 0.9d)) * ((float) Math.sqrt(fPow4 / 100.0d));
        Math.sqrt((r0 * f8) / f20);
        float f21 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((f7 * fPow5 * 0.0228f) + 1.0f)) * 43.85965f;
        double d2 = f19;
        return new zj0(fAtan2, fPow5, fPow4, f21, fLog * ((float) Math.cos(d2)), fLog * ((float) Math.sin(d2)));
    }

    public static zj0 b(float f, float f2, float f3) {
        nv9 nv9Var = nv9.k;
        float f4 = nv9Var.d;
        Math.sqrt(f / 100.0d);
        float f5 = nv9Var.a + 4.0f;
        float f6 = nv9Var.i * f2;
        Math.sqrt(((f2 / ((float) Math.sqrt(r1))) * nv9Var.d) / f5);
        float f7 = (1.7f * f) / ((0.007f * f) + 1.0f);
        float fLog = ((float) Math.log((f6 * 0.0228d) + 1.0d)) * 43.85965f;
        double d = (3.1415927f * f3) / 180.0f;
        return new zj0(f3, f2, f, f7, fLog * ((float) Math.cos(d)), fLog * ((float) Math.sin(d)));
    }

    public int c(cy2 cy2Var) {
        float f = this.b;
        float fSqrt = (f == 0.0f || this.c == 0.0f) ? 0.0f : f / ((float) Math.sqrt(r3 / 100.0f));
        float f2 = cy2Var.a;
        float f3 = cy2Var.h;
        float fPow = fSqrt / ((float) Math.pow(1.64f - ((float) Math.pow((float) Math.pow(0.28999999165534973d, f2), 0.7300000190734863d)), 1.1111111640930176d));
        float f4 = (this.a * 3.1415927f) / 180.0f;
        float fCos = (((float) Math.cos(2.0f + f4)) + 3.8f) * 0.25f;
        float fPow2 = cy2Var.b * ((float) Math.pow(r3 / 100.0f, (1.0f / cy2Var.e) / cy2Var.j));
        float f5 = fCos * 3846.1538f * cy2Var.f * cy2Var.d;
        float f6 = fPow2 / cy2Var.c;
        double d = f4;
        float fSin = (float) Math.sin(d);
        float fCos2 = (float) Math.cos(d);
        float f7 = (((0.305f + f6) * 23.0f) * fPow) / (((fPow * 108.0f) * fSin) + (((11.0f * fPow) * fCos2) + (f5 * 23.0f)));
        float f8 = fCos2 * f7;
        float f9 = f7 * fSin;
        float f10 = f6 * 460.0f;
        float fC = wl1.C(f9, 261.0f, f10 - (891.0f * f8), 1403.0f);
        float fC2 = wl1.C(f9, 6300.0f, f10 - (f8 * 220.0f), 1403.0f);
        float f11 = 100.0f / f3;
        float fSignum = Math.signum(((288.0f * f9) + ((451.0f * f8) + f10)) / 1403.0f) * f11 * ((float) Math.pow(Math.max(0.0f, (Math.abs(r0) * 27.13f) / (400.0f - Math.abs(r0))), 2.3809523582458496d));
        float fSignum2 = Math.signum(fC) * f11 * ((float) Math.pow(Math.max(0.0f, (Math.abs(fC) * 27.13f) / (400.0f - Math.abs(fC))), 2.3809523582458496d));
        float fSignum3 = Math.signum(fC2) * f11 * ((float) Math.pow(Math.max(0.0f, (Math.abs(fC2) * 27.13f) / (400.0f - Math.abs(fC2))), 2.3809523582458496d));
        float[] fArr = cy2Var.g;
        float f12 = fSignum / fArr[0];
        float f13 = fSignum2 / fArr[1];
        float f14 = fSignum3 / fArr[2];
        float[][] fArr2 = rr5.j;
        float[] fArr3 = fArr2[0];
        float f15 = (fArr3[2] * f14) + (fArr3[1] * f13) + (fArr3[0] * f12);
        float[] fArr4 = fArr2[1];
        float f16 = (fArr4[2] * f14) + (fArr4[1] * f13) + (fArr4[0] * f12);
        float[] fArr5 = fArr2[2];
        return ea1.c(f15, f16, (f14 * fArr5[2]) + (f13 * fArr5[1]) + (f12 * fArr5[0]));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int d(nv9 nv9Var) {
        float fSqrt;
        float f = this.b;
        double d = f;
        float f2 = this.c;
        if (d != 0.0d) {
            double d2 = f2;
            fSqrt = d2 == 0.0d ? 0.0f : f / ((float) Math.sqrt(d2 / 100.0d));
        }
        float f3 = nv9Var.f;
        float f4 = nv9Var.h;
        float fPow = (float) Math.pow(fSqrt / Math.pow(1.64d - Math.pow(0.29d, f3), 0.73d), 1.1111111111111112d);
        double d3 = (this.a * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + d3) + 3.8d)) * 0.25f;
        float fPow2 = nv9Var.a * ((float) Math.pow(f2 / 100.0d, (1.0d / nv9Var.d) / nv9Var.j));
        float f5 = fCos * 3846.1538f * nv9Var.e * nv9Var.c;
        float f6 = fPow2 / nv9Var.b;
        float fSin = (float) Math.sin(d3);
        float fCos2 = (float) Math.cos(d3);
        float f7 = (((0.305f + f6) * 23.0f) * fPow) / (((fPow * 108.0f) * fSin) + (((11.0f * fPow) * fCos2) + (f5 * 23.0f)));
        float f8 = fCos2 * f7;
        float f9 = f7 * fSin;
        float f10 = f6 * 460.0f;
        float f11 = ((288.0f * f9) + ((451.0f * f8) + f10)) / 1403.0f;
        float fC = wl1.C(f9, 261.0f, f10 - (891.0f * f8), 1403.0f);
        float fC2 = wl1.C(f9, 6300.0f, f10 - (f8 * 220.0f), 1403.0f);
        float f12 = 100.0f / f4;
        float fSignum = Math.signum(f11) * f12 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f11) * 27.13d) / (400.0d - Math.abs(f11))), 2.380952380952381d));
        float fSignum2 = Math.signum(fC) * f12 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(fC) * 27.13d) / (400.0d - Math.abs(fC))), 2.380952380952381d));
        float fSignum3 = Math.signum(fC2) * f12 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(fC2) * 27.13d) / (400.0d - Math.abs(fC2))), 2.380952380952381d));
        float[] fArr = nv9Var.g;
        float f13 = fSignum / fArr[0];
        float f14 = fSignum2 / fArr[1];
        float f15 = fSignum3 / fArr[2];
        float[][] fArr2 = yd5.c;
        float[] fArr3 = fArr2[0];
        float f16 = (fArr3[2] * f15) + (fArr3[1] * f14) + (fArr3[0] * f13);
        float[] fArr4 = fArr2[1];
        float f17 = (fArr4[2] * f15) + (fArr4[1] * f14) + (fArr4[0] * f13);
        float[] fArr5 = fArr2[2];
        return ea1.c(f16, f17, (f15 * fArr5[2]) + (f14 * fArr5[1]) + (f13 * fArr5[0]));
    }
}
