package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gq7 {
    public int e;
    public Float g;
    public long h;
    public final long[] a = new long[6];
    public final float[] b = new float[6];
    public final float[] c = new float[6];
    public final float[] d = new float[6];
    public int f = -1;

    public final void a(long j, float f) {
        float fExp;
        int i = this.f;
        float[] fArr = this.d;
        if (i < 0 || this.g != null || Math.abs(fArr[i] - f) >= 0.5f) {
            Float f2 = this.g;
            if (f2 != null) {
                this.g = null;
                b(f2.floatValue(), 0.0f, f, j);
                return;
            }
            if (this.f < 0) {
                b(f, 0.0f, f, j);
                return;
            }
            float fE = e(j);
            if (this.f < 0) {
                fExp = 0.0f;
            } else {
                int iC = c(j);
                long j2 = j - this.a[iC];
                if (j2 < 0) {
                    j2 = 0;
                }
                float f3 = this.b[iC] - fArr[iC];
                float f4 = (f3 * 9.0f) + this.c[iC];
                fExp = ((float) Math.exp(r13 * (-9.0f))) * (f4 - (((f4 * (j2 / 1.0E9f)) + f3) * 9.0f));
            }
            b(fE, fExp, f, j);
        }
    }

    public final void b(float f, float f2, float f3, long j) {
        int i = (this.f + 1) % 6;
        this.f = i;
        this.a[i] = j;
        this.b[i] = f;
        this.c[i] = f2;
        this.d[i] = f3;
        int i2 = this.e;
        if (i2 < 6) {
            this.e = i2 + 1;
        }
        this.h = j;
    }

    public final int c(long j) {
        int i = this.f;
        int i2 = this.e;
        for (int i3 = 0; i3 < i2 && this.a[i] > j; i3++) {
            i = (i + 5) % 6;
        }
        return i;
    }

    public final void d(long j, float f) {
        this.g = null;
        this.e = 0;
        this.f = -1;
        b(f, 0.0f, f, j);
    }

    public final float e(long j) {
        Float f = this.g;
        if (f != null) {
            return f.floatValue();
        }
        if (this.f < 0) {
            return 0.0f;
        }
        int iC = c(j);
        long j2 = this.a[iC];
        long j3 = j - j2;
        if (j3 < 0) {
            j3 = 0;
        }
        float f2 = j3 / 1.0E9f;
        float[] fArr = this.b;
        if (j2 > j) {
            return fArr[iC];
        }
        float f3 = fArr[iC];
        float f4 = this.d[iC];
        float f5 = f3 - f4;
        return (((((9.0f * f5) + this.c[iC]) * f2) + f5) * ((float) Math.exp(f2 * (-9.0f)))) + f4;
    }
}
