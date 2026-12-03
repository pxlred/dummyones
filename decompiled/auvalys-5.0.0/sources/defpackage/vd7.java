package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vd7 {
    public final String a;
    public final String b;
    public final int c;

    public vd7(String str, int i, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vd7)) {
            return false;
        }
        vd7 vd7Var = (vd7) obj;
        return tt3.o0(this.a, vd7Var.a) && tt3.o0(this.b, vd7Var.b) && this.c == vd7Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + u06.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u06.p(um2.o("RelatedSongEntity(songId=", this.a, ", relatedId=", this.b, ", position="), this.c, ")");
    }
}
