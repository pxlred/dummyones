package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q7 {
    public static final p7 Companion = new p7();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final boolean f;
    public final long g;
    public final long h;
    public final String i;
    public final String j;
    public final m51 k;
    public final long l;
    public final long m;
    public final long n;
    public final long o;
    public final String p;
    public final Boolean q;

    public /* synthetic */ q7(int i, String str, String str2, String str3, String str4, long j, boolean z, long j2, long j3, String str5, String str6, m51 m51Var, long j4, long j5, long j6, long j7, String str7, Boolean bool) {
        if (1 != (i & 1)) {
            kz7.F0(i, 1, o7.a.d());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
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
            this.e = 0L;
        } else {
            this.e = j;
        }
        if ((i & 32) == 0) {
            this.f = false;
        } else {
            this.f = z;
        }
        if ((i & 64) == 0) {
            this.g = 0L;
        } else {
            this.g = j2;
        }
        if ((i & 128) == 0) {
            this.h = 0L;
        } else {
            this.h = j3;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str5;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str6;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = m51Var;
        }
        if ((i & 2048) == 0) {
            this.l = 0L;
        } else {
            this.l = j4;
        }
        if ((i & 4096) == 0) {
            this.m = 0L;
        } else {
            this.m = j5;
        }
        if ((i & 8192) == 0) {
            this.n = 0L;
        } else {
            this.n = j6;
        }
        if ((i & 16384) == 0) {
            this.o = 0L;
        } else {
            this.o = j7;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = str7;
        }
        if ((i & 65536) == 0) {
            this.q = null;
        } else {
            this.q = bool;
        }
    }

    public static q7 a(q7 q7Var, String str, String str2, String str3, long j, boolean z, long j2, long j3, String str4, String str5, m51 m51Var, long j4, long j5, long j6, long j7, String str6, Boolean bool, int i) {
        String str7 = q7Var.a;
        String str8 = (i & 2) != 0 ? q7Var.b : str;
        String str9 = (i & 4) != 0 ? q7Var.c : str2;
        String str10 = (i & 8) != 0 ? q7Var.d : str3;
        long j8 = (i & 16) != 0 ? q7Var.e : j;
        boolean z2 = (i & 32) != 0 ? q7Var.f : z;
        long j9 = (i & 64) != 0 ? q7Var.g : j2;
        long j10 = (i & 128) != 0 ? q7Var.h : j3;
        String str11 = (i & 256) != 0 ? q7Var.i : str4;
        String str12 = (i & 512) != 0 ? q7Var.j : str5;
        m51 m51Var2 = (i & 1024) != 0 ? q7Var.k : m51Var;
        String str13 = str8;
        long j11 = (i & 2048) != 0 ? q7Var.l : j4;
        long j12 = (i & 4096) != 0 ? q7Var.m : j5;
        long j13 = (i & 8192) != 0 ? q7Var.n : j6;
        long j14 = (i & 16384) != 0 ? q7Var.o : j7;
        String str14 = (i & 32768) != 0 ? q7Var.p : str6;
        Boolean bool2 = (i & 65536) != 0 ? q7Var.q : bool;
        q7Var.getClass();
        str7.getClass();
        str13.getClass();
        return new q7(str7, str13, str9, str10, j8, z2, j9, j10, str11, str12, m51Var2, j11, j12, j13, j14, str14, bool2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q7)) {
            return false;
        }
        q7 q7Var = (q7) obj;
        return tt3.o0(this.a, q7Var.a) && tt3.o0(this.b, q7Var.b) && tt3.o0(this.c, q7Var.c) && tt3.o0(this.d, q7Var.d) && this.e == q7Var.e && this.f == q7Var.f && this.g == q7Var.g && this.h == q7Var.h && tt3.o0(this.i, q7Var.i) && tt3.o0(this.j, q7Var.j) && tt3.o0(this.k, q7Var.k) && this.l == q7Var.l && this.m == q7Var.m && this.n == q7Var.n && this.o == q7Var.o && tt3.o0(this.p, q7Var.p) && tt3.o0(this.q, q7Var.q);
    }

    public final int hashCode() {
        int iC = u06.c(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iC2 = wl1.c(this.h, wl1.c(this.g, u06.d(wl1.c(this.e, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31, this.f), 31), 31);
        String str3 = this.i;
        int iHashCode2 = (iC2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.j;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        m51 m51Var = this.k;
        int iC3 = wl1.c(this.o, wl1.c(this.n, wl1.c(this.m, wl1.c(this.l, (iHashCode3 + (m51Var == null ? 0 : m51Var.hashCode())) * 31, 31), 31), 31), 31);
        String str5 = this.p;
        int iHashCode4 = (iC3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.q;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("AccountState(userId=", this.a, ", name=", this.b, ", email=");
        um2.v(sbO, this.c, ", picture=", this.d, ", signedInAt=");
        sbO.append(this.e);
        sbO.append(", decided=");
        sbO.append(this.f);
        u06.B(sbO, ", lastUploadAt=", this.g, ", lastBackupAt=");
        sbO.append(this.h);
        sbO.append(", lastBackupId=");
        sbO.append(this.i);
        sbO.append(", lastHash=");
        sbO.append(this.j);
        sbO.append(", base=");
        sbO.append(this.k);
        u06.B(sbO, ", failedAt=", this.l, ", quietUntil=");
        sbO.append(this.m);
        u06.B(sbO, ", usernameNextAt=", this.n, ", statsSentAt=");
        sbO.append(this.o);
        sbO.append(", statsHash=");
        sbO.append(this.p);
        sbO.append(", statsShared=");
        sbO.append(this.q);
        sbO.append(")");
        return sbO.toString();
    }

    public q7(String str, String str2, String str3, String str4, long j, boolean z, long j2, long j3, String str5, String str6, m51 m51Var, long j4, long j5, long j6, long j7, String str7, Boolean bool) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = j;
        this.f = z;
        this.g = j2;
        this.h = j3;
        this.i = str5;
        this.j = str6;
        this.k = m51Var;
        this.l = j4;
        this.m = j5;
        this.n = j6;
        this.o = j7;
        this.p = str7;
        this.q = bool;
    }
}
