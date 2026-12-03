package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g99 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final r49 g;

    public g99(long j, long j2, long j3, long j4, long j5, long j6, r49 r49Var) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = r49Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof g99)) {
            return false;
        }
        g99 g99Var = (g99) obj;
        return di9.a(this.a, g99Var.a) && di9.a(this.b, g99Var.b) && di9.a(this.c, g99Var.c) && di9.a(this.d, g99Var.d) && di9.a(this.e, g99Var.e) && di9.a(this.f, g99Var.f) && this.g.equals(g99Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + wl1.c(this.f, wl1.c(this.e, wl1.c(this.d, wl1.c(this.c, wl1.c(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31);
    }
}
