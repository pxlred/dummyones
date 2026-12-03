package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ec implements zc4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Integer e;
    public final int f;
    public final long g;
    public final long h;
    public final boolean i;
    public final boolean j;
    public final long k;
    public final long l;
    public final x42 m;

    public ec(String str, String str2, String str3, String str4, Integer num, int i, long j, long j2, boolean z, boolean z2, long j3, long j4, x42 x42Var) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = num;
        this.f = i;
        this.g = j;
        this.h = j2;
        this.i = z;
        this.j = z2;
        this.k = j3;
        this.l = j4;
        this.m = x42Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ec)) {
            return false;
        }
        ec ecVar = (ec) obj;
        return tt3.o0(this.a, ecVar.a) && tt3.o0(this.b, ecVar.b) && tt3.o0(this.c, ecVar.c) && tt3.o0(this.d, ecVar.d) && tt3.o0(this.e, ecVar.e) && this.f == ecVar.f && this.g == ecVar.g && this.h == ecVar.h && this.i == ecVar.i && this.j == ecVar.j && this.k == ecVar.k && this.l == ecVar.l && this.m == ecVar.m;
    }

    @Override // defpackage.zc4
    public final String getKey() {
        return u06.m("a:", this.a);
    }

    public final int hashCode() {
        int iC = u06.c(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.e;
        return this.m.hashCode() + wl1.c(this.l, wl1.c(this.k, u06.d(u06.d(wl1.c(this.h, wl1.c(this.g, fo0.d(this.f, (iHashCode + (num != null ? num.hashCode() : 0)) * 31, 31), 31), 31), 31, this.i), 31, this.j), 31), 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("AlbumEntry(id=", this.a, ", title=", this.b, ", artists=");
        um2.v(sbO, this.c, ", cover=", this.d, ", year=");
        sbO.append(this.e);
        sbO.append(", count=");
        sbO.append(this.f);
        sbO.append(", totalSec=");
        sbO.append(this.g);
        u06.B(sbO, ", playMs=", this.h, ", explicit=");
        u06.C(sbO, this.i, ", saved=", this.j, ", added=");
        sbO.append(this.k);
        u06.B(sbO, ", updated=", this.l, ", dl=");
        sbO.append(this.m);
        sbO.append(")");
        return sbO.toString();
    }
}
