package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vb7 {
    public final String a;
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
    public final List n;

    public vb7(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, List list) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = str9;
        this.j = str10;
        this.k = str11;
        this.l = str12;
        this.m = str13;
        this.n = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vb7)) {
            return false;
        }
        vb7 vb7Var = (vb7) obj;
        return this.a.equals(vb7Var.a) && this.b.equals(vb7Var.b) && tt3.o0(this.c, vb7Var.c) && tt3.o0(this.d, vb7Var.d) && tt3.o0(this.e, vb7Var.e) && tt3.o0(this.f, vb7Var.f) && tt3.o0(this.g, vb7Var.g) && tt3.o0(this.h, vb7Var.h) && tt3.o0(this.i, vb7Var.i) && tt3.o0(this.j, vb7Var.j) && tt3.o0(this.k, vb7Var.k) && tt3.o0(this.l, vb7Var.l) && tt3.o0(this.m, vb7Var.m) && this.n.equals(vb7Var.n);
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
        String str5 = this.g;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.h;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.i;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.j;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.k;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.l;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.m;
        return this.n.hashCode() + ((iHashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("RecognizedSong(title=", this.a, ", artist=", this.b, ", album=");
        um2.v(sbO, this.c, ", matchedVideoId=", this.d, ", artworkUrl=");
        um2.v(sbO, this.e, ", artworkLargeUrl=", this.f, ", recordLabel=");
        um2.v(sbO, this.g, ", released=", this.h, ", genreName=");
        um2.v(sbO, this.i, ", isrcCode=", this.j, ", appleLink=");
        um2.v(sbO, this.k, ", spotifyLink=", this.l, ", shazamLink=");
        sbO.append(this.m);
        sbO.append(", lyrics=");
        sbO.append(this.n);
        sbO.append(")");
        return sbO.toString();
    }
}
