package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c15 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final boolean f;
    public final long g;
    public final String h;
    public final String i;
    public final String j;
    public final boolean k;

    public /* synthetic */ c15(String str, String str2, String str3, String str4, int i, boolean z, long j, boolean z2, int i2) {
        this(str, str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? 0L : j, null, null, null, (i2 & 1024) != 0 ? true : z2);
    }

    public static c15 a(c15 c15Var, int i, long j, boolean z, int i2) {
        String str = c15Var.a;
        String str2 = c15Var.b;
        String str3 = c15Var.c;
        String str4 = c15Var.d;
        if ((i2 & 16) != 0) {
            i = c15Var.e;
        }
        int i3 = i;
        boolean z2 = (i2 & 32) != 0 ? c15Var.f : true;
        long j2 = (i2 & 64) != 0 ? c15Var.g : j;
        String str5 = c15Var.h;
        String str6 = c15Var.i;
        String str7 = c15Var.j;
        boolean z3 = (i2 & 1024) != 0 ? c15Var.k : z;
        c15Var.getClass();
        str.getClass();
        str2.getClass();
        return new c15(str, str2, str3, str4, i3, z2, j2, str5, str6, str7, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c15)) {
            return false;
        }
        c15 c15Var = (c15) obj;
        return tt3.o0(this.a, c15Var.a) && tt3.o0(this.b, c15Var.b) && tt3.o0(this.c, c15Var.c) && tt3.o0(this.d, c15Var.d) && this.e == c15Var.e && this.f == c15Var.f && this.g == c15Var.g && tt3.o0(this.h, c15Var.h) && tt3.o0(this.i, c15Var.i) && tt3.o0(this.j, c15Var.j) && this.k == c15Var.k;
    }

    public final int hashCode() {
        int iC = u06.c(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iC2 = wl1.c(this.g, u06.d(fo0.d(this.e, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31, this.f), 31);
        String str3 = this.h;
        int iHashCode2 = (iC2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.i;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.j;
        return Boolean.hashCode(this.k) + ((iHashCode3 + (str5 != null ? str5.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("LyricsEntity(songId=", this.a, ", source=", this.b, ", synced=");
        um2.v(sbO, this.c, ", plain=", this.d, ", offsetMs=");
        sbO.append(this.e);
        sbO.append(", pinned=");
        sbO.append(this.f);
        sbO.append(", fetchedAt=");
        sbO.append(this.g);
        sbO.append(", translation=");
        sbO.append(this.h);
        um2.v(sbO, ", translationLang=", this.i, ", translationMode=", this.j);
        sbO.append(", romanize=");
        sbO.append(this.k);
        sbO.append(")");
        return sbO.toString();
    }

    public c15(String str, String str2, String str3, String str4, int i, boolean z, long j, String str5, String str6, String str7, boolean z2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = z;
        this.g = j;
        this.h = str5;
        this.i = str6;
        this.j = str7;
        this.k = z2;
    }
}
