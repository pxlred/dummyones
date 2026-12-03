package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zc0 {
    public static final zc0 a = new zc0();

    public static int a(double d, int i, int i2) {
        int i3;
        int i4;
        yj0 yj0VarW = dt1.W(i);
        yj0 yj0VarW2 = dt1.W(i2);
        double d2 = 1.0d - d;
        double d3 = (yj0VarW2.c * d) + (yj0VarW.c * d2);
        double d4 = (yj0VarW2.d * d) + (yj0VarW.d * d2);
        double d5 = (yj0VarW2.e * d) + (d2 * yj0VarW.e);
        mv9 mv9Var = mv9.k;
        mv9Var.getClass();
        double d6 = mv9Var.b;
        double d7 = mv9Var.e;
        double dExpm1 = Math.expm1(Math.hypot(d4, d5) * 0.0228d) / 0.0228d;
        double d8 = mv9Var.i;
        double d9 = dExpm1 / d8;
        double dAtan2 = Math.atan2(d5, d4) * 57.29577951308232d;
        if (dAtan2 < 0.0d) {
            dAtan2 += 360.0d;
        }
        double d10 = d3 / (1.0d - ((d3 - 100.0d) * 0.007d));
        double d11 = d10 / 100.0d;
        Math.sqrt(d11);
        Math.sqrt(((d9 / Math.sqrt(d11)) * d7) / (d6 + 4.0d));
        double d12 = dAtan2 * 0.017453292519943295d;
        Math.log1p(d8 * d9 * 0.0228d);
        Math.cos(d12);
        Math.sin(d12);
        double d13 = mv9Var.h;
        double dPow = Math.pow(((d9 == 0.0d || d10 == 0.0d) ? 0.0d : d9 / Math.sqrt(d11)) / Math.pow(1.64d - Math.pow(0.29d, mv9Var.a), 0.73d), 1.1111111111111112d);
        double dCos = (Math.cos(d12 + 2.0d) + 3.8d) * 0.25d;
        double dPow2 = Math.pow(d11, (1.0d / d7) / mv9Var.j) * d6;
        double d14 = dCos * 3846.153846153846d * mv9Var.f * mv9Var.d;
        double d15 = dPow2 / mv9Var.c;
        double dSin = Math.sin(d12);
        double dCos2 = Math.cos(d12);
        double d16 = (((0.305d + d15) * 23.0d) * dPow) / (((dPow * 108.0d) * dSin) + (((11.0d * dPow) * dCos2) + (d14 * 23.0d)));
        double d17 = dCos2 * d16;
        double d18 = d16 * dSin;
        double d19 = d15 * 460.0d;
        double d20 = ((288.0d * d18) + ((451.0d * d17) + d19)) / 1403.0d;
        double dC = fo0.c(d18, 261.0d, d19 - (891.0d * d17), 1403.0d);
        double dC2 = fo0.c(d18, 6300.0d, d19 - (d17 * 220.0d), 1403.0d);
        double dMax = Math.max(0.0d, (Math.abs(d20) * 27.13d) / (400.0d - Math.abs(d20)));
        if (d20 < 0.0d) {
            i3 = 1;
            i4 = -1;
        } else if (d20 == 0.0d) {
            i4 = 0;
            i3 = 1;
        } else {
            i3 = 1;
            i4 = 1;
        }
        double d21 = 100.0d / d13;
        double dPow3 = Math.pow(dMax, 2.380952380952381d) * i4 * d21;
        double dPow4 = Math.pow(Math.max(0.0d, (Math.abs(dC) * 27.13d) / (400.0d - Math.abs(dC))), 2.380952380952381d) * (dC < 0.0d ? -1 : dC == 0.0d ? 0 : i3) * d21;
        double dPow5 = Math.pow(Math.max(0.0d, (Math.abs(dC2) * 27.13d) / (400.0d - Math.abs(dC2))), 2.380952380952381d) * d21 * (dC2 < 0.0d ? -1 : dC2 == 0.0d ? 0 : i3);
        double[] dArr = mv9Var.g;
        double d22 = dPow3 / dArr[0];
        double d23 = dPow4 / dArr[i3];
        double d24 = dPow5 / dArr[2];
        double[][] dArr2 = yj0.g;
        double[] dArr3 = dArr2[0];
        double d25 = (dArr3[2] * d24) + (dArr3[i3] * d23) + (dArr3[0] * d22);
        double[] dArr4 = dArr2[i3];
        double d26 = (dArr4[2] * d24) + (dArr4[i3] * d23) + (dArr4[0] * d22);
        double[] dArr5 = dArr2[2];
        return rw.s(d25, d26, (d24 * dArr5[2]) + (d23 * dArr5[i3]) + (d22 * dArr5[0]));
    }
}
