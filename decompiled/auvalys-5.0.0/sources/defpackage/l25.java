package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l25 {
    public final String a;
    public final String b;
    public final long c;

    public l25(long j, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l25)) {
            return false;
        }
        l25 l25Var = (l25) obj;
        return tt3.o0(this.a, l25Var.a) && tt3.o0(this.b, l25Var.b) && this.c == l25Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + u06.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u06.q(um2.o("LyricsPickEntity(songId=", this.a, ", source=", this.b, ", pickedAt="), this.c, ")");
    }
}
