package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uf7 {
    public final double a;
    public final int b;
    public final int c;
    public final double[][] d;

    public uf7(int i) {
        double[][] dArr;
        this.a = (Math.min(i, 16000) * 0.45d) / i;
        int iH = s22.H(i, 16000);
        int i2 = 16000 / iH;
        this.b = i2;
        this.c = i / iH;
        if (i2 <= 2048) {
            dArr = new double[i2][];
            for (int i3 = 0; i3 < i2; i3++) {
                dArr[i3] = a(i3 / this.b);
            }
        } else {
            dArr = null;
        }
        this.d = dArr;
    }

    public final double[] a(double d) {
        double dSin;
        double[] dArr = new double[48];
        double d2 = 0.0d;
        for (int i = 0; i < 48; i++) {
            double d3 = (i - 23) - d;
            double d4 = this.a * 2.0d * d3;
            if (Math.abs(d4) < 1.0E-12d) {
                dSin = 1.0d;
            } else {
                double d5 = d4 * 3.141592653589793d;
                dSin = Math.sin(d5) / d5;
            }
            double d6 = (d3 + 24.0d) / 48.0d;
            double dCos = dSin * ((d6 <= 0.0d || d6 >= 1.0d) ? 0.0d : (Math.cos(d6 * 12.566370614359172d) * 0.08d) + (0.42d - (Math.cos(6.283185307179586d * d6) * 0.5d)));
            dArr[i] = dCos;
            d2 += dCos;
        }
        if (d2 != 0.0d) {
            for (int i2 = 0; i2 < 48; i2++) {
                dArr[i2] = dArr[i2] / d2;
            }
        }
        return dArr;
    }
}
