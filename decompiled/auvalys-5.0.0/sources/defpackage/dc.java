package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dc {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Integer e;
    public final String f;
    public final String g;
    public final Integer h;
    public final Long i;
    public final long j;
    public final boolean k;

    public /* synthetic */ dc(String str, String str2, String str3, String str4, Integer num, String str5, String str6, Integer num2, Long l, long j, boolean z, int i) {
        this(str, str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : num2, (i & 256) != 0 ? null : l, (i & 512) != 0 ? 0L : j, (i & 1024) != 0 ? false : z);
    }

    public static dc a(dc dcVar, String str, String str2, String str3, Integer num, String str4, String str5, Integer num2, Long l, long j, int i) {
        String str6 = dcVar.a;
        if ((i & 2) != 0) {
            str = dcVar.b;
        }
        String str7 = str;
        if ((i & 4) != 0) {
            str2 = dcVar.c;
        }
        String str8 = str2;
        String str9 = (i & 8) != 0 ? dcVar.d : str3;
        Integer num3 = (i & 16) != 0 ? dcVar.e : num;
        String str10 = (i & 32) != 0 ? dcVar.f : str4;
        String str11 = (i & 64) != 0 ? dcVar.g : str5;
        Integer num4 = (i & 128) != 0 ? dcVar.h : num2;
        Long l2 = (i & 256) != 0 ? dcVar.i : l;
        long j2 = (i & 512) != 0 ? dcVar.j : j;
        boolean z = dcVar.k;
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        return new dc(str6, str7, str8, str9, num3, str10, str11, num4, l2, j2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dc)) {
            return false;
        }
        dc dcVar = (dc) obj;
        return tt3.o0(this.a, dcVar.a) && tt3.o0(this.b, dcVar.b) && tt3.o0(this.c, dcVar.c) && tt3.o0(this.d, dcVar.d) && tt3.o0(this.e, dcVar.e) && tt3.o0(this.f, dcVar.f) && tt3.o0(this.g, dcVar.g) && tt3.o0(this.h, dcVar.h) && tt3.o0(this.i, dcVar.i) && this.j == dcVar.j && this.k == dcVar.k;
    }

    public final int hashCode() {
        int iC = u06.c(u06.c(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        Integer num = this.e;
        int iHashCode = (iC + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.h;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.i;
        return Boolean.hashCode(this.k) + wl1.c(this.j, (iHashCode4 + (l != null ? l.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("AlbumEntity(id=", this.a, ", title=", this.b, ", artistNames=");
        um2.v(sbO, this.c, ", artistIds=", this.d, ", year=");
        sbO.append(this.e);
        sbO.append(", thumbnailUrl=");
        sbO.append(this.f);
        sbO.append(", playlistId=");
        sbO.append(this.g);
        sbO.append(", songCount=");
        sbO.append(this.h);
        sbO.append(", savedAt=");
        sbO.append(this.i);
        sbO.append(", updatedAt=");
        sbO.append(this.j);
        sbO.append(", uploaded=");
        sbO.append(this.k);
        sbO.append(")");
        return sbO.toString();
    }

    public dc(String str, String str2, String str3, String str4, Integer num, String str5, String str6, Integer num2, Long l, long j, boolean z) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = num;
        this.f = str5;
        this.g = str6;
        this.h = num2;
        this.i = l;
        this.j = j;
        this.k = z;
    }
}
