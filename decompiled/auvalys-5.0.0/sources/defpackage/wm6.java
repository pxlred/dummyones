package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wm6 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Long f;
    public final long g;
    public final Integer h;

    public /* synthetic */ wm6(String str, String str2, String str3, String str4, String str5, Long l, long j, Integer num, int i) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : l, (i & 64) != 0 ? 0L : j, (i & 128) != 0 ? null : num);
    }

    public static wm6 a(wm6 wm6Var, String str, String str2, String str3, String str4, Long l, long j, Integer num, int i) {
        String str5 = str;
        String str6 = wm6Var.a;
        if ((i & 2) != 0) {
            str5 = wm6Var.b;
        }
        if ((i & 4) != 0) {
            str2 = wm6Var.c;
        }
        if ((i & 8) != 0) {
            str3 = wm6Var.d;
        }
        if ((i & 16) != 0) {
            str4 = wm6Var.e;
        }
        if ((i & 32) != 0) {
            l = wm6Var.f;
        }
        if ((i & 64) != 0) {
            j = wm6Var.g;
        }
        if ((i & 128) != 0) {
            num = wm6Var.h;
        }
        str6.getClass();
        str5.getClass();
        long j2 = j;
        Long l2 = l;
        String str7 = str4;
        String str8 = str3;
        String str9 = str2;
        return new wm6(str6, str5, str9, str8, str7, l2, j2, num);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wm6)) {
            return false;
        }
        wm6 wm6Var = (wm6) obj;
        return tt3.o0(this.a, wm6Var.a) && tt3.o0(this.b, wm6Var.b) && tt3.o0(this.c, wm6Var.c) && tt3.o0(this.d, wm6Var.d) && tt3.o0(this.e, wm6Var.e) && tt3.o0(this.f, wm6Var.f) && this.g == wm6Var.g && tt3.o0(this.h, wm6Var.h);
    }

    public final int hashCode() {
        int iC = u06.c(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.f;
        int iC2 = wl1.c(this.g, (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31, 31);
        Integer num = this.h;
        return iC2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("PodcastEntity(id=", this.a, ", title=", this.b, ", author=");
        um2.v(sbO, this.c, ", thumbnailUrl=", this.d, ", channelId=");
        sbO.append(this.e);
        sbO.append(", savedAt=");
        sbO.append(this.f);
        sbO.append(", updatedAt=");
        sbO.append(this.g);
        sbO.append(", episodeCount=");
        sbO.append(this.h);
        sbO.append(")");
        return sbO.toString();
    }

    public wm6(String str, String str2, String str3, String str4, String str5, Long l, long j, Integer num) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = l;
        this.g = j;
        this.h = num;
    }
}
