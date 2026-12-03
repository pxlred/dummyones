package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kv8 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final Integer g;
    public final String h;

    public kv8(String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = num;
        this.h = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kv8)) {
            return false;
        }
        kv8 kv8Var = (kv8) obj;
        return tt3.o0(this.a, kv8Var.a) && tt3.o0(this.b, kv8Var.b) && tt3.o0(this.c, kv8Var.c) && tt3.o0(this.d, kv8Var.d) && tt3.o0(this.e, kv8Var.e) && tt3.o0(this.f, kv8Var.f) && tt3.o0(this.g, kv8Var.g) && tt3.o0(this.h, kv8Var.h);
    }

    public final int hashCode() {
        int iC = u06.c(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.g;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.h;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("SyncSong(id=", this.a, ", title=", this.b, ", artists=");
        um2.v(sbO, this.c, ", artistId=", this.d, ", album=");
        um2.v(sbO, this.e, ", albumId=", this.f, ", durationSec=");
        sbO.append(this.g);
        sbO.append(", thumbnail=");
        sbO.append(this.h);
        sbO.append(")");
        return sbO.toString();
    }
}
