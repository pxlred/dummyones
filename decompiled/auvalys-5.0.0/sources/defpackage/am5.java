package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class am5 {
    public final int a;
    public final float b;
    public final float c;
    public float d;
    public float e;
    public float f;
    public double g;
    public double h;
    public double i;
    public int j;
    public int k;
    public final float[] l = new float[6000];
    public final float[] m = new float[6000];
    public final float[] n = new float[6000];
    public int o;

    public am5(int i) {
        this.a = Math.max(1, i / 100);
        double d = i;
        this.b = (float) (1.0d - Math.exp((-753.9822368615503d) / d));
        this.c = (float) (1.0d - Math.exp((-18849.55592153876d) / d));
    }

    public final xc8 a() {
        float[] fArr;
        float[] fArr2;
        double[] dArr;
        double d;
        g76 g76Var;
        int i = this.o;
        if (i < 2000) {
            return null;
        }
        double d2 = 0.0d;
        double d3 = 0.0d;
        double d4 = 0.0d;
        double d5 = 0.0d;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            fArr = this.m;
            fArr2 = this.l;
            if (i2 >= i) {
                break;
            }
            float f = fArr2[i2];
            if (f >= 1.0E-6f) {
                d3 += f;
                d4 += fArr[i2];
                d5 += this.n[i2];
                i3++;
            }
            i2++;
        }
        if (i3 < 1000 || d3 <= 0.0d) {
            return null;
        }
        double dLog10 = Math.log10(d3 / i3) * 10.0d;
        float[] fArr3 = new float[i];
        int i4 = 1;
        while (i4 < i) {
            int i5 = i4 - 1;
            double d6 = d2;
            fArr3[i4] = Math.max(0.0f, i52.s(fArr[i4]) - i52.s(fArr[i5])) + Math.max(0.0f, i52.s(fArr2[i4]) - i52.s(fArr2[i5]));
            i4++;
            d2 = d6;
        }
        double d7 = d2;
        Double dValueOf = Double.valueOf(d7);
        double[] dArr2 = new double[i + 1];
        int i6 = 0;
        while (i6 < i) {
            int i7 = i6 + 1;
            dArr2[i7] = dArr2[i6] + fArr3[i6];
            i6 = i7;
            dValueOf = dValueOf;
        }
        Double d8 = dValueOf;
        double[] dArr3 = new double[i];
        int i8 = 0;
        while (i8 < i) {
            int i9 = i8 - 25;
            if (i9 < 0) {
                i9 = 0;
            }
            int i10 = i8 + 26;
            if (i10 > i) {
                i10 = i;
            }
            float[] fArr4 = fArr3;
            double[] dArr4 = dArr3;
            int i11 = i8;
            double d9 = fArr4[i8] - ((dArr2[i10] - dArr2[i9]) / (i10 - i9));
            if (d9 < d7) {
                d9 = d7;
            }
            dArr4[i11] = d9;
            i8 = i11 + 1;
            fArr3 = fArr4;
            dArr3 = dArr4;
        }
        double[] dArr5 = dArr3;
        double d10 = d7;
        for (int i12 = 0; i12 < i; i12++) {
            double d11 = dArr5[i12];
            d10 += d11 * d11;
        }
        double d12 = d10 / i;
        if (d12 < 1.0E-12d) {
            g76Var = new g76(d8, d8);
        } else {
            double[] dArr6 = new double[102];
            int i13 = 29;
            while (true) {
                double d13 = d7;
                for (int i14 = i13; i14 < i; i14++) {
                    d13 = (dArr5[i14] * dArr5[i14 - i13]) + d13;
                }
                dArr = dArr6;
                int i15 = i;
                dArr[i13] = (d13 / (i - i13)) / d12;
                if (i13 == 101) {
                    break;
                }
                i13++;
                i = i15;
                dArr6 = dArr;
            }
            int i16 = 30;
            int i17 = 30;
            double d14 = Double.NEGATIVE_INFINITY;
            double d15 = d7;
            while (true) {
                double dLog = Math.log((6000.0d / i16) / 115.0d) / Math.log(2.0d);
                double dExp = Math.exp((-0.5d) * dLog * dLog) * dArr[i16];
                if (dExp > d14) {
                    d15 = dArr[i16];
                    i17 = i16;
                    d14 = dExp;
                }
                d = d15;
                if (i16 == 100) {
                    break;
                }
                i16++;
                d15 = d;
            }
            double d16 = dArr[i17 - 1];
            double d17 = dArr[i17];
            double d18 = dArr[i17 + 1];
            double d19 = (d16 - (2.0d * d17)) + d18;
            g76Var = new g76(Double.valueOf(6000.0d / (i17 + (d19 < d7 ? v62.z(((d16 - d18) * 0.5d) / d19, -0.5d, 0.5d) : d7))), Double.valueOf(v62.z(d, 0.0d, 1.0d)));
        }
        float fDoubleValue = (float) ((Number) g76Var.X).doubleValue();
        float fDoubleValue2 = (float) ((Number) g76Var.Y).doubleValue();
        float f2 = (float) dLog10;
        float f3 = (float) (d5 / d3);
        return new xc8(v62.A((v62.A((f3 - 0.015f) / 0.04f, 0.0f, 1.0f) * 0.25f) + (v62.A((fDoubleValue2 - 0.2f) / 0.24999999f, 0.0f, 1.0f) * 0.3f) + (v62.A((f2 - (-18.0f)) / 10.0f, 0.0f, 1.0f) * 0.45f), 0.0f, 1.0f), fDoubleValue, fDoubleValue2, f2, (float) (d4 / d3), f3);
    }
}
