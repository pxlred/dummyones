package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class l64 {
    public static final boolean[] a;

    static {
        dg2 dg2Var = d64.r0;
        int iA = dg2Var.a();
        boolean[] zArr = new boolean[iA];
        for (int i = 0; i < iA; i++) {
            zArr[i] = ((d64) dg2Var.get(i)).X;
        }
        a = zArr;
    }

    public static double a(double[] dArr, double[] dArr2) {
        double d;
        dArr.getClass();
        dArr2.getClass();
        int length = dArr.length;
        int i = 0;
        double d2 = 0.0d;
        while (i < length) {
            double d3 = (dArr[i] * dArr2[i]) + d2;
            int i2 = i + 1;
            int length2 = dArr.length;
            for (int i3 = i2; i3 < length2; i3++) {
                if (i == i3) {
                    d = 1.0d;
                } else {
                    boolean[] zArr = a;
                    d = (zArr[i] && zArr[i3]) ? 0.5d : 0.0d;
                }
                if (d != 0.0d) {
                    d3 += ((dArr[i3] * dArr2[i]) + (dArr[i] * dArr2[i3])) * d;
                }
            }
            i = i2;
            d2 = d3;
        }
        return d2;
    }
}
