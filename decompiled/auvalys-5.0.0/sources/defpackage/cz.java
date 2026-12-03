package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cz {
    public final String a;
    public final Integer b;
    public final Integer c;
    public final Integer d;
    public final Integer e;

    public cz(String str, Integer num, Integer num2, Integer num3, Integer num4) {
        this.a = str;
        this.b = num;
        this.c = num2;
        this.d = num3;
        this.e = num4;
    }

    public static cz a(cz czVar, Integer num) {
        return new cz(czVar.a, czVar.b, czVar.c, czVar.d, num);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cz)) {
            return false;
        }
        cz czVar = (cz) obj;
        return this.a.equals(czVar.a) && tt3.o0(this.b, czVar.b) && tt3.o0(this.c, czVar.c) && tt3.o0(this.d, czVar.d) && tt3.o0(this.e, czVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.d;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.e;
        return iHashCode4 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        return "AudioFileInfo(format=" + this.a + ", sampleRate=" + this.b + ", bitDepth=" + this.c + ", channels=" + this.d + ", bitrate=" + this.e + ")";
    }
}
