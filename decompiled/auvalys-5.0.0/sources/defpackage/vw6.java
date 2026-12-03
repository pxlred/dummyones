package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vw6 {
    public static final uw6 Companion = new uw6();
    public final String a;
    public final String b;

    public /* synthetic */ vw6(String str, int i, String str2) {
        this.a = (i & 1) == 0 ? "" : str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
    }

    public static vw6 a(vw6 vw6Var, String str) {
        String str2 = vw6Var.a;
        vw6Var.getClass();
        str2.getClass();
        return new vw6(str2, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vw6)) {
            return false;
        }
        vw6 vw6Var = (vw6) obj;
        return tt3.o0(this.a, vw6Var.a) && tt3.o0(this.b, vw6Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return u06.o("ProfileArtist(name=", this.a, ", thumb=", this.b, ")");
    }

    public vw6(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
