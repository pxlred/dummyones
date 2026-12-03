package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ux0 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;

    public ux0(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
        this.i = j9;
        this.j = j10;
    }

    public final boolean equals(Object obj) {
        boolean zA = di9.a(0L, 0L);
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ux0)) {
            return false;
        }
        ux0 ux0Var = (ux0) obj;
        return di9.a(this.a, ux0Var.a) && zA && di9.a(this.j, ux0Var.j) && di9.a(this.b, ux0Var.b) && zA && di9.a(this.c, ux0Var.c) && zA && di9.a(this.d, ux0Var.d) && di9.a(this.e, ux0Var.e) && di9.a(this.f, ux0Var.f) && di9.a(this.g, ux0Var.g) && di9.a(this.h, ux0Var.h) && di9.a(this.i, ux0Var.i);
    }

    public final int hashCode() {
        return Long.hashCode(this.i) + wl1.c(this.h, wl1.c(this.g, wl1.c(this.f, wl1.c(this.e, wl1.c(this.d, wl1.c(0L, wl1.c(this.c, wl1.c(0L, wl1.c(this.b, wl1.c(this.j, wl1.c(0L, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
