package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class id8 {
    public final String a;
    public final long b;
    public final long c;

    public id8(long j, long j2, String str) {
        str.getClass();
        this.a = str;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof id8)) {
            return false;
        }
        id8 id8Var = (id8) obj;
        return tt3.o0(this.a, id8Var.a) && this.b == id8Var.b && this.c == id8Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + wl1.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return u06.r(wl1.q("SongShift(songId=", this.a, ", recentMs=", this.b), ", oldMs=", this.c, ")");
    }
}
