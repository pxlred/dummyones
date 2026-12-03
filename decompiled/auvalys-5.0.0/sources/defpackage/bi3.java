package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bi3 {
    public final long a;
    public final long b;

    public bi3(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        boolean zA = di9.a(0L, 0L);
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof bi3)) {
            return false;
        }
        bi3 bi3Var = (bi3) obj;
        return zA && di9.a(this.a, bi3Var.a) && zA && di9.a(this.b, bi3Var.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + wl1.c(0L, wl1.c(this.a, Long.hashCode(0L) * 31, 31), 31);
    }
}
