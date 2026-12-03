package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class za7 {
    public final long a;
    public final long b;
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
    public final String o;

    public za7(long j, long j2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13) {
        str.getClass();
        str2.getClass();
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = str9;
        this.l = str10;
        this.m = str11;
        this.n = str12;
        this.o = str13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof za7)) {
            return false;
        }
        za7 za7Var = (za7) obj;
        return this.a == za7Var.a && this.b == za7Var.b && tt3.o0(this.c, za7Var.c) && tt3.o0(this.d, za7Var.d) && tt3.o0(this.e, za7Var.e) && tt3.o0(this.f, za7Var.f) && tt3.o0(this.g, za7Var.g) && tt3.o0(this.h, za7Var.h) && tt3.o0(this.i, za7Var.i) && tt3.o0(this.j, za7Var.j) && tt3.o0(this.k, za7Var.k) && tt3.o0(this.l, za7Var.l) && tt3.o0(this.m, za7Var.m) && tt3.o0(this.n, za7Var.n) && tt3.o0(this.o, za7Var.o);
    }

    public final int hashCode() {
        int iC = u06.c(u06.c(wl1.c(this.b, Long.hashCode(this.a) * 31, 31), 31, this.c), 31, this.d);
        String str = this.e;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.i;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.j;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.k;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.l;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.m;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.n;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.o;
        return iHashCode10 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = um2.m(this.a, "RecognitionEntity(id=", ", recognizedAt=");
        sbM.append(this.b);
        sbM.append(", title=");
        sbM.append(this.c);
        um2.v(sbM, ", artist=", this.d, ", album=", this.e);
        um2.v(sbM, ", matchedVideoId=", this.f, ", artworkUrl=", this.g);
        um2.v(sbM, ", artworkLargeUrl=", this.h, ", recordLabel=", this.i);
        um2.v(sbM, ", released=", this.j, ", genreName=", this.k);
        um2.v(sbM, ", isrcCode=", this.l, ", appleLink=", this.m);
        um2.v(sbM, ", spotifyLink=", this.n, ", shazamLink=", this.o);
        sbM.append(")");
        return sbM.toString();
    }
}
