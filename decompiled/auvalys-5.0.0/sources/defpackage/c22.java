package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c22 {
    public final String a;
    public final sp5 b;
    public final boolean c;
    public final String d;

    public c22(String str, sp5 sp5Var, boolean z, String str2) {
        str.getClass();
        this.a = str;
        this.b = sp5Var;
        this.c = z;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c22)) {
            return false;
        }
        c22 c22Var = (c22) obj;
        return tt3.o0(this.a, c22Var.a) && this.b.equals(c22Var.b) && this.c == c22Var.c && tt3.o0(this.d, c22Var.d);
    }

    public final int hashCode() {
        int iD = u06.d((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        String str = this.d;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "DialItem(key=" + this.a + ", item=" + this.b + ", pinned=" + this.c + ", localPlaylistId=" + this.d + ")";
    }
}
