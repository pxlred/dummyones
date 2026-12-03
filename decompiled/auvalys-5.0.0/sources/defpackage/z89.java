package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z89 {
    public final yp5 a;
    public y89 b;
    public long c;
    public long d;
    public long e;
    public long f;
    public float[] g;

    public z89() {
        yp5 yp5Var = ls3.a;
        this.a = new yp5();
        this.c = -1L;
        this.d = 0L;
        this.e = 0L;
    }

    public final void a(y89 y89Var, long j, long j2, float[] fArr, long j3) {
        long j4 = y89Var.g;
        if (j3 - j4 > 0 || j4 == Long.MIN_VALUE) {
            y89Var.g = j3;
            y89Var.a(y89Var.e, y89Var.f, j, j2, fArr);
        }
    }

    public final boolean b(long j, long j2, float[] fArr, int i, int i2) {
        boolean z;
        if (ms3.b(j2, this.d)) {
            z = false;
        } else {
            this.d = j2;
            z = true;
        }
        if (!ms3.b(j, this.e)) {
            this.e = j;
            z = true;
        }
        if (fArr != null) {
            this.g = fArr;
            z = true;
        }
        long j3 = (i << 32) | (i2 & 4294967295L);
        if (j3 == this.f) {
            return z;
        }
        this.f = j3;
        return true;
    }
}
