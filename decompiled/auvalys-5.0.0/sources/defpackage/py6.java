package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class py6 {
    public static final oy6 Companion = new oy6();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public /* synthetic */ py6(int i, long j, String str, String str2, String str3, String str4, String str5) {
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
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str5;
        }
        if ((i & 32) == 0) {
            this.f = 0L;
        } else {
            this.f = j;
        }
    }

    public static py6 a(py6 py6Var, String str, String str2, String str3, int i) {
        String str4 = py6Var.a;
        if ((i & 2) != 0) {
            str = py6Var.b;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            str2 = py6Var.c;
        }
        String str6 = py6Var.e;
        long j = py6Var.f;
        str4.getClass();
        str5.getClass();
        return new py6(str4, str5, str2, str3, str6, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof py6)) {
            return false;
        }
        py6 py6Var = (py6) obj;
        return tt3.o0(this.a, py6Var.a) && tt3.o0(this.b, py6Var.b) && tt3.o0(this.c, py6Var.c) && tt3.o0(this.d, py6Var.d) && tt3.o0(this.e, py6Var.e) && this.f == py6Var.f;
    }

    public final int hashCode() {
        int iC = u06.c(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        return Long.hashCode(this.f) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("ProfileUser(id=", this.a, ", name=", this.b, ", username=");
        um2.v(sbO, this.c, ", avatar=", this.d, ", role=");
        sbO.append(this.e);
        sbO.append(", createdAt=");
        sbO.append(this.f);
        sbO.append(")");
        return sbO.toString();
    }

    public py6(String str, String str2, String str3, String str4, String str5, long j) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = j;
    }
}
