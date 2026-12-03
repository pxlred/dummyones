package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ea9 {
    public final long a;
    public final long b;
    public final long c;

    public ea9(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ea9)) {
            return false;
        }
        ea9 ea9Var = (ea9) obj;
        return this.a == ea9Var.a && this.b == ea9Var.b && this.c == ea9Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + wl1.c(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbM = um2.m(this.a, "TimeSegment(primaryStartMs=", ", counterpartStartMs=");
        sbM.append(this.b);
        return u06.r(sbM, ", durationMs=", this.c, ")");
    }
}
