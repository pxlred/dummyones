package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yg0 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public yg0(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final yg0 a(long j, long j2, long j3, long j4) {
        return new yg0(j != 16 ? j : this.a, j2 != 16 ? j2 : this.b, j3 != 16 ? j3 : this.c, j4 != 16 ? j4 : this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof yg0)) {
            return false;
        }
        yg0 yg0Var = (yg0) obj;
        return di9.a(this.a, yg0Var.a) && di9.a(this.b, yg0Var.b) && di9.a(this.c, yg0Var.c) && di9.a(this.d, yg0Var.d);
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + wl1.c(this.c, wl1.c(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }
}
