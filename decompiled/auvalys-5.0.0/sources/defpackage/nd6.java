package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nd6 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;
    public final long h;

    public nd6(String str, String str2, String str3, String str4, String str5, String str6, boolean z, long j) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = z;
        this.h = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nd6)) {
            return false;
        }
        nd6 nd6Var = (nd6) obj;
        return tt3.o0(this.a, nd6Var.a) && tt3.o0(this.b, nd6Var.b) && tt3.o0(this.c, nd6Var.c) && tt3.o0(this.d, nd6Var.d) && tt3.o0(this.e, nd6Var.e) && tt3.o0(this.f, nd6Var.f) && this.g == nd6Var.g && this.h == nd6Var.h;
    }

    public final int hashCode() {
        int iC = u06.c(u06.c(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        return Long.hashCode(this.h) + u06.d((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.g);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("PinEntity(id=", this.a, ", type=", this.b, ", targetId=");
        um2.v(sbO, this.c, ", title=", this.d, ", subtitle=");
        um2.v(sbO, this.e, ", thumbnailUrl=", this.f, ", explicit=");
        sbO.append(this.g);
        sbO.append(", createdAt=");
        sbO.append(this.h);
        sbO.append(")");
        return sbO.toString();
    }
}
