package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zn7 {
    public static final yn7 Companion = new yn7();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final String g;
    public final String h;
    public final String i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final String m;
    public final String n;

    public /* synthetic */ zn7(int i, String str, String str2, String str3, String str4, String str5, int i2, String str6, String str7, String str8, boolean z, boolean z2, boolean z3, String str9, String str10) {
        if (3 != (i & 3)) {
            kz7.F0(i, 3, xn7.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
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
            this.f = 0;
        } else {
            this.f = i2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str6;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str7;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str8;
        }
        if ((i & 512) == 0) {
            this.j = false;
        } else {
            this.j = z;
        }
        if ((i & 1024) == 0) {
            this.k = false;
        } else {
            this.k = z2;
        }
        if ((i & 2048) == 0) {
            this.l = false;
        } else {
            this.l = z3;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str9;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str10;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zn7)) {
            return false;
        }
        zn7 zn7Var = (zn7) obj;
        return tt3.o0(this.a, zn7Var.a) && tt3.o0(this.b, zn7Var.b) && tt3.o0(this.c, zn7Var.c) && tt3.o0(this.d, zn7Var.d) && tt3.o0(this.e, zn7Var.e) && this.f == zn7Var.f && tt3.o0(this.g, zn7Var.g) && tt3.o0(this.h, zn7Var.h) && tt3.o0(this.i, zn7Var.i) && this.j == zn7Var.j && this.k == zn7Var.k && this.l == zn7Var.l && tt3.o0(this.m, zn7Var.m) && tt3.o0(this.n, zn7Var.n);
    }

    public final int hashCode() {
        int iC = u06.c(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iD = fo0.d(this.f, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        String str4 = this.g;
        int iHashCode3 = (iD + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.i;
        int iD2 = u06.d(u06.d(u06.d((iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.j), 31, this.k), 31, this.l);
        String str7 = this.m;
        int iHashCode5 = (iD2 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.n;
        return iHashCode5 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("SavedItem(id=", this.a, ", title=", this.b, ", artist=");
        um2.v(sbO, this.c, ", album=", this.d, ", artwork=");
        sbO.append(this.e);
        sbO.append(", durationSec=");
        sbO.append(this.f);
        sbO.append(", artistIds=");
        um2.v(sbO, this.g, ", artistNames=", this.h, ", albumId=");
        sbO.append(this.i);
        sbO.append(", explicit=");
        sbO.append(this.j);
        sbO.append(", video=");
        u06.C(sbO, this.k, ", episode=", this.l, ", localUri=");
        return um2.l(sbO, this.m, ", origin=", this.n, ")");
    }

    public zn7(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, String str8, boolean z, boolean z2, boolean z3, String str9, String str10) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = i;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = z;
        this.k = z2;
        this.l = z3;
        this.m = str9;
        this.n = str10;
    }
}
