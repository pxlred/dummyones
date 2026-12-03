package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ub0 {
    public final String a;
    public final String b;
    public final String c;
    public final Long d;
    public final String e;

    public ub0(Long l, String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = l;
        this.e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ub0)) {
            return false;
        }
        ub0 ub0Var = (ub0) obj;
        return this.a.equals(ub0Var.a) && tt3.o0(this.b, ub0Var.b) && tt3.o0(this.c, ub0Var.c) && tt3.o0(this.d, ub0Var.d) && this.e.equals(ub0Var.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.d;
        return this.e.hashCode() + ((iHashCode3 + (l != null ? l.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("Hit(title=", this.a, ", artist=", this.b, ", album=");
        sbO.append(this.c);
        sbO.append(", durationMs=");
        sbO.append(this.d);
        sbO.append(", url=");
        return u06.s(sbO, this.e, ")");
    }
}
