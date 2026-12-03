package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oc9 implements sp5 {
    public static final mc9 Companion = new mc9();
    public static final g84[] r;
    public final String a;
    public final String b;
    public final List c;
    public final ad d;
    public final Integer e;
    public final List f;
    public final boolean g;
    public final boolean h;
    public final String i;
    public final String j;
    public final boolean k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;

    static {
        f79 f79Var = new f79((byte) 9);
        fc4 fc4Var = fc4.X;
        r = new g84[]{null, null, q42.I(fc4Var, f79Var), null, null, q42.I(fc4Var, new f79((byte) 10)), null, null, null, null, null, null, null, null, null, null, null};
    }

    public /* synthetic */ oc9(int i, String str, String str2, List list, ad adVar, Integer num, List list2, boolean z, boolean z2, String str3, String str4, boolean z3, String str5, String str6, String str7, String str8, String str9, String str10) {
        if (3 != (i & 3)) {
            kz7.F0(i, 3, lc9.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        int i2 = i & 4;
        ge2 ge2Var = ge2.X;
        if (i2 == 0) {
            this.c = ge2Var;
        } else {
            this.c = list;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = adVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num;
        }
        if ((i & 32) == 0) {
            this.f = ge2Var;
        } else {
            this.f = list2;
        }
        if ((i & 64) == 0) {
            this.g = false;
        } else {
            this.g = z;
        }
        if ((i & 128) == 0) {
            this.h = false;
        } else {
            this.h = z2;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str3;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str4;
        }
        if ((i & 1024) == 0) {
            this.k = false;
        } else {
            this.k = z3;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str5;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str6;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str7;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str8;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = str9;
        }
        if ((i & 65536) == 0) {
            this.q = null;
        } else {
            this.q = str10;
        }
    }

    public static oc9 b(oc9 oc9Var, List list, ad adVar, Integer num, List list2, String str, String str2, String str3, String str4, int i) {
        String str5 = oc9Var.a;
        String str6 = oc9Var.b;
        List list3 = (i & 4) != 0 ? oc9Var.c : list;
        ad adVar2 = (i & 8) != 0 ? oc9Var.d : adVar;
        Integer num2 = (i & 16) != 0 ? oc9Var.e : num;
        List list4 = (i & 32) != 0 ? oc9Var.f : list2;
        boolean z = oc9Var.g;
        List list5 = list3;
        ad adVar3 = adVar2;
        Integer num3 = num2;
        List list6 = list4;
        boolean z2 = oc9Var.h;
        String str7 = oc9Var.i;
        String str8 = oc9Var.j;
        boolean z3 = (i & 1024) != 0 ? oc9Var.k : true;
        String str9 = oc9Var.l;
        boolean z4 = z3;
        String str10 = oc9Var.m;
        String str11 = (i & 8192) != 0 ? oc9Var.n : str;
        String str12 = (i & 16384) != 0 ? oc9Var.o : str2;
        String str13 = (i & 32768) != 0 ? oc9Var.p : str3;
        String str14 = (i & 65536) != 0 ? oc9Var.q : str4;
        oc9Var.getClass();
        str5.getClass();
        str6.getClass();
        list5.getClass();
        list6.getClass();
        return new oc9(str5, str6, list5, adVar3, num3, list6, z, z2, str7, str8, z4, str9, str10, str11, str12, str13, str14);
    }

    @Override // defpackage.sp5
    public final List a() {
        return this.f;
    }

    public final String c() {
        return i81.Q0(this.c, ", ", null, null, new e59((byte) 23), 30);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oc9)) {
            return false;
        }
        oc9 oc9Var = (oc9) obj;
        return tt3.o0(this.a, oc9Var.a) && tt3.o0(this.b, oc9Var.b) && tt3.o0(this.c, oc9Var.c) && tt3.o0(this.d, oc9Var.d) && tt3.o0(this.e, oc9Var.e) && tt3.o0(this.f, oc9Var.f) && this.g == oc9Var.g && this.h == oc9Var.h && tt3.o0(this.i, oc9Var.i) && tt3.o0(this.j, oc9Var.j) && this.k == oc9Var.k && tt3.o0(this.l, oc9Var.l) && tt3.o0(this.m, oc9Var.m) && tt3.o0(this.n, oc9Var.n) && tt3.o0(this.o, oc9Var.o) && tt3.o0(this.p, oc9Var.p) && tt3.o0(this.q, oc9Var.q);
    }

    @Override // defpackage.sp5
    public final String getTitle() {
        return this.b;
    }

    public final int hashCode() {
        int iF = fo0.f(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        ad adVar = this.d;
        int iHashCode = (iF + (adVar == null ? 0 : adVar.hashCode())) * 31;
        Integer num = this.e;
        int iD = u06.d(u06.d(fo0.f((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.f), 31, this.g), 31, this.h);
        String str = this.i;
        int iHashCode2 = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.j;
        int iD2 = u06.d((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.k);
        String str3 = this.l;
        int iHashCode3 = (iD2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.m;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.n;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.o;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.p;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.q;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("Track(videoId=", this.a, ", title=", this.b, ", artists=");
        sbO.append(this.c);
        sbO.append(", album=");
        sbO.append(this.d);
        sbO.append(", durationSec=");
        sbO.append(this.e);
        sbO.append(", thumbnails=");
        sbO.append(this.f);
        sbO.append(", explicit=");
        u06.C(sbO, this.g, ", isVideo=", this.h, ", setVideoId=");
        um2.v(sbO, this.i, ", plays=", this.j, ", isEpisode=");
        sbO.append(this.k);
        sbO.append(", published=");
        sbO.append(this.l);
        sbO.append(", description=");
        um2.v(sbO, this.m, ", libraryAddToken=", this.n, ", libraryRemoveToken=");
        um2.v(sbO, this.o, ", historyRemoveToken=", this.p, ", uploadEntityId=");
        return u06.s(sbO, this.q, ")");
    }

    public oc9(String str, String str2, List list, ad adVar, Integer num, List list2, boolean z, boolean z2, String str3, String str4, boolean z3, String str5, String str6, String str7, String str8, String str9, String str10) {
        str.getClass();
        str2.getClass();
        list.getClass();
        list2.getClass();
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = adVar;
        this.e = num;
        this.f = list2;
        this.g = z;
        this.h = z2;
        this.i = str3;
        this.j = str4;
        this.k = z3;
        this.l = str5;
        this.m = str6;
        this.n = str7;
        this.o = str8;
        this.p = str9;
        this.q = str10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ oc9(String str, String str2, List list, ad adVar, Integer num, List list2, boolean z, boolean z2, String str3, String str4, boolean z3, String str5, String str6, int i) {
        int i2 = i & 4;
        ge2 ge2Var = ge2.X;
        this(str, str2, i2 != 0 ? ge2Var : list, (i & 8) != 0 ? null : adVar, (i & 16) != 0 ? null : num, (i & 32) != 0 ? ge2Var : list2, (i & 64) != 0 ? false : z, (i & 128) != 0 ? false : z2, (i & 256) != 0 ? null : str3, (i & 512) != 0 ? null : str4, (i & 1024) != 0 ? false : z3, (i & 2048) != 0 ? null : str5, (i & 4096) != 0 ? null : str6, null, null, null, null);
    }
}
