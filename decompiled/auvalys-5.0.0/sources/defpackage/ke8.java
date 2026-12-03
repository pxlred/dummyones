package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ke8 implements yo {
    public final l69 a;
    public final long b;
    public final ax2 c;
    public final ww2 d;
    public final xw2 e;
    public final aw2 f;
    public final String g;
    public final long h;
    public final la0 i;
    public final m69 j;
    public final vw4 k;
    public final long l;
    public final l49 m;
    public final g08 n;
    public final we6 o;
    public final o92 p;

    public ke8(long j, long j2, ax2 ax2Var, ww2 ww2Var, xw2 xw2Var, aw2 aw2Var, String str, long j3, la0 la0Var, m69 m69Var, vw4 vw4Var, long j4, l49 l49Var, g08 g08Var, int i) {
        this((i & 1) != 0 ? k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u) : j, (i & 2) != 0 ? hk8.m(0L, Float.NaN) : j2, (i & 4) != 0 ? null : ax2Var, (i & 8) != 0 ? null : ww2Var, (i & 16) != 0 ? null : xw2Var, (i & 32) != 0 ? null : aw2Var, (i & 64) != 0 ? null : str, (i & 128) != 0 ? hk8.m(0L, Float.NaN) : j3, (i & 256) != 0 ? null : la0Var, (i & 512) != 0 ? null : m69Var, (i & 1024) != 0 ? null : vw4Var, (i & 2048) != 0 ? k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u) : j4, (i & 4096) != 0 ? null : l49Var, (i & 8192) != 0 ? null : g08Var, (we6) null);
    }

    public final boolean a(ke8 ke8Var) {
        if (this == ke8Var) {
            return true;
        }
        return e89.a(this.b, ke8Var.b) && tt3.o0(this.c, ke8Var.c) && tt3.o0(this.d, ke8Var.d) && tt3.o0(this.e, ke8Var.e) && tt3.o0(this.f, ke8Var.f) && tt3.o0(this.g, ke8Var.g) && e89.a(this.h, ke8Var.h) && tt3.o0(this.i, ke8Var.i) && tt3.o0(this.j, ke8Var.j) && tt3.o0(this.k, ke8Var.k) && di9.a(this.l, ke8Var.l) && tt3.o0(this.o, ke8Var.o);
    }

    public final boolean b(ke8 ke8Var) {
        return tt3.o0(this.a, ke8Var.a) && tt3.o0(this.m, ke8Var.m) && tt3.o0(this.n, ke8Var.n) && tt3.o0(this.p, ke8Var.p);
    }

    public final ke8 c(ke8 ke8Var) {
        if (ke8Var == null) {
            return this;
        }
        l69 l69Var = ke8Var.a;
        return le8.a(this, l69Var.a(), l69Var.b(), l69Var.u(), ke8Var.b, ke8Var.c, ke8Var.d, ke8Var.e, ke8Var.f, ke8Var.g, ke8Var.h, ke8Var.i, ke8Var.j, ke8Var.k, ke8Var.l, ke8Var.m, ke8Var.n, ke8Var.o, ke8Var.p);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ke8)) {
            return false;
        }
        ke8 ke8Var = (ke8) obj;
        return a(ke8Var) && b(ke8Var);
    }

    public final int hashCode() {
        l69 l69Var = this.a;
        int iHashCode = Long.hashCode(l69Var.a()) * 31;
        nf0 nf0VarB = l69Var.b();
        int iHashCode2 = nf0VarB != null ? nf0VarB.hashCode() : 0;
        int iC = wl1.c(this.b, (Float.hashCode(l69Var.u()) + ((iHashCode + iHashCode2) * 31)) * 31, 31);
        ax2 ax2Var = this.c;
        int i = (iC + (ax2Var != null ? ax2Var.X : 0)) * 31;
        ww2 ww2Var = this.d;
        int iHashCode3 = (i + (ww2Var != null ? Integer.hashCode(ww2Var.a) : 0)) * 31;
        xw2 xw2Var = this.e;
        int iHashCode4 = (iHashCode3 + (xw2Var != null ? Integer.hashCode(xw2Var.a) : 0)) * 31;
        aw2 aw2Var = this.f;
        int iHashCode5 = (iHashCode4 + (aw2Var != null ? aw2Var.hashCode() : 0)) * 31;
        String str = this.g;
        int iC2 = wl1.c(this.h, (iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31);
        la0 la0Var = this.i;
        int iHashCode6 = (iC2 + (la0Var != null ? Float.hashCode(la0Var.a) : 0)) * 31;
        m69 m69Var = this.j;
        int iHashCode7 = (iHashCode6 + (m69Var != null ? m69Var.hashCode() : 0)) * 31;
        vw4 vw4Var = this.k;
        int iC3 = wl1.c(this.l, (iHashCode7 + (vw4Var != null ? vw4Var.X.hashCode() : 0)) * 31, 31);
        l49 l49Var = this.m;
        int i2 = (iC3 + (l49Var != null ? l49Var.a : 0)) * 31;
        g08 g08Var = this.n;
        int iHashCode8 = (i2 + (g08Var != null ? g08Var.hashCode() : 0)) * 31;
        we6 we6Var = this.o;
        int iHashCode9 = (iHashCode8 + (we6Var != null ? we6Var.hashCode() : 0)) * 31;
        o92 o92Var = this.p;
        return iHashCode9 + (o92Var != null ? o92Var.hashCode() : 0);
    }

    public final String toString() {
        l69 l69Var = this.a;
        String strI = p81.i(l69Var.a());
        nf0 nf0VarB = l69Var.b();
        float fU = l69Var.u();
        String strE = e89.e(this.b);
        String strE2 = e89.e(this.h);
        String strI2 = p81.i(this.l);
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        sb.append(strI);
        sb.append(", brush=");
        sb.append(nf0VarB);
        sb.append(", alpha=");
        sb.append(fU);
        sb.append(", fontSize=");
        sb.append(strE);
        sb.append(", fontWeight=");
        sb.append(this.c);
        sb.append(", fontStyle=");
        sb.append(this.d);
        sb.append(", fontSynthesis=");
        sb.append(this.e);
        sb.append(", fontFamily=");
        sb.append(this.f);
        sb.append(", fontFeatureSettings=");
        um2.v(sb, this.g, ", letterSpacing=", strE2, ", baselineShift=");
        sb.append(this.i);
        sb.append(", textGeometricTransform=");
        sb.append(this.j);
        sb.append(", localeList=");
        sb.append(this.k);
        sb.append(", background=");
        sb.append(strI2);
        sb.append(", textDecoration=");
        sb.append(this.m);
        sb.append(", shadow=");
        sb.append(this.n);
        sb.append(", platformStyle=");
        sb.append(this.o);
        sb.append(", drawStyle=");
        sb.append(this.p);
        sb.append(")");
        return sb.toString();
    }

    public ke8(long j, long j2, ax2 ax2Var, ww2 ww2Var, xw2 xw2Var, aw2 aw2Var, String str, long j3, la0 la0Var, m69 m69Var, vw4 vw4Var, long j4, l49 l49Var, g08 g08Var, we6 we6Var) {
        l69 da1Var;
        if (j != 16) {
            da1Var = new da1(j);
        } else {
            da1Var = k69.a;
        }
        this(da1Var, j2, ax2Var, ww2Var, xw2Var, aw2Var, str, j3, la0Var, m69Var, vw4Var, j4, l49Var, g08Var, we6Var, null);
    }

    public ke8(l69 l69Var, long j, ax2 ax2Var, ww2 ww2Var, xw2 xw2Var, aw2 aw2Var, String str, long j2, la0 la0Var, m69 m69Var, vw4 vw4Var, long j3, l49 l49Var, g08 g08Var, we6 we6Var, o92 o92Var) {
        this.a = l69Var;
        this.b = j;
        this.c = ax2Var;
        this.d = ww2Var;
        this.e = xw2Var;
        this.f = aw2Var;
        this.g = str;
        this.h = j2;
        this.i = la0Var;
        this.j = m69Var;
        this.k = vw4Var;
        this.l = j3;
        this.m = l49Var;
        this.n = g08Var;
        this.o = we6Var;
        this.p = o92Var;
    }
}
