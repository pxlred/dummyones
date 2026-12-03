package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cu implements zc4 {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final long e;
    public final boolean f;
    public final long g;
    public final long h;

    public cu(String str, String str2, String str3, int i, long j, boolean z, long j2, long j3) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = j;
        this.f = z;
        this.g = j2;
        this.h = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cu)) {
            return false;
        }
        cu cuVar = (cu) obj;
        return tt3.o0(this.a, cuVar.a) && tt3.o0(this.b, cuVar.b) && tt3.o0(this.c, cuVar.c) && this.d == cuVar.d && this.e == cuVar.e && this.f == cuVar.f && this.g == cuVar.g && this.h == cuVar.h;
    }

    @Override // defpackage.zc4
    public final String getKey() {
        return u06.m("r:", this.a);
    }

    public final int hashCode() {
        int iC = u06.c(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return Long.hashCode(this.h) + wl1.c(this.g, u06.d(wl1.c(this.e, fo0.d(this.d, (iC + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31, this.f), 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("ArtistEntry(id=", this.a, ", name=", this.b, ", picture=");
        sbO.append(this.c);
        sbO.append(", songs=");
        sbO.append(this.d);
        sbO.append(", playMs=");
        sbO.append(this.e);
        sbO.append(", subscribed=");
        sbO.append(this.f);
        u06.B(sbO, ", added=", this.g, ", updated=");
        return u06.q(sbO, this.h, ")");
    }
}
