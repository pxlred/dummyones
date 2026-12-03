package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hh2 {
    public final int a;
    public final rp2[] b;
    public final double[] c;
    public final double[] d;
    public final double[] e;
    public final double[] f;
    public final boolean[] g;
    public final double[] h;
    public final double[] i;
    public final double[] j;
    public final double[] k;
    public final double[] l;
    public final double[] m;
    public final double[] n;
    public final double[] o;
    public final double[] p;
    public boolean q;
    public final double[] r = new double[5];

    public hh2(int i, int i2) {
        this.a = i;
        this.b = new rp2[i];
        this.c = new double[i];
        this.d = new double[i];
        this.e = new double[i];
        this.f = new double[i];
        this.g = new boolean[i];
        this.h = new double[i];
        this.i = new double[i];
        this.j = new double[i];
        this.k = new double[i];
        this.l = new double[i];
        int i3 = i * i2;
        this.m = new double[i3];
        this.n = new double[i3];
        this.o = new double[i3];
        this.p = new double[i3];
    }

    public final void a() {
        rt.G0(this.m);
        rt.G0(this.n);
        rt.G0(this.o);
        rt.G0(this.p);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(double d, int i) {
        boolean z;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        double d7;
        double d8;
        double d9;
        hh2 hh2Var = ih2.j;
        rp2 rp2Var = this.b[i];
        rp2Var.getClass();
        double d10 = this.c[i];
        double d11 = this.e[i];
        double d12 = this.d[i];
        double[] dArr = this.r;
        if (d10 <= 0.0d || d10 >= d / 2.0d || Math.abs(d10) > Double.MAX_VALUE || Math.abs(d11) > Double.MAX_VALUE || ((rp2Var == rp2.Y || rp2Var == rp2.i0 || rp2Var == rp2.j0) && d12 <= 0.0d)) {
            z = false;
            break;
        }
        double d13 = (d10 * 6.283185307179586d) / d;
        double dCos = Math.cos(d13);
        double dSin = Math.sin(d13);
        double dPow = Math.pow(10.0d, d11 / 40.0d);
        int iOrdinal = rp2Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                double dSqrt = Math.sqrt(2.0d) * (dSin / 2.0d) * Math.sqrt(dPow) * 2.0d;
                double d14 = dPow + 1.0d;
                double d15 = dPow - 1.0d;
                double d16 = d15 * dCos;
                double d17 = d14 - d16;
                d8 = (d17 + dSqrt) * dPow;
                double d18 = dCos * d14;
                double d19 = d14 + d16;
                double d20 = d19 + dSqrt;
                d4 = (-2.0d) * (d15 + d18);
                d2 = d19 - dSqrt;
                d3 = dPow * (d17 - dSqrt);
                d7 = 2.0d * dPow * (d15 - d18);
                d6 = d20;
            } else if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    d9 = dSin / (d12 * 2.0d);
                    d7 = 1.0d - dCos;
                    d5 = d7 / 2.0d;
                } else {
                    if (iOrdinal != 4) {
                        k91.d();
                        return;
                    }
                    d9 = dSin / (d12 * 2.0d);
                    double d21 = 1.0d + dCos;
                    d5 = d21 / 2.0d;
                    d7 = -d21;
                }
                d6 = 1.0d + d9;
                d4 = (-2.0d) * dCos;
                d2 = 1.0d - d9;
                d3 = d5;
            } else {
                double dSqrt2 = Math.sqrt(2.0d) * (dSin / 2.0d) * Math.sqrt(dPow) * 2.0d;
                double d22 = dPow + 1.0d;
                double d23 = dPow - 1.0d;
                double d24 = d23 * dCos;
                double d25 = d22 + d24;
                d8 = (d25 + dSqrt2) * dPow;
                double d26 = dCos * d22;
                double d27 = d22 - d24;
                d6 = d27 + dSqrt2;
                d2 = d27 - dSqrt2;
                d3 = dPow * (d25 - dSqrt2);
                d7 = (-2.0d) * dPow * (d23 + d26);
                d4 = (d23 - d26) * 2.0d;
            }
            d5 = d8;
        } else {
            double d28 = dSin / (d12 * 2.0d);
            double d29 = d28 * dPow;
            double d30 = d28 / dPow;
            d2 = 1.0d - d30;
            d3 = 1.0d - d29;
            d4 = dCos * (-2.0d);
            d5 = 1.0d + d29;
            d6 = 1.0d + d30;
            d7 = d4;
        }
        if (Math.abs(d6) <= Double.MAX_VALUE && Math.abs(d6) >= 1.0E-12d) {
            dArr[0] = d5 / d6;
            dArr[1] = d7 / d6;
            dArr[2] = d3 / d6;
            dArr[3] = d4 / d6;
            dArr[4] = d2 / d6;
            for (double d31 : dArr) {
                if (Math.abs(d31) > Double.MAX_VALUE) {
                    z = false;
                    break;
                }
            }
            z = true;
        }
        this.g[i] = z;
        if (z) {
            this.h[i] = dArr[0];
            this.i[i] = dArr[1];
            this.j[i] = dArr[2];
            this.k[i] = dArr[3];
            this.l[i] = dArr[4];
        }
    }

    public final double c(double d, int i) {
        int i2 = this.a;
        int i3 = i * i2;
        double d2 = d;
        for (int i4 = 0; i4 < i2; i4++) {
            if (this.g[i4]) {
                double d3 = this.h[i4] * d2;
                double d4 = this.i[i4];
                double[] dArr = this.m;
                double d5 = dArr[i3];
                double d6 = (d4 * d5) + d3;
                double d7 = this.j[i4];
                double[] dArr2 = this.n;
                double d8 = (d7 * dArr2[i3]) + d6;
                double d9 = this.k[i4];
                double[] dArr3 = this.o;
                double d10 = d8 - (d9 * dArr3[i3]);
                double d11 = this.l[i4];
                double[] dArr4 = this.p;
                double d12 = d10 - (d11 * dArr4[i3]);
                dArr2[i3] = d5;
                dArr[i3] = d2;
                dArr4[i3] = dArr3[i3];
                if (Math.abs(d12) < 1.0E-30d) {
                    d12 = 0.0d;
                }
                dArr3[i3] = d12;
                d2 = d12;
            }
            i3++;
        }
        return d2;
    }
}
