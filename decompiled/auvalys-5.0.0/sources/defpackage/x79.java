package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x79 {
    public final String a;
    public String b;
    public boolean c = false;
    public r76 d = null;

    public x79(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x79)) {
            return false;
        }
        x79 x79Var = (x79) obj;
        return tt3.o0(this.a, x79Var.a) && tt3.o0(this.b, x79Var.b) && this.c == x79Var.c && tt3.o0(this.d, x79Var.d);
    }

    public final int hashCode() {
        int iD = u06.d(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        r76 r76Var = this.d;
        return iD + (r76Var == null ? 0 : r76Var.hashCode());
    }

    public final String toString() {
        return "TextSubstitution(layoutCache=" + this.d + ", isShowingSubstitution=" + this.c + ")";
    }
}
