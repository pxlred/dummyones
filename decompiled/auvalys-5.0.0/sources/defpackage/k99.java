package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k99 {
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
    public final long k;
    public final long l;
    public final long m;
    public final long n;

    public k99(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14) {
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
        this.k = j11;
        this.l = j12;
        this.m = j13;
        this.n = j14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k99.class != obj.getClass()) {
            return false;
        }
        k99 k99Var = (k99) obj;
        return di9.a(this.a, k99Var.a) && di9.a(this.b, k99Var.b) && di9.a(this.c, k99Var.c) && di9.a(this.d, k99Var.d) && di9.a(this.g, k99Var.g) && di9.a(this.h, k99Var.h) && di9.a(this.i, k99Var.i) && di9.a(this.j, k99Var.j) && di9.a(this.k, k99Var.k) && di9.a(this.l, k99Var.l) && di9.a(this.m, k99Var.m) && di9.a(this.n, k99Var.n);
    }

    public final int hashCode() {
        return Long.hashCode(this.n) + wl1.c(this.m, wl1.c(this.l, wl1.c(this.k, wl1.c(this.j, wl1.c(this.i, wl1.c(this.h, wl1.c(this.g, wl1.c(this.d, wl1.c(this.c, wl1.c(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
