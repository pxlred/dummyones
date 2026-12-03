package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class va3 {
    public final long a;
    public final long b;
    public final long c;
    public final xb8 d;

    public va3(long j, long j2, long j3, xb8 xb8Var) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = xb8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof va3)) {
            return false;
        }
        va3 va3Var = (va3) obj;
        return this.a == va3Var.a && this.b == va3Var.b && this.c == va3Var.c && this.d.equals(va3Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + wl1.c(this.c, wl1.c(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM = um2.m(this.a, "HistoryEntry(eventId=", ", startedAt=");
        sbM.append(this.b);
        u06.B(sbM, ", playedMs=", this.c, ", song=");
        sbM.append(this.d);
        sbM.append(")");
        return sbM.toString();
    }
}
