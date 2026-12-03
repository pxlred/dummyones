package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b89 {
    public static final b89 d = new b89(0, 0, null, null, 0, null, 0, 0, null, 16777215);
    public final ke8 a;
    public final s76 b;
    public final bf6 c;

    public b89(long j, long j2, ax2 ax2Var, aw2 aw2Var, long j3, g08 g08Var, int i, long j4, aj4 aj4Var, int i2) {
        this(new ke8((i2 & 1) != 0 ? k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u) : j, (i2 & 2) != 0 ? hk8.m(0L, Float.NaN) : j2, (i2 & 4) != 0 ? null : ax2Var, (ww2) null, (xw2) null, (i2 & 32) != 0 ? null : aw2Var, (i2 & 64) != 0 ? null : "tnum", (i2 & 128) != 0 ? hk8.m(0L, Float.NaN) : j3, (la0) null, (m69) null, (vw4) null, k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u), (l49) null, (i2 & 8192) != 0 ? null : g08Var, (we6) null), new s76((32768 & i2) != 0 ? 0 : i, 0, (131072 & i2) != 0 ? hk8.m(0L, Float.NaN) : j4, null, null, (i2 & 1048576) != 0 ? null : aj4Var, 0, 0, null), null);
    }

    public static b89 a(b89 b89Var, long j, long j2, ax2 ax2Var, ww2 ww2Var, aw2 aw2Var, String str, long j3, g08 g08Var, int i, long j4, aj4 aj4Var, int i2, int i3) {
        o92 o92Var;
        long j5;
        bf6 bf6Var = tt3.h;
        long jA = (i3 & 1) != 0 ? b89Var.a.a.a() : j;
        long j6 = (i3 & 2) != 0 ? b89Var.a.b : j2;
        ax2 ax2Var2 = (i3 & 4) != 0 ? b89Var.a.c : ax2Var;
        ww2 ww2Var2 = (i3 & 8) != 0 ? b89Var.a.d : ww2Var;
        ke8 ke8Var = b89Var.a;
        xw2 xw2Var = ke8Var.e;
        aw2 aw2Var2 = (i3 & 32) != 0 ? ke8Var.f : aw2Var;
        String str2 = (i3 & 64) != 0 ? ke8Var.g : str;
        long j7 = (i3 & 128) != 0 ? ke8Var.h : j3;
        la0 la0Var = ke8Var.i;
        m69 m69Var = ke8Var.j;
        vw4 vw4Var = ke8Var.k;
        long j8 = ke8Var.l;
        l49 l49Var = ke8Var.m;
        g08 g08Var2 = (i3 & 8192) != 0 ? ke8Var.n : g08Var;
        o92 o92Var2 = ke8Var.p;
        int i4 = (i3 & 32768) != 0 ? b89Var.b.a : i;
        int i5 = (i3 & 65536) != 0 ? b89Var.b.b : 1;
        if ((i3 & 131072) != 0) {
            o92Var = o92Var2;
            j5 = b89Var.b.c;
        } else {
            o92Var = o92Var2;
            j5 = j4;
        }
        s76 s76Var = b89Var.b;
        o69 o69Var = s76Var.d;
        bf6 bf6Var2 = (i3 & 524288) != 0 ? b89Var.c : bf6Var;
        return new b89(new ke8(di9.a(jA, ke8Var.a.a()) ? ke8Var.a : jA != 16 ? new da1(jA) : k69.a, j6, ax2Var2, ww2Var2, xw2Var, aw2Var2, str2, j7, la0Var, m69Var, vw4Var, j8, l49Var, g08Var2, bf6Var2 != null ? bf6Var2.a : null, o92Var), new s76(i4, i5, j5, o69Var, bf6Var2 != null ? bf6Var2.b : null, (i3 & 1048576) != 0 ? s76Var.f : aj4Var, (i3 & 2097152) != 0 ? s76Var.g : i2, s76Var.h, s76Var.i), bf6Var2);
    }

    public static b89 e(b89 b89Var, long j, long j2, ax2 ax2Var, long j3, int i, long j4, int i2) {
        long jM = (i2 & 2) != 0 ? hk8.m(0L, Float.NaN) : j2;
        ax2 ax2Var2 = (i2 & 4) != 0 ? null : ax2Var;
        long jM2 = (i2 & 128) != 0 ? hk8.m(0L, Float.NaN) : j3;
        long jD = k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u);
        int i3 = (32768 & i2) != 0 ? 0 : i;
        long jM3 = (i2 & 131072) != 0 ? hk8.m(0L, Float.NaN) : j4;
        ke8 ke8VarA = le8.a(b89Var.a, j, null, Float.NaN, jM, ax2Var2, null, null, null, null, jM2, null, null, null, jD, null, null, null, null);
        s76 s76VarA = t76.a(b89Var.b, i3, 0, jM3, null, null, null, 0, 0, null);
        return (b89Var.a == ke8VarA && b89Var.b == s76VarA) ? b89Var : new b89(ke8VarA, s76VarA);
    }

    public final long b() {
        return this.a.a.a();
    }

    public final boolean c(b89 b89Var) {
        if (this != b89Var) {
            return tt3.o0(this.b, b89Var.b) && this.a.a(b89Var.a);
        }
        return true;
    }

    public final b89 d(b89 b89Var) {
        return (b89Var == null || b89Var.equals(d)) ? this : new b89(this.a.c(b89Var.a), this.b.a(b89Var.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b89)) {
            return false;
        }
        b89 b89Var = (b89) obj;
        return tt3.o0(this.a, b89Var.a) && tt3.o0(this.b, b89Var.b) && tt3.o0(this.c, b89Var.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        bf6 bf6Var = this.c;
        return iHashCode + (bf6Var != null ? bf6Var.hashCode() : 0);
    }

    public final String toString() {
        String strI = p81.i(b());
        ke8 ke8Var = this.a;
        nf0 nf0VarB = ke8Var.a.b();
        float fU = ke8Var.a.u();
        String strE = e89.e(ke8Var.b);
        ax2 ax2Var = ke8Var.c;
        ww2 ww2Var = ke8Var.d;
        xw2 xw2Var = ke8Var.e;
        aw2 aw2Var = ke8Var.f;
        String str = ke8Var.g;
        String strE2 = e89.e(ke8Var.h);
        la0 la0Var = ke8Var.i;
        m69 m69Var = ke8Var.j;
        vw4 vw4Var = ke8Var.k;
        String strI2 = p81.i(ke8Var.l);
        l49 l49Var = ke8Var.m;
        g08 g08Var = ke8Var.n;
        o92 o92Var = ke8Var.p;
        s76 s76Var = this.b;
        String strB = k39.b(s76Var.a);
        String strA = n49.a(s76Var.b);
        String strE3 = e89.e(s76Var.c);
        o69 o69Var = s76Var.d;
        aj4 aj4Var = s76Var.f;
        String strA2 = vi4.a(s76Var.g);
        String strA3 = dh3.a(s76Var.h);
        n79 n79Var = s76Var.i;
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append(strI);
        sb.append(", brush=");
        sb.append(nf0VarB);
        sb.append(", alpha=");
        sb.append(fU);
        sb.append(", fontSize=");
        sb.append(strE);
        sb.append(", fontWeight=");
        sb.append(ax2Var);
        sb.append(", fontStyle=");
        sb.append(ww2Var);
        sb.append(", fontSynthesis=");
        sb.append(xw2Var);
        sb.append(", fontFamily=");
        sb.append(aw2Var);
        sb.append(", fontFeatureSettings=");
        um2.v(sb, str, ", letterSpacing=", strE2, ", baselineShift=");
        sb.append(la0Var);
        sb.append(", textGeometricTransform=");
        sb.append(m69Var);
        sb.append(", localeList=");
        sb.append(vw4Var);
        sb.append(", background=");
        sb.append(strI2);
        sb.append(", textDecoration=");
        sb.append(l49Var);
        sb.append(", shadow=");
        sb.append(g08Var);
        sb.append(", drawStyle=");
        sb.append(o92Var);
        sb.append(", textAlign=");
        sb.append(strB);
        sb.append(", textDirection=");
        um2.v(sb, strA, ", lineHeight=", strE3, ", textIndent=");
        sb.append(o69Var);
        sb.append(", platformStyle=");
        sb.append(this.c);
        sb.append(", lineHeightStyle=");
        sb.append(aj4Var);
        sb.append(", lineBreak=");
        sb.append(strA2);
        sb.append(", hyphens=");
        sb.append(strA3);
        sb.append(", textMotion=");
        sb.append(n79Var);
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b89(ke8 ke8Var, s76 s76Var) {
        we6 we6Var = ke8Var.o;
        ne6 ne6Var = s76Var.e;
        this(ke8Var, s76Var, (we6Var == null && ne6Var == null) ? null : new bf6(we6Var, ne6Var));
    }

    public b89(ke8 ke8Var, s76 s76Var, bf6 bf6Var) {
        this.a = ke8Var;
        this.b = s76Var;
        this.c = bf6Var;
    }
}
