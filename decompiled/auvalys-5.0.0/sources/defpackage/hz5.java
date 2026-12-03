package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hz5 {
    public final String a;
    public final String b;
    public final Integer c;
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;
    public final boolean h;
    public final Long i;
    public final Long j;
    public final boolean k;
    public final boolean l;
    public final int m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;

    public hz5(String str, String str2, Integer num, String str3, String str4, String str5, boolean z, boolean z2, Long l, Long l2, boolean z3, boolean z4, int i, boolean z5, boolean z6, boolean z7, boolean z8) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = z;
        this.h = z2;
        this.i = l;
        this.j = l2;
        this.k = z3;
        this.l = z4;
        this.m = i;
        this.n = z5;
        this.o = z6;
        this.p = z7;
        this.q = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hz5)) {
            return false;
        }
        hz5 hz5Var = (hz5) obj;
        return this.a.equals(hz5Var.a) && tt3.o0(this.b, hz5Var.b) && tt3.o0(this.c, hz5Var.c) && tt3.o0(this.d, hz5Var.d) && tt3.o0(this.e, hz5Var.e) && tt3.o0(this.f, hz5Var.f) && this.g == hz5Var.g && this.h == hz5Var.h && tt3.o0(this.i, hz5Var.i) && tt3.o0(this.j, hz5Var.j) && this.k == hz5Var.k && this.l == hz5Var.l && this.m == hz5Var.m && this.n == hz5Var.n && this.o == hz5Var.o && this.p == hz5Var.p && this.q == hz5Var.q;
    }

    public final int hashCode() {
        int iC = u06.c(this.a.hashCode() * 31, 31, this.b);
        Integer num = this.c;
        int iHashCode = (iC + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iD = u06.d(u06.d((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.g), 31, this.h);
        Long l = this.i;
        int iHashCode4 = (iD + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.j;
        return Boolean.hashCode(this.q) + u06.d(u06.d(u06.d(fo0.d(this.m, u06.d(u06.d((iHashCode4 + (l2 != null ? l2.hashCode() : 0)) * 31, 31, this.k), 31, this.l), 31), 31, this.n), 31, this.o), 31, this.p);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("OldSong(id=", this.a, ", title=", this.b, ", durationSec=");
        sbO.append(this.c);
        sbO.append(", thumbnailUrl=");
        sbO.append(this.d);
        sbO.append(", albumId=");
        um2.v(sbO, this.e, ", albumName=", this.f, ", explicit=");
        u06.C(sbO, this.g, ", liked=", this.h, ", likedAt=");
        sbO.append(this.i);
        sbO.append(", inLibraryAt=");
        sbO.append(this.j);
        sbO.append(", downloaded=");
        u06.C(sbO, this.k, ", phone=", this.l, ", lyricsOffsetMs=");
        sbO.append(this.m);
        sbO.append(", romanize=");
        sbO.append(this.n);
        sbO.append(", uploaded=");
        u06.C(sbO, this.o, ", video=", this.p, ", episode=");
        return u06.t(sbO, this.q, ")");
    }
}
