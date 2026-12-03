package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t54 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Long e;

    public t54(Long l, String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t54)) {
            return false;
        }
        t54 t54Var = (t54) obj;
        return this.a.equals(t54Var.a) && this.b.equals(t54Var.b) && this.c.equals(t54Var.c) && tt3.o0(this.d, t54Var.d) && tt3.o0(this.e, t54Var.e);
    }

    public final int hashCode() {
        int iC = u06.c(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.e;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("Hit(hash=", this.a, ", title=", this.b, ", artist=");
        um2.v(sbO, this.c, ", album=", this.d, ", durationMs=");
        sbO.append(this.e);
        sbO.append(")");
        return sbO.toString();
    }
}
