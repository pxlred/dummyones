package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nd {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final long g;
    public final long h;
    public final boolean i;
    public final Long j;
    public final int k;
    public final int l;
    public final int m;

    public nd(String str, String str2, String str3, String str4, String str5, int i, long j, long j2, boolean z, Long l, int i2, int i3, int i4) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = i;
        this.g = j;
        this.h = j2;
        this.i = z;
        this.j = l;
        this.k = i2;
        this.l = i3;
        this.m = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nd)) {
            return false;
        }
        nd ndVar = (nd) obj;
        return tt3.o0(this.a, ndVar.a) && tt3.o0(this.b, ndVar.b) && tt3.o0(this.c, ndVar.c) && tt3.o0(this.d, ndVar.d) && tt3.o0(this.e, ndVar.e) && this.f == ndVar.f && this.g == ndVar.g && this.h == ndVar.h && this.i == ndVar.i && tt3.o0(this.j, ndVar.j) && this.k == ndVar.k && this.l == ndVar.l && this.m == ndVar.m;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iD = u06.d(wl1.c(this.h, wl1.c(this.g, fo0.d(this.f, (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31, 31), 31), 31), 31, this.i);
        Long l = this.j;
        return Integer.hashCode(this.m) + fo0.d(this.l, fo0.d(this.k, (iD + (l != null ? l.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("AlbumStats(albumId=", this.a, ", title=", this.b, ", artistNames=");
        um2.v(sbO, this.c, ", artistIds=", this.d, ", thumbnailUrl=");
        sbO.append(this.e);
        sbO.append(", count=");
        sbO.append(this.f);
        sbO.append(", totalSec=");
        sbO.append(this.g);
        u06.B(sbO, ", playMs=", this.h, ", explicit=");
        sbO.append(this.i);
        sbO.append(", lastAdded=");
        sbO.append(this.j);
        sbO.append(", libraryCount=");
        u06.v(this.k, this.l, ", doneCount=", ", workingCount=", sbO);
        return u06.p(sbO, this.m, ")");
    }
}
