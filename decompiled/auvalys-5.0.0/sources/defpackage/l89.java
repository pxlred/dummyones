package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.Configuration;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l89 {
    public static final l89 a = new l89();
    public static final List b = r55.Z(Integer.valueOf(R.string.look_theme_mode), Integer.valueOf(R.string.look_palette), Integer.valueOf(R.string.look_shade), Integer.valueOf(R.string.look_font), Integer.valueOf(R.string.look_font_weight), Integer.valueOf(R.string.look_font_reset));
    public static final List c = r55.Z(Integer.valueOf(R.string.look_c_crimson), Integer.valueOf(R.string.look_c_rose), Integer.valueOf(R.string.look_c_purple), Integer.valueOf(R.string.look_c_deep_purple), Integer.valueOf(R.string.look_c_indigo), Integer.valueOf(R.string.look_c_blue), Integer.valueOf(R.string.look_c_sky_blue), Integer.valueOf(R.string.look_c_cyan), Integer.valueOf(R.string.look_c_teal), Integer.valueOf(R.string.look_c_green), Integer.valueOf(R.string.look_c_light_green), Integer.valueOf(R.string.look_c_lime), Integer.valueOf(R.string.look_c_yellow), Integer.valueOf(R.string.look_c_amber), Integer.valueOf(R.string.look_c_orange), Integer.valueOf(R.string.look_c_deep_orange), Integer.valueOf(R.string.look_c_brown), Integer.valueOf(R.string.look_c_grey), Integer.valueOf(R.string.look_c_blue_grey));

    public static final void d(aj0 aj0Var, j89 j89Var) {
        aj0Var.c1(cz4.k, j89Var);
        int iOrdinal = j89Var.ordinal();
        if (iOrdinal != 0) {
            xj5 xj5Var = xj5.i0;
            if (iOrdinal == 1 || iOrdinal == 2) {
                du6 du6Var = cz4.o;
                if (aj0Var.T0(du6Var) == xj5Var) {
                    aj0Var.c1(du6Var, xj5.X);
                    return;
                }
                return;
            }
            if (iOrdinal == 3) {
                aj0Var.c1(cz4.o, xj5Var);
            } else {
                k91.d();
            }
        }
    }

    public final void a(String str, lf1 lf1Var, int i) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-2071991188);
        int i2 = i | (b33Var2.g(str) ? 4 : 2);
        if (b33Var2.S(i2 & 1, (i2 & 3) != 2)) {
            b33Var = b33Var2;
            z69.b(str, null, ((k76) b33Var2.k(i89.a)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var2.k(i89.b)).e, 0L, 0L, ax2.k0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var, i2 & 14, 0, 131066);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ah8((Object) this, (Object) str, i, (byte) 20);
        }
    }

    public final void b(yz7 yz7Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-160117987);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(yz7Var) : b33Var.i(yz7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            b33Var.V();
        } else if (((Configuration) b33Var.k(ch.a)).orientation == 2) {
            b33Var.b0(1633892461);
            mp2 mp2Var = l68.c;
            el7 el7VarA = cl7.a(rw.c, t.s0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, mp2Var);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            do3 do3Var = p74.W0;
            if (z) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, el7VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            if (0.4f <= 0.0d) {
                eq3.a("invalid weight; must be greater than zero");
            }
            ll5 ll5VarF0 = rr5.f0(rr5.j0(l68.c(new e84(0.4f > Float.MAX_VALUE ? Float.MAX_VALUE : 0.4f, true), 1.0f), 0.0f, ((d72) b33Var.k(am7.b)).X, 0.0f, 0.0f, 13), 16.0f);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarF0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            tt3.G(6, b33Var, true);
            b33Var.q(true);
            if (0.6f <= 0.0d) {
                eq3.a("invalid weight; must be greater than zero");
            }
            ll5 ll5VarJ0 = rr5.j0(st3.N(l68.c(new e84(0.6f > Float.MAX_VALUE ? Float.MAX_VALUE : 0.6f, true), 1.0f), st3.E(b33Var), false, 14), 0.0f, 0.0f, 0.0f, yz7Var.a.h.a(), 7);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarJ0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            ma1 ma1Var = ma1.b;
            am7.h(0, b33Var);
            a.c(ma1Var, b33Var, 54);
            u06.w(b33Var, true, true, false);
        } else {
            b33Var.b0(1634456785);
            k75.l(yz7Var, y76.g, b33Var, (i2 & 14) | 56);
            b33Var.q(false);
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new qq8(this, yz7Var, i, (byte) 1);
        }
    }

    public final void c(la1 la1Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1341475715);
        if ((i & 48) == 0) {
            i2 = (b33Var.g(this) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        byte b2 = 2;
        if (b33Var.S(i2 & 1, (i2 & 17) != 16)) {
            aj0 aj0Var = y76.D((Context) b33Var.k(ch.b)).e;
            k76 k76Var = (k76) b33Var.k(i89.a);
            pj8 pj8VarV1 = aj0Var.v1(cz4.k, b33Var, 0);
            pj8 pj8VarV12 = aj0Var.v1(cz4.g, b33Var, 0);
            pj8 pj8VarV13 = aj0Var.v1(cz4.h, b33Var, 0);
            pj8 pj8VarV14 = aj0Var.v1(cz4.l, b33Var, 0);
            pj8 pj8VarV15 = aj0Var.v1(cz4.m, b33Var, 0);
            pj8 pj8VarV16 = aj0Var.v1(cz4.n, b33Var, 0);
            int i3 = (i2 & 112) | 6;
            e(rw.Y(788959675, new mu(aj0Var, k76Var, pj8VarV1, pj8VarV12, pj8VarV13), b33Var), b33Var, i3);
            il5 il5Var = il5.b;
            d6.j(b33Var, l68.h(il5Var, 16.0f));
            e(rw.Y(936803570, new qe4(aj0Var, pj8VarV14, b2), b33Var), b33Var, i3);
            d6.j(b33Var, l68.h(il5Var, 16.0f));
            e(rw.Y(2013356979, new zk8(k76Var, aj0Var, pj8VarV15, pj8VarV16, (byte) 6), b33Var), b33Var, i3);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new qq8(this, la1Var, i, (byte) 2);
        }
    }

    public final void e(ce1 ce1Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(322409272);
        if ((i & 6) == 0) {
            i2 = (b33Var.i(ce1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            ll5 ll5VarF0 = rr5.f0(bi1.h(rr5.B(l68.f(rr5.h0(il5.b, 16.0f, 0.0f, 2), 1.0f), am7.c), ((k76) b33Var.k(i89.a)).b, oz.z), 20.0f);
            int i3 = (i2 << 9) & 7168;
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, ka1VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            ce1Var.d(ma1.b, b33Var, Integer.valueOf(((i3 >> 6) & 112) | 6));
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new qq8(this, ce1Var, i, (byte) 3);
        }
    }
}
