package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lx2 {
    public final String a;
    public final int b;
    public final String c;
    public final int d;
    public final Integer e;
    public final Long f;
    public final Double g;

    public lx2(String str, int i, String str2, int i2, Integer num, Long l, Double d) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = i2;
        this.e = num;
        this.f = l;
        this.g = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lx2)) {
            return false;
        }
        lx2 lx2Var = (lx2) obj;
        return tt3.o0(this.a, lx2Var.a) && this.b == lx2Var.b && tt3.o0(this.c, lx2Var.c) && this.d == lx2Var.d && tt3.o0(this.e, lx2Var.e) && tt3.o0(this.f, lx2Var.f) && tt3.o0(this.g, lx2Var.g);
    }

    public final int hashCode() {
        int iD = fo0.d(this.d, u06.c(fo0.d(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31);
        Integer num = this.e;
        int iHashCode = (iD + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.f;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Double d = this.g;
        return iHashCode2 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        return "FormatEntity(songId=" + this.a + ", itag=" + this.b + ", mimeType=" + this.c + ", bitrate=" + this.d + ", sampleRate=" + this.e + ", contentLength=" + this.f + ", loudnessDb=" + this.g + ")";
    }
}
