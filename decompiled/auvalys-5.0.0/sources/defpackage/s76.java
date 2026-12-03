package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s76 implements yo {
    public final int a;
    public final int b;
    public final long c;
    public final o69 d;
    public final ne6 e;
    public final aj4 f;
    public final int g;
    public final int h;
    public final n79 i;

    public s76(int i, int i2, long j, o69 o69Var, ne6 ne6Var, aj4 aj4Var, int i3, int i4, n79 n79Var) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = o69Var;
        this.e = ne6Var;
        this.f = aj4Var;
        this.g = i3;
        this.h = i4;
        this.i = n79Var;
        if (e89.a(j, hk8.m(0L, Float.NaN))) {
            return;
        }
        if (e89.c(j) >= 0.0f) {
            return;
        }
        hq3.b("lineHeight can't be negative (" + e89.c(j) + ")");
    }

    public final s76 a(s76 s76Var) {
        return s76Var == null ? this : t76.a(this, s76Var.a, s76Var.b, s76Var.c, s76Var.d, s76Var.e, s76Var.f, s76Var.g, s76Var.h, s76Var.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s76)) {
            return false;
        }
        s76 s76Var = (s76) obj;
        return this.a == s76Var.a && this.b == s76Var.b && e89.a(this.c, s76Var.c) && tt3.o0(this.d, s76Var.d) && tt3.o0(this.e, s76Var.e) && tt3.o0(this.f, s76Var.f) && this.g == s76Var.g && this.h == s76Var.h && tt3.o0(this.i, s76Var.i);
    }

    public final int hashCode() {
        int iC = wl1.c(this.c, fo0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
        o69 o69Var = this.d;
        int iHashCode = (iC + (o69Var != null ? o69Var.hashCode() : 0)) * 31;
        ne6 ne6Var = this.e;
        int iHashCode2 = (iHashCode + (ne6Var != null ? ne6Var.hashCode() : 0)) * 31;
        aj4 aj4Var = this.f;
        int iD = fo0.d(this.h, fo0.d(this.g, (iHashCode2 + (aj4Var != null ? aj4Var.hashCode() : 0)) * 31, 31), 31);
        n79 n79Var = this.i;
        return iD + (n79Var != null ? n79Var.hashCode() : 0);
    }

    public final String toString() {
        String strB = k39.b(this.a);
        String strA = n49.a(this.b);
        String strE = e89.e(this.c);
        String strA2 = vi4.a(this.g);
        String strA3 = dh3.a(this.h);
        StringBuilder sbO = um2.o("ParagraphStyle(textAlign=", strB, ", textDirection=", strA, ", lineHeight=");
        sbO.append(strE);
        sbO.append(", textIndent=");
        sbO.append(this.d);
        sbO.append(", platformStyle=");
        sbO.append(this.e);
        sbO.append(", lineHeightStyle=");
        sbO.append(this.f);
        sbO.append(", lineBreak=");
        um2.v(sbO, strA2, ", hyphens=", strA3, ", textMotion=");
        sbO.append(this.i);
        sbO.append(")");
        return sbO.toString();
    }
}
