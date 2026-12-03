package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yy5 {
    public final String a;
    public final String b;
    public final String c;
    public final Integer d;
    public final String e;
    public final Integer f;
    public final Long g;
    public final boolean h;
    public final boolean i;

    public yy5(String str, String str2, String str3, Integer num, String str4, Integer num2, Long l, boolean z, boolean z2) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = num;
        this.e = str4;
        this.f = num2;
        this.g = l;
        this.h = z;
        this.i = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yy5)) {
            return false;
        }
        yy5 yy5Var = (yy5) obj;
        return this.a.equals(yy5Var.a) && tt3.o0(this.b, yy5Var.b) && tt3.o0(this.c, yy5Var.c) && tt3.o0(this.d, yy5Var.d) && tt3.o0(this.e, yy5Var.e) && tt3.o0(this.f, yy5Var.f) && tt3.o0(this.g, yy5Var.g) && this.h == yy5Var.h && this.i == yy5Var.i;
    }

    public final int hashCode() {
        int iC = u06.c(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.f;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.g;
        return Boolean.hashCode(this.i) + u06.d((iHashCode4 + (l != null ? l.hashCode() : 0)) * 31, 31, this.h);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("OldAlbum(id=", this.a, ", title=", this.b, ", playlistId=");
        sbO.append(this.c);
        sbO.append(", year=");
        sbO.append(this.d);
        sbO.append(", thumbnailUrl=");
        sbO.append(this.e);
        sbO.append(", songCount=");
        sbO.append(this.f);
        sbO.append(", savedAt=");
        sbO.append(this.g);
        sbO.append(", uploaded=");
        sbO.append(this.h);
        sbO.append(", phone=");
        return u06.t(sbO, this.i, ")");
    }
}
