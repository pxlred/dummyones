package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s18 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final List f;
    public final pt9 g;

    public s18(String str, String str2, String str3, String str4, long j, List list, pt9 pt9Var) {
        pt9Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = j;
        this.f = list;
        this.g = pt9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s18)) {
            return false;
        }
        s18 s18Var = (s18) obj;
        return this.a.equals(s18Var.a) && this.b.equals(s18Var.b) && this.c.equals(s18Var.c) && tt3.o0(this.d, s18Var.d) && this.e == s18Var.e && this.f.equals(s18Var.f) && this.g == s18Var.g;
    }

    public final int hashCode() {
        int iC = u06.c(u06.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return this.g.hashCode() + fo0.f(wl1.c(this.e, (iC + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.f);
    }

    public final String toString() {
        StringBuilder sbO = um2.o("Input(songId=", this.a, ", title=", this.b, ", artist=");
        um2.v(sbO, this.c, ", art=", this.d, ", lengthMs=");
        sbO.append(this.e);
        sbO.append(", lines=");
        sbO.append(this.f);
        sbO.append(", style=");
        sbO.append(this.g);
        sbO.append(")");
        return sbO.toString();
    }
}
