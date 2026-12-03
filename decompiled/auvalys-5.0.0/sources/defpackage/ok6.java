package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ok6 {
    public final xb8 a;
    public final int b;
    public final String c;
    public final long d;

    public ok6(xb8 xb8Var, int i, String str, long j) {
        this.a = xb8Var;
        this.b = i;
        this.c = str;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ok6)) {
            return false;
        }
        ok6 ok6Var = (ok6) obj;
        return this.a.equals(ok6Var.a) && this.b == ok6Var.b && tt3.o0(this.c, ok6Var.c) && this.d == ok6Var.d;
    }

    public final int hashCode() {
        int iD = fo0.d(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        return Long.hashCode(this.d) + ((iD + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "PlaylistItem(song=" + this.a + ", position=" + this.b + ", setVideoId=" + this.c + ", entryAddedAt=" + this.d + ")";
    }
}
