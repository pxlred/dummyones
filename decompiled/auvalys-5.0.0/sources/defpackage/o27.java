package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o27 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final int f;
    public final du4 g;
    public final String h;

    public o27(String str, String str2, String str3, String str4, int i, int i2, du4 du4Var, String str5) {
        str2.getClass();
        str3.getClass();
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = i2;
        this.g = du4Var;
        this.h = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o27)) {
            return false;
        }
        o27 o27Var = (o27) obj;
        return this.a.equals(o27Var.a) && tt3.o0(this.b, o27Var.b) && tt3.o0(this.c, o27Var.c) && tt3.o0(this.d, o27Var.d) && this.e == o27Var.e && this.f == o27Var.f && tt3.o0(this.g, o27Var.g) && tt3.o0(this.h, o27Var.h);
    }

    public final int hashCode() {
        int iC = u06.c(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iD = fo0.d(this.f, fo0.d(this.e, (iC + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
        du4 du4Var = this.g;
        return this.h.hashCode() + ((iD + (du4Var != null ? du4Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("QueueLine(key=", this.a, ", title=", this.b, ", subtitle=");
        um2.v(sbO, this.c, ", thumb=", this.d, ", index=");
        u06.v(this.e, this.f, ", position=", ", by=", sbO);
        sbO.append(this.g);
        sbO.append(", id=");
        sbO.append(this.h);
        sbO.append(")");
        return sbO.toString();
    }
}
