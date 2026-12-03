package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zw5 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final long f;
    public final long g;
    public final boolean h;

    public zw5(String str, String str2, String str3, String str4, boolean z, long j, long j2, boolean z2) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
        this.f = j;
        this.g = j2;
        this.h = z2;
    }

    public static zw5 a(zw5 zw5Var, boolean z, int i) {
        String str = zw5Var.a;
        String str2 = zw5Var.b;
        String str3 = zw5Var.c;
        String str4 = zw5Var.d;
        boolean z2 = (i & 16) != 0 ? zw5Var.e : false;
        long j = zw5Var.f;
        long j2 = zw5Var.g;
        if ((i & 128) != 0) {
            z = zw5Var.h;
        }
        zw5Var.getClass();
        str.getClass();
        return new zw5(str, str2, str3, str4, z2, j, j2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zw5)) {
            return false;
        }
        zw5 zw5Var = (zw5) obj;
        return tt3.o0(this.a, zw5Var.a) && this.b.equals(zw5Var.b) && this.c.equals(zw5Var.c) && tt3.o0(this.d, zw5Var.d) && this.e == zw5Var.e && this.f == zw5Var.f && this.g == zw5Var.g && this.h == zw5Var.h;
    }

    public final int hashCode() {
        int iC = u06.c(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return Boolean.hashCode(this.h) + wl1.c(this.g, wl1.c(this.f, u06.d((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.e), 31), 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("NowPlaying(id=", this.a, ", title=", this.b, ", artist=");
        um2.v(sbO, this.c, ", artworkUrl=", this.d, ", playing=");
        sbO.append(this.e);
        sbO.append(", positionMs=");
        sbO.append(this.f);
        u06.B(sbO, ", durationMs=", this.g, ", liked=");
        return u06.t(sbO, this.h, ")");
    }
}
