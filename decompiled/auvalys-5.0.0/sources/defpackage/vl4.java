package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vl4 {
    public static final ul4 Companion = new ul4();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public /* synthetic */ vl4(int i, String str, String str2, String str3, String str4, String str5) {
        if ((i & 1) == 0) {
            this.a = "";
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = "";
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = "user";
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str5;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vl4)) {
            return false;
        }
        vl4 vl4Var = (vl4) obj;
        return tt3.o0(this.a, vl4Var.a) && tt3.o0(this.b, vl4Var.b) && tt3.o0(this.c, vl4Var.c) && tt3.o0(this.d, vl4Var.d) && tt3.o0(this.e, vl4Var.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iC = u06.c(u06.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c), 31, this.d);
        String str2 = this.e;
        return iC + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("LiveChatUser(id=", this.a, ", username=", this.b, ", name=");
        um2.v(sbO, this.c, ", role=", this.d, ", avatar=");
        return u06.s(sbO, this.e, ")");
    }

    public vl4() {
        this.a = "";
        this.b = null;
        this.c = "";
        this.d = "user";
        this.e = null;
    }
}
