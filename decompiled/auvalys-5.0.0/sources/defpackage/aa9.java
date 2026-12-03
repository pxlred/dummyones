package defpackage;

import ai.onnxruntime.R;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class aa9 {
    public static final xp5 a = is3.a(0, 5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55);
    public static final xp5 b;
    public static final xp5 c;

    static {
        xp5 xp5VarA = is3.a(12, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11);
        b = xp5VarA;
        xp5 xp5Var = new xp5(xp5VarA.b);
        int[] iArr = xp5VarA.a;
        int i = xp5VarA.b;
        for (int i2 = 0; i2 < i; i2++) {
            xp5Var.a((iArr[i2] % 12) + 12);
        }
        c = xp5Var;
    }

    public static final void a(ll5 ll5Var, float f, ce1 ce1Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1041042571);
        int i2 = (b33Var.g(ll5Var) ? 4 : 2) | i | (b33Var.d(f) ? 32 : 16);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            boolean z = (i2 & 112) == 32;
            Object objP = b33Var.P();
            if (z || objP == kf1.a) {
                objP = new x99(f);
                b33Var.k0(objP);
            }
            b85 b85Var = (b85) objP;
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5Var);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85Var);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            um2.p(6, ce1Var, b33Var, true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new cf2(ll5Var, f, ce1Var, i);
        }
    }

    public static final void b(ca9 ca9Var, k99 k99Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1980690316);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(ca9Var) : b33Var.i(ca9Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.g(k99Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.g(null) ? 256 : 128;
        }
        byte b2 = 1;
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            float f = (jp8.b(b33Var) == 1 && ca9Var.k()) ? 132.0f : 100.0f;
            boolean z = (i2 & 14) == 4 || ((i2 & 8) != 0 && b33Var.i(ca9Var));
            Object objP = b33Var.P();
            if (z || objP == kf1.a) {
                objP = new o99(ca9Var, (byte) 0);
                b33Var.k0(objP);
            }
            st3.e(new zz6[]{z69.a.a(rr5.Q(3, b33Var)), jg1.o.a(y64.X)}, rw.Y(-1100528716, new oc8(f, ca9Var, k99Var, (f13) objP), b33Var), b33Var, 56);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new m99(ca9Var, k99Var, i, b2);
        }
    }

    public static final void c(int i, xe xeVar, lf1 lf1Var, ll5 ll5Var, k99 k99Var, boolean z) {
        int i2;
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-478841003);
        if ((i & 6) == 0) {
            i2 = (b33Var2.g(ll5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var2.i(xeVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var2.g(k99Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var2.h(z) ? 2048 : 1024;
        }
        if (b33Var2.S(i2 & 1, (i2 & 1171) != 1170)) {
            xu2 xu2Var = (xu2) b33Var2.k(jg1.j);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new kv2();
                b33Var2.k0(objP);
            }
            kv2 kv2Var = (kv2) objP;
            Object objP2 = b33Var2.P();
            if (objP2 == zh0Var) {
                objP2 = new kv2();
                b33Var2.k0(objP2);
            }
            kv2 kv2Var2 = (kv2) objP2;
            Object objP3 = b33Var2.P();
            if (objP3 == zh0Var) {
                objP3 = new kv2();
                b33Var2.k0(objP3);
            }
            kv2 kv2Var3 = (kv2) objP3;
            Object objP4 = b33Var2.P();
            if (objP4 == zh0Var) {
                objP4 = new kv2();
                b33Var2.k0(objP4);
            }
            kv2 kv2Var4 = (kv2) objP4;
            b33Var = b33Var2;
            l6a.e(xeVar.X.j() == 1 ? a : b, dt1.T(y06.M(bi1.h(ll5Var, k99Var.a, hk7.a).c(new m31(xeVar, z, xeVar.X.j(), d6.g0(0, b33Var2))), new rm8((Object) xeVar, (Object) k99Var, (byte) 16))), d6.g0(3, b33Var2), null, rw.Y(747010833, new iw(xeVar, k99Var, kv2Var, kv2Var2, z, xu2Var, kv2Var4, kv2Var3, (byte) 6), b33Var2), b33Var, 24576, 8);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new l99(ll5Var, xeVar, k99Var, z, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x014d, code lost:
    
        r2 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(ll5 ll5Var, xe xeVar, int i, boolean z, xu2 xu2Var, boolean z2, lf1 lf1Var, int i2) {
        b33 b33Var;
        boolean z3;
        Object obj;
        Object obj2;
        zq5 zq5Var;
        int i3;
        String str;
        boolean z4;
        zq5 zq5Var2;
        int i4;
        aq5 aq5Var;
        boolean z5 = z;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(282481562);
        int i5 = i2 | (b33Var2.g(ll5Var) ? 4 : 2) | (b33Var2.i(xeVar) ? 32 : 16) | (b33Var2.e(i) ? 256 : 128) | (b33Var2.h(z5) ? 2048 : 1024) | (b33Var2.i(xu2Var) ? 16384 : 8192) | (b33Var2.h(z2) ? 131072 : 65536);
        if (b33Var2.S(i5 & 1, (74899 & i5) != 74898)) {
            Object obj3 = (br3) b33Var2.k(jg1.n);
            b89 b89VarQ = rr5.Q(0, b33Var2);
            r02 r02Var = (r02) b33Var2.k(jg1.i);
            float fD0 = r02Var.D0(74.0f);
            Object objP = b33Var2.P();
            Object obj4 = kf1.a;
            if (objP == obj4) {
                objP = n62.N(new dy5(0L));
                b33Var2.k0(objP);
            }
            zq5 zq5Var3 = (zq5) objP;
            Object objP2 = b33Var2.P();
            if (objP2 == obj4) {
                objP2 = n62.N(new ms3(0L));
                b33Var2.k0(objP2);
            }
            zq5 zq5Var4 = (zq5) objP2;
            Object objP3 = b33Var2.P();
            if (objP3 == obj4) {
                objP3 = n62.N(qc7.e);
                b33Var2.k0(objP3);
            }
            zq5 zq5Var5 = (zq5) objP3;
            Object objP4 = b33Var2.P();
            if (objP4 == obj4) {
                objP4 = fo0.h(b33Var2);
            }
            aq5 aq5Var2 = (aq5) objP4;
            Object objP5 = b33Var2.P();
            if (objP5 == obj4) {
                objP5 = mj7.s0(b33Var2);
                b33Var2.k0(objP5);
            }
            im1 im1Var = (im1) objP5;
            ca9 ca9Var = xeVar.X;
            int i6 = i5 & 896;
            String strV = v(ca9Var.j(), ca9Var.k(), i, b33Var2);
            String strA = gj0.a(i, 15);
            boolean zE = b33Var2.e(ca9Var.l()) | b33Var2.e(ca9Var.j()) | b33Var2.e(ca9Var.e()) | b33Var2.h(ca9Var.k()) | (i6 == 256);
            Object objP6 = b33Var2.P();
            if (zE || objP6 == obj4) {
                boolean z6 = ca9Var.j() == 0 ? false : false;
                objP6 = Boolean.valueOf(z6);
                b33Var2.k0(objP6);
            }
            boolean zBooleanValue = ((Boolean) objP6).booleanValue();
            boolean zG = b33Var2.g(xeVar);
            Object objP7 = b33Var2.P();
            if (zG || objP7 == obj4) {
                objP7 = o98.b(new dv8(xeVar, r02Var, zq5Var5, (byte) 2));
                b33Var2.k0(objP7);
            }
            Object obj5 = (pj8) objP7;
            boolean zI = b33Var2.i(im1Var) | b33Var2.i(xeVar) | b33Var2.d(fD0);
            Object objP8 = b33Var2.P();
            if (zI || objP8 == obj4) {
                z3 = zBooleanValue;
                obj = obj5;
                obj2 = obj3;
                zq5Var = zq5Var4;
                i3 = i5;
                str = strV;
                z4 = false;
                Object xb3Var = new xb3((Object) im1Var, (Object) xeVar, fD0, (Object) zq5Var3, (Object) zq5Var, (byte) 5);
                zq5Var2 = zq5Var3;
                b33Var2.k0(xb3Var);
                objP8 = xb3Var;
            } else {
                z3 = zBooleanValue;
                obj = obj5;
                obj2 = obj3;
                zq5Var = zq5Var4;
                zq5Var2 = zq5Var3;
                i3 = i5;
                str = strV;
                z4 = false;
            }
            h13 h13Var = (h13) objP8;
            if (z3 && z2) {
                b33Var2.b0(1569432824);
                Boolean bool = (Boolean) xeVar.h0.getValue();
                bool.getClass();
                boolean zI2 = b33Var2.i(xeVar);
                Object objP9 = b33Var2.P();
                if (zI2 || objP9 == obj4) {
                    i4 = i3;
                    objP9 = new hr((Object) xeVar, (ek1) null, (byte) 19);
                    b33Var2.k0(objP9);
                } else {
                    i4 = i3;
                }
                mj7.W(b33Var2, (v13) objP9, bool);
                b33Var2.q(false);
            } else {
                i4 = i3;
                b33Var2.b0(1569601960);
                b33Var2.q(z4);
            }
            nb0 nb0Var = t.n0;
            il5 il5Var = il5.b;
            ll5 ll5VarC = ll5Var.c(z3 ? bi1.o(il5Var, xeVar.i0) : il5Var);
            Object objP10 = b33Var2.P();
            if (objP10 == obj4) {
                objP10 = new cl8(zq5Var, zq5Var5, zq5Var2, (byte) 2);
                b33Var2.k0(objP10);
            }
            ll5 ll5VarF0 = dt1.f0(ll5VarC, (h13) objP10);
            we3 we3Var = zs3.a;
            ll5 ll5VarM = l68.m(ll5VarF0.c(ok5.b), 48.0f);
            boolean zI3 = b33Var2.i(xu2Var) | b33Var2.i(xeVar) | b33Var2.g(h13Var) | b33Var2.i(im1Var);
            Object objP11 = b33Var2.P();
            if (zI3 || objP11 == obj4) {
                aq5Var = aq5Var2;
                Object y99Var = new y99(xu2Var, xeVar, h13Var, im1Var, aq5Var, zq5Var2);
                b33Var2.k0(y99Var);
                objP11 = y99Var;
            } else {
                aq5Var = aq5Var2;
            }
            ll5 ll5VarD0 = tt3.D0(ll5VarM, (h13) objP11);
            boolean zI4 = ((i4 & 458752) == 131072) | b33Var2.i(xeVar) | b33Var2.i(obj2);
            Object objP12 = b33Var2.P();
            if (zI4 || objP12 == obj4) {
                objP12 = new yo1(z2, (Object) xeVar, obj2, (byte) 11);
                b33Var2.k0(objP12);
            }
            ll5 ll5VarU = dt1.U(bp3.a(sg0.J(ll5VarD0, (h13) objP12), aq5Var, li7.a(false, 24.0f, 0L, null, 253)), true, aq5Var);
            Object obj6 = obj;
            boolean zG2 = b33Var2.g(h13Var) | ((i4 & 7168) == 2048) | b33Var2.g(obj6);
            Object objP13 = b33Var2.P();
            if (zG2 || objP13 == obj4) {
                z5 = z;
                objP13 = new yo1((Object) h13Var, z5, obj6, (byte) 12);
                b33Var2.k0(objP13);
            } else {
                z5 = z;
            }
            ll5 ll5VarB = nw7.b(ll5VarU, true, (h13) objP13);
            b85 b85VarC = de0.c(nb0Var, false);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarB);
            ff1.l.getClass();
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(p74.W0);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, t.O0, b85VarC);
            nl8.B(b33Var2, t.N0, sb6VarM);
            nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var2);
            nl8.B(b33Var2, t.M0, ll5VarB2);
            String str2 = str;
            boolean zG3 = b33Var2.g(str2);
            Object objP14 = b33Var2.P();
            if (zG3 || objP14 == obj4) {
                objP14 = new ub8(str2, (byte) 17);
                b33Var2.k0(objP14);
            }
            z69.b(strA, nw7.a(il5Var, (h13) objP14), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89VarQ, b33Var2, 0, 0, 131068);
            b33Var = b33Var2;
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new vx0(ll5Var, xeVar, i, z5, xu2Var, z2, i2);
        }
    }

    public static final void e(ll5 ll5Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(2100674302);
        int i2 = (b33Var.g(ll5Var) ? 4 : 2) | i;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            b89 b89Var = (b89) b33Var.k(z69.a);
            xi4.a(0.5f);
            b89 b89VarA = b89.a(b89Var, 0L, 0L, null, null, null, null, 0L, null, 3, 0L, new aj4(0.5f, 17, 0), 0, 15695871);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new e59((byte) 11);
                b33Var.k0(objP);
            }
            ll5 ll5VarA = nw7.a(ll5Var, (h13) objP);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarA);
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
            z69.b(":", sg0.c0(il5.b, 0.0f, -4.0f, 1), f91.d(17, b33Var), 0L, null, 0L, null, 0L, 0, false, 0, 0, b89VarA, b33Var, 54, 0, 131064);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new z(ll5Var, i, (byte) 9);
        }
    }

    public static final void f(ca9 ca9Var, k99 k99Var, lf1 lf1Var, int i) {
        int i2;
        boolean z;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2034719658);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(ca9Var) : b33Var.i(ca9Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.g(k99Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.g(null) ? 256 : 128;
        }
        byte b2 = 0;
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            ka1 ka1VarA = ia1.a(rw.g, t.v0, b33Var, 6);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            il5 il5Var = il5.b;
            ll5 ll5VarB = bi1.B(b33Var, il5Var);
            ff1.l.getClass();
            b33Var.e0();
            boolean z2 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z2) {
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
            nl8.B(b33Var, ne1Var4, ll5VarB);
            b(ca9Var, k99Var, b33Var, i2 & 1022);
            if (ca9Var.k()) {
                z = true;
                b33Var.b0(-1222586602);
                b33Var.q(false);
            } else {
                b33Var.b0(-1223300625);
                ll5 ll5VarJ0 = rr5.j0(il5Var, 0.0f, 16.0f, 0.0f, 0.0f, 13);
                b85 b85VarC = de0.c(t.j0, false);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, ll5VarJ0);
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
                g(l68.n(il5Var, 216.0f, 38.0f), ca9Var, x(k99Var, b33Var), b33Var, (i2 << 3) & 7280);
                z = true;
                b33Var.q(true);
                b33Var.q(false);
            }
            b33Var.q(z);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new m99(ca9Var, k99Var, i, b2);
        }
    }

    public static final void g(ll5 ll5Var, ca9 ca9Var, g99 g99Var, lf1 lf1Var, int i) {
        ll5 ll5Var2;
        int i2;
        g99 g99Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-606031626);
        if ((i & 6) == 0) {
            ll5Var2 = ll5Var;
            i2 = (b33Var.g(ll5Var2) ? 4 : 2) | i;
        } else {
            ll5Var2 = ll5Var;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? b33Var.g(ca9Var) : b33Var.i(ca9Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            g99Var2 = g99Var;
            i2 |= b33Var.g(g99Var2) ? 256 : 128;
        } else {
            g99Var2 = g99Var;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.g(null) ? 2048 : 1024;
        }
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            b33Var.b0(1754694070);
            boolean z = (i2 & 7168) == 2048;
            Object objP = b33Var.P();
            if (z || objP == kf1.a) {
                objP = new th((byte) 13);
                b33Var.k0(objP);
            }
            b33Var.q(false);
            p08 p08VarB = v08.b(14, b33Var);
            v08.b(6, b33Var);
            p08VarB.getClass();
            fk7 fk7Var = (fk7) p08VarB;
            e72 e72Var = q08.i;
            i(ll5Var2, ca9Var, g99Var2, (b85) objP, fk7.b(fk7Var, null, e72Var, e72Var, null, 9), fk7.b(fk7Var, e72Var, null, null, e72Var, 6), b33Var, ((i2 << 9) & 3670016) | (i2 & 1022));
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new n99(ll5Var, ca9Var, g99Var, i, (byte) 1);
        }
    }

    public static final void h(int i, xe xeVar, lf1 lf1Var, ll5 ll5Var, k99 k99Var, boolean z) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(901507182);
        if ((i & 6) == 0) {
            i2 = (b33Var.i(xeVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.g(k99Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.h(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= b33Var.g(null) ? 16384 : 8192;
        }
        if (b33Var.S(i2 & 1, (i2 & 9363) != 9362)) {
            b33Var.X();
            if ((i & 1) != 0 && !b33Var.B()) {
                b33Var.V();
            }
            b33Var.r();
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new e59((byte) 13);
                b33Var.k0(objP);
            }
            ll5 ll5VarB = nw7.b(ll5Var, false, (h13) objP);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarB);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, el7VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB2);
            f(xeVar, k99Var, b33Var, (i2 & 14) | ((i2 >> 3) & 112) | ((i2 >> 6) & 896));
            d6.j(b33Var, l68.o(il5.b, 36.0f));
            c((i2 & 7168) | ((i2 << 3) & 112) | (i2 & 896), xeVar, b33Var, new r31(), k99Var, z);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new l99(xeVar, ll5Var, k99Var, z, i, (byte) 2);
        }
    }

    public static final void i(ll5 ll5Var, final ca9 ca9Var, g99 g99Var, b85 b85Var, fk7 fk7Var, fk7 fk7Var2, lf1 lf1Var, int i) {
        int i2;
        fk7 fk7Var3;
        boolean z;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(889485609);
        if ((i & 6) == 0) {
            i2 = (b33Var.g(ll5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? b33Var.g(ca9Var) : b33Var.i(ca9Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.g(g99Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.g(b85Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            fk7Var3 = fk7Var;
            i2 |= b33Var.g(fk7Var3) ? 16384 : 8192;
        } else {
            fk7Var3 = fk7Var;
        }
        if ((i & 196608) == 0) {
            i2 |= b33Var.g(fk7Var2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= b33Var.g(null) ? 1048576 : 524288;
        }
        int i3 = i2 | 12582912;
        if (b33Var.S(i3 & 1, (4793491 & i3) != 4793490)) {
            final b89 b89VarQ = rr5.Q(13, b33Var);
            String strF = aq8.f(R.string.m3c_time_picker_period_toggle_description, b33Var);
            int i4 = i3 & 112;
            boolean z2 = i4 == 32 || ((i3 & 64) != 0 && b33Var.i(ca9Var));
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (z2 || objP == obj) {
                objP = new s99(ca9Var, (byte) 3);
                b33Var.k0(objP);
            }
            ll5 ll5VarU = sd0.U(ll5Var, (h13) objP);
            boolean zG = b33Var.g(strF);
            Object objP2 = b33Var.P();
            if (zG || objP2 == obj) {
                objP2 = new ub8(strF, (byte) 14);
                b33Var.k0(objP2);
            }
            ll5 ll5VarZ = d6.Z(nw7.b(ll5VarU, false, (h13) objP2));
            b33Var.b0(97227921);
            b33Var.q(false);
            ll5 ll5VarO = il5.b;
            ll5 ll5VarC = ll5VarZ.c(ll5VarO);
            if (ca9Var instanceof xe) {
                ll5VarO = bi1.o(ll5VarO, ((xe) ca9Var).l0);
            }
            ll5 ll5VarC2 = ll5VarC.c(ll5VarO);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarC2);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85Var);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            b33Var.b0(-263114224);
            if (ca9Var.k()) {
                z = false;
                b33Var.b0(-259637822);
                b33Var.q(false);
            } else {
                b33Var.b0(-263078202);
                b33Var.b0(-261379712);
                boolean z3 = !s(ca9Var);
                boolean z4 = i4 == 32 || ((i3 & 64) != 0 && b33Var.i(ca9Var));
                Object objP3 = b33Var.P();
                if (z4 || objP3 == obj) {
                    objP3 = new o99(ca9Var, (byte) 1);
                    b33Var.k0(objP3);
                }
                final byte b2 = 0;
                int i5 = (i3 & 896) | 196608 | ((i3 >> 6) & 57344);
                z = false;
                m(z3, (f13) objP3, g99Var, null, rw.Y(844669755, new x13() { // from class: t99
                    @Override // defpackage.x13
                    public final Object d(Object obj2, Object obj3, Object obj4) {
                        byte b3 = b2;
                        dj9 dj9Var = dj9.a;
                        ca9 ca9Var2 = ca9Var;
                        switch (b3) {
                            case 0:
                                lf1 lf1Var2 = (lf1) obj3;
                                int iIntValue = ((Integer) obj4).intValue();
                                b33 b33Var2 = (b33) lf1Var2;
                                if (!b33Var2.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    b33Var2.V();
                                    break;
                                } else {
                                    boolean zS = aa9.s(ca9Var2);
                                    b89 b89VarA = b89VarQ;
                                    if (!zS) {
                                        b89VarA = b89.a(b89VarA, 0L, 0L, ax2.l0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211);
                                    }
                                    z69.b(aq8.f(R.string.m3c_time_picker_am, b33Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89VarA, b33Var2, 0, 0, 131070);
                                    break;
                                }
                            default:
                                lf1 lf1Var3 = (lf1) obj3;
                                int iIntValue2 = ((Integer) obj4).intValue();
                                b33 b33Var3 = (b33) lf1Var3;
                                if (!b33Var3.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    b33Var3.V();
                                    break;
                                } else {
                                    boolean zS2 = aa9.s(ca9Var2);
                                    b89 b89VarA2 = b89VarQ;
                                    if (zS2) {
                                        b89VarA2 = b89.a(b89VarA2, 0L, 0L, ax2.l0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211);
                                    }
                                    z69.b(aq8.f(R.string.m3c_time_picker_pm, b33Var3), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89VarA2, b33Var3, 0, 0, 131070);
                                    break;
                                }
                        }
                        return dj9Var;
                    }
                }, b33Var), b33Var, i5);
                boolean zS = s(ca9Var);
                boolean z5 = i4 == 32 || ((i3 & 64) != 0 && b33Var.i(ca9Var));
                Object objP4 = b33Var.P();
                if (z5 || objP4 == obj) {
                    objP4 = new o99(ca9Var, (byte) 2);
                    b33Var.k0(objP4);
                }
                final byte b3 = 1;
                m(zS, (f13) objP4, g99Var, null, rw.Y(-632095374, new x13() { // from class: t99
                    @Override // defpackage.x13
                    public final Object d(Object obj2, Object obj3, Object obj4) {
                        byte b32 = b3;
                        dj9 dj9Var = dj9.a;
                        ca9 ca9Var2 = ca9Var;
                        switch (b32) {
                            case 0:
                                lf1 lf1Var2 = (lf1) obj3;
                                int iIntValue = ((Integer) obj4).intValue();
                                b33 b33Var2 = (b33) lf1Var2;
                                if (!b33Var2.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    b33Var2.V();
                                    break;
                                } else {
                                    boolean zS2 = aa9.s(ca9Var2);
                                    b89 b89VarA = b89VarQ;
                                    if (!zS2) {
                                        b89VarA = b89.a(b89VarA, 0L, 0L, ax2.l0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211);
                                    }
                                    z69.b(aq8.f(R.string.m3c_time_picker_am, b33Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89VarA, b33Var2, 0, 0, 131070);
                                    break;
                                }
                            default:
                                lf1 lf1Var3 = (lf1) obj3;
                                int iIntValue2 = ((Integer) obj4).intValue();
                                b33 b33Var3 = (b33) lf1Var3;
                                if (!b33Var3.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    b33Var3.V();
                                    break;
                                } else {
                                    boolean zS22 = aa9.s(ca9Var2);
                                    b89 b89VarA2 = b89VarQ;
                                    if (zS22) {
                                        b89VarA2 = b89.a(b89VarA2, 0L, 0L, ax2.l0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211);
                                    }
                                    z69.b(aq8.f(R.string.m3c_time_picker_pm, b33Var3), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89VarA2, b33Var3, 0, 0, 131070);
                                    break;
                                }
                        }
                        return dj9Var;
                    }
                }, b33Var), b33Var, i5);
                b33Var.q(false);
                b33Var.q(false);
            }
            b33Var.b0(-259612775);
            b33Var.q(z);
            b33Var.q(z);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new en(ll5Var, ca9Var, g99Var, b85Var, fk7Var3, fk7Var2, i);
        }
    }

    public static final void j(ca9 ca9Var, ll5 ll5Var, k99 k99Var, int i, lf1 lf1Var, int i2) {
        ll5 ll5Var2;
        k99 k99Var2;
        int i3;
        int i4;
        ll5 ll5Var3;
        int i5;
        k99 k99Var3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-619286452);
        int i6 = i2 | (b33Var.g(ca9Var) ? 4 : 2) | 1200;
        if (b33Var.S(i6 & 1, (i6 & 1171) != 1170)) {
            b33Var.X();
            if ((i2 & 1) == 0 || b33Var.B()) {
                b91 b91Var = ((h75) b33Var.k(j75.b)).a;
                k99 k99Var4 = b91Var.g0;
                if (k99Var4 == null) {
                    k99 k99Var5 = new k99(f91.c(b91Var, 38), f91.c(b91Var, 25), f91.c(b91Var, 37), f91.c(b91Var, 23), f91.c(b91Var, 9), f91.c(b91Var, 17), f91.c(b91Var, 26), f91.c(b91Var, 40), f91.c(b91Var, 10), f91.c(b91Var, 18), f91.c(b91Var, 26), f91.c(b91Var, 38), f91.c(b91Var, 10), f91.c(b91Var, 17));
                    b91Var.g0 = k99Var5;
                    k99Var4 = k99Var5;
                }
                int iB = jp8.b(b33Var);
                i4 = i6 & (-8065);
                ll5Var3 = il5.b;
                k99 k99Var6 = k99Var4;
                i5 = iB;
                k99Var3 = k99Var6;
            } else {
                b33Var.V();
                k99Var3 = k99Var;
                i5 = i;
                i4 = i6 & (-8065);
                ll5Var3 = ll5Var;
            }
            b33Var.r();
            k(ca9Var, ll5Var3, k99Var3, i5, b33Var, i4 & 8190);
            ll5Var2 = ll5Var3;
            k99Var2 = k99Var3;
            i3 = i5;
        } else {
            b33Var.V();
            ll5Var2 = ll5Var;
            k99Var2 = k99Var;
            i3 = i;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new q99(ca9Var, ll5Var2, k99Var2, i3, i2);
        }
    }

    public static final void k(ca9 ca9Var, ll5 ll5Var, k99 k99Var, int i, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var;
        Integer num;
        xe xeVar;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-3751149);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? b33Var2.g(ca9Var) : b33Var2.i(ca9Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var2.g(ll5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var2.g(k99Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var2.e(i) ? 2048 : 1024;
        }
        int i4 = i3 | 24576;
        if (b33Var2.S(i4 & 1, (i4 & 9363) != 9362)) {
            b33Var2.X();
            if ((i2 & 1) != 0 && !b33Var2.B()) {
                b33Var2.V();
            }
            b33Var2.r();
            boolean z = (((Boolean) oz.K0(0, 7, b33Var2).getValue()).booleanValue() || (((ar3) ((cr3) ((br3) b33Var2.k(jg1.n))).a.getValue()).a == 2)) ? false : true;
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new bd7();
                b33Var2.k0(objP);
            }
            bd7 bd7Var = (bd7) objP;
            int i5 = i4 & 14;
            boolean z2 = i5 == 4 || ((i4 & 8) != 0 && b33Var2.g(ca9Var));
            Object objP2 = b33Var2.P();
            if (z2 || objP2 == zh0Var) {
                objP2 = new xe(ca9Var, bd7Var);
                b33Var2.k0(objP2);
            }
            xe xeVar2 = (xe) objP2;
            Integer numValueOf = Integer.valueOf(ca9Var.l());
            Integer numValueOf2 = Integer.valueOf(ca9Var.e());
            boolean zI = b33Var2.i(bd7Var) | b33Var2.i(xeVar2) | (i5 == 4 || ((i4 & 8) != 0 && b33Var2.i(ca9Var)));
            Object objP3 = b33Var2.P();
            if (zI || objP3 == zh0Var) {
                num = numValueOf;
                ht6 ht6Var = new ht6(bd7Var, xeVar2, ca9Var, null, (byte) 21);
                xeVar = xeVar2;
                b33Var2.k0(ht6Var);
                objP3 = ht6Var;
            } else {
                xeVar = xeVar2;
                num = numValueOf;
            }
            mj7.X(num, numValueOf2, (v13) objP3, b33Var2);
            if (i == 1) {
                b33Var2.b0(-80438663);
                b33Var = b33Var2;
                p(58352 & i4, xeVar, b33Var, ll5Var, k99Var, z);
                b33Var.q(false);
            } else {
                b33Var = b33Var2;
                b33Var.b0(-80220361);
                h(58352 & i4, xeVar, b33Var, ll5Var, k99Var, z);
                b33Var.q(false);
            }
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r71(ca9Var, ll5Var, k99Var, i, i2);
        }
    }

    public static final void l(ll5 ll5Var, int i, ca9 ca9Var, int i2, g99 g99Var, f13 f13Var, lf1 lf1Var, int i3) {
        r49 r49Var = g99Var.g;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1881663166);
        int i4 = 2;
        ek1 ek1Var = null;
        int i5 = i3 | (b33Var.g(ll5Var) ? 4 : 2) | (b33Var.e(i) ? 32 : 16) | (b33Var.g(ca9Var) ? 256 : 128) | (b33Var.e(i2) ? 2048 : 1024) | (b33Var.g(g99Var) ? 16384 : 8192) | (b33Var.g(null) ? 1048576 : 524288) | (b33Var.i(f13Var) ? 8388608 : 4194304);
        if (b33Var.S(i5 & 1, (4793491 & i5) != 4793490)) {
            Boolean bool = Boolean.TRUE;
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = new vl(i4, ek1Var, (byte) 13);
                b33Var.k0(objP);
            }
            mj7.W(b33Var, (v13) objP, bool);
            boolean z = ca9Var.j() == i2;
            String strF = aq8.f(i2 == 0 ? R.string.m3c_time_picker_hour_selection : R.string.m3c_time_picker_minute_selection, b33Var);
            b33Var.b0(97092482);
            b33Var.q(false);
            final long jA = r49Var.a(true, false, z);
            b33Var.b0(97097024);
            b33Var.q(false);
            long jE = r49Var.e(true, false, z);
            boolean zG = b33Var.g(strF);
            Object objP2 = b33Var.P();
            if (zG || objP2 == obj) {
                objP2 = new ub8(strF, (byte) 15);
                b33Var.k0(objP2);
            }
            final ll5 ll5VarB = nw7.b(ll5Var, true, (h13) objP2);
            b33Var.b0(97115395);
            final p08 p08VarB = v08.b(14, b33Var);
            b33Var.q(false);
            b33Var.b0(-1284061729);
            b33Var.q(false);
            boolean z2 = ((i5 & 7168) == 2048) | ((i5 & 896) == 256) | ((i5 & 29360128) == 8388608);
            Object objP3 = b33Var.P();
            if (z2 || objP3 == obj) {
                objP3 = new xu(i2, ca9Var, f13Var);
                b33Var.k0(objP3);
            }
            final f13 f13Var2 = (f13) objP3;
            final ce1 ce1VarY = rw.Y(-320986392, new bk5(i2, ca9Var, i, jE), b33Var);
            rb2 rb2Var = ht8.a;
            long jA2 = f91.a(jA, b33Var);
            b33Var.b0(1528105640);
            Object objP4 = b33Var.P();
            if (objP4 == obj) {
                objP4 = fo0.h(b33Var);
            }
            final aq5 aq5Var = (aq5) objP4;
            b33Var.q(false);
            xz6 xz6Var = ht8.a;
            final float f = ((d72) b33Var.k(xz6Var)).X + 0.0f + 0.0f;
            final boolean z3 = z;
            st3.e(new zz6[]{yi1.a.a(new p81(jA2)), xz6Var.a(new d72(f))}, rw.Y(1508735219, new v13() { // from class: et8
                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj3) {
                    lf1 lf1Var2 = (lf1) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    b33 b33Var2 = (b33) lf1Var2;
                    if (b33Var2.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                        we3 we3Var = zs3.a;
                        ll5 ll5VarC = ll5VarB.c(ok5.b);
                        rb2 rb2Var2 = li7.a;
                        ((yi7) b33Var2.k(rb2Var2)).getClass();
                        ll5 ll5VarC2 = ll5VarC.c(il5.b);
                        long jC = ht8.c(jA, f, b33Var2);
                        float fD0 = ((r02) b33Var2.k(jg1.i)).D0(0.0f);
                        p08 p08Var = p08VarB;
                        ll5 ll5VarB2 = ht8.b(ll5VarC2, p08Var, jC, null, fD0);
                        ((yi7) b33Var2.k(rb2Var2)).getClass();
                        ll5 ll5VarB3 = l80.B(k75.q0(ll5VarB2, z3, aq5Var, li7.a(false, 0.0f, 0L, p08Var, 215), true, null, f13Var2));
                        b85 b85VarC = de0.c(t.j0, true);
                        int iHashCode = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM = b33Var2.m();
                        ll5 ll5VarB4 = bi1.B(b33Var2, ll5VarB3);
                        ff1.l.getClass();
                        b33Var2.e0();
                        if (b33Var2.T) {
                            b33Var2.l(p74.W0);
                        } else {
                            b33Var2.n0();
                        }
                        nl8.B(b33Var2, t.O0, b85VarC);
                        nl8.B(b33Var2, t.N0, sb6VarM);
                        nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
                        nl8.y(b33Var2);
                        nl8.B(b33Var2, t.M0, ll5VarB4);
                        um2.p(0, ce1VarY, b33Var2, true);
                    } else {
                        b33Var2.V();
                    }
                    return dj9.a;
                }
            }, b33Var), b33Var, 56);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new tc0(ll5Var, i, ca9Var, i2, g99Var, f13Var, i3);
        }
    }

    public static final void m(boolean z, f13 f13Var, g99 g99Var, p08 p08Var, ce1 ce1Var, lf1 lf1Var, int i) {
        int i2;
        p08 p08Var2;
        int i3;
        p08 p08Var3;
        long j;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1699743818);
        if ((i & 6) == 0) {
            i2 = (b33Var.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.i(f13Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.g(g99Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= b33Var.g(null) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= b33Var.i(ce1Var) ? 131072 : 65536;
        }
        if (b33Var.S(i2 & 1, (74899 & i2) != 74898)) {
            b33Var.X();
            if ((i & 1) == 0 || b33Var.B()) {
                i3 = i2 & (-7169);
                p08Var3 = hk7.a;
            } else {
                b33Var.V();
                i3 = i2 & (-7169);
                p08Var3 = p08Var;
            }
            b33Var.r();
            b33Var.b0(-595946704);
            float f = lb9.a;
            long j2 = g99Var.d;
            long j3 = g99Var.f;
            long j4 = g99Var.c;
            long j5 = g99Var.e;
            di7 di7Var = l91.u;
            long jD = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
            long jD2 = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
            b91 b91Var = ((h75) b33Var.k(j75.b)).a;
            kb9 kb9Var = b91Var.c0;
            if (kb9Var == null) {
                j = j5;
                kb9Var = new kb9(f91.c(b91Var, 36), f91.c(b91Var, 18), p81.c(f91.c(b91Var, 17), 0.1f), p81.c(f91.c(b91Var, 18), 0.38f), f91.c(b91Var, 25), f91.c(b91Var, 9));
                b91Var.c0 = kb9Var;
            } else {
                j = j5;
            }
            if (j2 == 16) {
                j2 = kb9Var.a;
            }
            long j6 = j2;
            long j7 = j3 != 16 ? j3 : kb9Var.b;
            long j8 = jD != 16 ? jD : kb9Var.c;
            long j9 = jD2 != 16 ? jD2 : kb9Var.d;
            if (j4 == 16) {
                j4 = kb9Var.e;
            }
            kb9 kb9Var2 = new kb9(j6, j7, j8, j9, j4, j != 16 ? j : kb9Var.f);
            pb9 pb9Var = new pb9(hk7.a, hk7.b(12.0f), hk7.b(12.0f));
            boolean z2 = (i3 & 112) == 32;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (z2 || objP == zh0Var) {
                objP = new m60(f13Var, (byte) 29);
                b33Var.k0(objP);
            }
            h13 h13Var = (h13) objP;
            ll5 ll5VarC = new p5a(z ? 0.0f : 1.0f).c(l68.c);
            int i4 = i3 & 14;
            boolean z3 = i4 == 4;
            Object objP2 = b33Var.P();
            if (z3 || objP2 == zh0Var) {
                objP2 = new x10((byte) 16, z);
                b33Var.k0(objP2);
            }
            op8.a(z, h13Var, nw7.b(ll5VarC, false, (h13) objP2), 0.0f, false, pb9Var, kb9Var2, null, new z46(0.0f, 0.0f, 0.0f, 0.0f), ce1Var, b33Var, i4, ((i3 >> 9) & 896) | 6);
            b33Var.q(false);
            p08Var2 = p08Var3;
        } else {
            b33Var.V();
            p08Var2 = p08Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new tc0(z, f13Var, g99Var, p08Var2, ce1Var, i);
        }
    }

    public static final void n(ca9 ca9Var, k99 k99Var, lf1 lf1Var, int i) {
        int i2;
        boolean z;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-407468860);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(ca9Var) : b33Var.i(ca9Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.g(k99Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.g(null) ? 256 : 128;
        }
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            el7 el7VarA = cl7.a(rw.g, t.s0, b33Var, 6);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            il5 il5Var = il5.b;
            ll5 ll5VarB = bi1.B(b33Var, il5Var);
            ff1.l.getClass();
            b33Var.e0();
            boolean z2 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z2) {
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
            b(ca9Var, k99Var, b33Var, i2 & 1022);
            if (ca9Var.k()) {
                z = true;
                b33Var.b0(1694341818);
                b33Var.q(false);
            } else {
                b33Var.b0(1693443283);
                ll5 ll5VarJ0 = rr5.j0(il5Var, 4.0f, 0.0f, 0.0f, 0.0f, 14);
                b85 b85VarC = de0.c(t.j0, false);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, ll5VarJ0);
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
                o(l68.n(il5Var, 52.0f, 80.0f), ca9Var, x(k99Var, b33Var), b33Var, (i2 << 3) & 7280);
                z = true;
                b33Var.q(true);
                b33Var.q(false);
            }
            b33Var.q(z);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new m99(ca9Var, k99Var, i, (byte) 2);
        }
    }

    public static final void o(ll5 ll5Var, ca9 ca9Var, g99 g99Var, lf1 lf1Var, int i) {
        int i2;
        g99 g99Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2040118428);
        if ((i & 6) == 0) {
            i2 = (b33Var.g(ll5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? b33Var.g(ca9Var) : b33Var.i(ca9Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            g99Var2 = g99Var;
            i2 |= b33Var.g(g99Var2) ? 256 : 128;
        } else {
            g99Var2 = g99Var;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.g(null) ? 2048 : 1024;
        }
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            b33Var.b0(914467264);
            boolean z = (i2 & 7168) == 2048;
            Object objP = b33Var.P();
            byte b2 = 14;
            if (z || objP == kf1.a) {
                objP = new th(b2);
                b33Var.k0(objP);
            }
            b33Var.q(false);
            p08 p08VarB = v08.b(14, b33Var);
            v08.b(6, b33Var);
            p08VarB.getClass();
            fk7 fk7Var = (fk7) p08VarB;
            fk7 fk7VarC = v08.c(fk7Var);
            e72 e72Var = q08.i;
            i(ll5Var, ca9Var, g99Var2, (b85) objP, fk7VarC, fk7.b(fk7Var, e72Var, e72Var, null, null, 12), b33Var, (i2 & 1022) | ((i2 << 9) & 3670016));
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new n99(ll5Var, ca9Var, g99Var, i, (byte) 0);
        }
    }

    public static final void p(int i, xe xeVar, lf1 lf1Var, ll5 ll5Var, k99 k99Var, boolean z) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(362821824);
        if ((i & 6) == 0) {
            i2 = (b33Var.i(xeVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.g(k99Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.h(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= b33Var.g(null) ? 16384 : 8192;
        }
        if (b33Var.S(i2 & 1, (i2 & 9363) != 9362)) {
            b33Var.X();
            if ((i & 1) != 0 && !b33Var.B()) {
                b33Var.V();
            }
            b33Var.r();
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new e59((byte) 12);
                b33Var.k0(objP);
            }
            ll5 ll5VarB = nw7.b(ll5Var, false, (h13) objP);
            ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarB);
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
            nl8.B(b33Var, t.M0, ll5VarB2);
            n(xeVar, k99Var, b33Var, (i2 & 14) | ((i2 >> 3) & 112) | ((i2 >> 6) & 896));
            il5 il5Var = il5.b;
            d6.j(b33Var, l68.h(il5Var, 36.0f));
            c((i2 & 7168) | ((i2 << 3) & 112) | (i2 & 896), xeVar, b33Var, l68.m(il5Var, 256.0f), k99Var, z);
            u06.x(il5Var, 24.0f, b33Var, true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new l99(xeVar, ll5Var, k99Var, z, i, (byte) 1);
        }
    }

    public static final int q(ca9 ca9Var) {
        if (ca9Var.k()) {
            return ca9Var.l() % 24;
        }
        if (ca9Var.l() % 12 == 0) {
            return 12;
        }
        return s(ca9Var) ? ca9Var.l() - 12 : ca9Var.l();
    }

    public static final long r(xe xeVar) {
        float fO;
        float f;
        float fO2 = ((xeVar.o() / 256.0f) * 24.0f) + 0.0f;
        ca9 ca9Var = xeVar.X;
        if (ca9Var.k() && s(xeVar) && ca9Var.j() == 0) {
            fO = xeVar.o();
            f = 0.26953125f;
        } else {
            fO = xeVar.o();
            f = 0.39453125f;
        }
        d72 d72Var = new d72((((fO * f) + 0.0f) - fO2) + 0.0f);
        d72 d72Var2 = new d72(0.0f);
        if (d72Var.compareTo(d72Var2) < 0) {
            d72Var = d72Var2;
        }
        float f2 = d72Var.X + fO2 + 0.0f;
        float fO3 = (xeVar.o() / 2.0f) + 0.0f + (((float) Math.cos(((Number) xeVar.o0.e()).floatValue())) * f2) + 0.0f + 0.0f;
        float fO4 = (xeVar.o() / 2.0f) + 0.0f + (f2 * ((float) Math.sin(((Number) xeVar.o0.e()).floatValue()))) + 0.0f + 0.0f;
        return (Float.floatToRawIntBits(fO3) << 32) | (Float.floatToRawIntBits(fO4) & 4294967295L);
    }

    public static final boolean s(ca9 ca9Var) {
        return ca9Var.l() >= 12;
    }

    public static final boolean t(ca9 ca9Var, int i) {
        return ca9Var.k() ? i >= 0 && i < 24 : s(ca9Var) ? 12 <= i && i < 24 : i >= 0 && i < 12;
    }

    public static final void u(ca9 ca9Var, float f, float f2, float f3, long j) {
        if (ca9Var.j() == 0 && ca9Var.k()) {
            float fHypot = (float) Math.hypot(((int) (j >> 32)) - f, ((int) (j & 4294967295L)) - f2);
            if (s(ca9Var)) {
                ca9Var.c(ca9Var.l() - (fHypot >= f3 ? 12 : 0));
            } else {
                ca9Var.c(ca9Var.l() + (fHypot < f3 ? 12 : 0));
            }
        }
    }

    public static final String v(int i, boolean z, int i2, lf1 lf1Var) {
        int i3 = i == 1 ? R.string.m3c_time_picker_minute_suffix : z ? R.string.m3c_time_picker_hour_24h_suffix : R.string.m3c_time_picker_hour_suffix;
        Object[] objArr = {Integer.valueOf(i2)};
        String strF = aq8.f(i3, lf1Var);
        Locale locale = ((uw4) ((b33) lf1Var).k(jg1.q)).a;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 1);
        return String.format(locale, strF, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object w(xe xeVar, float f, float f2, float f3, boolean z, long j, qo qoVar, fk1 fk1Var) {
        z99 z99Var;
        float f4;
        float fRint;
        boolean z2;
        int i;
        xe xeVar2;
        boolean z3;
        if (fk1Var instanceof z99) {
            z99Var = (z99) fk1Var;
            int i2 = z99Var.k0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                z99Var.k0 = i2 - Integer.MIN_VALUE;
            } else {
                z99Var = new z99(fk1Var);
            }
        }
        z99 z99Var2 = z99Var;
        Object obj = z99Var2.j0;
        int i3 = z99Var2.k0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (i3 == 0) {
            x32.R(obj);
            float fAtan2 = ((float) Math.atan2(f2 - ((int) (j & 4294967295L)), f - ((int) (j >> 32)))) - 1.5707964f;
            if (fAtan2 < 0.0f) {
                fAtan2 += 6.2831855f;
            }
            if (xeVar.X.j() == 1) {
                f4 = 0.10471976f;
                fRint = ((float) Math.rint((fAtan2 / 0.10471976f) / 5.0f)) * 5.0f;
            } else {
                f4 = 0.5235988f;
                fRint = (float) Math.rint(fAtan2 / 0.5235988f);
            }
            float f5 = fRint * f4;
            u(xeVar, f, f2, f3, j);
            z99Var2.h0 = xeVar;
            z2 = z;
            z99Var2.i0 = z2;
            z99Var2.k0 = 1;
            xeVar.Y.a = Boolean.FALSE;
            i = 1;
            Object objG = r55.G(new pv((Object) fr5.Y, (Object) xeVar.p0, (Object) new we(xeVar, f5, true, qoVar, null), (ek1) null, (byte) 5), z99Var2);
            if (objG != jm1Var) {
                objG = dj9Var;
            }
            if (objG != jm1Var) {
                xeVar2 = xeVar;
            }
            return jm1Var;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z3 = z99Var2.i0;
            xeVar2 = z99Var2.h0;
            x32.R(obj);
            i = 1;
            z2 = z3;
            if (z2) {
                xeVar2.g(i);
            }
            return dj9Var;
        }
        boolean z4 = z99Var2.i0;
        xeVar2 = z99Var2.h0;
        x32.R(obj);
        z2 = z4;
        i = 1;
        if (xeVar2.X.j() == 0 && z2) {
            z99Var2.h0 = xeVar2;
            z99Var2.i0 = z2;
            z99Var2.k0 = 2;
            if (s38.z0(100L, z99Var2) != jm1Var) {
                z3 = z2;
                z2 = z3;
            }
            return jm1Var;
        }
        if (z2) {
        }
        return dj9Var;
    }

    public static final g99 x(k99 k99Var, lf1 lf1Var) {
        return new g99(k99Var.c, k99Var.d, k99Var.g, k99Var.h, k99Var.i, k99Var.j, js5.v(k99Var.m, k99Var.n, k99Var.k, k99Var.l, 0L, 0L, 0L, 0L, 0L, lf1Var, 2147483596));
    }
}
