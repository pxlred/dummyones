package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ej0 {
    public final String a;
    public final long b;
    public final long c;

    public ej0(long j, long j2, String str) {
        str.getClass();
        this.a = str;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ej0)) {
            return false;
        }
        ej0 ej0Var = (ej0) obj;
        return tt3.o0(this.a, ej0Var.a) && this.b == ej0Var.b && this.c == ej0Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + wl1.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return u06.r(wl1.q("CachedSongEntity(songId=", this.a, ", cachedAt=", this.b), ", bytes=", this.c, ")");
    }
}
