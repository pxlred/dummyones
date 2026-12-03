package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fz5 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Long f;

    public fz5(String str, String str2, String str3, String str4, String str5, Long l) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fz5)) {
            return false;
        }
        fz5 fz5Var = (fz5) obj;
        return this.a.equals(fz5Var.a) && tt3.o0(this.b, fz5Var.b) && tt3.o0(this.c, fz5Var.c) && tt3.o0(this.d, fz5Var.d) && tt3.o0(this.e, fz5Var.e) && tt3.o0(this.f, fz5Var.f);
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
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("OldPodcast(id=", this.a, ", title=", this.b, ", author=");
        um2.v(sbO, this.c, ", thumbnailUrl=", this.d, ", channelId=");
        sbO.append(this.e);
        sbO.append(", savedAt=");
        sbO.append(this.f);
        sbO.append(")");
        return sbO.toString();
    }
}
