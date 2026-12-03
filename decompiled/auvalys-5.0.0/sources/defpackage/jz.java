package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jz {
    public static final iz Companion = new iz();
    public final int a;
    public final String b;
    public final int c;
    public final String d;
    public final Long e;
    public final Integer f;
    public final Integer g;
    public final String h;

    public /* synthetic */ jz(int i, int i2, String str, int i3, String str2, Long l, Integer num, Integer num2, String str3) {
        if (255 != (i & 255)) {
            kz7.F0(i, 255, hz.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
        this.c = i3;
        this.d = str2;
        this.e = l;
        this.f = num;
        this.g = num2;
        this.h = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jz)) {
            return false;
        }
        jz jzVar = (jz) obj;
        return this.a == jzVar.a && tt3.o0(this.b, jzVar.b) && this.c == jzVar.c && tt3.o0(this.d, jzVar.d) && tt3.o0(this.e, jzVar.e) && tt3.o0(this.f, jzVar.f) && tt3.o0(this.g, jzVar.g) && tt3.o0(this.h, jzVar.h);
    }

    public final int hashCode() {
        int iC = u06.c(fo0.d(this.c, u06.c(Integer.hashCode(this.a) * 31, 31, this.b), 31), 31, this.d);
        Long l = this.e;
        int iHashCode = (iC + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.f;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.g;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.h;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "AudioFormat(itag=" + this.a + ", mimeType=" + this.b + ", bitrate=" + this.c + ", url=" + this.d + ", contentLength=" + this.e + ", sampleRate=" + this.f + ", channels=" + this.g + ", quality=" + this.h + ")";
    }

    public jz(int i, String str, int i2, String str2, Long l, Integer num, Integer num2, String str3) {
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = str2;
        this.e = l;
        this.f = num;
        this.g = num2;
        this.h = str3;
    }
}
