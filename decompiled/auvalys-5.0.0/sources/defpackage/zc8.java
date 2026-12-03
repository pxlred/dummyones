package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zc8 {
    public final String a;
    public final String b;
    public final Long c;
    public final String d;
    public final String e;
    public final boolean f;
    public final Long g;
    public final String h;
    public final long i;

    public zc8(String str, String str2, Long l, String str3, String str4, boolean z, Long l2, String str5, long j) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = l;
        this.d = str3;
        this.e = str4;
        this.f = z;
        this.g = l2;
        this.h = str5;
        this.i = j;
    }

    public static zc8 a(zc8 zc8Var, String str, Long l, String str2, String str3, boolean z, Long l2, String str4, int i) {
        String str5 = zc8Var.a;
        if ((i & 2) != 0) {
            str = zc8Var.b;
        }
        String str6 = str;
        if ((i & 4) != 0) {
            l = zc8Var.c;
        }
        Long l3 = l;
        if ((i & 8) != 0) {
            str2 = zc8Var.d;
        }
        String str7 = str2;
        String str8 = (i & 16) != 0 ? zc8Var.e : str3;
        boolean z2 = (i & 32) != 0 ? zc8Var.f : z;
        Long l4 = (i & 64) != 0 ? zc8Var.g : l2;
        String str9 = (i & 128) != 0 ? zc8Var.h : str4;
        long j = zc8Var.i;
        zc8Var.getClass();
        str5.getClass();
        return new zc8(str5, str6, l3, str7, str8, z2, l4, str9, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zc8)) {
            return false;
        }
        zc8 zc8Var = (zc8) obj;
        return tt3.o0(this.a, zc8Var.a) && tt3.o0(this.b, zc8Var.b) && tt3.o0(this.c, zc8Var.c) && tt3.o0(this.d, zc8Var.d) && tt3.o0(this.e, zc8Var.e) && this.f == zc8Var.f && tt3.o0(this.g, zc8Var.g) && tt3.o0(this.h, zc8Var.h) && this.i == zc8Var.i;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.c;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iD = u06.d((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f);
        Long l2 = this.g;
        int iHashCode5 = (iD + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str4 = this.h;
        return Long.hashCode(this.i) + ((iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("SongRemoteEntity(songId=", this.a, ", uploadEntityId=", this.b, ", uploadedAt=");
        sbO.append(this.c);
        sbO.append(", libraryAddToken=");
        sbO.append(this.d);
        sbO.append(", libraryRemoveToken=");
        sbO.append(this.e);
        sbO.append(", episode=");
        sbO.append(this.f);
        sbO.append(", laterAt=");
        sbO.append(this.g);
        sbO.append(", laterSetVideoId=");
        sbO.append(this.h);
        sbO.append(", positionMs=");
        return u06.q(sbO, this.i, ")");
    }

    public /* synthetic */ zc8(String str, int i) {
        this(str, null, null, null, null, (i & 32) == 0, null, null, 0L);
    }
}
