package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ia8 {
    public static final ha8 Companion = new ha8();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final String f;

    public /* synthetic */ ia8(int i, long j, String str, String str2, String str3, String str4, String str5) {
        if ((i & 1) == 0) {
            this.a = "";
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        this.e = (i & 16) == 0 ? 0L : j;
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str5;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ia8)) {
            return false;
        }
        ia8 ia8Var = (ia8) obj;
        return tt3.o0(this.a, ia8Var.a) && tt3.o0(this.b, ia8Var.b) && tt3.o0(this.c, ia8Var.c) && tt3.o0(this.d, ia8Var.d) && this.e == ia8Var.e && tt3.o0(this.f, ia8Var.f);
    }

    public final int hashCode() {
        int iC = u06.c(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iC2 = wl1.c(this.e, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.f;
        return iC2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("UserInfo(id=", this.a, ", name=", this.b, ", username=");
        um2.v(sbO, this.c, ", role=", this.d, ", createdAt=");
        sbO.append(this.e);
        sbO.append(", avatar=");
        sbO.append(this.f);
        sbO.append(")");
        return sbO.toString();
    }
}
