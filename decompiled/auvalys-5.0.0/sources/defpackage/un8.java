package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class un8 {
    public final int a;
    public final String b;
    public final int c;
    public final Integer d;
    public final Long e;
    public final String f;
    public final Double g;
    public final String h;
    public final m17 i;
    public final Boolean j;

    public un8(int i, String str, int i2, Integer num, Long l, String str2, Double d, String str3, m17 m17Var, Boolean bool) {
        str.getClass();
        str2.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = num;
        this.e = l;
        this.f = str2;
        this.g = d;
        this.h = str3;
        this.i = m17Var;
        this.j = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof un8)) {
            return false;
        }
        un8 un8Var = (un8) obj;
        return this.a == un8Var.a && tt3.o0(this.b, un8Var.b) && this.c == un8Var.c && tt3.o0(this.d, un8Var.d) && tt3.o0(this.e, un8Var.e) && tt3.o0(this.f, un8Var.f) && tt3.o0(this.g, un8Var.g) && tt3.o0(this.h, un8Var.h) && tt3.o0(this.i, un8Var.i) && tt3.o0(this.j, un8Var.j);
    }

    public final int hashCode() {
        int iD = fo0.d(this.c, u06.c(Integer.hashCode(this.a) * 31, 31, this.b), 31);
        Integer num = this.d;
        int iHashCode = (iD + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.e;
        int iC = u06.c((iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31, this.f);
        Double d = this.g;
        int iHashCode2 = (iC + (d == null ? 0 : d.hashCode())) * 31;
        String str = this.h;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        m17 m17Var = this.i;
        int iHashCode4 = (iHashCode3 + (m17Var == null ? 0 : m17Var.hashCode())) * 31;
        Boolean bool = this.j;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "StreamInfo(itag=" + this.a + ", mimeType=" + this.b + ", bitrate=" + this.c + ", sampleRate=" + this.d + ", contentLength=" + this.e + ", client=" + this.f + ", loudnessDb=" + this.g + ", alternativeOf=" + this.h + ", setting=" + this.i + ", best=" + this.j + ")";
    }
}
