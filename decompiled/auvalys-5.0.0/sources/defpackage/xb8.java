package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xb8 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final Integer g;
    public final String h;
    public final boolean i;
    public final boolean j;
    public final Long k;
    public final Long l;
    public final int m;
    public final long n;
    public final Long o;
    public final String p;
    public final boolean q;
    public final boolean r;
    public final boolean s;

    public /* synthetic */ xb8(String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, boolean z, boolean z2, Long l, Long l2, String str8, boolean z3, boolean z4, boolean z5, int i) {
        this(str, str2, str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : num, (i & 128) != 0 ? null : str7, (i & 256) != 0 ? false : z, (i & 512) != 0 ? false : z2, (i & 1024) != 0 ? null : l, (i & 2048) != 0 ? null : l2, 0, 0L, null, (32768 & i) != 0 ? null : str8, (65536 & i) != 0 ? false : z3, (131072 & i) != 0 ? false : z4, (i & 262144) != 0 ? false : z5);
    }

    public static xb8 a(xb8 xb8Var, String str, String str2, String str3, String str4, String str5, Integer num, String str6, boolean z, boolean z2, Long l, Long l2, String str7, boolean z3, boolean z4, boolean z5, int i) {
        Long l3;
        String str8;
        String str9 = xb8Var.a;
        String str10 = (i & 2) != 0 ? xb8Var.b : str;
        String str11 = (i & 4) != 0 ? xb8Var.c : str2;
        String str12 = (i & 8) != 0 ? xb8Var.d : str3;
        String str13 = (i & 16) != 0 ? xb8Var.e : str4;
        String str14 = (i & 32) != 0 ? xb8Var.f : str5;
        Integer num2 = (i & 64) != 0 ? xb8Var.g : num;
        String str15 = (i & 128) != 0 ? xb8Var.h : str6;
        boolean z6 = (i & 256) != 0 ? xb8Var.i : z;
        boolean z7 = (i & 512) != 0 ? xb8Var.j : z2;
        Long l4 = (i & 1024) != 0 ? xb8Var.k : l;
        Long l5 = (i & 2048) != 0 ? xb8Var.l : l2;
        int i2 = xb8Var.m;
        String str16 = str10;
        String str17 = str11;
        String str18 = str12;
        String str19 = str13;
        String str20 = str14;
        Integer num3 = num2;
        String str21 = str15;
        boolean z8 = z6;
        boolean z9 = z7;
        Long l6 = l4;
        Long l7 = l5;
        long j = xb8Var.n;
        Long l8 = xb8Var.o;
        if ((i & 32768) != 0) {
            l3 = l8;
            str8 = xb8Var.p;
        } else {
            l3 = l8;
            str8 = str7;
        }
        boolean z10 = (i & 65536) != 0 ? xb8Var.q : z3;
        boolean z11 = (i & 131072) != 0 ? xb8Var.r : z4;
        boolean z12 = (i & 262144) != 0 ? xb8Var.s : z5;
        xb8Var.getClass();
        str9.getClass();
        str16.getClass();
        str17.getClass();
        str18.getClass();
        return new xb8(str9, str16, str17, str18, str19, str20, num3, str21, z8, z9, l6, l7, i2, j, l3, str8, z10, z11, z12);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xb8)) {
            return false;
        }
        xb8 xb8Var = (xb8) obj;
        return tt3.o0(this.a, xb8Var.a) && tt3.o0(this.b, xb8Var.b) && tt3.o0(this.c, xb8Var.c) && tt3.o0(this.d, xb8Var.d) && tt3.o0(this.e, xb8Var.e) && tt3.o0(this.f, xb8Var.f) && tt3.o0(this.g, xb8Var.g) && tt3.o0(this.h, xb8Var.h) && this.i == xb8Var.i && this.j == xb8Var.j && tt3.o0(this.k, xb8Var.k) && tt3.o0(this.l, xb8Var.l) && this.m == xb8Var.m && this.n == xb8Var.n && tt3.o0(this.o, xb8Var.o) && tt3.o0(this.p, xb8Var.p) && this.q == xb8Var.q && this.r == xb8Var.r && this.s == xb8Var.s;
    }

    public final int hashCode() {
        int iC = u06.c(u06.c(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.g;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.h;
        int iD = u06.d(u06.d((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.i), 31, this.j);
        Long l = this.k;
        int iHashCode4 = (iD + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.l;
        int iC2 = wl1.c(this.n, fo0.d(this.m, (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31, 31), 31);
        Long l3 = this.o;
        int iHashCode5 = (iC2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str4 = this.p;
        return Boolean.hashCode(this.s) + u06.d(u06.d((iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31, 31, this.q), 31, this.r);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("SongEntity(id=", this.a, ", title=", this.b, ", artistNames=");
        um2.v(sbO, this.c, ", artistIds=", this.d, ", albumId=");
        um2.v(sbO, this.e, ", albumTitle=", this.f, ", durationSec=");
        sbO.append(this.g);
        sbO.append(", thumbnailUrl=");
        sbO.append(this.h);
        sbO.append(", explicit=");
        u06.C(sbO, this.i, ", isVideo=", this.j, ", likedAt=");
        sbO.append(this.k);
        sbO.append(", addedAt=");
        sbO.append(this.l);
        sbO.append(", playCount=");
        sbO.append(this.m);
        sbO.append(", totalPlayMs=");
        sbO.append(this.n);
        sbO.append(", lastPlayedAt=");
        sbO.append(this.o);
        sbO.append(", localUri=");
        sbO.append(this.p);
        sbO.append(", blocked=");
        sbO.append(this.q);
        sbO.append(", uploaded=");
        sbO.append(this.r);
        sbO.append(", episode=");
        sbO.append(this.s);
        sbO.append(")");
        return sbO.toString();
    }

    public xb8(String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, boolean z, boolean z2, Long l, Long l2, int i, long j, Long l3, String str8, boolean z3, boolean z4, boolean z5) {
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
        this.g = num;
        this.h = str7;
        this.i = z;
        this.j = z2;
        this.k = l;
        this.l = l2;
        this.m = i;
        this.n = j;
        this.o = l3;
        this.p = str8;
        this.q = z3;
        this.r = z4;
        this.s = z5;
    }
}
