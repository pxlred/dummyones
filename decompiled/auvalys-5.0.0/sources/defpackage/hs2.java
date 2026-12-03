package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hs2 implements yr2 {
    public final int a;
    public final dc2 b;
    public final long c;
    public final long d;

    public hs2(int i, int i2, dc2 dc2Var) {
        this.a = i;
        this.b = dc2Var;
        this.c = i * 1000000;
        this.d = i2 * 1000000;
    }

    @Override // defpackage.yr2
    public final long b(float f, float f2, float f3) {
        return this.d + this.c;
    }

    @Override // defpackage.yr2
    public final float c(float f, float f2, float f3, long j) {
        long j2 = j - this.d;
        if (j2 < 0) {
            j2 = 0;
        }
        long j3 = this.c;
        long j4 = j2 > j3 ? j3 : j2;
        if (j4 == 0) {
            return f3;
        }
        return (e(f, f2, f3, j4) - e(f, f2, f3, j4 - 1000000)) * 1000.0f;
    }

    @Override // defpackage.yr2
    public final float e(float f, float f2, float f3, long j) {
        long j2 = j - this.d;
        if (j2 < 0) {
            j2 = 0;
        }
        long j3 = this.c;
        if (j2 > j3) {
            j2 = j3;
        }
        float fE = this.b.e(this.a == 0 ? 1.0f : j2 / j3);
        return (f2 * fE) + ((1.0f - fE) * f);
    }
}
