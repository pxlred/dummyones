package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ns {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Long f;

    public ns(String str, String str2, String str3, String str4, String str5, Long l) {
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
        if (!(obj instanceof ns)) {
            return false;
        }
        ns nsVar = (ns) obj;
        return this.a.equals(nsVar.a) && this.b.equals(nsVar.b) && this.c.equals(nsVar.c) && tt3.o0(this.d, nsVar.d) && tt3.o0(this.e, nsVar.e) && tt3.o0(this.f, nsVar.f);
    }

    public final int hashCode() {
        int iC = u06.c(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.f;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("AppleSong(id=", this.a, ", name=", this.b, ", artistName=");
        um2.v(sbO, this.c, ", albumName=", this.d, ", albumId=");
        sbO.append(this.e);
        sbO.append(", durationMs=");
        sbO.append(this.f);
        sbO.append(")");
        return sbO.toString();
    }
}
