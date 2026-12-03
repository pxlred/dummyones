package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wb8 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Integer e;
    public final Long f;
    public final String g;

    public wb8(String str, String str2, String str3, String str4, Integer num, Long l, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = num;
        this.f = l;
        this.g = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wb8)) {
            return false;
        }
        wb8 wb8Var = (wb8) obj;
        return this.a.equals(wb8Var.a) && tt3.o0(this.b, wb8Var.b) && tt3.o0(this.c, wb8Var.c) && tt3.o0(this.d, wb8Var.d) && tt3.o0(this.e, wb8Var.e) && tt3.o0(this.f, wb8Var.f) && tt3.o0(this.g, wb8Var.g);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.f;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        String str4 = this.g;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("SongDetails(videoId=", this.a, ", title=", this.b, ", author=");
        um2.v(sbO, this.c, ", channelId=", this.d, ", durationSec=");
        sbO.append(this.e);
        sbO.append(", views=");
        sbO.append(this.f);
        sbO.append(", description=");
        return u06.s(sbO, this.g, ")");
    }
}
