package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class kn8 {
    public static final ArrayList a = i81.C0(i81.s1(v62.n0(1, 10)), 2);

    public static final void a(int i, long j, lf1 lf1Var, int i2) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(666418326);
        byte b = 2;
        int i3 = i2 | (b33Var2.e(i) ? 4 : 2) | (b33Var2.f(j) ? 32 : 16);
        if (b33Var2.S(i3 & 1, (i3 & 19) != 18)) {
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = rr5.a(0.0f);
                b33Var2.k0(objP);
            }
            um umVar = (um) objP;
            Integer numValueOf = Integer.valueOf(i);
            boolean zI = b33Var2.i(umVar) | ((i3 & 14) == 4);
            Object objP2 = b33Var2.P();
            if (zI || objP2 == zh0Var) {
                objP2 = new at5(umVar, i, null, b);
                b33Var2.k0(objP2);
            }
            mj7.W(b33Var2, (v13) objP2, numValueOf);
            b33Var = b33Var2;
            z69.b(String.valueOf((int) ((Number) umVar.e()).floatValue()), null, j, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89.a(((dh9) b33Var2.k(i89.b)).m, 0L, 0L, ax2.l0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var, (i3 << 3) & 896, 24576, 114682);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new x11(j, i, i2);
        }
    }

    public static final void b(wp7 wp7Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(2085495753);
        byte b = 2;
        int i2 = (b33Var.i(wp7Var) ? 4 : 2) | i;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            boolean z = (i2 & 14) == 4 || b33Var.i(wp7Var);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            ek1 ek1Var = null;
            if (z || objP == zh0Var) {
                objP = new cw4(wp7Var, ek1Var, b);
                b33Var.k0(objP);
            }
            dj9 dj9Var = dj9.a;
            mj7.W(b33Var, (v13) objP, dj9Var);
            zq5 zq5VarN = m52.n(cn8.c, b33Var);
            xq2 xq2VarC = lr2.c(b33Var);
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = n62.N(Boolean.FALSE);
                b33Var.k0(objP2);
            }
            zq5 zq5Var = (zq5) objP2;
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var) {
                objP3 = new te(zq5Var, ek1Var, (byte) 6);
                b33Var.k0(objP3);
            }
            mj7.W(b33Var, (v13) objP3, dj9Var);
            ll5 ll5VarH = bi1.h(il5.b, ((k76) b33Var.k(i89.a)).a, oz.z);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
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
            r55.n(un9.i(R.string.you_flame_styles, b33Var), wp7Var.f, false, null, null, b33Var, 0);
            x46 x46Var = wp7Var.h;
            boolean zG = b33Var.g(zq5VarN) | b33Var.g(xq2VarC);
            Object objP4 = b33Var.P();
            if (zG || objP4 == zh0Var) {
                objP4 = new zu7((Object) xq2VarC, (Object) zq5VarN, (Object) zq5Var, (byte) 7);
                b33Var.k0(objP4);
            }
            e32.b(null, null, x46Var, false, null, null, null, false, null, (h13) objP4, b33Var, 0, 507);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wv4(wp7Var, i, (byte) 25);
        }
    }

    public static final void c(in8 in8Var, f13 f13Var, lf1 lf1Var, int i) {
        int i2;
        f13 f13Var2;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-194100283);
        if ((i & 6) == 0) {
            i2 = (b33Var.g(in8Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.i(f13Var) ? 32 : 16;
        }
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            xq2 xq2VarC = lr2.c(b33Var);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(Boolean.FALSE);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new te(zq5Var, null, (byte) 7);
                b33Var.k0(objP2);
            }
            mj7.W(b33Var, (v13) objP2, dj9.a);
            f13Var2 = f13Var;
            w02.d(f13Var2, false, true, false, 0.0f, 0.0f, false, rw.Y(1131613263, new zk8(k76Var, in8Var, xq2VarC, zq5Var, (byte) 1), b33Var), b33Var, ((i2 >> 3) & 14) | 12583344, 120);
        } else {
            f13Var2 = f13Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r(in8Var, f13Var2, i, (byte) 29);
        }
    }

    public static final void d(int i, in8 in8Var, xq2 xq2Var, boolean z, ll5 ll5Var, lf1 lf1Var, int i2) {
        il5 il5Var;
        boolean z2;
        g76 g76Var;
        hl3 hl3VarF;
        b89 b89VarA;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1533010339);
        int i3 = i2 | (b33Var.e(i) ? 4 : 2) | (b33Var.g(in8Var) ? 32 : 16) | (b33Var.g(xq2Var) ? 256 : 128) | (b33Var.h(z) ? 2048 : 1024) | (b33Var.g(ll5Var) ? 16384 : 8192);
        if (b33Var.S(i3 & 1, (i3 & 9363) != 9362)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            int i4 = oz.r[i];
            int i5 = in8Var != null ? in8Var.a : 0;
            boolean z3 = in8Var != null && in8Var.a() == i;
            fk7 fk7VarB = hk7.b(24.0f);
            ll5 ll5VarB = rr5.B(ll5Var, fk7VarB);
            long j = k76Var.c;
            long j2 = k76Var.f;
            long j3 = k76Var.e;
            ll5 ll5VarH = bi1.h(ll5VarB, j, oz.z);
            il5 il5Var2 = il5.b;
            ll5 ll5VarG0 = rr5.g0(ll5VarH.c(z3 ? bi1.j(il5Var2, 2.0f, j3, fk7VarB) : il5Var2), 8.0f, 12.0f);
            int i6 = i5;
            ka1 ka1VarA = ia1.a(new ys(2.0f, true, new qi0((byte) 6)), t.w0, b33Var, 54);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarG0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z4 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z4) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            fr2 fr2Var = (fr2) lr2.a.get(i);
            ll5 ll5VarN = l68.n(il5Var2, 104.0f, 118.0f);
            if (z3 && z) {
                il5Var = il5Var2;
                z2 = false;
            } else {
                il5Var = il5Var2;
                z2 = true;
            }
            il5 il5Var3 = il5Var;
            lr2.a(fr2Var, true, ll5VarN, xq2Var, z2, b33Var, 440 | ((i3 << 3) & 7168), 0);
            String strI = un9.i(oz.s[i], b33Var);
            rb2 rb2Var = i89.b;
            z69.b(strI, null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var.k(rb2Var)).i, b33Var, 0, 24576, 114682);
            z69.b(yr8.g(R.plurals.you_n_days, i4, new Object[]{Integer.valueOf(i4)}, b33Var), null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).l, b33Var, 0, 0, 131066);
            if (z3) {
                b33Var.b0(320089820);
                g76Var = new g76(un9.i(R.string.you_here, b33Var), Boolean.TRUE);
                b33Var.q(false);
            } else if (i6 >= i4) {
                b33Var.b0(320092224);
                g76Var = new g76(un9.i(R.string.you_unlocked, b33Var), Boolean.TRUE);
                b33Var.q(false);
            } else {
                b33Var.b0(320094483);
                int i7 = i4 - i6;
                g76Var = new g76(yr8.g(R.plurals.you_to_go, i7, new Object[]{Integer.valueOf(i7)}, b33Var), Boolean.FALSE);
                b33Var.q(false);
            }
            String str = (String) g76Var.X;
            boolean zBooleanValue = ((Boolean) g76Var.Y).booleanValue();
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, il5Var3);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            if (zBooleanValue) {
                e86 e86Var = di3.a;
                hl3VarF = wl1.f(null, "check");
            } else {
                e86 e86Var2 = di3.a;
                hl3VarF = wl1.f(null, "lock");
            }
            fi3.a(hl3VarF, null, l68.m(il5Var3, 14.0f), zBooleanValue ? j3 : j2, b33Var, 432, 0);
            d6.j(b33Var, l68.o(il5Var3, 4.0f));
            if (zBooleanValue) {
                b33Var.b0(-268926433);
                b89VarA = ((dh9) b33Var.k(rb2Var)).f;
            } else {
                b33Var.b0(-268925573);
                b89VarA = b89.a(((dh9) b33Var.k(rb2Var)).f, 0L, 0L, ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211);
            }
            b33Var.q(false);
            z69.b(str, null, zBooleanValue ? j3 : j2, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89VarA, b33Var, 0, 24576, 114682);
            b33Var = b33Var;
            b33Var.q(true);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new q11(i, in8Var, xq2Var, z, ll5Var, i2);
        }
    }

    public static final void e(ll5 ll5Var, String str, String str2, lf1 lf1Var, int i) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1945845303);
        int i2 = i | (b33Var2.g(ll5Var) ? 4 : 2) | (b33Var2.g(str) ? 32 : 16) | (b33Var2.g(str2) ? 256 : 128);
        if (b33Var2.S(i2 & 1, (i2 & 147) != 146)) {
            ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var2, 48);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5Var);
            ff1.l.getClass();
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(p74.W0);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, t.O0, ka1VarA);
            nl8.B(b33Var2, t.N0, sb6VarM);
            nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var2);
            nl8.B(b33Var2, t.M0, ll5VarB);
            rb2 rb2Var = i89.b;
            b89 b89VarA = b89.a(((dh9) b33Var2.k(rb2Var)).c, 0L, 0L, ax2.l0, null, null, null, 0L, null, 0, hk8.h(20), null, 0, 16646139);
            rb2 rb2Var2 = i89.a;
            z69.b(str, null, ((k76) b33Var2.k(rb2Var2)).e, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89VarA, b33Var2, (i2 >> 3) & 14, 24576, 114682);
            z69.b(str2, null, ((k76) b33Var2.k(rb2Var2)).f, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var2.k(rb2Var)).f, b33Var2, (i2 >> 6) & 14, 24576, 114682);
            b33Var = b33Var2;
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new oc8((byte) 5, i, ll5Var, str, str2);
        }
    }

    public static final void f(wp7 wp7Var, ll5 ll5Var, lf1 lf1Var, int i) {
        wp7 wp7Var2;
        int i2;
        ll5 ll5Var2;
        il5 il5Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(336661287);
        int i3 = (b33Var.i(wp7Var) ? 4 : 2) | i | 48;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            int i4 = i3 & 14;
            boolean z = i4 == 4 || b33Var.i(wp7Var);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            ek1 ek1Var = null;
            if (z || objP == zh0Var) {
                objP = new cw4(wp7Var, ek1Var, (byte) 3);
                b33Var.k0(objP);
            }
            mj7.W(b33Var, (v13) objP, dj9.a);
            zq5 zq5VarN = m52.n(cn8.c, b33Var);
            pj8 pj8VarV1 = wp7Var.a.e.v1(i2a.c, b33Var, 0);
            in8 in8Var = (in8) zq5VarN.getValue();
            if (in8Var == null) {
                zb7 zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new wv4(wp7Var, i, (byte) 26);
                    return;
                }
                return;
            }
            int i5 = in8Var.a;
            if (!in8Var.e || !((Boolean) pj8VarV1.getValue()).booleanValue()) {
                zb7 zb7VarU2 = b33Var.u();
                if (zb7VarU2 != null) {
                    zb7VarU2.d = new wv4(wp7Var, i, (byte) 27);
                    return;
                }
                return;
            }
            k76 k76Var = (k76) b33Var.k(i89.a);
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP2;
            il5 il5Var2 = il5.b;
            ll5 ll5VarH = bi1.h(rr5.B(rr5.g0(l68.f(il5Var2, 1.0f), 20.0f, 4.0f), hk7.b(16.0f)), k76Var.b, oz.z);
            Float fValueOf = Float.valueOf(0.98f);
            boolean z2 = i4 == 4 || b33Var.i(wp7Var);
            Object objP3 = b33Var.P();
            if (z2 || objP3 == zh0Var) {
                objP3 = new i8(wp7Var, (byte) 20);
                b33Var.k0(objP3);
            }
            ll5 ll5VarG0 = rr5.g0(t32.P(ll5VarH, aq5Var, fValueOf, false, null, (f13) objP3, b33Var, 432, 28), 12.0f, 8.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z3 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z3) {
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
            ArrayList arrayList = lr2.a;
            lr2.a(in8Var.b() ? (fr2) lr2.a.get(in8Var.a()) : lr2.b, in8Var.b(), l68.n(il5Var2, 52.0f, 60.0f), null, false, b33Var, 392, 24);
            d6.j(b33Var, l68.o(il5Var2, 10.0f));
            e84 e84Var = new e84(1.0f, true);
            ka1 ka1VarA = ia1.a(new ys(1.0f, true, new qi0((byte) 6)), t.v0, b33Var, 6);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, e84Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            el7 el7VarA2 = cl7.a(new ys(6.0f, true, new qi0((byte) 6)), t.u0, b33Var, 54);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, il5Var2);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA2);
            nl8.B(b33Var, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            String strValueOf = String.valueOf(i5);
            rb2 rb2Var = i89.b;
            z69.b(strValueOf, null, in8Var.b() ? k76Var.e : k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var.k(rb2Var)).b, 0L, 0L, ax2.l0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var, 0, 0, 131066);
            String quantityString = ((Context) b33Var.k(ch.b)).getResources().getQuantityString(R.plurals.you_days_in_row, i5);
            quantityString.getClass();
            z69.b(quantityString, rr5.j0(il5Var2, 0.0f, 0.0f, 0.0f, 3.0f, 7), k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).k, b33Var, 48, 0, 131064);
            b33Var.q(true);
            z69.b(i(in8Var, b33Var), null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 2, 0, ((dh9) b33Var.k(rb2Var)).j, b33Var, 0, 24576, 114682);
            b33Var = b33Var;
            if (in8Var.b == en8.Z) {
                il5 il5Var3 = il5Var2;
                fo0.C(4.0f, -1563565894, b33Var, b33Var, il5Var3);
                g(in8Var.g / 600000.0f, null, null, b33Var, 48);
                b33Var.q(false);
                il5Var = il5Var3;
            } else {
                il5Var = il5Var2;
                b33Var.b0(-1563436159);
                b33Var.q(false);
            }
            b33Var.q(true);
            b33Var.q(true);
            wp7Var2 = wp7Var;
            i2 = i;
            ll5Var2 = il5Var;
        } else {
            wp7Var2 = wp7Var;
            i2 = i;
            b33Var.V();
            ll5Var2 = ll5Var;
        }
        zb7 zb7VarU3 = b33Var.u();
        if (zb7VarU3 != null) {
            zb7VarU3.d = new ah8(wp7Var2, (Object) ll5Var2, i2, (byte) 7);
        }
    }

    public static final void g(final float f, final fr2 fr2Var, final ll5 ll5Var, lf1 lf1Var, final int i) {
        List listZ;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(2082763995);
        int i2 = (b33Var.d(f) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? b33Var.g(fr2Var) : b33Var.i(fr2Var) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            il5 il5Var = il5.b;
            ll5 ll5VarH = bi1.h(rr5.B(l68.h(l68.f(il5Var, 1.0f), 8.0f), hk7.b(4.0f)), p81.c(k76Var.e, 0.1f), oz.z);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            ll5 ll5VarB2 = rr5.B(l68.f(l68.c(il5Var, 1.0f), v62.A(f, 0.03f, 1.0f)), hk7.b(4.0f));
            if (fr2Var != null) {
                listZ = r55.Z(new p81(fr2Var.c), new p81(fr2Var.b));
            } else {
                long j = k76Var.g;
                listZ = r55.Z(new p81(j), new p81(j));
            }
            de0.a(bi1.g(ll5VarB2, n69.q(listZ, 0.0f, 14)), b33Var, 0);
            b33Var.q(true);
            ll5Var = il5Var;
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: jn8
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(i | 1);
                    kn8.g(f, fr2Var, ll5Var, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0602  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0669  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x066d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0700  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x076c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0793  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x07bc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0551  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(wp7 wp7Var, in8 in8Var, lf1 lf1Var, int i) {
        do3 do3Var;
        zh0 zh0Var;
        zh0 zh0Var2;
        rb2 rb2Var;
        zh0 zh0Var3;
        Object objP;
        zq5 zq5Var;
        zq5 zq5Var2;
        rb2 rb2Var2;
        ne1 ne1Var;
        bf3 bf3Var;
        ne1 ne1Var2;
        float f;
        Integer numC;
        String string;
        b33 b33Var;
        float f2;
        aj0 aj0Var;
        boolean zI;
        Object objP2;
        boolean z;
        wp7 wp7Var2 = wp7Var;
        in8 in8Var2 = in8Var;
        int[] iArr = oz.r;
        int[] iArr2 = oz.s;
        long j = in8Var2.g;
        int i2 = in8Var2.a;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(927222719);
        int i3 = i | (b33Var2.i(wp7Var2) ? 4 : 2) | (b33Var2.g(in8Var2) ? 32 : 16);
        if (b33Var2.S(i3 & 1, (i3 & 19) != 18)) {
            rb2 rb2Var3 = ch.b;
            Context context = (Context) b33Var2.k(rb2Var3);
            Object objP3 = b33Var2.P();
            zh0 zh0Var4 = kf1.a;
            if (objP3 == zh0Var4) {
                objP3 = mj7.s0(b33Var2);
                b33Var2.k0(objP3);
            }
            im1 im1Var = (im1) objP3;
            k76 k76Var = (k76) b33Var2.k(i89.a);
            Object objP4 = b33Var2.P();
            if (objP4 == zh0Var4) {
                objP4 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP4);
            }
            zq5 zq5Var3 = (zq5) objP4;
            il5 il5Var = il5.b;
            ll5 ll5VarB = rr5.B(rr5.g0(l68.f(il5Var, 1.0f), 16.0f, 8.0f), hk7.b(16.0f));
            long j2 = k76Var.b;
            long j3 = k76Var.e;
            long j4 = k76Var.f;
            bf3 bf3Var2 = oz.z;
            ll5 ll5VarG0 = rr5.g0(bi1.h(ll5VarB, j2, bf3Var2), 18.0f, 16.0f);
            ys ysVar = new ys(14.0f, true, new qi0((byte) 6));
            lb0 lb0Var = t.v0;
            ka1 ka1VarA = ia1.a(ysVar, lb0Var, b33Var2, 6);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarG0);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z2 = b33Var2.T;
            do3 do3Var2 = p74.W0;
            if (z2) {
                b33Var2.l(do3Var2);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var3 = t.O0;
            nl8.B(b33Var2, ne1Var3, ka1VarA);
            ne1 ne1Var4 = t.N0;
            nl8.B(b33Var2, ne1Var4, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var5 = t.P0;
            nl8.B(b33Var2, ne1Var5, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var6 = t.M0;
            nl8.B(b33Var2, ne1Var6, ll5VarB2);
            mb0 mb0Var = t.t0;
            us usVar = rw.c;
            el7 el7VarA = cl7.a(usVar, mb0Var, b33Var2, 48);
            int iHashCode2 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM2 = b33Var2.m();
            ll5 ll5VarB3 = bi1.B(b33Var2, il5Var);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var2);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var3, el7VarA);
            nl8.B(b33Var2, ne1Var4, sb6VarM2);
            fo0.t(iHashCode2, b33Var2, ne1Var5, b33Var2);
            nl8.B(b33Var2, ne1Var6, ll5VarB3);
            ArrayList arrayList = lr2.a;
            lr2.a(in8Var2.b() ? (fr2) lr2.a.get(in8Var2.a()) : lr2.b, in8Var2.b(), l68.n(il5Var, 112.0f, 128.0f), null, false, b33Var2, 392, 24);
            d6.j(b33Var2, l68.o(il5Var, 8.0f));
            gl7 gl7Var = gl7.a;
            ll5 ll5VarA = gl7Var.a(il5Var, 1.0f, true);
            ka1 ka1VarA2 = ia1.a(new ys(2.0f, true, new qi0((byte) 6)), lb0Var, b33Var2, 6);
            int iHashCode3 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM3 = b33Var2.m();
            ll5 ll5VarB4 = bi1.B(b33Var2, ll5VarA);
            b33Var2.e0();
            if (b33Var2.T) {
                do3Var = do3Var2;
                b33Var2.l(do3Var);
            } else {
                do3Var = do3Var2;
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var3, ka1VarA2);
            nl8.B(b33Var2, ne1Var4, sb6VarM3);
            fo0.t(iHashCode3, b33Var2, ne1Var5, b33Var2);
            nl8.B(b33Var2, ne1Var6, ll5VarB4);
            String strI = un9.i(iArr2[in8Var2.a()], b33Var2);
            rb2 rb2Var4 = i89.b;
            do3 do3Var3 = do3Var;
            z69.b(strI, null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(rb2Var4)).l, b33Var2, 0, 0, 131066);
            a(i2, in8Var.b() ? j3 : j4, b33Var2, 0);
            String quantityString = ((Context) b33Var2.k(rb2Var3)).getResources().getQuantityString(R.plurals.you_days_in_row, i2);
            quantityString.getClass();
            z69.b(quantityString, null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(rb2Var4)).i, b33Var2, 0, 0, 131066);
            b33 b33Var3 = b33Var2;
            b33Var3.q(true);
            ka1 ka1VarA3 = ia1.a(rw.e, lb0Var, b33Var3, 0);
            int iHashCode4 = Long.hashCode(b33Var3.U);
            sb6 sb6VarM4 = b33Var3.m();
            ll5 ll5VarB5 = bi1.B(b33Var3, il5Var);
            b33Var3.e0();
            if (b33Var3.T) {
                b33Var3.l(do3Var3);
            } else {
                b33Var3.n0();
            }
            nl8.B(b33Var3, ne1Var3, ka1VarA3);
            nl8.B(b33Var3, ne1Var4, sb6VarM4);
            fo0.t(iHashCode4, b33Var3, ne1Var5, b33Var3);
            nl8.B(b33Var3, ne1Var6, ll5VarB5);
            hl3 hl3Var = y4a.a;
            hl3 hl3VarA = di3.a("share", new rx9((byte) 5));
            String strI2 = un9.i(R.string.you_share_streak, b33Var3);
            boolean z3 = i2 > 0;
            long j5 = k76Var.e;
            boolean zI2 = b33Var3.i(im1Var) | b33Var3.i(context) | ((i3 & 112) == 32);
            Object objP5 = b33Var3.P();
            if (zI2) {
                zh0Var = zh0Var4;
            } else {
                zh0Var = zh0Var4;
                if (objP5 != zh0Var) {
                    rb2Var = rb2Var4;
                    zh0Var2 = zh0Var;
                    in8Var2 = in8Var;
                }
                zh0Var3 = zh0Var2;
                gf8.c(0, 0, j5, b33Var3, (f13) objP5, hl3VarA, strI2, z3);
                e86 e86Var = di3.a;
                hl3 hl3VarF = wl1.f(null, "info");
                String strI3 = un9.i(R.string.you_flame_gallery, b33Var3);
                long j6 = k76Var.e;
                objP = b33Var3.P();
                if (objP != zh0Var3) {
                    zq5Var = zq5Var3;
                    objP = new xm8(zq5Var, (byte) 2);
                    b33Var3.k0(objP);
                } else {
                    zq5Var = zq5Var3;
                }
                zq5Var2 = zq5Var;
                gf8.c(24576, 4, j6, b33Var3, (f13) objP, hl3VarF, strI3, false);
                b33Var3.q(true);
                b33Var3.q(true);
                if (in8Var2.b != en8.Z) {
                    b33Var3.b0(1973039598);
                    int i4 = (int) (j / 60000);
                    int i5 = i4 > 10 ? 10 : i4;
                    ll5 ll5VarF0 = rr5.f0(bi1.h(rr5.B(l68.f(il5Var, 1.0f), hk7.b(16.0f)), k76Var.c, bf3Var2), 14.0f);
                    ka1 ka1VarA4 = ia1.a(new ys(8.0f, true, new qi0((byte) 6)), lb0Var, b33Var3, 6);
                    int iHashCode5 = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM5 = b33Var3.m();
                    ll5 ll5VarB6 = bi1.B(b33Var3, ll5VarF0);
                    b33Var3.e0();
                    if (b33Var3.T) {
                        b33Var3.l(do3Var3);
                    } else {
                        b33Var3.n0();
                    }
                    nl8.B(b33Var3, ne1Var3, ka1VarA4);
                    nl8.B(b33Var3, ne1Var4, sb6VarM5);
                    fo0.t(iHashCode5, b33Var3, ne1Var5, b33Var3);
                    nl8.B(b33Var3, ne1Var6, ll5VarB6);
                    f = 8.0f;
                    rb2 rb2Var5 = rb2Var;
                    ne1Var = ne1Var5;
                    bf3Var = bf3Var2;
                    ne1Var2 = ne1Var6;
                    z69.b(un9.i(R.string.you_streak_recover_short, b33Var3), null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var3.k(rb2Var)).e, b33Var3, 0, 0, 131066);
                    g(j / 600000.0f, null, null, b33Var3, 48);
                    rb2Var2 = rb2Var5;
                    z69.b(un9.j(R.string.you_streak_minutes, new Object[]{Integer.valueOf(i5)}, b33Var3), null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var3.k(rb2Var5)).l, b33Var3, 0, 0, 131066);
                    b33Var3 = b33Var3;
                    b33Var3.q(true);
                    b33Var3.q(false);
                } else {
                    rb2Var2 = rb2Var;
                    ne1Var = ne1Var5;
                    bf3Var = bf3Var2;
                    ne1Var2 = ne1Var6;
                    f = 8.0f;
                    if (!in8Var2.b() || in8Var2.h) {
                        b33Var3.b0(1973673951);
                        z69.b(i(in8Var2, b33Var3), null, in8Var2.b() ? j3 : j4, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var3.k(rb2Var2)).e, 0L, 0L, in8Var2.b() ? ax2.k0 : ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var3, 0, 0, 131066);
                        b33Var3 = b33Var3;
                        b33Var3.q(false);
                    } else {
                        b33Var3.b0(1973646423);
                        b33Var3.q(false);
                    }
                }
                ka1 ka1VarA5 = ia1.a(new ys(6.0f, true, new qi0((byte) 6)), lb0Var, b33Var3, 6);
                int iHashCode6 = Long.hashCode(b33Var3.U);
                sb6 sb6VarM6 = b33Var3.m();
                ll5 ll5VarB7 = bi1.B(b33Var3, il5Var);
                b33Var3.e0();
                if (b33Var3.T) {
                    b33Var3.n0();
                } else {
                    b33Var3.l(do3Var3);
                }
                nl8.B(b33Var3, ne1Var3, ka1VarA5);
                nl8.B(b33Var3, ne1Var4, sb6VarM6);
                ne1 ne1Var7 = ne1Var;
                fo0.t(iHashCode6, b33Var3, ne1Var7, b33Var3);
                ne1 ne1Var8 = ne1Var2;
                nl8.B(b33Var3, ne1Var8, ll5VarB7);
                numC = in8Var2.c();
                if (numC != null) {
                    string = um2.h(b33Var3, 1831467962, R.string.you_streak_all, b33Var3, false);
                } else {
                    b33Var3.b0(1831469639);
                    b33Var3.q(false);
                    context.getClass();
                    Integer numC2 = in8Var2.c();
                    if (numC2 != null) {
                        int iIntValue = numC2.intValue();
                        int i6 = iArr[iIntValue] - i2;
                        string = context.getResources().getQuantityString(R.plurals.you_streak_next, i6, context.getString(iArr2[iIntValue]), Integer.valueOf(i6));
                        string.getClass();
                    } else {
                        string = context.getString(R.string.you_streak_all);
                        string.getClass();
                    }
                }
                b33Var = b33Var3;
                z69.b(string, null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var3.k(rb2Var2)).k, b33Var, 0, 0, 131066);
                int i7 = iArr[in8Var2.a()];
                int i8 = numC == null ? iArr[numC.intValue()] : i7;
                if (numC != null) {
                    f2 = 1.0f;
                } else {
                    float f3 = i2 - i7;
                    int i9 = i8 - i7;
                    if (i9 < 1) {
                        i9 = 1;
                    }
                    f2 = f3 / i9;
                }
                g(f2, (fr2) lr2.a.get(in8Var2.a()), null, b33Var, 64);
                b33Var.q(true);
                ll5 ll5VarH0 = rr5.h0(bi1.h(rr5.B(l68.f(il5Var, 1.0f), hk7.b(16.0f)), p81.c(j3, 0.05f), bf3Var), 0.0f, 10.0f, 1);
                el7 el7VarA2 = cl7.a(usVar, t.s0, b33Var, 0);
                int iHashCode7 = Long.hashCode(b33Var.U);
                sb6 sb6VarM7 = b33Var.m();
                ll5 ll5VarB8 = bi1.B(b33Var, ll5VarH0);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.n0();
                } else {
                    b33Var.l(do3Var3);
                }
                nl8.B(b33Var, ne1Var3, el7VarA2);
                nl8.B(b33Var, ne1Var4, sb6VarM7);
                fo0.t(iHashCode7, b33Var, ne1Var7, b33Var);
                nl8.B(b33Var, ne1Var8, ll5VarB8);
                rb2 rb2Var6 = rb2Var2;
                e(gl7Var.a(il5Var, 1.0f, true), String.valueOf(in8Var2.c), un9.i(R.string.you_longest, b33Var), b33Var, 0);
                e(gl7Var.a(il5Var, 1.0f, true), String.valueOf(in8Var2.d), un9.i(R.string.you_total_days, b33Var), b33Var, 0);
                e(gl7Var.a(il5Var, 1.0f, true), fo0.o(in8Var2.f, "/5"), un9.i(R.string.you_recoveries, b33Var), b33Var, 0);
                b33Var.q(true);
                aj0Var = wp7Var.a.e;
                pj8 pj8VarV1 = aj0Var.v1(i2a.c, b33Var, 0);
                ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 7.0f, 0.0f, f, 5);
                el7 el7VarA3 = cl7.a(usVar, mb0Var, b33Var, 48);
                int iHashCode8 = Long.hashCode(b33Var.U);
                sb6 sb6VarM8 = b33Var.m();
                ll5 ll5VarB9 = bi1.B(b33Var, ll5VarJ0);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.n0();
                } else {
                    b33Var.l(do3Var3);
                }
                nl8.B(b33Var, ne1Var3, el7VarA3);
                nl8.B(b33Var, ne1Var4, sb6VarM8);
                fo0.t(iHashCode8, b33Var, ne1Var7, b33Var);
                nl8.B(b33Var, ne1Var8, ll5VarB9);
                wp7Var2 = wp7Var;
                z69.b(un9.i(R.string.you_streak_on_home, b33Var), gl7Var.a(il5Var, 1.0f, true), k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var6)).e, b33Var, 0, 0, 131064);
                b33Var2 = b33Var;
                boolean zBooleanValue = ((Boolean) pj8VarV1.getValue()).booleanValue();
                zI = b33Var2.i(aj0Var);
                objP2 = b33Var2.P();
                if (!zI || objP2 == zh0Var3) {
                    objP2 = new sf4(aj0Var, (byte) 4);
                    b33Var2.k0(objP2);
                }
                rw.c(zBooleanValue, (h13) objP2, false, null, b33Var2, 0, 12);
                b33Var2.q(true);
                b33Var2.q(true);
                if (((Boolean) zq5Var2.getValue()).booleanValue()) {
                    z = false;
                    b33Var2.b0(1961169283);
                } else {
                    b33Var2.b0(2002924935);
                    Object objP6 = b33Var2.P();
                    byte b = 3;
                    if (objP6 == zh0Var3) {
                        objP6 = new xm8(zq5Var2, b);
                        b33Var2.k0(objP6);
                    }
                    c(in8Var2, (f13) objP6, b33Var2, ((i3 >> 3) & 14) | 48);
                    z = false;
                }
                b33Var2.q(z);
            }
            zh0Var2 = zh0Var;
            rb2Var = rb2Var4;
            in8Var2 = in8Var;
            objP5 = new i56((Object) im1Var, (Object) context, (Object) in8Var2, (byte) 29);
            b33Var3.k0(objP5);
            zh0Var3 = zh0Var2;
            gf8.c(0, 0, j5, b33Var3, (f13) objP5, hl3VarA, strI2, z3);
            e86 e86Var2 = di3.a;
            hl3 hl3VarF2 = wl1.f(null, "info");
            String strI32 = un9.i(R.string.you_flame_gallery, b33Var3);
            long j62 = k76Var.e;
            objP = b33Var3.P();
            if (objP != zh0Var3) {
            }
            zq5Var2 = zq5Var;
            gf8.c(24576, 4, j62, b33Var3, (f13) objP, hl3VarF2, strI32, false);
            b33Var3.q(true);
            b33Var3.q(true);
            if (in8Var2.b != en8.Z) {
            }
            ka1 ka1VarA52 = ia1.a(new ys(6.0f, true, new qi0((byte) 6)), lb0Var, b33Var3, 6);
            int iHashCode62 = Long.hashCode(b33Var3.U);
            sb6 sb6VarM62 = b33Var3.m();
            ll5 ll5VarB72 = bi1.B(b33Var3, il5Var);
            b33Var3.e0();
            if (b33Var3.T) {
            }
            nl8.B(b33Var3, ne1Var3, ka1VarA52);
            nl8.B(b33Var3, ne1Var4, sb6VarM62);
            ne1 ne1Var72 = ne1Var;
            fo0.t(iHashCode62, b33Var3, ne1Var72, b33Var3);
            ne1 ne1Var82 = ne1Var2;
            nl8.B(b33Var3, ne1Var82, ll5VarB72);
            numC = in8Var2.c();
            if (numC != null) {
            }
            b33Var = b33Var3;
            z69.b(string, null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var3.k(rb2Var2)).k, b33Var, 0, 0, 131066);
            int i72 = iArr[in8Var2.a()];
            if (numC == null) {
            }
            if (numC != null) {
            }
            g(f2, (fr2) lr2.a.get(in8Var2.a()), null, b33Var, 64);
            b33Var.q(true);
            ll5 ll5VarH02 = rr5.h0(bi1.h(rr5.B(l68.f(il5Var, 1.0f), hk7.b(16.0f)), p81.c(j3, 0.05f), bf3Var), 0.0f, 10.0f, 1);
            el7 el7VarA22 = cl7.a(usVar, t.s0, b33Var, 0);
            int iHashCode72 = Long.hashCode(b33Var.U);
            sb6 sb6VarM72 = b33Var.m();
            ll5 ll5VarB82 = bi1.B(b33Var, ll5VarH02);
            b33Var.e0();
            if (b33Var.T) {
            }
            nl8.B(b33Var, ne1Var3, el7VarA22);
            nl8.B(b33Var, ne1Var4, sb6VarM72);
            fo0.t(iHashCode72, b33Var, ne1Var72, b33Var);
            nl8.B(b33Var, ne1Var82, ll5VarB82);
            rb2 rb2Var62 = rb2Var2;
            e(gl7Var.a(il5Var, 1.0f, true), String.valueOf(in8Var2.c), un9.i(R.string.you_longest, b33Var), b33Var, 0);
            e(gl7Var.a(il5Var, 1.0f, true), String.valueOf(in8Var2.d), un9.i(R.string.you_total_days, b33Var), b33Var, 0);
            e(gl7Var.a(il5Var, 1.0f, true), fo0.o(in8Var2.f, "/5"), un9.i(R.string.you_recoveries, b33Var), b33Var, 0);
            b33Var.q(true);
            aj0Var = wp7Var.a.e;
            pj8 pj8VarV12 = aj0Var.v1(i2a.c, b33Var, 0);
            ll5 ll5VarJ02 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 7.0f, 0.0f, f, 5);
            el7 el7VarA32 = cl7.a(usVar, mb0Var, b33Var, 48);
            int iHashCode82 = Long.hashCode(b33Var.U);
            sb6 sb6VarM82 = b33Var.m();
            ll5 ll5VarB92 = bi1.B(b33Var, ll5VarJ02);
            b33Var.e0();
            if (b33Var.T) {
            }
            nl8.B(b33Var, ne1Var3, el7VarA32);
            nl8.B(b33Var, ne1Var4, sb6VarM82);
            fo0.t(iHashCode82, b33Var, ne1Var72, b33Var);
            nl8.B(b33Var, ne1Var82, ll5VarB92);
            wp7Var2 = wp7Var;
            z69.b(un9.i(R.string.you_streak_on_home, b33Var), gl7Var.a(il5Var, 1.0f, true), k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var62)).e, b33Var, 0, 0, 131064);
            b33Var2 = b33Var;
            boolean zBooleanValue2 = ((Boolean) pj8VarV12.getValue()).booleanValue();
            zI = b33Var2.i(aj0Var);
            objP2 = b33Var2.P();
            if (!zI) {
                objP2 = new sf4(aj0Var, (byte) 4);
                b33Var2.k0(objP2);
                rw.c(zBooleanValue2, (h13) objP2, false, null, b33Var2, 0, 12);
                b33Var2.q(true);
                b33Var2.q(true);
                if (((Boolean) zq5Var2.getValue()).booleanValue()) {
                }
                b33Var2.q(z);
            }
        } else {
            b33Var2.V();
        }
        zb7 zb7VarU = b33Var2.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ah8(wp7Var2, (Object) in8Var2, i, (byte) 6);
        }
    }

    public static final String i(in8 in8Var, lf1 lf1Var) {
        en8 en8Var = in8Var.b;
        if (en8Var == en8.Z) {
            b33 b33Var = (b33) lf1Var;
            b33Var.b0(-1518704076);
            int i = (int) (in8Var.g / 60000);
            if (i > 10) {
                i = 10;
            }
            String strJ = un9.j(R.string.you_streak_recover, new Object[]{Integer.valueOf(i)}, b33Var);
            b33Var.q(false);
            return strJ;
        }
        if (in8Var.i) {
            b33 b33Var2 = (b33) lf1Var;
            return um2.h(b33Var2, -1518700279, R.string.you_streak_no_recovery, b33Var2, false);
        }
        if (in8Var.h) {
            b33 b33Var3 = (b33) lf1Var;
            return um2.h(b33Var3, -1518697849, R.string.you_streak_recovered, b33Var3, false);
        }
        if (en8Var == en8.h0) {
            b33 b33Var4 = (b33) lf1Var;
            return um2.h(b33Var4, -1518695197, R.string.you_streak_start, b33Var4, false);
        }
        if (en8Var == en8.Y) {
            b33 b33Var5 = (b33) lf1Var;
            return um2.h(b33Var5, -1518692571, R.string.you_streak_resting, b33Var5, false);
        }
        b33 b33Var6 = (b33) lf1Var;
        b33Var6.b0(-1518690657);
        String strI = un9.i(oz.s[in8Var.a()], b33Var6);
        b33Var6.q(false);
        return strI;
    }
}
