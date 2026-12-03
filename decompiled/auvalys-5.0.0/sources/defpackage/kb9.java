package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kb9 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public kb9(long j, long j2, long j3, long j4, long j5, long j6) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof kb9)) {
            return false;
        }
        kb9 kb9Var = (kb9) obj;
        return di9.a(this.a, kb9Var.a) && di9.a(this.b, kb9Var.b) && di9.a(this.c, kb9Var.c) && di9.a(this.d, kb9Var.d) && di9.a(this.e, kb9Var.e) && di9.a(this.f, kb9Var.f);
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + wl1.c(this.e, wl1.c(this.d, wl1.c(this.c, wl1.c(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31);
    }
}
