package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gz5 {
    public final Long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;

    public gz5(Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13) {
        str2.getClass();
        this.a = l;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = str9;
        this.k = str10;
        this.l = str11;
        this.m = str12;
        this.n = str13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gz5)) {
            return false;
        }
        gz5 gz5Var = (gz5) obj;
        return tt3.o0(this.a, gz5Var.a) && this.b.equals(gz5Var.b) && tt3.o0(this.c, gz5Var.c) && tt3.o0(this.d, gz5Var.d) && tt3.o0(this.e, gz5Var.e) && tt3.o0(this.f, gz5Var.f) && tt3.o0(this.g, gz5Var.g) && tt3.o0(this.h, gz5Var.h) && tt3.o0(this.i, gz5Var.i) && tt3.o0(this.j, gz5Var.j) && tt3.o0(this.k, gz5Var.k) && tt3.o0(this.l, gz5Var.l) && tt3.o0(this.m, gz5Var.m) && tt3.o0(this.n, gz5Var.n);
    }

    public final int hashCode() {
        Long l = this.a;
        int iC = u06.c(u06.c((l == null ? 0 : l.hashCode()) * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.i;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.j;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.k;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.l;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.m;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.n;
        return iHashCode10 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OldRecognition(recognizedAt=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", artist=");
        um2.v(sb, this.c, ", album=", this.d, ", coverUrl=");
        um2.v(sb, this.e, ", coverLargeUrl=", this.f, ", genre=");
        um2.v(sb, this.g, ", released=", this.h, ", label=");
        um2.v(sb, this.i, ", shazamUrl=", this.j, ", appleUrl=");
        um2.v(sb, this.k, ", spotifyUrl=", this.l, ", isrc=");
        return um2.l(sb, this.m, ", videoId=", this.n, ")");
    }
}
