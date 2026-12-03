package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u5a {
    public final String a;
    public final boolean b;
    public final double c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public u5a(String str, boolean z, double d, String str2, String str3, String str4, String str5, String str6) {
        this.a = str;
        this.b = z;
        this.c = d;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u5a)) {
            return false;
        }
        u5a u5aVar = (u5a) obj;
        return this.a.equals(u5aVar.a) && this.b == u5aVar.b && Double.compare(this.c, u5aVar.c) == 0 && tt3.o0(this.d, u5aVar.d) && tt3.o0(this.e, u5aVar.e) && tt3.o0(this.f, u5aVar.f) && tt3.o0(this.g, u5aVar.g) && tt3.o0(this.h, u5aVar.h);
    }

    public final int hashCode() {
        int iA = u06.a(this.c, u06.d(this.a.hashCode() * 31, 31, this.b), 31);
        String str = this.d;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pointer(kind=");
        sb.append(this.a);
        sb.append(", synced=");
        sb.append(this.b);
        sb.append(", rank=");
        sb.append(this.c);
        sb.append(", url=");
        sb.append(this.d);
        um2.v(sb, ", ref=", this.e, ", inline=", this.f);
        um2.v(sb, ", title=", this.g, ", artist=", this.h);
        sb.append(")");
        return sb.toString();
    }
}
