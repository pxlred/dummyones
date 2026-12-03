package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class bk1 {
    public static final uj1 a;

    static {
        rb2 rb2Var = mk.a;
        a = new uj1(-4294967296L, -72057594037927936L, -72057594037927936L, p81.c(-72057594037927936L, 0.38f), p81.c(-72057594037927936L, 0.38f));
    }

    public static final void a(uj1 uj1Var, ll5 ll5Var, ce1 ce1Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-527864079);
        if ((i & 6) == 0) {
            i2 = (b33Var.g(uj1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.i(ce1Var) ? 256 : 128;
        }
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            mb0 mb0Var = xj1.a;
            ll5 ll5VarN = st3.N(rr5.h0(bi1.N(bi1.h(t32.N(ll5Var, 3.0f, hk7.b(4.0f), 0L, 0L, 28), uj1Var.a, oz.z)), 0.0f, xj1.d, 1), st3.E(b33Var), false, 14);
            int i3 = (i2 << 3) & 7168;
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarN);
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
            zb7VarU.d = new rh((Object) uj1Var, (Object) ll5Var, (w13) ce1Var, i, (byte) 5);
        }
    }

    public static final void b(ll5 ll5Var, uj1 uj1Var, h13 h13Var, lf1 lf1Var, int i, int i2) {
        int i3;
        int i4;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-625529233);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
        } else {
            i3 = (b33Var.g(ll5Var) ? 4 : 2) | i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i4 = i3 | 48;
        } else {
            i4 = i3 | (b33Var.g(uj1Var) ? 32 : 16);
        }
        int i7 = i4 | (b33Var.i(h13Var) ? 256 : 128);
        if (b33Var.S(i7 & 1, (i7 & 147) != 146)) {
            if (i5 != 0) {
                ll5Var = il5.b;
            }
            if (i6 != 0) {
                uj1Var = a;
            }
            a(uj1Var, ll5Var, rw.Y(-250345048, new w(h13Var, uj1Var, (byte) 9), b33Var), b33Var, ((i7 << 3) & 112) | ((i7 >> 3) & 14) | 384);
        } else {
            b33Var.V();
        }
        ll5 ll5Var2 = ll5Var;
        uj1 uj1Var2 = uj1Var;
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new yj1(ll5Var2, uj1Var2, h13Var, i, i2);
        }
    }

    public static final void c(String str, boolean z, uj1 uj1Var, ll5 ll5Var, x13 x13Var, f13 f13Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-2001167027);
        if ((i & 6) == 0) {
            i2 = (b33Var2.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var2.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var2.g(uj1Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var2.g(ll5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= b33Var2.i(x13Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= b33Var2.i(f13Var) ? 131072 : 65536;
        }
        int i3 = i2;
        if (b33Var2.S(i3 & 1, (74899 & i3) != 74898)) {
            mb0 mb0Var = xj1.a;
            float f = xj1.c;
            ys ysVar = new ys(f, true, new qi0((byte) 6));
            boolean z2 = ((i3 & 112) == 32) | ((458752 & i3) == 131072);
            Object objP = b33Var2.P();
            if (z2 || objP == kf1.a) {
                objP = new zj1(z, f13Var, (byte) 0);
                b33Var2.k0(objP);
            }
            ll5 ll5VarH0 = rr5.h0(l68.f(eh9.Z(ll5Var, z, str, null, (f13) objP, 12), 1.0f).c(new k68(112.0f, 48.0f, 280.0f, 48.0f, true)), f, 0.0f, 2);
            el7 el7VarA = cl7.a(ysVar, mb0Var, b33Var2, 54);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarH0);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z3 = b33Var2.T;
            do3 do3Var = p74.W0;
            if (z3) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var2, ne1Var, el7VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var2, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var2, ne1Var3, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var2, ne1Var4, ll5VarB);
            if (x13Var == null) {
                b33Var2.b0(-1597947094);
                b33Var2.q(false);
            } else {
                b33Var2.b0(-1597947093);
                float f2 = xj1.e;
                ll5 ll5VarL = l68.l(il5.b, f2, 0.0f, f2, f2, 2);
                b85 b85VarC = de0.c(t.j0, false);
                int iHashCode2 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM2 = b33Var2.m();
                ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarL);
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.l(do3Var);
                } else {
                    b33Var2.n0();
                }
                nl8.B(b33Var2, ne1Var, b85VarC);
                nl8.B(b33Var2, ne1Var2, sb6VarM2);
                fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
                nl8.B(b33Var2, ne1Var4, ll5VarB2);
                x13Var.d(new p81(z ? uj1Var.c : uj1Var.e), b33Var2, 0);
                b33Var2.q(true);
                b33Var2.q(false);
            }
            long j = z ? uj1Var.b : uj1Var.d;
            k75.b(str, new e84(1.0f, true), new b89(j, xj1.h, xj1.i, null, xj1.k, null, xj1.b, xj1.j, null, 16613240), 0, false, 1, 0, null, b33Var2, (i3 & 14) | 1572864, 952);
            b33Var = b33Var2;
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ak1(str, z, uj1Var, ll5Var, x13Var, f13Var, i);
        }
    }
}
