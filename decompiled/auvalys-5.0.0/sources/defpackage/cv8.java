package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cv8 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final Integer g;

    public cv8(String str, String str2, String str3, String str4, String str5, String str6, Integer num) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cv8)) {
            return false;
        }
        cv8 cv8Var = (cv8) obj;
        return this.a.equals(cv8Var.a) && tt3.o0(this.b, cv8Var.b) && tt3.o0(this.c, cv8Var.c) && tt3.o0(this.d, cv8Var.d) && tt3.o0(this.e, cv8Var.e) && tt3.o0(this.f, cv8Var.f) && tt3.o0(this.g, cv8Var.g);
    }

    public final int hashCode() {
        int iC = u06.c(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.g;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("SyncSaved(kind=", this.a, ", id=", this.b, ", title=");
        um2.v(sbO, this.c, ", subtitle=", this.d, ", thumbnail=");
        um2.v(sbO, this.e, ", extraId=", this.f, ", year=");
        sbO.append(this.g);
        sbO.append(")");
        return sbO.toString();
    }
}
