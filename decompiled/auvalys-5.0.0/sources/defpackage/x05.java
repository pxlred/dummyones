package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x05 {
    public double a;
    public long b;
    public boolean c;
    public long d = Long.MIN_VALUE;
    public float e = 1.0f;
    public boolean f;

    public final long a(long j, long j2, boolean z, float f) {
        double dZ = this.b == 0 ? 0.0d : v62.z((j - r6) / 1000000.0d, 0.0d, 120.0d);
        this.b = j;
        this.f = false;
        if (!this.c) {
            this.c = true;
            this.a = j2;
            this.d = j2;
            this.e = f;
            return j2;
        }
        if (!z) {
            double d = j2;
            if (Math.abs(d - this.a) > 600.0d) {
                this.f = true;
            }
            this.a = d;
            this.d = j2;
            this.e = f;
            return j2;
        }
        if (f != this.e) {
            this.f = true;
            this.a = j2;
            this.d = j2;
            this.e = f;
            return j2;
        }
        double d2 = f * dZ;
        double d3 = j2;
        double d4 = d3 - (this.a + d2);
        if (d4 >= 500.0d || d4 <= -1300.0d) {
            this.f = true;
            this.a = d3;
            this.d = j2;
            this.e = f;
            return j2;
        }
        double dExp = (1.0d - Math.exp((-dZ) / 300.0d)) * d4;
        double d5 = this.a;
        double dZ2 = v62.z(d2 + dExp, d2 * 0.5d, d2 * 1.25d);
        double dMin = d5 + (dZ2 < 0.0d ? 0.0d : dZ2);
        if (j2 == this.d) {
            dMin = Math.min(dMin, d3 + 800.0d);
        }
        this.d = j2;
        double dMax = Math.max(this.a, dMin);
        this.a = dMax;
        return (long) dMax;
    }
}
