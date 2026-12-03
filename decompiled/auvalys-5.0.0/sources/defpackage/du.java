package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class du {
    public final String a;
    public final String b;
    public final boolean c;
    public final String d;
    public final long e;

    public du(long j, String str, String str2, String str3, boolean z) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = str3;
        this.e = j;
    }

    public static du a(du duVar, String str, String str2, long j, int i) {
        String str3 = duVar.a;
        if ((i & 2) != 0) {
            str = duVar.b;
        }
        String str4 = str;
        boolean z = (i & 4) != 0 ? duVar.c : true;
        if ((i & 8) != 0) {
            str2 = duVar.d;
        }
        String str5 = str2;
        if ((i & 16) != 0) {
            j = duVar.e;
        }
        str3.getClass();
        return new du(j, str3, str4, str5, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof du)) {
            return false;
        }
        du duVar = (du) obj;
        return tt3.o0(this.a, duVar.a) && tt3.o0(this.b, duVar.b) && this.c == duVar.c && tt3.o0(this.d, duVar.d) && this.e == duVar.e;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iD = u06.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
        String str2 = this.d;
        return Long.hashCode(this.e) + ((iD + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("ArtistExtraEntity(artistId=", this.a, ", channelId=", this.b, ", podcastChannel=");
        sbO.append(this.c);
        sbO.append(", pageJson=");
        sbO.append(this.d);
        sbO.append(", pageAt=");
        return u06.q(sbO, this.e, ")");
    }

    public /* synthetic */ du(String str) {
        this(0L, str, null, null, false);
    }
}
