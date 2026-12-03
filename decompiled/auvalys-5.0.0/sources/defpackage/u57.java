package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u57 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public u57(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof u57)) {
            return false;
        }
        u57 u57Var = (u57) obj;
        return di9.a(this.a, u57Var.a) && di9.a(this.b, u57Var.b) && di9.a(this.c, u57Var.c) && di9.a(this.d, u57Var.d);
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + wl1.c(this.c, wl1.c(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }
}
