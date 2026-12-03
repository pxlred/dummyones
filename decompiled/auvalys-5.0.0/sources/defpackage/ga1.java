package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ga1 {
    public static final int[] g = {1116, 1188, 1277, 1356, 1422, 1491, 1557, 1617};
    public static final int[] h = {556, 441, 341, 225};
    public final byte a;
    public double[][] b;
    public final int[] c;
    public final double[] d;
    public double[][] e;
    public final int[] f;

    /* JADX WARN: Multi-variable type inference failed */
    public ga1(int i) {
        this.a = i;
        double[][] dArr = new double[8][];
        for (int i2 = 0; i2 < 8; i2++) {
            dArr[i2] = new double[1];
        }
        this.b = dArr;
        this.c = new int[8];
        this.d = new double[8];
        double[][] dArr2 = new double[4][];
        for (int i3 = 0; i3 < 4; i3++) {
            dArr2[i3] = new double[1];
        }
        this.e = dArr2;
        this.f = new int[4];
    }

    public final void a() {
        for (double[] dArr : this.b) {
            rt.G0(dArr);
        }
        for (double[] dArr2 : this.e) {
            rt.G0(dArr2);
        }
        int[] iArr = this.c;
        Arrays.fill(iArr, 0, iArr.length, 0);
        int[] iArr2 = this.f;
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        rt.G0(this.d);
    }

    public final void b(double d) {
        byte b;
        double d2 = d / 44100.0d;
        double[][] dArr = new double[8][];
        int i = 0;
        while (true) {
            b = this.a;
            if (i >= 8) {
                break;
            }
            dArr[i] = new double[Math.max(1, (int) ((g[i] + b) * d2))];
            i++;
        }
        this.b = dArr;
        double[][] dArr2 = new double[4][];
        for (int i2 = 0; i2 < 4; i2++) {
            dArr2[i2] = new double[Math.max(1, (int) ((h[i2] + b) * d2))];
        }
        this.e = dArr2;
        a();
    }

    public final double c(double d) {
        double d2 = 0.0d;
        for (int i = 0; i < 8; i++) {
            double[] dArr = this.b[i];
            int[] iArr = this.c;
            int i2 = iArr[i];
            double d3 = dArr[i2];
            double[] dArr2 = this.d;
            double d4 = (dArr2[i] * 0.25d) + (0.75d * d3);
            if (Math.abs(d4) < 1.0E-25d) {
                d4 = 0.0d;
            }
            dArr2[i] = d4;
            dArr[i2] = (d4 * 0.86d) + d;
            int i3 = i2 + 1;
            if (i3 == dArr.length) {
                i3 = 0;
            }
            iArr[i] = i3;
            d2 += d3;
        }
        int i4 = 0;
        while (i4 < 4) {
            double[] dArr3 = this.e[i4];
            int[] iArr2 = this.f;
            int i5 = iArr2[i4];
            double d5 = dArr3[i5];
            double d6 = (-d2) + d5;
            double d7 = (d5 * 0.5d) + d2;
            if (Math.abs(d7) < 1.0E-25d) {
                d7 = 0.0d;
            }
            dArr3[i5] = d7;
            int i6 = i5 + 1;
            if (i6 == dArr3.length) {
                i6 = 0;
            }
            iArr2[i4] = i6;
            i4++;
            d2 = d6;
        }
        return d2;
    }
}
