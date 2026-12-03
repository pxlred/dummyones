package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bu {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final Long e;
    public final long f;
    public final boolean g;

    public /* synthetic */ bu(String str, String str2, String str3, boolean z, Long l, long j, boolean z2, int i) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : l, (i & 32) != 0 ? 0L : j, (i & 64) != 0 ? false : z2);
    }

    public static bu a(bu buVar, String str, String str2, boolean z, Long l, long j, boolean z2, int i) {
        String str3 = str;
        String str4 = buVar.a;
        if ((i & 2) != 0) {
            str3 = buVar.b;
        }
        if ((i & 4) != 0) {
            str2 = buVar.c;
        }
        if ((i & 8) != 0) {
            z = buVar.d;
        }
        if ((i & 16) != 0) {
            l = buVar.e;
        }
        if ((i & 32) != 0) {
            j = buVar.f;
        }
        if ((i & 64) != 0) {
            z2 = buVar.g;
        }
        buVar.getClass();
        str4.getClass();
        str3.getClass();
        long j2 = j;
        Long l2 = l;
        boolean z3 = z;
        String str5 = str2;
        return new bu(str4, str3, str5, z3, l2, j2, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bu)) {
            return false;
        }
        bu buVar = (bu) obj;
        return tt3.o0(this.a, buVar.a) && tt3.o0(this.b, buVar.b) && tt3.o0(this.c, buVar.c) && this.d == buVar.d && tt3.o0(this.e, buVar.e) && this.f == buVar.f && this.g == buVar.g;
    }

    public final int hashCode() {
        int iC = u06.c(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iD = u06.d((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.d);
        Long l = this.e;
        return Boolean.hashCode(this.g) + wl1.c(this.f, (iD + (l != null ? l.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("ArtistEntity(id=", this.a, ", name=", this.b, ", thumbnailUrl=");
        sbO.append(this.c);
        sbO.append(", isChannel=");
        sbO.append(this.d);
        sbO.append(", followedAt=");
        sbO.append(this.e);
        sbO.append(", updatedAt=");
        sbO.append(this.f);
        sbO.append(", podcastChannel=");
        sbO.append(this.g);
        sbO.append(")");
        return sbO.toString();
    }

    public bu(String str, String str2, String str3, boolean z, Long l, long j, boolean z2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = l;
        this.f = j;
        this.g = z2;
    }
}
