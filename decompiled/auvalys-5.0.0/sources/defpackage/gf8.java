package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class gf8 {
    public static final fk7 a = hk7.a(50);
    public static final rb2 b = new rb2(new bv4((byte) 12), (byte) 1);
    public static final gd7 c = new gd7("https?://[^\\s<>\"]+");

    /* JADX WARN: Removed duplicated region for block: B:159:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A(final Object obj, final List list, final x13 x13Var, final h13 h13Var, ll5 ll5Var, final boolean z, boolean z2, boolean z3, boolean z4, final f13 f13Var, lf1 lf1Var, final int i, final int i2) {
        int i3;
        ll5 ll5Var2;
        int i4;
        boolean z5;
        int i5;
        int i6;
        final boolean z6;
        final ll5 ll5Var3;
        final boolean z7;
        zb7 zb7VarU;
        ll5 ll5VarH0;
        boolean z8;
        boolean z9;
        list.getClass();
        h13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1015564529);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? b33Var.g(obj) : b33Var.i(obj) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? b33Var.g(list) : b33Var.i(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var.i(x13Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= b33Var.i(h13Var) ? 2048 : 1024;
        }
        int i7 = i2 & 16;
        if (i7 != 0) {
            i3 |= 24576;
        } else {
            if ((i & 24576) == 0) {
                ll5Var2 = ll5Var;
                i3 |= b33Var.g(ll5Var2) ? 16384 : 8192;
            }
            if ((196608 & i) == 0) {
                i3 |= b33Var.h(z) ? 131072 : 65536;
            }
            i4 = i2 & 64;
            if (i4 == 0) {
                i3 |= 1572864;
            } else {
                if ((1572864 & i) == 0) {
                    z5 = z2;
                    i3 |= b33Var.h(z5) ? 1048576 : 524288;
                }
                int i8 = 12582912 | i3;
                i5 = i2 & 256;
                if (i5 == 0) {
                    if ((100663296 & i) == 0) {
                        i8 |= b33Var.h(z4) ? 67108864 : 33554432;
                    }
                    int i9 = i8;
                    if ((i & 805306368) != 0) {
                        i6 = i9 | (b33Var.i(f13Var) ? 536870912 : 268435456);
                    } else {
                        i6 = i9;
                    }
                    if (b33Var.S(i6 & 1, (i6 & 306783379) == 306783378)) {
                        b33Var.V();
                        z6 = z3;
                        ll5Var3 = ll5Var2;
                        z7 = z5;
                    } else {
                        il5 il5Var = il5.b;
                        if (i7 != 0) {
                            ll5Var2 = il5Var;
                        }
                        boolean z10 = i4 != 0 ? true : z5;
                        boolean z11 = i5 != 0 ? false : z4;
                        k76 k76Var = (k76) b33Var.k(i89.a);
                        Object objP = b33Var.P();
                        zh0 zh0Var = kf1.a;
                        if (objP == zh0Var) {
                            objP = n62.N(Boolean.FALSE);
                            b33Var.k0(objP);
                        }
                        final zq5 zq5Var = (zq5) objP;
                        ll5 ll5VarH02 = rr5.h0(ll5Var2, 0.0f, 8.0f, 1);
                        nb0 nb0Var = t.j0;
                        b85 b85VarC = de0.c(nb0Var, false);
                        boolean z12 = z10;
                        ll5 ll5Var4 = ll5Var2;
                        int iHashCode = Long.hashCode(b33Var.U);
                        sb6 sb6VarM = b33Var.m();
                        ll5 ll5VarB = bi1.B(b33Var, ll5VarH02);
                        ff1.l.getClass();
                        b33Var.e0();
                        boolean z13 = b33Var.T;
                        do3 do3Var = p74.W0;
                        if (z13) {
                            b33Var.l(do3Var);
                        } else {
                            b33Var.n0();
                        }
                        z4 = z11;
                        ne1 ne1Var = t.O0;
                        nl8.B(b33Var, ne1Var, b85VarC);
                        ne1 ne1Var2 = t.N0;
                        nl8.B(b33Var, ne1Var2, sb6VarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        ne1 ne1Var3 = t.P0;
                        nl8.B(b33Var, ne1Var3, numValueOf);
                        nl8.y(b33Var);
                        ne1 ne1Var4 = t.M0;
                        nl8.B(b33Var, ne1Var4, ll5VarB);
                        ll5 ll5VarH = l68.h(z4 ? l68.f(il5Var, 1.0f) : il5Var, 32.0f);
                        if (((ez4) b33Var.k(i89.c)).a) {
                            b33Var.b0(-1339139547);
                            ll5VarH0 = rr5.h0(t32.o(il5Var, a, b33Var, 2), 8.0f, 0.0f, 2);
                            b33Var.q(false);
                        } else {
                            b33Var.b0(-1339138541);
                            b33Var.q(false);
                            ll5VarH0 = il5Var;
                        }
                        ll5 ll5VarC = ll5VarH.c(ll5VarH0);
                        mb0 mb0Var = t.t0;
                        us usVar = rw.c;
                        el7 el7VarA = cl7.a(usVar, mb0Var, b33Var, 48);
                        int iHashCode2 = Long.hashCode(b33Var.U);
                        sb6 sb6VarM2 = b33Var.m();
                        ll5 ll5VarB2 = bi1.B(b33Var, ll5VarC);
                        b33Var.e0();
                        if (b33Var.T) {
                            b33Var.l(do3Var);
                        } else {
                            b33Var.n0();
                        }
                        nl8.B(b33Var, ne1Var, el7VarA);
                        nl8.B(b33Var, ne1Var2, sb6VarM2);
                        fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
                        nl8.B(b33Var, ne1Var4, ll5VarB2);
                        b85 b85VarC2 = de0.c(nb0Var, false);
                        int iHashCode3 = Long.hashCode(b33Var.U);
                        sb6 sb6VarM3 = b33Var.m();
                        ll5 ll5VarB3 = bi1.B(b33Var, il5Var);
                        b33Var.e0();
                        if (b33Var.T) {
                            b33Var.l(do3Var);
                        } else {
                            b33Var.n0();
                        }
                        nl8.B(b33Var, ne1Var, b85VarC2);
                        nl8.B(b33Var, ne1Var2, sb6VarM3);
                        fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
                        nl8.B(b33Var, ne1Var4, ll5VarB3);
                        Object objP2 = b33Var.P();
                        if (objP2 == zh0Var) {
                            objP2 = fo0.h(b33Var);
                        }
                        aq5 aq5Var = (aq5) objP2;
                        xi7 xi7VarA = li7.a(false, 0.0f, k76Var.e, null, 250);
                        Object objP3 = b33Var.P();
                        if (objP3 == zh0Var) {
                            objP3 = new y68(zq5Var, (byte) 8);
                            b33Var.k0(objP3);
                        }
                        ll5 ll5VarG0 = rr5.g0(eh9.Y(il5Var, aq5Var, xi7VarA, false, null, null, (f13) objP3, 28), 4.0f, 8.0f);
                        el7 el7VarA2 = cl7.a(usVar, mb0Var, b33Var, 48);
                        int iHashCode4 = Long.hashCode(b33Var.U);
                        sb6 sb6VarM4 = b33Var.m();
                        ll5 ll5VarB4 = bi1.B(b33Var, ll5VarG0);
                        b33Var.e0();
                        if (b33Var.T) {
                            b33Var.l(do3Var);
                        } else {
                            b33Var.n0();
                        }
                        nl8.B(b33Var, ne1Var, el7VarA2);
                        nl8.B(b33Var, ne1Var2, sb6VarM4);
                        fo0.t(iHashCode4, b33Var, ne1Var3, b33Var);
                        nl8.B(b33Var, ne1Var4, ll5VarB4);
                        z69.b((String) x13Var.d(obj, b33Var, Integer.valueOf((i6 & 14) | ((i6 >> 3) & 112))), null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var.k(i89.b)).l, b33Var, 0, 24576, 114682);
                        fi3.a(wl1.f(tq1.d, "chevron_down"), null, l68.m(rr5.j0(il5Var, 2.0f, 0.0f, 0.0f, 0.0f, 14), 18.0f), k76Var.f, b33Var, 432, 0);
                        b33Var.q(true);
                        boolean zBooleanValue = ((Boolean) zq5Var.getValue()).booleanValue();
                        Object objP4 = b33Var.P();
                        if (objP4 == zh0Var) {
                            objP4 = new y68(zq5Var, (byte) 9);
                            b33Var.k0(objP4);
                        }
                        final int i10 = i6;
                        ce1 ce1VarY = rw.Y(1393594549, new x13() { // from class: se8
                            @Override // defpackage.x13
                            public final Object d(Object obj2, Object obj3, Object obj4) {
                                lf1 lf1Var2 = (lf1) obj3;
                                int iIntValue = ((Integer) obj4).intValue();
                                ((la1) obj2).getClass();
                                b33 b33Var2 = (b33) lf1Var2;
                                if (b33Var2.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    for (Object obj5 : list) {
                                        String str = (String) x13Var.d(obj5, b33Var2, Integer.valueOf(i10 & 8));
                                        h13 h13Var2 = h13Var;
                                        boolean zG = b33Var2.g(h13Var2) | b33Var2.i(obj5);
                                        Object objP5 = b33Var2.P();
                                        if (zG || objP5 == kf1.a) {
                                            objP5 = new zu3(h13Var2, obj5, zq5Var, (byte) 1);
                                            b33Var2.k0(objP5);
                                        }
                                        gf8.G(str, (f13) objP5, Boolean.valueOf(tt3.o0(obj5, obj)), false, b33Var2, 0, 24);
                                    }
                                } else {
                                    b33Var2.V();
                                }
                                return dj9.a;
                            }
                        }, b33Var);
                        b33Var = b33Var;
                        E(zBooleanValue, (f13) objP4, null, ce1VarY, b33Var, 3120);
                        b33Var.q(true);
                        if (z12) {
                            b33Var.b0(-1021384779);
                            ll5 ll5VarM = l68.m(il5Var, 32.0f);
                            Object objP5 = b33Var.P();
                            if (objP5 == zh0Var) {
                                objP5 = fo0.h(b33Var);
                            }
                            z9 = true;
                            ll5 ll5VarK0 = mj7.k0(rr5.f0(eh9.Y(ll5VarM, (aq5) objP5, li7.a(false, 0.0f, k76Var.e, null, 250), true, null, null, f13Var, 24), 8.0f), 1.0f);
                            b85 b85VarC3 = de0.c(t.n0, false);
                            int iHashCode5 = Long.hashCode(b33Var.U);
                            sb6 sb6VarM5 = b33Var.m();
                            ll5 ll5VarB5 = bi1.B(b33Var, ll5VarK0);
                            b33Var.e0();
                            if (b33Var.T) {
                                b33Var.l(do3Var);
                            } else {
                                b33Var.n0();
                            }
                            nl8.B(b33Var, ne1Var, b85VarC3);
                            nl8.B(b33Var, ne1Var2, sb6VarM5);
                            fo0.t(iHashCode5, b33Var, ne1Var3, b33Var);
                            nl8.B(b33Var, ne1Var4, ll5VarB5);
                            z8 = true;
                            fi3.a(z ? o32.I() : o32.J(), un9.i(z ? R.string.spec_sort_desc : R.string.spec_sort_asc, b33Var), l68.m(il5Var, 16.0f), k76Var.e, b33Var, 384, 0);
                            b33Var.q(true);
                            b33Var.q(false);
                        } else {
                            z8 = true;
                            z9 = true;
                            b33Var.b0(-1020610213);
                            b33Var.q(false);
                        }
                        b33Var.q(z8);
                        b33Var.q(z8);
                        ll5Var3 = ll5Var4;
                        z6 = z9;
                        z7 = z12;
                    }
                    final boolean z14 = z4;
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                        zb7VarU.d = new v13() { // from class: te8
                            @Override // defpackage.v13
                            public final Object l(Object obj2, Object obj3) {
                                ((Integer) obj3).getClass();
                                gf8.A(obj, list, x13Var, h13Var, ll5Var3, z, z7, z6, z14, f13Var, (lf1) obj2, o42.t0(i | 1), i2);
                                return dj9.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i8 = 113246208 | i3;
                int i92 = i8;
                if ((i & 805306368) != 0) {
                }
                if (b33Var.S(i6 & 1, (i6 & 306783379) == 306783378)) {
                }
                final boolean z142 = z4;
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            z5 = z2;
            int i82 = 12582912 | i3;
            i5 = i2 & 256;
            if (i5 == 0) {
            }
            int i922 = i82;
            if ((i & 805306368) != 0) {
            }
            if (b33Var.S(i6 & 1, (i6 & 306783379) == 306783378)) {
            }
            final boolean z1422 = z4;
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        ll5Var2 = ll5Var;
        if ((196608 & i) == 0) {
        }
        i4 = i2 & 64;
        if (i4 == 0) {
        }
        z5 = z2;
        int i822 = 12582912 | i3;
        i5 = i2 & 256;
        if (i5 == 0) {
        }
        int i9222 = i822;
        if ((i & 805306368) != 0) {
        }
        if (b33Var.S(i6 & 1, (i6 & 306783379) == 306783378)) {
        }
        final boolean z14222 = z4;
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void B(String str, boolean z, ll5 ll5Var, f13 f13Var, lf1 lf1Var, int i) {
        f13 f13Var2;
        ll5 ll5Var2;
        str.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1874106611);
        int i2 = (b33Var.g(str) ? 4 : 2) | i | (b33Var.h(z) ? 32 : 16) | 384;
        if ((i & 3072) == 0) {
            f13Var2 = f13Var;
            i2 |= b33Var.i(f13Var2) ? 2048 : 1024;
        } else {
            f13Var2 = f13Var;
        }
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            long j = z ? k76Var.n ? k76Var.k : k76Var.b : k76Var.c;
            iq1 iq1Var = im5.a;
            int i3 = i2;
            vm vmVarA = w58.a(j, rw.h0(200, 0, iq1Var, 2), "chipFill", b33Var, 384, 8);
            vm vmVarA2 = w58.a(z ? k76Var.e : k76Var.f, rw.h0(200, 0, iq1Var, 2), "chipInk", b33Var, 384, 8);
            vm vmVarA3 = wm.a((!z || k76Var.n) ? 0.0f : 2.0f, rw.h0(200, 0, iq1Var, 2), "chipLift", b33Var, 384, 8);
            il5 il5Var = il5.b;
            ll5 ll5VarY = eh9.Y(t32.Q(l68.h(il5Var, 48.0f), aq5Var, 0.95f, b33Var, 432), aq5Var, null, false, null, null, f13Var2, 28);
            nb0 nb0Var = t.n0;
            b85 b85VarC = de0.c(nb0Var, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarY);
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
            nl8.B(b33Var, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            ll5 ll5VarH = l68.h(il5Var, 32.0f);
            float f = ((d72) vmVarA3.getValue()).X;
            long jC = p81.c(-72057594037927936L, 0.08f);
            long jC2 = p81.c(-72057594037927936L, 0.12f);
            fk7 fk7Var = a;
            ll5 ll5VarH0 = rr5.h0(bp3.a(bi1.h(rr5.B(t32.M(ll5VarH, f, fk7Var, false, jC, jC2), fk7Var), ((p81) vmVarA.getValue()).a, oz.z), aq5Var, li7.a(false, 0.0f, k76Var.e, null, 251)), 16.0f, 0.0f, 2);
            b85 b85VarC2 = de0.c(nb0Var, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC2);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            z69.b(str, null, ((p81) vmVarA2.getValue()).a, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var.k(i89.b)).l, b33Var, i3 & 14, 24576, 114682);
            b33Var = b33Var;
            b33Var.q(true);
            b33Var.q(true);
            ll5Var2 = il5Var;
        } else {
            b33Var.V();
            ll5Var2 = ll5Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new x68(str, z, ll5Var2, f13Var, i, (byte) 1);
        }
    }

    public static final void C(ll5 ll5Var, ce1 ce1Var, lf1 lf1Var, int i, int i2) {
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(562413758);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = i | (b33Var.g(ll5Var) ? 4 : 2);
        } else {
            i3 = i;
        }
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                ll5Var = il5.b;
            }
            ll5 ll5VarJ0 = rr5.j0(st3.G(l68.f(ll5Var, 1.0f), st3.E(b33Var), true, false), 12.0f, 0.0f, 8.0f, 0.0f, 10);
            el7 el7VarA = cl7.a(new ys(8.0f, true, new qi0((byte) 6)), t.t0, b33Var, 54);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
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
            nl8.B(b33Var, t.M0, ll5VarB);
            ce1Var.d(gl7.a, b33Var, 54);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        ll5 ll5Var2 = ll5Var;
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new iv3(ll5Var2, ce1Var, i, i2, (byte) 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void D(String str, ll5 ll5Var, float f, p08 p08Var, lf1 lf1Var, int i, int i2) {
        int i3;
        float f2;
        p08 p08VarB;
        float f3;
        zb7 zb7VarU;
        ll5Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(648831673);
        if ((i & 6) == 0) {
            i3 = (b33Var.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                f2 = f;
                i3 |= b33Var.d(f2) ? 256 : 128;
            }
            if ((i & 3072) != 0) {
                if ((i2 & 8) == 0) {
                    p08VarB = p08Var;
                    int i5 = b33Var.g(p08VarB) ? 2048 : 1024;
                    i3 |= i5;
                } else {
                    p08VarB = p08Var;
                }
                i3 |= i5;
            } else {
                p08VarB = p08Var;
            }
            if (b33Var.S(i3 & 1, (i3 & 1171) == 1170)) {
                b33Var.V();
                f3 = f2;
            } else {
                b33Var.X();
                if ((i & 1) == 0 || b33Var.B()) {
                    f3 = i4 != 0 ? 8.0f : f2;
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        p08VarB = hk7.b(f3);
                    }
                } else {
                    b33Var.V();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    f3 = f2;
                }
                b33Var.r();
                boolean zBooleanValue = ((Boolean) y76.D((Context) b33Var.k(ch.b)).e.T0(cz4.s)).booleanValue();
                ll5 ll5VarB = rr5.B(ll5Var, p08VarB);
                b85 b85VarC = de0.c(t.j0, false);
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
                nl8.B(b33Var, t.O0, b85VarC);
                nl8.B(b33Var, t.N0, sb6VarM);
                nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                nl8.y(b33Var);
                nl8.B(b33Var, t.M0, ll5VarB2);
                if (str != null) {
                    b33Var.b0(1028788757);
                    k02.a(str, l68.c, zBooleanValue ? kj1.a : kj1.b, b33Var, (i3 & 14) | 432);
                } else {
                    b33Var.b0(1028905999);
                }
                b33Var.q(false);
                b33Var.q(true);
            }
            p08 p08Var2 = p08VarB;
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new df8(str, ll5Var, f3, p08Var2, i, i2, (byte) 0);
                return;
            }
            return;
        }
        i3 |= 384;
        f2 = f;
        if ((i & 3072) != 0) {
        }
        if (b33Var.S(i3 & 1, (i3 & 1171) == 1170)) {
        }
        p08 p08Var22 = p08VarB;
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void E(boolean z, f13 f13Var, ll5 ll5Var, ce1 ce1Var, lf1 lf1Var, int i) {
        f13 f13Var2;
        ce1 ce1Var2;
        boolean z2;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1474937183);
        int i2 = (b33Var.h(z) ? 4 : 2) | i;
        if (b33Var.S(i2 & 1, (i2 & 1043) != 1042)) {
            f13Var2 = f13Var;
            qv3.e(z, f13Var2, 0.0f, ce1Var, b33Var, i2 & 7294);
            z2 = z;
            ce1Var2 = ce1Var;
            ll5Var = il5.b;
        } else {
            f13Var2 = f13Var;
            ce1Var2 = ce1Var;
            z2 = z;
            b33Var.V();
        }
        ll5 ll5Var2 = ll5Var;
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new zo1(z2, f13Var2, ll5Var2, ce1Var2, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void F(final String str, final String str2, ll5 ll5Var, d72 d72Var, float f, float f2, x13 x13Var, final ce1 ce1Var, f13 f13Var, final f13 f13Var2, lf1 lf1Var, final int i, final int i2) {
        int i3;
        ll5 ll5Var2;
        int i4;
        d72 d72Var2;
        int i5;
        float f3;
        int i6;
        x13 x13Var2;
        int i7;
        int i8;
        final float f4;
        final d72 d72Var3;
        b33 b33Var;
        final f13 f13Var3;
        final x13 x13Var3;
        final ll5 ll5Var3;
        final float f5;
        zb7 zb7VarU;
        ll5 ll5Var4;
        ll5 ll5VarX;
        str.getClass();
        f13Var2.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1702916809);
        if ((i & 6) == 0) {
            i3 = (b33Var2.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var2.g(str2) ? 32 : 16;
        }
        int i9 = i2 & 4;
        if (i9 != 0) {
            i3 |= 384;
        } else {
            if ((i & 384) == 0) {
                ll5Var2 = ll5Var;
                i3 |= b33Var2.g(ll5Var2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    d72Var2 = d72Var;
                    i3 |= b33Var2.g(d72Var2) ? 2048 : 1024;
                }
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else {
                    if ((i & 24576) == 0) {
                        f3 = f;
                        i3 |= b33Var2.d(f3) ? 16384 : 8192;
                    }
                    int i10 = 196608 | i3;
                    i6 = i2 & 64;
                    if (i6 != 0) {
                        if ((1572864 & i) == 0) {
                            x13 x13Var4 = x13Var;
                            i10 |= b33Var2.i(x13Var4) ? 1048576 : 524288;
                            x13Var2 = x13Var4;
                        }
                        if ((12582912 & i) == 0) {
                            i10 |= b33Var2.i(ce1Var) ? 8388608 : 4194304;
                        }
                        i7 = i2 & 256;
                        if (i7 != 0) {
                            i10 |= 100663296;
                        } else if ((i & 100663296) == 0) {
                            i10 |= b33Var2.i(f13Var) ? 67108864 : 33554432;
                        }
                        if ((i & 805306368) == 0) {
                            i10 |= b33Var2.i(f13Var2) ? 536870912 : 268435456;
                        }
                        i8 = i10;
                        if (b33Var2.S(i8 & 1, (i8 & 306783379) != 306783378)) {
                            il5 il5Var = il5.b;
                            if (i9 != 0) {
                                ll5Var2 = il5Var;
                            }
                            if (i4 != 0) {
                                d72Var2 = null;
                            }
                            if (i5 != 0) {
                                f3 = 1.0f;
                            }
                            if (i6 != 0) {
                                x13Var2 = oz.p;
                            }
                            f13 f13Var4 = i7 != 0 ? null : f13Var;
                            k76 k76Var = (k76) b33Var2.k(i89.a);
                            Object objP = b33Var2.P();
                            if (objP == kf1.a) {
                                objP = fo0.h(b33Var2);
                            }
                            int i11 = i8 >> 9;
                            f13 f13Var5 = f13Var4;
                            ll5 ll5VarG0 = rr5.g0(t32.P(ll5Var2.c(d72Var2 != null ? l68.o(il5Var, (d72Var2.X * f3) + 0.0f + 24.0f + 0.0f) : l68.f(il5Var, 1.0f)), (aq5) objP, Float.valueOf(0.97f), false, f13Var4, f13Var2, b33Var2, (i11 & 458752) | 432 | (i11 & 3670016), 12), 12.0f, 8.0f);
                            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
                            int iHashCode = Long.hashCode(b33Var2.U);
                            sb6 sb6VarM = b33Var2.m();
                            ll5 ll5VarB = bi1.B(b33Var2, ll5VarG0);
                            ff1.l.getClass();
                            b33Var2.e0();
                            boolean z = b33Var2.T;
                            do3 do3Var = p74.W0;
                            if (z) {
                                b33Var2.l(do3Var);
                            } else {
                                b33Var2.n0();
                            }
                            ne1 ne1Var = t.O0;
                            nl8.B(b33Var2, ne1Var, ka1VarA);
                            ne1 ne1Var2 = t.N0;
                            nl8.B(b33Var2, ne1Var2, sb6VarM);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            ne1 ne1Var3 = t.P0;
                            nl8.B(b33Var2, ne1Var3, numValueOf);
                            nl8.y(b33Var2);
                            ne1 ne1Var4 = t.M0;
                            nl8.B(b33Var2, ne1Var4, ll5VarB);
                            if (d72Var2 != null) {
                                float f6 = d72Var2.X;
                                ll5Var4 = ll5Var2;
                                ll5VarX = l68.n(il5Var, (f6 * f3) + 0.0f, f6);
                            } else {
                                ll5Var4 = ll5Var2;
                                ll5VarX = oz.X(l68.f(il5Var, 1.0f), f3, false);
                            }
                            ll5 ll5VarB2 = rr5.B(ll5VarX, hk7.b(12.0f));
                            int i12 = (i8 >> 12) & 7168;
                            d72 d72Var4 = d72Var2;
                            b85 b85VarC = de0.c(t.j0, false);
                            float f7 = f3;
                            int iHashCode2 = Long.hashCode(b33Var2.U);
                            sb6 sb6VarM2 = b33Var2.m();
                            ll5 ll5VarB3 = bi1.B(b33Var2, ll5VarB2);
                            b33Var2.e0();
                            if (b33Var2.T) {
                                b33Var2.l(do3Var);
                            } else {
                                b33Var2.n0();
                            }
                            nl8.B(b33Var2, ne1Var, b85VarC);
                            nl8.B(b33Var2, ne1Var2, sb6VarM2);
                            fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
                            nl8.B(b33Var2, ne1Var4, ll5VarB3);
                            ce1Var.d(pe0.a, b33Var2, Integer.valueOf(((i12 >> 6) & 112) | 6));
                            b33Var2.q(true);
                            d6.j(b33Var2, l68.h(il5Var, 8.0f));
                            rb2 rb2Var = i89.b;
                            z69.b(str, null, k76Var.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var2.k(rb2Var)).c, b33Var2, i8 & 14, 24960, 110586);
                            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var2, 48);
                            int iHashCode3 = Long.hashCode(b33Var2.U);
                            sb6 sb6VarM3 = b33Var2.m();
                            ll5 ll5VarB4 = bi1.B(b33Var2, il5Var);
                            b33Var2.e0();
                            if (b33Var2.T) {
                                b33Var2.l(do3Var);
                            } else {
                                b33Var2.n0();
                            }
                            nl8.B(b33Var2, ne1Var, el7VarA);
                            nl8.B(b33Var2, ne1Var2, sb6VarM3);
                            fo0.t(iHashCode3, b33Var2, ne1Var3, b33Var2);
                            nl8.B(b33Var2, ne1Var4, ll5VarB4);
                            x13Var2.d(gl7.a, b33Var2, Integer.valueOf(6 | ((i8 >> 15) & 112)));
                            b33Var = b33Var2;
                            z69.b(str2 == null ? "" : str2, null, k76Var.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var2.k(rb2Var)).j, b33Var, 0, 24960, 110586);
                            b33Var.q(true);
                            b33Var.q(true);
                            d72Var3 = d72Var4;
                            f5 = f7;
                            x13Var3 = x13Var2;
                            f13Var3 = f13Var5;
                            f4 = 12.0f;
                            ll5Var3 = ll5Var4;
                        } else {
                            b33Var2.V();
                            f4 = f2;
                            d72Var3 = d72Var2;
                            b33Var = b33Var2;
                            f13Var3 = f13Var;
                            x13Var3 = x13Var2;
                            ll5Var3 = ll5Var2;
                            f5 = f3;
                        }
                        zb7VarU = b33Var.u();
                        if (zb7VarU != null) {
                            zb7VarU.d = new v13() { // from class: ze8
                                @Override // defpackage.v13
                                public final Object l(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    gf8.F(str, str2, ll5Var3, d72Var3, f5, f4, x13Var3, ce1Var, f13Var3, f13Var2, (lf1) obj, o42.t0(i | 1), i2);
                                    return dj9.a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    i10 = 1769472 | i3;
                    x13Var2 = x13Var;
                    if ((12582912 & i) == 0) {
                    }
                    i7 = i2 & 256;
                    if (i7 != 0) {
                    }
                    if ((i & 805306368) == 0) {
                    }
                    i8 = i10;
                    if (b33Var2.S(i8 & 1, (i8 & 306783379) != 306783378)) {
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU != null) {
                    }
                }
                f3 = f;
                int i102 = 196608 | i3;
                i6 = i2 & 64;
                if (i6 != 0) {
                }
                x13Var2 = x13Var;
                if ((12582912 & i) == 0) {
                }
                i7 = i2 & 256;
                if (i7 != 0) {
                }
                if ((i & 805306368) == 0) {
                }
                i8 = i102;
                if (b33Var2.S(i8 & 1, (i8 & 306783379) != 306783378)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                }
            }
            d72Var2 = d72Var;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            f3 = f;
            int i1022 = 196608 | i3;
            i6 = i2 & 64;
            if (i6 != 0) {
            }
            x13Var2 = x13Var;
            if ((12582912 & i) == 0) {
            }
            i7 = i2 & 256;
            if (i7 != 0) {
            }
            if ((i & 805306368) == 0) {
            }
            i8 = i1022;
            if (b33Var2.S(i8 & 1, (i8 & 306783379) != 306783378)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        ll5Var2 = ll5Var;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        d72Var2 = d72Var;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        f3 = f;
        int i10222 = 196608 | i3;
        i6 = i2 & 64;
        if (i6 != 0) {
        }
        x13Var2 = x13Var;
        if ((12582912 & i) == 0) {
        }
        i7 = i2 & 256;
        if (i7 != 0) {
        }
        if ((i & 805306368) == 0) {
        }
        i8 = i10222;
        if (b33Var2.S(i8 & 1, (i8 & 306783379) != 306783378)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    public static final void G(String str, f13 f13Var, Boolean bool, boolean z, lf1 lf1Var, int i, int i2) {
        Boolean bool2;
        int i3;
        boolean z2;
        str.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(734949656);
        int i4 = i | (b33Var.g(str) ? 4 : 2) | (b33Var.i(f13Var) ? 32 : 16);
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
            bool2 = bool;
        } else {
            bool2 = bool;
            i3 = i4 | (b33Var.g(bool2) ? 256 : 128);
        }
        int i6 = i3 | 27648;
        if (b33Var.S(i6 & 1, (i6 & 9363) != 9362)) {
            if (i5 != 0) {
                bool2 = null;
            }
            qv3.a(str, f13Var, null, null, bool2, false, false, true, 0L, null, null, null, b33Var, ((i6 << 6) & 57344) | (i6 & 126) | 384 | 12582912, 0, 3944);
            z2 = true;
        } else {
            b33Var.V();
            z2 = z;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t01(str, f13Var, bool2, z2, i, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:245:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void H(final String str, final String str2, ll5 ll5Var, ll7 ll7Var, boolean z, String str3, String str4, cp cpVar, x13 x13Var, final x13 x13Var2, v13 v13Var, f13 f13Var, final f13 f13Var2, lf1 lf1Var, final int i, final int i2, final int i3) {
        int i4;
        ll5 ll5Var2;
        int i5;
        int i6;
        boolean z2;
        int i7;
        String str5;
        int i8;
        String str6;
        int i9;
        cp cpVar2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        final cp cpVar3;
        final boolean z3;
        final ll7 ll7Var2;
        final f13 f13Var3;
        final String str7;
        final String str8;
        final ll5 ll5Var3;
        final x13 x13Var3;
        final v13 v13Var2;
        zb7 zb7VarU;
        b33 b33Var;
        long j;
        ll7 ll7Var3;
        String str9;
        v13 v13Var3;
        int i17;
        boolean z4;
        boolean z5;
        cp cpVar4;
        String str10;
        boolean z6;
        v13 v13Var4;
        boolean z7;
        b33 b33Var2;
        long j2;
        str.getClass();
        f13Var2.getClass();
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(-2049760695);
        if ((i & 6) == 0) {
            i4 = (b33Var3.g(str) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= b33Var3.g(str2) ? 32 : 16;
        }
        int i18 = i3 & 4;
        if (i18 != 0) {
            i4 |= 384;
        } else {
            if ((i & 384) == 0) {
                ll5Var2 = ll5Var;
                i4 |= b33Var3.g(ll5Var2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 == 0) {
                i4 |= 3072;
            } else if ((i & 3072) == 0) {
                i4 |= b33Var3.e(ll7Var == null ? -1 : ll7Var.ordinal()) ? 2048 : 1024;
            }
            i6 = i3 & 16;
            if (i6 == 0) {
                i4 |= 24576;
            } else {
                if ((i & 24576) == 0) {
                    z2 = z;
                    i4 |= b33Var3.h(z2) ? 16384 : 8192;
                }
                i7 = i3 & 32;
                if (i7 != 0) {
                    i4 |= 196608;
                    str5 = str3;
                } else {
                    str5 = str3;
                    if ((i & 196608) == 0) {
                        i4 |= b33Var3.g(str5) ? 131072 : 65536;
                    }
                }
                i8 = i3 & 64;
                if (i8 != 0) {
                    i4 |= 1572864;
                    str6 = str4;
                } else {
                    str6 = str4;
                    if ((i & 1572864) == 0) {
                        i4 |= b33Var3.g(str6) ? 1048576 : 524288;
                    }
                }
                i9 = i3 & 128;
                if (i9 != 0) {
                    i4 |= 12582912;
                    cpVar2 = cpVar;
                } else {
                    cpVar2 = cpVar;
                    if ((i & 12582912) == 0) {
                        i4 |= b33Var3.g(cpVar2) ? 8388608 : 4194304;
                    }
                }
                i10 = i3 & 256;
                if (i10 == 0) {
                    if ((i & 100663296) == 0) {
                        i11 = i10;
                        i4 |= b33Var3.i(x13Var) ? 67108864 : 33554432;
                    }
                    if ((i & 805306368) == 0) {
                        i4 |= b33Var3.i(x13Var2) ? 536870912 : 268435456;
                    }
                    i12 = i3 & 1024;
                    if (i12 == 0) {
                        i14 = i2 | 6;
                        i13 = i12;
                    } else if ((i2 & 6) == 0) {
                        i13 = i12;
                        i14 = i2 | (b33Var3.i(v13Var) ? 4 : 2);
                    } else {
                        i13 = i12;
                        i14 = i2;
                    }
                    i15 = i3 & 2048;
                    if (i15 == 0) {
                        i14 |= 48;
                    } else if ((i2 & 48) == 0) {
                        i14 |= b33Var3.i(f13Var) ? 32 : 16;
                    }
                    if ((i2 & 384) == 0) {
                        i14 |= b33Var3.i(f13Var2) ? 256 : 128;
                    }
                    i16 = i14;
                    if (b33Var3.S(i4 & 1, (i4 & 306783379) == 306783378 || (i16 & 147) != 146)) {
                        b33Var3.V();
                        boolean z8 = z2;
                        cpVar3 = cpVar2;
                        z3 = z8;
                        ll7Var2 = ll7Var;
                        f13Var3 = f13Var;
                        str7 = str5;
                        str8 = str6;
                        ll5Var3 = ll5Var2;
                        x13Var3 = x13Var;
                        v13Var2 = v13Var;
                    } else {
                        il5 il5Var = il5.b;
                        if (i18 != 0) {
                            ll5Var2 = il5Var;
                        }
                        ll7 ll7Var4 = i5 != 0 ? ll7.X : ll7Var;
                        boolean z9 = i6 != 0 ? true : z2;
                        if (i7 != 0) {
                            str5 = null;
                        }
                        if (i8 != 0) {
                            str6 = null;
                        }
                        if (i9 != 0) {
                            cpVar2 = null;
                        }
                        x13 x13Var4 = i11 != 0 ? oz.o : x13Var;
                        v13 v13Var5 = i13 != 0 ? null : v13Var;
                        f13 f13Var4 = i15 != 0 ? null : f13Var;
                        k76 k76Var = (k76) b33Var3.k(i89.a);
                        Object objP = b33Var3.P();
                        if (objP == kf1.a) {
                            objP = fo0.h(b33Var3);
                        }
                        aq5 aq5Var = (aq5) objP;
                        int iOrdinal = ll7Var4.ordinal();
                        if (iOrdinal == 0) {
                            b33Var = b33Var3;
                            j = 0;
                        } else if (iOrdinal == 1) {
                            b33Var = b33Var3;
                            j = k76Var.c;
                        } else if (iOrdinal != 2) {
                            k91.d();
                            return;
                        } else {
                            b33Var = b33Var3;
                            j = k76Var.k;
                        }
                        cp cpVar5 = cpVar2;
                        int i19 = i16 << 12;
                        ll5 ll5VarP = t32.P(bi1.h(l68.h(l68.f(ll5Var2, 1.0f), 64.0f), j, oz.z), aq5Var, Float.valueOf(0.985f), z9, f13Var4, f13Var2, b33Var, ((i4 >> 3) & 7168) | 432 | (458752 & i19) | (i19 & 3670016), 8);
                        boolean z10 = z9;
                        f13 f13Var5 = f13Var4;
                        b33Var3 = b33Var;
                        int i20 = i4;
                        ll5 ll5VarH0 = rr5.h0(ll5VarP, 14.0f, 0.0f, 2);
                        mb0 mb0Var = t.t0;
                        us usVar = rw.c;
                        String str11 = str5;
                        el7 el7VarA = cl7.a(usVar, mb0Var, b33Var3, 48);
                        int iHashCode = Long.hashCode(b33Var3.U);
                        sb6 sb6VarM = b33Var3.m();
                        ll5 ll5VarB = bi1.B(b33Var3, ll5VarH0);
                        ff1.l.getClass();
                        b33Var3.e0();
                        boolean z11 = b33Var3.T;
                        do3 do3Var = p74.W0;
                        if (z11) {
                            b33Var3.l(do3Var);
                        } else {
                            b33Var3.n0();
                        }
                        String str12 = str6;
                        ne1 ne1Var = t.O0;
                        nl8.B(b33Var3, ne1Var, el7VarA);
                        ne1 ne1Var2 = t.N0;
                        nl8.B(b33Var3, ne1Var2, sb6VarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        ll5 ll5Var4 = ll5Var2;
                        ne1 ne1Var3 = t.P0;
                        nl8.B(b33Var3, ne1Var3, numValueOf);
                        nl8.y(b33Var3);
                        ne1 ne1Var4 = t.M0;
                        nl8.B(b33Var3, ne1Var4, ll5VarB);
                        if (str11 != null) {
                            b33Var3.b0(-610774230);
                            b89 b89Var = ((dh9) b33Var3.k(i89.b)).f;
                            if (ll7Var4 == ll7.Y) {
                                b33Var2 = b33Var3;
                                j2 = k76Var.e;
                            } else {
                                b33Var2 = b33Var3;
                                j2 = k76Var.f;
                            }
                            b33 b33Var4 = b33Var2;
                            z69.b(str11, l68.o(il5Var, 22.0f), j2, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89Var, b33Var4, ((i20 >> 15) & 14) | 48, 24576, 114680);
                            str9 = str11;
                            b33Var3 = b33Var4;
                            b33Var3.q(false);
                            ll7Var3 = ll7Var4;
                        } else {
                            ll7Var3 = ll7Var4;
                            str9 = str11;
                            b33Var3.b0(-610538475);
                            b33Var3.q(false);
                        }
                        if (x13Var2 != null) {
                            i17 = 6;
                            b33Var3.b0(-1543714388);
                            ll5 ll5VarM = l68.m(rr5.f0(il5Var, 6.0f), 48.0f);
                            int i21 = ((i20 >> 18) & 7168) | 54;
                            b85 b85VarC = de0.c(t.n0, false);
                            int iHashCode2 = Long.hashCode(b33Var3.U);
                            sb6 sb6VarM2 = b33Var3.m();
                            ll5 ll5VarB2 = bi1.B(b33Var3, ll5VarM);
                            b33Var3.e0();
                            v13Var3 = v13Var5;
                            if (b33Var3.T) {
                                b33Var3.l(do3Var);
                            } else {
                                b33Var3.n0();
                            }
                            nl8.B(b33Var3, ne1Var, b85VarC);
                            nl8.B(b33Var3, ne1Var2, sb6VarM2);
                            fo0.t(iHashCode2, b33Var3, ne1Var3, b33Var3);
                            nl8.B(b33Var3, ne1Var4, ll5VarB2);
                            x13Var2.d(pe0.a, b33Var3, Integer.valueOf(((i21 >> 6) & 112) | 6));
                            z4 = true;
                            b33Var3.q(true);
                            z5 = false;
                        } else {
                            v13Var3 = v13Var5;
                            i17 = 6;
                            z4 = true;
                            z5 = false;
                            b33Var3.b0(-610414475);
                        }
                        b33Var3.q(z5);
                        gl7 gl7Var = gl7.a;
                        ll5 ll5VarH02 = rr5.h0(gl7Var.a(il5Var, 1.0f, z4), 6.0f, 0.0f, 2);
                        ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var3, 0);
                        int iHashCode3 = Long.hashCode(b33Var3.U);
                        sb6 sb6VarM3 = b33Var3.m();
                        ll5 ll5VarB3 = bi1.B(b33Var3, ll5VarH02);
                        b33Var3.e0();
                        if (b33Var3.T) {
                            b33Var3.l(do3Var);
                        } else {
                            b33Var3.n0();
                        }
                        nl8.B(b33Var3, ne1Var, ka1VarA);
                        nl8.B(b33Var3, ne1Var2, sb6VarM3);
                        fo0.t(iHashCode3, b33Var3, ne1Var3, b33Var3);
                        nl8.B(b33Var3, ne1Var4, ll5VarB3);
                        rb2 rb2Var = i89.b;
                        z69.b(str, null, k76Var.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var3.k(rb2Var)).c, b33Var3, i20 & 14, 24960, 110586);
                        boolean z12 = (cpVar5 == null && (str2 == null || str2.length() == 0)) ? false : true;
                        el7 el7VarA2 = cl7.a(usVar, mb0Var, b33Var3, 48);
                        int iHashCode4 = Long.hashCode(b33Var3.U);
                        sb6 sb6VarM4 = b33Var3.m();
                        ll5 ll5VarB4 = bi1.B(b33Var3, il5Var);
                        b33Var3.e0();
                        if (b33Var3.T) {
                            b33Var3.l(do3Var);
                        } else {
                            b33Var3.n0();
                        }
                        nl8.B(b33Var3, ne1Var, el7VarA2);
                        nl8.B(b33Var3, ne1Var2, sb6VarM4);
                        fo0.t(iHashCode4, b33Var3, ne1Var3, b33Var3);
                        nl8.B(b33Var3, ne1Var4, ll5VarB4);
                        int i22 = i20 >> 21;
                        x13Var4.d(gl7Var, b33Var3, Integer.valueOf(i17 | (i22 & 112)));
                        if (z12) {
                            b33Var3.b0(232225851);
                            if (cpVar5 != null) {
                                b33Var3.b0(232290610);
                                z69.c(cpVar5, null, k76Var.f, 0L, 0L, null, 0L, 2, false, 1, 0, null, null, ((dh9) b33Var3.k(rb2Var)).e, b33Var3, i22 & 14, 24960, 241658);
                                cpVar4 = cpVar5;
                                z7 = false;
                                b33Var3.q(false);
                            } else {
                                cpVar4 = cpVar5;
                                b33Var3.b0(232448524);
                                z69.b(str2 == null ? "" : str2, null, k76Var.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var3.k(rb2Var)).e, b33Var3, 0, 24960, 110586);
                                z7 = false;
                                b33Var3.q(false);
                            }
                            b33Var3.q(z7);
                        } else {
                            cpVar4 = cpVar5;
                            b33Var3.b0(232594875);
                            b33Var3.q(false);
                        }
                        b33Var3.q(true);
                        b33Var3.q(true);
                        if (str12 != null) {
                            b33Var3.b0(-609606770);
                            str10 = str12;
                            z69.b(str10, null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var3.k(rb2Var)).e, b33Var3, (i20 >> 18) & 14, 24576, 114682);
                            z6 = false;
                        } else {
                            str10 = str12;
                            z6 = false;
                            b33Var3.b0(-609538539);
                        }
                        b33Var3.q(z6);
                        if (v13Var3 != null) {
                            b33Var3.b0(-1543682185);
                            v13Var4 = v13Var3;
                            v13Var4.l(b33Var3, Integer.valueOf(i16 & 14));
                        } else {
                            v13Var4 = v13Var3;
                            b33Var3.b0(-609497867);
                        }
                        b33Var3.q(z6);
                        b33Var3.q(true);
                        str7 = str9;
                        v13Var2 = v13Var4;
                        x13Var3 = x13Var4;
                        str8 = str10;
                        ll5Var3 = ll5Var4;
                        ll7Var2 = ll7Var3;
                        f13Var3 = f13Var5;
                        cpVar3 = cpVar4;
                        z3 = z10;
                    }
                    zb7VarU = b33Var3.u();
                    if (zb7VarU == null) {
                        zb7VarU.d = new v13() { // from class: ef8
                            @Override // defpackage.v13
                            public final Object l(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT0 = o42.t0(i | 1);
                                int iT02 = o42.t0(i2);
                                gf8.H(str, str2, ll5Var3, ll7Var2, z3, str7, str8, cpVar3, x13Var3, x13Var2, v13Var2, f13Var3, f13Var2, (lf1) obj, iT0, iT02, i3);
                                return dj9.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i4 |= 100663296;
                i11 = i10;
                if ((i & 805306368) == 0) {
                }
                i12 = i3 & 1024;
                if (i12 == 0) {
                }
                i15 = i3 & 2048;
                if (i15 == 0) {
                }
                if ((i2 & 384) == 0) {
                }
                i16 = i14;
                if (b33Var3.S(i4 & 1, (i4 & 306783379) == 306783378 || (i16 & 147) != 146)) {
                }
                zb7VarU = b33Var3.u();
                if (zb7VarU == null) {
                }
            }
            z2 = z;
            i7 = i3 & 32;
            if (i7 != 0) {
            }
            i8 = i3 & 64;
            if (i8 != 0) {
            }
            i9 = i3 & 128;
            if (i9 != 0) {
            }
            i10 = i3 & 256;
            if (i10 == 0) {
            }
            i11 = i10;
            if ((i & 805306368) == 0) {
            }
            i12 = i3 & 1024;
            if (i12 == 0) {
            }
            i15 = i3 & 2048;
            if (i15 == 0) {
            }
            if ((i2 & 384) == 0) {
            }
            i16 = i14;
            if (b33Var3.S(i4 & 1, (i4 & 306783379) == 306783378 || (i16 & 147) != 146)) {
            }
            zb7VarU = b33Var3.u();
            if (zb7VarU == null) {
            }
        }
        ll5Var2 = ll5Var;
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        i6 = i3 & 16;
        if (i6 == 0) {
        }
        z2 = z;
        i7 = i3 & 32;
        if (i7 != 0) {
        }
        i8 = i3 & 64;
        if (i8 != 0) {
        }
        i9 = i3 & 128;
        if (i9 != 0) {
        }
        i10 = i3 & 256;
        if (i10 == 0) {
        }
        i11 = i10;
        if ((i & 805306368) == 0) {
        }
        i12 = i3 & 1024;
        if (i12 == 0) {
        }
        i15 = i3 & 2048;
        if (i15 == 0) {
        }
        if ((i2 & 384) == 0) {
        }
        i16 = i14;
        if (b33Var3.S(i4 & 1, (i4 & 306783379) == 306783378 || (i16 & 147) != 146)) {
        }
        zb7VarU = b33Var3.u();
        if (zb7VarU == null) {
        }
    }

    public static final void I(hl3 hl3Var, lf1 lf1Var, int i) {
        hl3Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-991290633);
        int i2 = (b33Var.g(hl3Var) ? 4 : 2) | i;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            il5 il5Var = il5.b;
            ll5 ll5VarM = l68.m(rr5.j0(il5Var, 0.0f, 0.0f, 2.0f, 0.0f, 11), 16.0f);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarM);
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
            fi3.a(hl3Var, null, l68.m(il5Var, 16.0f), ((k76) b33Var.k(i89.a)).f, b33Var, (i2 & 14) | 432, 0);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gk5(hl3Var, i, (byte) 20);
        }
    }

    public static final long J(lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        k76 k76Var = (k76) b33Var.k(i89.a);
        if (!((ez4) b33Var.k(i89.c)).a) {
            return k76Var.c;
        }
        boolean z = k76Var.n;
        long j = k76Var.e;
        return z ? p81.c(k75.Z(-4294967296L, j, 0.22f), 0.55f) : p81.c(k75.Z(-72057594037927936L, j, 0.35f), 0.26f);
    }

    public static final zq5 K(wb4 wb4Var, lf1 lf1Var, int i) {
        wb4Var.getClass();
        boolean z = (((i & 14) ^ 6) > 4 && ((b33) lf1Var).g(wb4Var)) || (i & 6) == 4;
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (z || objP == zh0Var) {
            objP = new yv(wb4Var, (byte) 13);
            b33Var.k0(objP);
        }
        f13 f13Var = (f13) objP;
        boolean zG = b33Var.g(wb4Var);
        Object objP2 = b33Var.P();
        if (zG || objP2 == zh0Var) {
            objP2 = n62.N(Boolean.TRUE);
            b33Var.k0(objP2);
        }
        zq5 zq5Var = (zq5) objP2;
        boolean zG2 = b33Var.g(f13Var) | b33Var.g(zq5Var);
        Object objP3 = b33Var.P();
        ek1 ek1Var = null;
        if (zG2 || objP3 == zh0Var) {
            objP3 = new ub7((Object) f13Var, (Object) zq5Var, ek1Var, (byte) 15);
            b33Var.k0(objP3);
        }
        mj7.W(b33Var, (v13) objP3, wb4Var);
        boolean zI = b33Var.i(wb4Var) | b33Var.g(zq5Var);
        Object objP4 = b33Var.P();
        if (zI || objP4 == zh0Var) {
            objP4 = new ub7((Object) wb4Var, (Object) zq5Var, ek1Var, (byte) 16);
            b33Var.k0(objP4);
        }
        mj7.W(b33Var, (v13) objP4, wb4Var);
        return zq5Var;
    }

    public static final void a(oe0 oe0Var, boolean z, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var;
        oe0Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1722655091);
        if ((i & 6) == 0) {
            i2 = (b33Var2.g(oe0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var2.h(z) ? 32 : 16;
        }
        if (b33Var2.S(i2 & 1, (i2 & 19) != 18)) {
            nb0 nb0Var = t.r0;
            il5 il5Var = il5.b;
            ll5 ll5VarB = rr5.B(rr5.f0(oe0Var.a(il5Var, nb0Var), 4.0f), hk7.b(4.0f));
            rb2 rb2Var = i89.a;
            ll5 ll5VarG0 = rr5.g0(bi1.h(ll5VarB, ((k76) b33Var2.k(rb2Var)).a, oz.z), 4.0f, 3.0f);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarG0);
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
            if (z) {
                b33Var2.b0(-480150433);
                b33Var = b33Var2;
                p(null, 2.0f, 10.0f, 0.0f, 0L, false, b33Var, 432, 57);
            } else {
                b33Var2.b0(-1999710817);
                hl3 hl3Var = tq1.g;
                e86 e86Var = di3.a;
                fi3.a(wl1.f(hl3Var, "play"), null, l68.m(il5Var, 14.0f), ((k76) b33Var2.k(rb2Var)).e, b33Var2, 432, 0);
                b33Var = b33Var2;
            }
            b33Var.q(false);
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ak5(oe0Var, z, i, (byte) 3);
        }
    }

    public static final void b(oe0 oe0Var, f13 f13Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var;
        f13 f13Var2;
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1593035061);
        if ((i & 6) == 0) {
            i2 = (b33Var2.g(oe0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var2.i(f13Var) ? 32 : 16;
        }
        if (b33Var2.S(i2 & 1, (i2 & 19) != 18)) {
            Object objP = b33Var2.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var2);
            }
            aq5 aq5Var = (aq5) objP;
            nb0 nb0Var = t.r0;
            il5 il5Var = il5.b;
            ll5 ll5VarB = rr5.B(l68.m(rr5.f0(oe0Var.a(il5Var, nb0Var), 8.0f), 32.0f), hk7.a);
            rb2 rb2Var = i89.a;
            ll5 ll5VarY = eh9.Y(bi1.h(ll5VarB, ((k76) b33Var2.k(rb2Var)).e, oz.z), aq5Var, li7.a(false, 0.0f, ((k76) b33Var2.k(rb2Var)).a, null, 251), false, null, null, f13Var, 28);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarY);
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
            hl3 hl3Var = tq1.g;
            e86 e86Var = di3.a;
            hl3 hl3VarF = wl1.f(hl3Var, "play");
            String strI = un9.i(R.string.spec_play, b33Var2);
            long j = ((k76) b33Var2.k(rb2Var)).a;
            b33Var = b33Var2;
            f13Var2 = f13Var;
            fi3.a(hl3VarF, strI, l68.m(il5Var, 20.0f), j, b33Var, 384, 0);
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            f13Var2 = f13Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rd4(oe0Var, f13Var2, i, (byte) 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(int i, int i2, long j, lf1 lf1Var, f13 f13Var, hl3 hl3Var, String str, boolean z) {
        int i3;
        boolean z2;
        long j2;
        f13 f13Var2;
        zb7 zb7VarU;
        boolean z3;
        long j3;
        Object objP;
        hl3Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1399148593);
        if ((i & 6) == 0) {
            i3 = (b33Var.g(hl3Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var.g(str) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                z2 = z;
                i3 |= b33Var.h(z2) ? 256 : 128;
            }
            if ((i & 3072) != 0) {
                if ((i2 & 8) == 0) {
                    j2 = j;
                    int i5 = b33Var.f(j2) ? 2048 : 1024;
                    i3 |= i5;
                } else {
                    j2 = j;
                }
                i3 |= i5;
            } else {
                j2 = j;
            }
            if ((i & 24576) != 0) {
                f13Var2 = f13Var;
                i3 |= b33Var.i(f13Var2) ? 16384 : 8192;
            } else {
                f13Var2 = f13Var;
            }
            if (b33Var.S(i3 & 1, (i3 & 9363) == 9362)) {
                b33Var.V();
            } else {
                b33Var.X();
                if ((i & 1) == 0 || b33Var.B()) {
                    boolean z4 = i4 == 0 ? z2 : true;
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        z3 = z4;
                        j3 = ((k76) b33Var.k(i89.a)).f;
                        b33Var.r();
                        objP = b33Var.P();
                        if (objP == kf1.a) {
                            objP = fo0.h(b33Var);
                        }
                        aq5 aq5Var = (aq5) objP;
                        j2 = j3;
                        boolean z5 = z3;
                        ah.f(f13Var2, t32.B(il5.b, aq5Var, b33Var, 54, 2), z5, null, aq5Var, null, rw.Y(1844108529, new xk(j3, z3, hl3Var, str, (byte) 1), b33Var), b33Var, ((i3 >> 12) & 14) | 1597440 | (i3 & 896), 40);
                        z2 = z5;
                    } else {
                        z3 = z4;
                    }
                } else {
                    b33Var.V();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    z3 = z2;
                }
                j3 = j2;
                b33Var.r();
                objP = b33Var.P();
                if (objP == kf1.a) {
                }
                aq5 aq5Var2 = (aq5) objP;
                j2 = j3;
                boolean z52 = z3;
                ah.f(f13Var2, t32.B(il5.b, aq5Var2, b33Var, 54, 2), z52, null, aq5Var2, null, rw.Y(1844108529, new xk(j3, z3, hl3Var, str, (byte) 1), b33Var), b33Var, ((i3 >> 12) & 14) | 1597440 | (i3 & 896), 40);
                z2 = z52;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new sd4(hl3Var, str, z2, j2, f13Var, i, i2);
                return;
            }
            return;
        }
        i3 |= 384;
        z2 = z;
        if ((i & 3072) != 0) {
        }
        if ((i & 24576) != 0) {
        }
        if (b33Var.S(i3 & 1, (i3 & 9363) == 9362)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void d(ll5 ll5Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1494018801);
        int i2 = (b33Var.g(ll5Var) ? 4 : 2) | i;
        byte b2 = 6;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            long jC = p81.c(((k76) b33Var.k(i89.a)).f, 0.8f);
            ll5 ll5VarM = l68.m(ll5Var, 40.0f);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarM);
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
            ll5 ll5VarN = l68.n(il5.b, 12.0f, 18.0f);
            boolean zF = b33Var.f(jC);
            Object objP = b33Var.P();
            if (zF || objP == kf1.a) {
                objP = new y5(jC, (byte) 22);
                b33Var.k0(objP);
            }
            l80.a(ll5VarN, (h13) objP, b33Var, 6);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new z(ll5Var, i, b2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(String str, ll5 ll5Var, lf1 lf1Var, int i, int i2) {
        int i3;
        ll5 ll5Var2;
        zb7 zb7VarU;
        str.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1262593184);
        if ((i & 6) == 0) {
            i3 = i | (b33Var.g(str) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                ll5Var2 = ll5Var;
                i3 |= b33Var.g(ll5Var2) ? 32 : 16;
            }
            if (b33Var.S(i3 & 1, (i3 & 19) == 18)) {
                b33Var.V();
            } else {
                il5 il5Var = il5.b;
                ll5 ll5Var3 = i4 != 0 ? il5Var : ll5Var2;
                ll5 ll5VarG0 = rr5.g0(l68.f(ll5Var3, 1.0f), 32.0f, 24.0f);
                ka1 ka1VarA = ia1.a(rw.g, t.w0, b33Var, 54);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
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
                r55.c(null, b33Var, 48);
                d6.j(b33Var, l68.h(il5Var, 16.0f));
                z69.b(str, null, ((k76) b33Var.k(i89.a)).e, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).b, b33Var, i3 & 14, 0, 130042);
                b33Var = b33Var;
                b33Var.q(true);
                ll5Var2 = ll5Var3;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new rz7(str, ll5Var2, i, i2);
                return;
            }
            return;
        }
        i3 |= 48;
        ll5Var2 = ll5Var;
        if (b33Var.S(i3 & 1, (i3 & 19) == 18)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(final String str, final ll5 ll5Var, int i, lf1 lf1Var, final int i2, final int i3) {
        int i4;
        int i5;
        b33 b33Var;
        final int i6;
        zb7 zb7VarU;
        str.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(96042560);
        if ((i2 & 6) == 0) {
            i4 = (b33Var2.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= b33Var2.g(ll5Var) ? 32 : 16;
        }
        int i7 = i3 & 4;
        if (i7 == 0) {
            if ((i2 & 384) == 0) {
                i5 = i;
                i4 |= b33Var2.e(i5) ? 256 : 128;
            }
            if (b33Var2.S(i4 & 1, (i4 & 147) == 146)) {
                b33Var = b33Var2;
                b33Var.V();
                i6 = i5;
            } else {
                int i8 = i7 != 0 ? 3 : i5;
                k76 k76Var = (k76) b33Var2.k(i89.a);
                int i9 = i4 & 14;
                boolean z = i9 == 4;
                Object objP = b33Var2.P();
                Object obj = kf1.a;
                if (z || objP == obj) {
                    objP = n62.N(Boolean.FALSE);
                    b33Var2.k0(objP);
                }
                zq5 zq5Var = (zq5) objP;
                boolean z2 = i9 == 4;
                Object objP2 = b33Var2.P();
                if (z2 || objP2 == obj) {
                    objP2 = n62.N(Boolean.FALSE);
                    b33Var2.k0(objP2);
                }
                zq5 zq5Var2 = (zq5) objP2;
                h79 h79Var = new h79(new ke8(k76Var.e, 0L, (ax2) null, (ww2) null, (xw2) null, (aw2) null, (String) null, 0L, (la0) null, (m69) null, (vw4) null, 0L, (l49) null, (g08) null, 65534), null, null, null);
                boolean zF = (i9 == 4) | b33Var2.f(k76Var.e);
                Object objP3 = b33Var2.P();
                if (zF || objP3 == obj) {
                    ap apVar = new ap();
                    n33 n33Var = new n33(gd7.b(c, str));
                    int i10 = 0;
                    while (n33Var.hasNext()) {
                        e75 e75Var = (e75) n33Var.next();
                        apVar.c(str.substring(i10, e75Var.b().X));
                        apVar.f(new mj4(e75Var.c(), h79Var, null));
                        apVar.c(e75Var.c());
                        apVar.d();
                        i10 = e75Var.b().Y + 1;
                    }
                    apVar.c(str.substring(i10));
                    objP3 = apVar.h();
                    b33Var2.k0(objP3);
                }
                cp cpVar = (cp) objP3;
                ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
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
                xz6 xz6Var = i89.b;
                b89 b89Var = ((dh9) b33Var2.k(xz6Var)).e;
                long j = k76Var.f;
                int i11 = ((Boolean) zq5Var.getValue()).booleanValue() ? Integer.MAX_VALUE : i8;
                Object objP4 = b33Var2.P();
                if (objP4 == obj) {
                    objP4 = fo0.h(b33Var2);
                }
                aq5 aq5Var = (aq5) objP4;
                boolean z3 = ((Boolean) zq5Var2.getValue()).booleanValue() || ((Boolean) zq5Var.getValue()).booleanValue();
                boolean zG = b33Var2.g(zq5Var);
                Object objP5 = b33Var2.P();
                if (zG || objP5 == obj) {
                    objP5 = new y68(zq5Var, (byte) 10);
                    b33Var2.k0(objP5);
                }
                il5 il5Var = il5.b;
                ll5 ll5VarY = eh9.Y(il5Var, aq5Var, null, z3, null, null, (f13) objP5, 24);
                boolean zG2 = b33Var2.g(zq5Var) | b33Var2.g(zq5Var2);
                Object objP6 = b33Var2.P();
                if (zG2 || objP6 == obj) {
                    objP6 = new vb(zq5Var, zq5Var2, (byte) 6);
                    b33Var2.k0(objP6);
                }
                z69.c(cpVar, ll5VarY, j, 0L, 0L, null, 0L, 2, false, i11, 0, null, (h13) objP6, b89Var, b33Var2, 0, 384, 110584);
                b33Var = b33Var2;
                if (((Boolean) zq5Var2.getValue()).booleanValue() || ((Boolean) zq5Var.getValue()).booleanValue()) {
                    fo0.C(4.0f, -2023791963, b33Var, b33Var, il5Var);
                    String strI = un9.i(((Boolean) zq5Var.getValue()).booleanValue() ? R.string.spec_show_less : R.string.spec_show_more, b33Var);
                    b89 b89Var2 = ((dh9) b33Var.k(xz6Var)).k;
                    long j2 = k76Var.e;
                    Object objP7 = b33Var.P();
                    if (objP7 == obj) {
                        objP7 = fo0.h(b33Var);
                    }
                    aq5 aq5Var2 = (aq5) objP7;
                    boolean zG3 = b33Var.g(zq5Var);
                    Object objP8 = b33Var.P();
                    if (zG3 || objP8 == obj) {
                        objP8 = new y68(zq5Var, (byte) 11);
                        b33Var.k0(objP8);
                    }
                    z69.b(strI, eh9.Y(il5Var, aq5Var2, null, false, null, null, (f13) objP8, 28), j2, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var2, b33Var, 0, 0, 131064);
                    b33Var = b33Var;
                    b33Var.q(false);
                } else {
                    b33Var.b0(-2023435432);
                    b33Var.q(false);
                }
                b33Var.q(true);
                i6 = i8;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new v13() { // from class: we8
                    @Override // defpackage.v13
                    public final Object l(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        gf8.f(str, ll5Var, i6, (lf1) obj2, o42.t0(i2 | 1), i3);
                        return dj9.a;
                    }
                };
                return;
            }
            return;
        }
        i4 |= 384;
        i5 = i;
        if (b33Var2.S(i4 & 1, (i4 & 147) == 146)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void g(hl3 hl3Var, String str, boolean z, f13 f13Var, lf1 lf1Var, int i) {
        f13 f13Var2;
        fk7 fk7VarB;
        ll5 ll5VarJ;
        hl3Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-349155659);
        int i2 = (b33Var.g(hl3Var) ? 4 : 2) | i | (b33Var.g(str) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= b33Var.h(z) ? 256 : 128;
        }
        int i3 = i2 | 27648;
        if ((196608 & i) == 0) {
            f13Var2 = f13Var;
            i3 |= b33Var.i(f13Var2) ? 131072 : 65536;
        } else {
            f13Var2 = f13Var;
        }
        if (b33Var.S(i3 & 1, (74899 & i3) != 74898)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            boolean z2 = ((ez4) b33Var.k(i89.c)).a;
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            float f = z ? 56.0f : z2 ? 48.0f : 40.0f;
            if (z2) {
                fk7VarB = hk7.a;
            } else {
                fk7VarB = hk7.b(z ? 14.0f : 8.0f);
            }
            il5 il5Var = il5.b;
            ll5 ll5VarQ = t32.Q(l68.m(il5Var, f), aq5Var, 0.97f, b33Var, 432);
            if (z2) {
                b33Var.b0(-531120521);
                ll5VarJ = t32.o(il5Var, fk7VarB, b33Var, 0);
                b33Var.q(false);
            } else {
                b33Var.b0(-531117744);
                b33Var.q(false);
                ll5VarJ = bi1.j(bi1.h(rr5.B(il5Var, fk7VarB), k76Var.c, oz.z), 1.0f, k76Var.d, fk7VarB);
            }
            ll5 ll5VarP = t32.P(rr5.B(ll5VarQ.c(ll5VarJ), fk7VarB), aq5Var, null, false, null, f13Var2, b33Var, ((i3 << 3) & 3670016) | 196656, 14);
            b33Var = b33Var;
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarP);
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
            b33Var.b0(-733756252);
            fi3.a(hl3Var, str, l68.m(il5Var, z ? 24.0f : 20.0f), k76Var.e, b33Var, i3 & 126, 0);
            b33Var.q(false);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new od4(hl3Var, str, z, f13Var, i, (byte) 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(oe0 oe0Var, boolean z, float f, ll5 ll5Var, ce1 ce1Var, lf1 lf1Var, int i, int i2) {
        int i3;
        boolean z2;
        ll5 ll5Var2;
        ll5 ll5Var3;
        zb7 zb7VarU;
        float fJ0;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1584729658);
        if ((i & 6) == 0) {
            i3 = (b33Var.g(oe0Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            z2 = z;
            i3 |= b33Var.h(z2) ? 32 : 16;
        } else {
            z2 = z;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var.d(f) ? 256 : 128;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                ll5Var2 = ll5Var;
                i3 |= b33Var.g(ll5Var2) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i3 |= b33Var.i(ce1Var) ? 16384 : 8192;
            }
            if (b33Var.S(i3 & 1, (i3 & 9363) == 9362)) {
                b33Var.V();
                ll5Var3 = ll5Var2;
            } else {
                ll5Var3 = i4 != 0 ? il5.b : ll5Var2;
                if (((Boolean) b33Var.k(b)).booleanValue()) {
                    b33Var.b0(401145758);
                    r02 r02Var = (r02) b33Var.k(jg1.i);
                    WeakHashMap weakHashMap = f0a.v;
                    fJ0 = r02Var.j0(lp8.c(b33Var).e.e().d) + 12.0f + 0.0f;
                    b33Var.q(false);
                } else {
                    b33Var.b0(401316475);
                    b33Var.q(false);
                    fJ0 = 16.0f + f + 0.0f;
                }
                ll5 ll5VarJ0 = rr5.j0(oe0Var.a(ll5Var3, t.r0), 0.0f, 0.0f, 16.0f, fJ0, 3);
                Object objP = b33Var.P();
                zh0 zh0Var = kf1.a;
                if (objP == zh0Var) {
                    objP = new tb8((byte) 22);
                    b33Var.k0(objP);
                }
                vf2 vf2VarH = qf2.h((h13) objP);
                Object objP2 = b33Var.P();
                if (objP2 == zh0Var) {
                    objP2 = new tb8((byte) 23);
                    b33Var.k0(objP2);
                }
                mj7.G(z2, ll5VarJ0, vf2VarH, qf2.i((h13) objP2), null, rw.Y(1960695906, new ib3(ce1Var, (byte) 10), b33Var), b33Var, ((i3 >> 3) & 14) | 200064);
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new z40(oe0Var, z, f, ll5Var3, ce1Var, i, i2);
                return;
            }
            return;
        }
        i3 |= 3072;
        ll5Var2 = ll5Var;
        if ((i & 24576) == 0) {
        }
        if (b33Var.S(i3 & 1, (i3 & 9363) == 9362)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void i(f13 f13Var, float f, ll5 ll5Var, ce1 ce1Var, lf1 lf1Var, int i) {
        ll5 ll5Var2;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2042811222);
        int i2 = i | (b33Var.i(f13Var) ? 32 : 16) | (b33Var.d(f) ? 256 : 128) | 3072;
        if (b33Var.S(i2 & 1, (i2 & 9363) != 9362)) {
            boolean zBooleanValue = ((Boolean) f13Var.a()).booleanValue();
            int i3 = i2 & 65422;
            pe0 pe0Var = pe0.a;
            il5 il5Var = il5.b;
            h(pe0Var, zBooleanValue, f, il5Var, ce1Var, b33Var, i3, 0);
            ll5Var2 = il5Var;
        } else {
            b33Var.V();
            ll5Var2 = ll5Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new fc3(f13Var, f, ll5Var2, ce1Var, i, (byte) 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(final hl3 hl3Var, final String str, ll5 ll5Var, float f, float f2, boolean z, final f13 f13Var, lf1 lf1Var, final int i, final int i2) {
        hl3 hl3Var2;
        int i3;
        String str2;
        float f3;
        int i4;
        boolean z2;
        int i5;
        final ll5 ll5Var2;
        final float f4;
        final float f5;
        final boolean z3;
        zb7 zb7VarU;
        hl3Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-373644846);
        if ((i & 6) == 0) {
            hl3Var2 = hl3Var;
            i3 = (b33Var.g(hl3Var2) ? 4 : 2) | i;
        } else {
            hl3Var2 = hl3Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            str2 = str;
            i3 |= b33Var.g(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        int i6 = i3 | 3456;
        int i7 = i2 & 16;
        if (i7 != 0) {
            i6 = i3 | 28032;
        } else {
            if ((i & 24576) == 0) {
                f3 = f2;
                i6 |= b33Var.d(f3) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    z2 = z;
                    i6 |= b33Var.h(z2) ? 131072 : 65536;
                }
                i5 = i6 | 1572864;
                if ((12582912 & i) == 0) {
                    i5 |= b33Var.i(f13Var) ? 8388608 : 4194304;
                }
                if (b33Var.S(i5 & 1, (4793491 & i5) != 4793490)) {
                    if (i7 != 0) {
                        f3 = 22.0f;
                    }
                    boolean z4 = i4 == 0 ? z2 : true;
                    Object objP = b33Var.P();
                    if (objP == kf1.a) {
                        objP = fo0.h(b33Var);
                    }
                    aq5 aq5Var = (aq5) objP;
                    il5 il5Var = il5.b;
                    ll5 ll5VarQ = t32.Q(l68.m(il5Var, 48.0f), aq5Var, 0.97f, b33Var, 432);
                    fk7 fk7Var = hk7.a;
                    ll5 ll5VarB = rr5.B(t32.o(ll5VarQ, fk7Var, b33Var, 2), fk7Var);
                    int i8 = i5 >> 3;
                    ll5 ll5VarK0 = mj7.k0(t32.P(ll5VarB, aq5Var, null, z4, null, f13Var, b33Var, ((i5 >> 6) & 7168) | 48 | (458752 & i8) | (i8 & 3670016), 10), z4 ? 1.0f : 0.38f);
                    b85 b85VarC = de0.c(t.n0, false);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB2 = bi1.B(b33Var, ll5VarK0);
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
                    nl8.B(b33Var, t.M0, ll5VarB2);
                    float f6 = f3;
                    fi3.a(hl3Var2, str2, l68.m(il5Var, f6), ((k76) b33Var.k(i89.a)).e, b33Var, i5 & 126, 0);
                    b33Var.q(true);
                    f5 = f6;
                    ll5Var2 = il5Var;
                    z3 = z4;
                    f4 = 48.0f;
                } else {
                    b33Var.V();
                    ll5Var2 = ll5Var;
                    f4 = f;
                    f5 = f3;
                    z3 = z2;
                }
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new v13() { // from class: ue8
                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            gf8.j(hl3Var, str, ll5Var2, f4, f5, z3, f13Var, (lf1) obj, o42.t0(i | 1), i2);
                            return dj9.a;
                        }
                    };
                    return;
                }
                return;
            }
            i6 |= 196608;
            z2 = z;
            i5 = i6 | 1572864;
            if ((12582912 & i) == 0) {
            }
            if (b33Var.S(i5 & 1, (4793491 & i5) != 4793490)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        f3 = f2;
        i4 = i2 & 32;
        if (i4 != 0) {
        }
        z2 = z;
        i5 = i6 | 1572864;
        if ((12582912 & i) == 0) {
        }
        if (b33Var.S(i5 & 1, (4793491 & i5) != 4793490)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    public static final void k(ll5 ll5Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(300616306);
        int i2 = i | 54;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            long J = J(b33Var);
            ll5Var = il5.b;
            ll5 ll5VarF0 = rr5.f0(l68.f(ll5Var, 1.0f), 8.0f);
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
            de0.a(bi1.h(rr5.B(oz.X(l68.f(ll5Var, 1.0f), 1.0f, false), hk7.b(((ez4) b33Var.k(i89.c)).a ? 18.0f : 12.0f)), J, oz.z), b33Var, 0);
            d6.j(b33Var, l68.h(ll5Var, 6.0f));
            o(null, b33Var, 0);
            o(null, b33Var, 0);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new z(ll5Var, i, (byte) 7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l(final String str, final ll5 ll5Var, final hl3 hl3Var, boolean z, boolean z2, float f, float f2, final f13 f13Var, lf1 lf1Var, final int i, final int i2) {
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        int i6;
        f13 f13Var2;
        final float f3;
        final boolean z5;
        final boolean z6;
        final float f4;
        zb7 zb7VarU;
        long j;
        bf3 bf3Var = oz.z;
        str.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(327487733);
        if ((i & 6) == 0) {
            i3 = (b33Var.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var.g(hl3Var) ? 256 : 128;
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i3 |= 3072;
        } else {
            if ((i & 3072) == 0) {
                z3 = z;
                i3 |= b33Var.h(z3) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else {
                if ((i & 24576) == 0) {
                    z4 = z2;
                    i3 |= b33Var.h(z4) ? 16384 : 8192;
                }
                i5 = 196608 | i3;
                i6 = i2 & 64;
                if (i6 == 0) {
                    if ((1572864 & i) == 0) {
                        i5 |= b33Var.d(f2) ? 1048576 : 524288;
                    }
                    if ((12582912 & i) != 0) {
                        f13Var2 = f13Var;
                        i5 |= b33Var.i(f13Var2) ? 8388608 : 4194304;
                    } else {
                        f13Var2 = f13Var;
                    }
                    if (b33Var.S(i5 & 1, (4793491 & i5) == 4793490)) {
                        b33Var.V();
                        f3 = f;
                        z5 = z3;
                        z6 = z4;
                        f4 = f2;
                    } else {
                        boolean z7 = i7 != 0 ? false : z3;
                        boolean z8 = i4 != 0 ? true : z4;
                        float f5 = i6 != 0 ? 22.0f : f2;
                        k76 k76Var = (k76) b33Var.k(i89.a);
                        Object objP = b33Var.P();
                        if (objP == kf1.a) {
                            objP = fo0.h(b33Var);
                        }
                        aq5 aq5Var = (aq5) objP;
                        long jC = !z8 ? p81.c(k76Var.e, 0.38f) : z7 ? k76Var.e : k76Var.a;
                        ll5 ll5VarQ = t32.Q(l68.j(ll5Var, 48.0f, 0.0f, 2), aq5Var, 0.97f, b33Var, 432);
                        fk7 fk7Var = a;
                        ll5 ll5VarB = rr5.B(ll5VarQ, fk7Var);
                        il5 il5Var = il5.b;
                        boolean z9 = z8;
                        ll5 ll5VarH0 = rr5.h0(eh9.Y(ll5VarB.c(!z8 ? bi1.h(il5Var, p81.c(k76Var.e, 0.12f), bf3Var) : z7 ? bi1.j(il5Var, 1.5f, p81.c(k76Var.e, 0.55f), fk7Var) : bi1.h(il5Var, k76Var.e, bf3Var)), aq5Var, li7.a(false, 0.0f, z7 ? k76Var.e : k76Var.a, null, 251), z8, null, null, f13Var2, 24), 20.0f, 0.0f, 2);
                        el7 el7VarA = cl7.a(rw.g, t.t0, b33Var, 54);
                        int iHashCode = Long.hashCode(b33Var.U);
                        sb6 sb6VarM = b33Var.m();
                        ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH0);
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
                        if (hl3Var != null) {
                            b33Var.b0(1679234468);
                            j = jC;
                            fi3.a(hl3Var, null, l68.m(il5Var, f5), j, b33Var, ((i5 >> 6) & 14) | 48, 0);
                            d6.j(b33Var, l68.o(il5Var, 8.0f));
                            b33Var.q(false);
                        } else {
                            j = jC;
                            b33Var.b0(1679362281);
                            b33Var.q(false);
                        }
                        z69.b(str, null, j, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(i89.b)).k, b33Var, i5 & 14, 24960, 110586);
                        b33Var = b33Var;
                        b33Var.q(true);
                        f4 = f5;
                        z5 = z7;
                        z6 = z9;
                        f3 = 48.0f;
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                        zb7VarU.d = new v13() { // from class: qe8
                            @Override // defpackage.v13
                            public final Object l(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                gf8.l(str, ll5Var, hl3Var, z5, z6, f3, f4, f13Var, (lf1) obj, o42.t0(i | 1), i2);
                                return dj9.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i5 = 1769472 | i3;
                if ((12582912 & i) != 0) {
                }
                if (b33Var.S(i5 & 1, (4793491 & i5) == 4793490)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            z4 = z2;
            i5 = 196608 | i3;
            i6 = i2 & 64;
            if (i6 == 0) {
            }
            if ((12582912 & i) != 0) {
            }
            if (b33Var.S(i5 & 1, (4793491 & i5) == 4793490)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        z3 = z;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        z4 = z2;
        i5 = 196608 | i3;
        i6 = i2 & 64;
        if (i6 == 0) {
        }
        if ((12582912 & i) != 0) {
        }
        if (b33Var.S(i5 & 1, (4793491 & i5) == 4793490)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void m(String str, f13 f13Var, ll5 ll5Var, long j, lf1 lf1Var, int i, int i2) {
        String str2;
        int i3;
        long j2;
        ll5 ll5Var2;
        long j3;
        int i4;
        str.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2031280176);
        if ((i & 6) == 0) {
            str2 = str;
            i3 = (b33Var.g(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var.i(f13Var) ? 32 : 16;
        }
        int i5 = i3 | 384;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                j2 = j;
                int i6 = b33Var.f(j2) ? 2048 : 1024;
                i5 |= i6;
            } else {
                j2 = j;
            }
            i5 |= i6;
        } else {
            j2 = j;
        }
        if (b33Var.S(i5 & 1, (i5 & 1171) != 1170)) {
            b33Var.X();
            if ((i & 1) == 0 || b33Var.B()) {
                int i7 = i2 & 8;
                il5 il5Var = il5.b;
                if (i7 != 0) {
                    j2 = ((k76) b33Var.k(i89.a)).e;
                    i5 &= -7169;
                }
                j3 = j2;
                i4 = i5;
                ll5Var2 = il5Var;
            } else {
                b33Var.V();
                if ((i2 & 8) != 0) {
                    i5 &= -7169;
                }
                j3 = j2;
                i4 = i5;
                ll5Var2 = ll5Var;
            }
            b33Var.r();
            ll5 ll5VarB = rr5.B(l68.j(ll5Var2, 32.0f, 0.0f, 2), a);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            ll5 ll5VarG0 = rr5.g0(eh9.Y(ll5VarB, (aq5) objP, li7.a(false, 0.0f, j3, null, 251), false, null, null, f13Var, 28), 12.0f, 2.0f);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarG0);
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
            nl8.B(b33Var, t.M0, ll5VarB2);
            long j4 = j3;
            z69.b(str2, null, j4, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var.k(i89.b)).k, b33Var, (i4 & 14) | ((i4 >> 3) & 896), 24576, 114682);
            b33Var.q(true);
            j2 = j4;
        } else {
            b33Var.V();
            ll5Var2 = ll5Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ei3(str, f13Var, ll5Var2, j2, i, i2);
        }
    }

    public static final void n(f13 f13Var, long j, lf1 lf1Var, int i) {
        long j2;
        long j3;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(256495534);
        int i2 = i | (b33Var.i(f13Var) ? 4 : 2) | 16;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            b33Var.X();
            if ((i & 1) == 0 || b33Var.B()) {
                j3 = ((k76) b33Var.k(i89.a)).f;
            } else {
                b33Var.V();
                j3 = j;
            }
            b33Var.r();
            String strI = un9.i(R.string.spec_more_options, b33Var);
            il5 il5Var = il5.b;
            ll5 ll5VarM = l68.m(il5Var, 44.0f);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = fo0.h(b33Var);
            }
            ll5 ll5VarY = eh9.Y(ll5VarM, (aq5) objP, null, false, strI, null, f13Var, 20);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarY);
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
            ll5 ll5VarN = l68.n(il5Var, 20.0f, 4.0f);
            boolean zF = b33Var.f(j3);
            Object objP2 = b33Var.P();
            if (zF || objP2 == zh0Var) {
                objP2 = new y5(j3, (byte) 21);
                b33Var.k0(objP2);
            }
            l80.a(ll5VarN, (h13) objP2, b33Var, 6);
            b33Var.q(true);
            j2 = j3;
        } else {
            b33Var.V();
            j2 = j;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new jh(f13Var, j2, i, (byte) 4);
        }
    }

    public static final void o(ll5 ll5Var, lf1 lf1Var, int i) {
        bf3 bf3Var = oz.z;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1435161179);
        int i2 = i | 54;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            b33Var.b0(1512849711);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = Float.valueOf((y57.Y.c() * 0.5f) + 0.25f);
                b33Var.k0(objP);
            }
            float fFloatValue = ((Number) objP).floatValue();
            b33Var.q(false);
            p08 p08VarB = ((ez4) b33Var.k(i89.c)).a ? hk7.b(8.0f) : bf3Var;
            il5 il5Var = il5.b;
            de0.a(bi1.h(rr5.B(l68.h(rr5.h0(l68.f(il5Var, fFloatValue), 0.0f, 4.0f, 1), 16.0f), p08VarB), J(b33Var), bf3Var), b33Var, 0);
            ll5Var = il5Var;
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new z(ll5Var, i, (byte) 8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0198 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void p(ll5 ll5Var, final float f, final float f2, float f3, long j, boolean z, lf1 lf1Var, final int i, final int i2) {
        ll5 ll5Var2;
        int i3;
        float f4;
        long j2;
        int i4;
        boolean z2;
        int i5;
        final ll5 ll5Var3;
        final float f5;
        final long j3;
        final boolean z3;
        zb7 zb7VarU;
        final float f6;
        boolean z4;
        Object objP;
        zh0 zh0Var;
        final List list;
        boolean zBooleanValue;
        Object objP2;
        boolean[] zArr;
        boolean zH;
        Object objP3;
        boolean zI;
        Object objP4;
        final long j4;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(925144752);
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
            ll5Var2 = ll5Var;
        } else {
            ll5Var2 = ll5Var;
            i3 = (b33Var.g(ll5Var2) ? 4 : 2) | i;
        }
        int i7 = i2 & 8;
        if (i7 == 0) {
            if ((i & 3072) == 0) {
                f4 = f3;
                i3 |= b33Var.d(f4) ? 2048 : 1024;
            }
            if ((i & 24576) != 0) {
                j2 = j;
                i3 |= ((i2 & 16) == 0 && b33Var.f(j2)) ? 16384 : 8192;
            } else {
                j2 = j;
            }
            i4 = i2 & 32;
            if (i4 == 0) {
                i5 = i3 | 196608;
                z2 = z;
            } else {
                z2 = z;
                i5 = i3 | (b33Var.h(z2) ? 131072 : 65536);
            }
            if (b33Var.S(i5 & 1, (74899 & i5) == 74898)) {
                b33Var.V();
                ll5Var3 = ll5Var2;
                f5 = f4;
                j3 = j2;
                z3 = z2;
            } else {
                b33Var.X();
                if ((i & 1) == 0 || b33Var.B()) {
                    ll5Var3 = i6 != 0 ? il5.b : ll5Var2;
                    if (i7 != 0) {
                        f4 = 6.0f;
                    }
                    if ((i2 & 16) != 0) {
                        j2 = ((k76) b33Var.k(i89.a)).e;
                        i5 &= -57345;
                    }
                    f6 = f4;
                    if (i4 != 0) {
                        z4 = true;
                    }
                    b33Var.r();
                    objP = b33Var.P();
                    zh0Var = kf1.a;
                    Object obj = objP;
                    if (objP == zh0Var) {
                        ArrayList arrayList = new ArrayList(3);
                        for (int i8 = 0; i8 < 3; i8++) {
                            arrayList.add(rr5.a(0.4f));
                        }
                        b33Var.k0(arrayList);
                        obj = arrayList;
                    }
                    list = (List) obj;
                    Boolean bool = (Boolean) ((pj8) b33Var.k(zi6.a)).getValue();
                    zBooleanValue = bool.booleanValue();
                    objP2 = b33Var.P();
                    if (objP2 == zh0Var) {
                        objP2 = new boolean[1];
                        b33Var.k0(objP2);
                    }
                    zArr = (boolean[]) objP2;
                    Boolean boolValueOf = Boolean.valueOf(z4);
                    zH = ((i5 & 458752) != 131072) | b33Var.h(zBooleanValue) | b33Var.i(zArr) | b33Var.i(list);
                    objP3 = b33Var.P();
                    if (!zH || objP3 == zh0Var) {
                        objP3 = new zm(zBooleanValue, zArr, z4, list, null);
                        b33Var.k0(objP3);
                    }
                    mj7.X(boolValueOf, bool, (v13) objP3, b33Var);
                    ll5 ll5VarD = yd5.D(l68.n(ll5Var3, (2.0f * f6) + 0.0f + (3.0f * f) + 0.0f + 0.0f, f2), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 1048575);
                    zI = ((i5 & 7168) != 2048) | b33Var.i(list) | ((((57344 & i5) ^ 24576) <= 16384 && b33Var.f(j2)) || (i5 & 24576) == 16384);
                    objP4 = b33Var.P();
                    if (zI || objP4 == zh0Var) {
                        j4 = j2;
                        objP4 = new h13() { // from class: bf8
                            @Override // defpackage.h13
                            public final Object b(Object obj2) {
                                n92 n92Var = (n92) obj2;
                                n92Var.getClass();
                                float fD0 = n92Var.D0(f);
                                float fD02 = n92Var.D0(f6) + fD0;
                                for (int i9 = 0; i9 < 3; i9++) {
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) - (v62.A(((Number) ((um) list.get(i9)).e()).floatValue(), 0.1f, 1.0f) * Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)));
                                    long jFloatToRawIntBits = 4294967295L & Float.floatToRawIntBits(r6);
                                    n92.M(n92Var, j4, (Float.floatToRawIntBits(i9 * fD02) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(r3) & 4294967295L) | (Float.floatToRawIntBits(fD0) << 32), jFloatToRawIntBits | (Float.floatToRawIntBits(n92Var.D0(1.0f)) << 32), null, 0.0f, 240);
                                }
                                return dj9.a;
                            }
                        };
                        b33Var.k0(objP4);
                    } else {
                        j4 = j2;
                    }
                    l80.a(ll5VarD, (h13) objP4, b33Var, 0);
                    f5 = f6;
                    j3 = j4;
                    z3 = z4;
                } else {
                    b33Var.V();
                    if ((i2 & 16) != 0) {
                        i5 &= -57345;
                    }
                    ll5Var3 = ll5Var2;
                    f6 = f4;
                }
                z4 = z2;
                b33Var.r();
                objP = b33Var.P();
                zh0Var = kf1.a;
                Object obj2 = objP;
                if (objP == zh0Var) {
                }
                list = (List) obj2;
                Boolean bool2 = (Boolean) ((pj8) b33Var.k(zi6.a)).getValue();
                zBooleanValue = bool2.booleanValue();
                objP2 = b33Var.P();
                if (objP2 == zh0Var) {
                }
                zArr = (boolean[]) objP2;
                Boolean boolValueOf2 = Boolean.valueOf(z4);
                zH = ((i5 & 458752) != 131072) | b33Var.h(zBooleanValue) | b33Var.i(zArr) | b33Var.i(list);
                objP3 = b33Var.P();
                if (!zH) {
                    objP3 = new zm(zBooleanValue, zArr, z4, list, null);
                    b33Var.k0(objP3);
                    mj7.X(boolValueOf2, bool2, (v13) objP3, b33Var);
                    ll5 ll5VarD2 = yd5.D(l68.n(ll5Var3, (2.0f * f6) + 0.0f + (3.0f * f) + 0.0f + 0.0f, f2), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 1048575);
                    if (((57344 & i5) ^ 24576) <= 16384) {
                        zI = ((i5 & 7168) != 2048) | b33Var.i(list) | ((((57344 & i5) ^ 24576) <= 16384 && b33Var.f(j2)) || (i5 & 24576) == 16384);
                        objP4 = b33Var.P();
                        if (zI) {
                            j4 = j2;
                            objP4 = new h13() { // from class: bf8
                                @Override // defpackage.h13
                                public final Object b(Object obj22) {
                                    n92 n92Var = (n92) obj22;
                                    n92Var.getClass();
                                    float fD0 = n92Var.D0(f);
                                    float fD02 = n92Var.D0(f6) + fD0;
                                    for (int i9 = 0; i9 < 3; i9++) {
                                        float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) - (v62.A(((Number) ((um) list.get(i9)).e()).floatValue(), 0.1f, 1.0f) * Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)));
                                        long jFloatToRawIntBits = 4294967295L & Float.floatToRawIntBits(r6);
                                        n92.M(n92Var, j4, (Float.floatToRawIntBits(i9 * fD02) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(r3) & 4294967295L) | (Float.floatToRawIntBits(fD0) << 32), jFloatToRawIntBits | (Float.floatToRawIntBits(n92Var.D0(1.0f)) << 32), null, 0.0f, 240);
                                    }
                                    return dj9.a;
                                }
                            };
                            b33Var.k0(objP4);
                            l80.a(ll5VarD2, (h13) objP4, b33Var, 0);
                            f5 = f6;
                            j3 = j4;
                            z3 = z4;
                        }
                    } else {
                        zI = ((i5 & 7168) != 2048) | b33Var.i(list) | ((((57344 & i5) ^ 24576) <= 16384 && b33Var.f(j2)) || (i5 & 24576) == 16384);
                        objP4 = b33Var.P();
                        if (zI) {
                        }
                    }
                }
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new v13() { // from class: cf8
                    @Override // defpackage.v13
                    public final Object l(Object obj3, Object obj4) {
                        ((Integer) obj4).getClass();
                        gf8.p(ll5Var3, f, f2, f5, j3, z3, (lf1) obj3, o42.t0(i | 1), i2);
                        return dj9.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 3072;
        f4 = f3;
        if ((i & 24576) != 0) {
        }
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        if (b33Var.S(i5 & 1, (74899 & i5) == 74898)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void q(List list, ll5 ll5Var, float f, j71 j71Var, lf1 lf1Var, int i, int i2) {
        int i3;
        j71 j71Var2;
        int i4;
        ne1 ne1Var;
        do3 do3Var;
        int i5;
        hl3 hl3VarD;
        List list2 = list;
        ll5 ll5Var2 = ll5Var;
        ne1 ne1Var2 = t.M0;
        ne1 ne1Var3 = t.P0;
        ne1 ne1Var4 = t.N0;
        ne1 ne1Var5 = t.O0;
        nb0 nb0Var = t.n0;
        list2.getClass();
        ll5Var2.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1037717479);
        int i6 = 2;
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? b33Var.g(list2) : b33Var.i(list2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var.g(ll5Var2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var.d(f) ? 256 : 128;
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= b33Var.e(j71Var == null ? -1 : j71Var.ordinal()) ? 2048 : 1024;
        }
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            j71 j71Var3 = i7 != 0 ? j71.X : j71Var;
            ne1 ne1Var6 = ne1Var4;
            fk7 fk7VarB = hk7.b(f);
            if (list2.isEmpty()) {
                b33Var.b0(-532955060);
                int iOrdinal = j71Var3.ordinal();
                if (iOrdinal == 0) {
                    hl3 hl3VarJ = y32.J();
                    e86 e86Var = di3.a;
                    hl3VarD = um2.d(hl3VarJ, "queue_music");
                } else if (iOrdinal == 1) {
                    e86 e86Var2 = di3.a;
                    hl3VarD = wl1.f(null, "heart");
                } else if (iOrdinal == 2) {
                    hl3 hl3VarQ = ym8.q();
                    e86 e86Var3 = di3.a;
                    hl3VarD = um2.d(hl3VarQ, "offline");
                } else if (iOrdinal == 3) {
                    hl3 hl3VarU = l6a.u();
                    e86 e86Var4 = di3.a;
                    hl3VarD = um2.d(hl3VarU, "cached");
                } else if (iOrdinal == 4) {
                    hl3 hl3VarT = bi1.t();
                    e86 e86Var5 = di3.a;
                    hl3VarD = um2.d(hl3VarT, "backup");
                } else if (iOrdinal != 5) {
                    k91.d();
                    return;
                } else {
                    e86 e86Var6 = di3.a;
                    hl3VarD = wl1.f(null, "trending_up");
                }
                st3.c(bi1.h(rr5.B(ll5Var2, fk7VarB), ((k76) b33Var.k(i89.a)).b, oz.z), nb0Var, rw.Y(-1251897511, new yf0((Object) hl3VarD, (byte) 24), b33Var), b33Var, 3120, 4);
                b33Var.q(false);
            } else if (list2.size() == 1) {
                b33Var.b0(814116082);
                D((String) list2.get(0), ll5Var2, 0.0f, fk7VarB, b33Var, i3 & 112, 4);
                ll5Var2 = ll5Var2;
                b33Var.q(false);
            } else {
                int i8 = 0;
                b33Var.b0(814119235);
                ll5 ll5VarB = rr5.B(ll5Var2, fk7VarB);
                ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, ll5VarB);
                ff1.l.getClass();
                b33Var.e0();
                boolean z = b33Var.T;
                do3 do3Var2 = p74.W0;
                if (z) {
                    b33Var.l(do3Var2);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var5, ka1VarA);
                nl8.B(b33Var, ne1Var6, sb6VarM);
                fo0.t(iHashCode, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var2, ll5VarB2);
                b33Var.b0(2062539023);
                int i9 = 0;
                while (i9 < i6) {
                    ll5 ll5VarF = l68.f(new e84(1.0f, true), 1.0f);
                    el7 el7VarA = cl7.a(rw.c, t.s0, b33Var, i8);
                    int iHashCode2 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM2 = b33Var.m();
                    ll5 ll5VarB3 = bi1.B(b33Var, ll5VarF);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var2);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var5, el7VarA);
                    nl8.B(b33Var, ne1Var6, sb6VarM2);
                    fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
                    nl8.B(b33Var, ne1Var2, ll5VarB3);
                    b33Var.b0(-59715081);
                    int i10 = 0;
                    int i11 = 2;
                    while (i10 < i11) {
                        String str = (String) i81.M0((i9 * 2) + i10, list2);
                        if (str != null) {
                            b33Var.b0(-1851056808);
                            ne1 ne1Var7 = ne1Var6;
                            if (1.0f <= 0.0d) {
                                eq3.a("invalid weight; must be greater than zero");
                            }
                            b33 b33Var2 = b33Var;
                            ne1Var = ne1Var7;
                            do3Var = do3Var2;
                            i4 = 2;
                            D(str, l68.c(new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 1.0f), 0.0f, null, b33Var2, 384, 8);
                            b33Var = b33Var2;
                            b33Var.q(false);
                            i5 = i10;
                        } else {
                            i4 = i11;
                            ne1Var = ne1Var6;
                            do3Var = do3Var2;
                            b33Var.b0(-1850915572);
                            if (1.0f <= 0.0d) {
                                eq3.a("invalid weight; must be greater than zero");
                            }
                            i5 = i10;
                            st3.c(l68.c(new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 1.0f), nb0Var, oz.n, b33Var, 3120, 4);
                            b33Var.q(false);
                        }
                        i10 = i5 + 1;
                        list2 = list;
                        ne1Var6 = ne1Var;
                        do3Var2 = do3Var;
                        i11 = i4;
                    }
                    b33Var.q(false);
                    b33Var.q(true);
                    i9++;
                    list2 = list;
                    i8 = 0;
                    i6 = i11;
                }
                boolean z2 = i8;
                u06.w(b33Var, z2, true, z2);
            }
            j71Var2 = j71Var3;
        } else {
            b33Var.V();
            j71Var2 = j71Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new df8(list, ll5Var2, f, j71Var2, i, i2, (byte) 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void r(final oe0 oe0Var, final String str, boolean z, boolean z2, boolean z3, float f, lf1 lf1Var, final int i, final int i2) {
        int i3;
        final boolean z4;
        int i4;
        boolean z5;
        int i5;
        boolean z6;
        int i6;
        final float f2;
        final boolean z7;
        final boolean z8;
        zb7 zb7VarU;
        oe0Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1546575207);
        if ((i & 6) == 0) {
            i3 = (b33Var.g(oe0Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var.g(str) ? 32 : 16;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 384;
        } else {
            if ((i & 384) == 0) {
                z4 = z;
                i3 |= b33Var.h(z4) ? 256 : 128;
            }
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    z5 = z2;
                    i3 |= b33Var.h(z5) ? 2048 : 1024;
                }
                i5 = i2 & 8;
                if (i5 == 0) {
                    if ((i & 24576) == 0) {
                        z6 = z3;
                        i3 |= b33Var.h(z6) ? 16384 : 8192;
                    }
                    i6 = i3 | 1769472;
                    if (b33Var.S(i6 & 1, (599187 & i6) == 599186)) {
                        b33Var.V();
                        f2 = f;
                        z7 = z5;
                        z8 = z6;
                    } else {
                        if (i7 != 0) {
                            z4 = false;
                        }
                        if (i4 != 0) {
                            z5 = false;
                        }
                        boolean z9 = i5 != 0 ? false : z6;
                        D(str, oe0Var.b(), 8.0f, null, b33Var, ((i6 >> 3) & 14) | ((i6 >> 12) & 896), 8);
                        b33Var.b0(1908072411);
                        b33Var.q(false);
                        if (z4) {
                            b33Var.b0(200098618);
                            a(oe0Var, z5, b33Var, (i6 & 14) | ((i6 >> 6) & 112));
                        } else {
                            b33Var.b0(1908108123);
                        }
                        b33Var.q(false);
                        if (z9) {
                            b33Var.b0(200099856);
                            x(oe0Var, hk7.b(8.0f), b33Var, i6 & 14);
                        } else {
                            b33Var.b0(1908167643);
                        }
                        b33Var.q(false);
                        z7 = z5;
                        f2 = 8.0f;
                        z8 = z9;
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                        zb7VarU.d = new v13() { // from class: pe8
                            @Override // defpackage.v13
                            public final Object l(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                gf8.r(oe0Var, str, z4, z7, z8, f2, (lf1) obj, o42.t0(i | 1), i2);
                                return dj9.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i3 |= 24576;
                z6 = z3;
                i6 = i3 | 1769472;
                if (b33Var.S(i6 & 1, (599187 & i6) == 599186)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            z5 = z2;
            i5 = i2 & 8;
            if (i5 == 0) {
            }
            z6 = z3;
            i6 = i3 | 1769472;
            if (b33Var.S(i6 & 1, (599187 & i6) == 599186)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        z4 = z;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        z5 = z2;
        i5 = i2 & 8;
        if (i5 == 0) {
        }
        z6 = z3;
        i6 = i3 | 1769472;
        if (b33Var.S(i6 & 1, (599187 & i6) == 599186)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void s(int i, lf1 lf1Var, f13 f13Var, boolean z) {
        int i2;
        f13 f13Var2;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2122997533);
        byte b2 = 2;
        if ((i & 6) == 0) {
            i2 = (b33Var.i(f13Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            f13Var2 = f13Var;
            ah.f(f13Var2, t32.B(il5.b, aq5Var, b33Var, 54, 2), true, null, aq5Var, null, rw.Y(1366114945, new hs7((byte) 28), b33Var), b33Var, (i3 & 14) | 1597440 | ((i3 << 3) & 896), 40);
            z = true;
        } else {
            f13Var2 = f13Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ak5(f13Var2, z, i, b2);
        }
    }

    public static final void t(final oe0 oe0Var, final int i, final boolean z, final boolean z2, lf1 lf1Var, final int i2) {
        int i3;
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-2003280241);
        if ((i2 & 48) == 0) {
            i3 = (b33Var2.e(i) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var2.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var2.h(z2) ? 2048 : 1024;
        }
        if (!b33Var2.S(i3 & 1, (i3 & 1169) != 1168)) {
            b33Var = b33Var2;
            b33Var.V();
        } else if (z && z2) {
            b33Var2.b0(-1006959333);
            b33Var = b33Var2;
            p(null, 3.0f, 18.0f, 0.0f, 0L, false, b33Var, 432, 57);
            b33Var.q(false);
        } else if (z) {
            b33Var2.b0(-1150904637);
            hl3 hl3Var = tq1.g;
            e86 e86Var = di3.a;
            fi3.a(wl1.f(hl3Var, "play"), null, l68.m(il5.b, 24.0f), ((k76) b33Var2.k(i89.a)).e, b33Var2, 432, 0);
            b33Var = b33Var2;
            b33Var.q(false);
        } else {
            b33Var2.b0(-1150807452);
            z69.b(String.valueOf(i), null, ((k76) b33Var2.k(i89.a)).f, 0L, null, 0L, new k39(3), 0L, 0, false, 1, 0, ((dh9) b33Var2.k(i89.b)).k, b33Var2, 0, 24576, 113658);
            b33Var = b33Var2;
            b33Var.q(false);
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: ye8
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    gf8.t(oe0Var, i, z, z2, (lf1) obj, o42.t0(i2 | 1));
                    return dj9.a;
                }
            };
        }
    }

    public static final void u(int i, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1587776155);
        if (b33Var.S(i & 1, i != 0)) {
            long J = J(b33Var);
            il5 il5Var = il5.b;
            ll5 ll5VarH0 = rr5.h0(l68.h(l68.f(il5Var, 1.0f), 64.0f), 6.0f, 0.0f, 2);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH0);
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
            de0.a(bi1.h(rr5.B(l68.m(rr5.f0(il5Var, 6.0f), 48.0f), hk7.b(((ez4) b33Var.k(i89.c)).a ? 16.0f : 12.0f)), J, oz.z), b33Var, 0);
            ll5 ll5VarH02 = rr5.h0(new e84(1.0f, true), 6.0f, 0.0f, 2);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH02);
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
            o(null, b33Var, 0);
            o(null, b33Var, 0);
            b33Var.q(true);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new hs7(i, (byte) 29);
        }
    }

    public static final void v(final int i, final int i2, lf1 lf1Var, final ll5 ll5Var) {
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1630034636);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if (b33Var.S(i4 & 1, (i4 & 19) != 18)) {
            ll5Var = il5.b;
            y(l68.f(ll5Var, 1.0f), false, rw.Y(-1444602775, new x13() { // from class: ve8
                @Override // defpackage.x13
                public final Object d(Object obj, Object obj2, Object obj3) {
                    lf1 lf1Var2 = (lf1) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((la1) obj).getClass();
                    b33 b33Var2 = (b33) lf1Var2;
                    if (b33Var2.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                        for (int i5 = 0; i5 < i; i5++) {
                            gf8.u(0, b33Var2);
                        }
                    } else {
                        b33Var2.V();
                    }
                    return dj9.a;
                }
            }, b33Var), b33Var, 384, 2);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: af8
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(i2 | 1);
                    gf8.v(i, iT0, (lf1) obj, ll5Var);
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x027c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void w(String str, ll5 ll5Var, String str2, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i, int i2) {
        int i3;
        String str3;
        int i4;
        int i5;
        f13 f13Var3;
        int i6;
        f13 f13Var4;
        String str4;
        f13 f13Var5;
        f13 f13Var6;
        ll5 ll5Var2;
        zb7 zb7VarU;
        String str5;
        int i7;
        String str6;
        boolean z;
        boolean z2;
        str.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(768847693);
        if ((i & 6) == 0) {
            i3 = (b33Var.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i3 | 48;
        int i9 = i2 & 4;
        if (i9 != 0) {
            i8 = i3 | 432;
        } else {
            if ((i & 384) == 0) {
                str3 = str2;
                i8 |= b33Var.g(str3) ? 256 : 128;
            }
            i4 = i8 | 3072;
            i5 = i2 & 16;
            if (i5 == 0) {
                i4 = i8 | 27648;
            } else {
                if ((i & 24576) == 0) {
                    f13Var3 = f13Var;
                    i4 |= b33Var.i(f13Var3) ? 16384 : 8192;
                }
                i6 = i2 & 32;
                if (i6 == 0) {
                    if ((196608 & i) == 0) {
                        f13Var4 = f13Var2;
                        i4 |= b33Var.i(f13Var4) ? 131072 : 65536;
                    }
                    if (b33Var.S(i4 & 1, (74899 & i4) == 74898)) {
                        b33Var.V();
                        str4 = str3;
                        f13Var5 = f13Var3;
                        f13Var6 = f13Var4;
                        ll5Var2 = ll5Var;
                    } else {
                        if (i9 != 0) {
                            i7 = i6;
                            str5 = null;
                        } else {
                            str5 = str3;
                            i7 = i6;
                        }
                        if (i5 != 0) {
                            f13Var3 = null;
                        }
                        f13 f13Var7 = i7 != 0 ? null : f13Var4;
                        k76 k76Var = (k76) b33Var.k(i89.a);
                        Object objP = b33Var.P();
                        if (objP == kf1.a) {
                            objP = fo0.h(b33Var);
                        }
                        aq5 aq5Var = (aq5) objP;
                        il5 il5Var = il5.b;
                        f13 f13Var8 = f13Var7;
                        ll5 ll5VarI0 = rr5.i0(l68.f(il5Var, 1.0f).c(f13Var7 != null ? eh9.Y(il5Var, aq5Var, li7.a(false, 0.0f, k76Var.e, null, 251), false, null, null, f13Var7, 28) : il5Var), 20.0f, 12.0f, f13Var3 != null ? 8.0f : 20.0f, 12.0f);
                        el7 el7VarA = cl7.a(new ys(12.0f, true, new qi0((byte) 6)), t.t0, b33Var, 54);
                        int iHashCode = Long.hashCode(b33Var.U);
                        sb6 sb6VarM = b33Var.m();
                        ll5 ll5VarB = bi1.B(b33Var, ll5VarI0);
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
                        b33Var.b0(1620423176);
                        b33Var.q(false);
                        e84 e84Var = new e84(1.0f, true);
                        ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
                        f13 f13Var9 = f13Var3;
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
                        if (str5 == null || str5.length() == 0) {
                            str6 = str5;
                            ll5Var2 = il5Var;
                            z = false;
                            z2 = true;
                            b33Var.b0(-698487397);
                        } else {
                            b33Var.b0(-698576770);
                            ll5Var2 = il5Var;
                            z2 = true;
                            z = false;
                            z69.b(str5, null, k76Var.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(i89.b)).l, b33Var, (i4 >> 6) & 14, 24960, 110586);
                            str6 = str5;
                            b33Var = b33Var;
                        }
                        b33Var.q(z);
                        b33 b33Var2 = b33Var;
                        z69.b(str, null, k76Var.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(i89.b)).b, b33Var2, i4 & 14, 24960, 110586);
                        b33Var = b33Var2;
                        b33Var.q(z2);
                        if (f13Var9 != null) {
                            b33Var.b0(1853397649);
                            m(un9.i(R.string.spec_play_all, b33Var), f13Var9, null, 0L, b33Var, (i4 >> 9) & 112, 12);
                            f13Var5 = f13Var9;
                        } else {
                            f13Var5 = f13Var9;
                            b33Var.b0(1620813777);
                        }
                        b33Var.q(z);
                        if (f13Var8 != null) {
                            b33Var.b0(1620845118);
                            hl3 hl3VarY = yd5.y();
                            e86 e86Var = di3.a;
                            fi3.a(um2.d(hl3VarY, "arrow_forward"), null, l68.m(ll5Var2, 24.0f), k76Var.f, b33Var, 432, 0);
                        } else {
                            b33Var.b0(1620924881);
                        }
                        b33Var.q(z);
                        b33Var.q(z2);
                        str4 = str6;
                        f13Var6 = f13Var8;
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                        zb7VarU.d = new nm((Object) str, ll5Var2, (Object) str4, (w13) f13Var5, (w13) f13Var6, i, i2, (byte) 4);
                        return;
                    }
                    return;
                }
                i4 |= 196608;
                f13Var4 = f13Var2;
                if (b33Var.S(i4 & 1, (74899 & i4) == 74898)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            f13Var3 = f13Var;
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            f13Var4 = f13Var2;
            if (b33Var.S(i4 & 1, (74899 & i4) == 74898)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        str3 = str2;
        i4 = i8 | 3072;
        i5 = i2 & 16;
        if (i5 == 0) {
        }
        f13Var3 = f13Var;
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        f13Var4 = f13Var2;
        if (b33Var.S(i4 & 1, (74899 & i4) == 74898)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void x(oe0 oe0Var, fk7 fk7Var, lf1 lf1Var, int i) {
        int i2;
        oe0Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1316451903);
        if ((i & 6) == 0) {
            i2 = (b33Var.g(oe0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.g(fk7Var) ? 32 : 16;
        }
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            b33Var.X();
            if ((i & 1) != 0 && !b33Var.B()) {
                b33Var.V();
            }
            b33Var.r();
            ll5 ll5VarB = oe0Var.b();
            rb2 rb2Var = i89.a;
            de0.a(bi1.j(ll5VarB, 2.0f, ((k76) b33Var.k(rb2Var)).e, fk7Var), b33Var, 0);
            nb0 nb0Var = t.j0;
            il5 il5Var = il5.b;
            ll5 ll5VarH = bi1.h(rr5.B(l68.m(rr5.f0(oe0Var.a(il5Var, nb0Var), 4.0f), 18.0f), hk7.b(4.0f)), ((k76) b33Var.k(rb2Var)).e, oz.z);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH);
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
            nl8.B(b33Var, t.M0, ll5VarB2);
            e86 e86Var = di3.a;
            fi3.a(wl1.f(null, "check"), null, l68.m(il5Var, 14.0f), ((k76) b33Var.k(rb2Var)).a, b33Var, 432, 0);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r(oe0Var, fk7Var, i, (byte) 27);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void y(final ll5 ll5Var, boolean z, ce1 ce1Var, lf1 lf1Var, final int i, final int i2) {
        int i3;
        boolean z2;
        int i4;
        final ce1 ce1Var2;
        final boolean z3;
        zb7 zb7VarU;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-495858619);
        if ((i & 6) == 0) {
            i3 = i | (b33Var.g(ll5Var) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i3 |= b33Var.h(z2) ? 32 : 16;
            }
            i4 = i3;
            if (b33Var.S(i4 & 1, (i4 & 147) == 146)) {
                ce1Var2 = ce1Var;
                b33Var.V();
                z3 = z2;
            } else {
                boolean z4 = i5 != 0 ? true : z2;
                up3 up3VarL = k02.l(k02.P("shimmer", b33Var, 0), 0.0f, 1050.0f, rw.J(rw.h0(1050, 0, ec2.c, 2), null, 0L, 6), "sweep", b33Var, 29112, 0);
                boolean z5 = ((ez4) b33Var.k(i89.c)).a;
                boolean z6 = z4;
                ll5 ll5VarD = yd5.D(ll5Var, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 983039);
                boolean zG = b33Var.g(up3VarL) | b33Var.h(z5) | ((i4 & 112) == 32);
                Object objP = b33Var.P();
                if (zG || objP == kf1.a) {
                    objP = new tk((byte) 3, up3VarL, z5, z6);
                    b33Var.k0(objP);
                }
                ll5 ll5VarM = y06.M(ll5VarD, (h13) objP);
                ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarM);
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
                ce1Var2 = ce1Var;
                ce1Var2.d(ma1.b, b33Var, 54);
                b33Var.q(true);
                z3 = z6;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new v13() { // from class: re8
                    @Override // defpackage.v13
                    public final Object l(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        gf8.y(ll5Var, z3, ce1Var2, (lf1) obj, o42.t0(i | 1), i2);
                        return dj9.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 48;
        z2 = z;
        i4 = i3;
        if (b33Var.S(i4 & 1, (i4 & 147) == 146)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void z(final boolean z, final boolean z2, boolean z3, final boolean z4, final boolean z5, lf1 lf1Var, final int i, final int i2) {
        boolean z6;
        int i3;
        final boolean z7;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1054697149);
        int i4 = i | (b33Var.h(z) ? 4 : 2) | (b33Var.h(z2) ? 32 : 16);
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
            z6 = z3;
        } else {
            z6 = z3;
            i3 = i4 | (b33Var.h(z6) ? 256 : 128);
        }
        int i6 = i3 | (b33Var.h(z4) ? 2048 : 1024) | (b33Var.h(z5) ? 16384 : 8192) | 196608;
        if (b33Var.S(i6 & 1, (74899 & i6) != 74898)) {
            boolean z8 = i5 != 0 ? false : z6;
            if (z) {
                b33Var.b0(48328197);
                e86 e86Var = di3.a;
                I(di3.a("heart_filled", new qy(null, (byte) 0)), b33Var, 0);
            } else {
                b33Var.b0(1498206783);
            }
            b33Var.q(false);
            if (z2) {
                b33Var.b0(48329892);
                hl3 hl3VarF = f72.F();
                e86 e86Var2 = di3.a;
                I(di3.a("explicit", new qy(hl3VarF, (byte) 1)), b33Var, 0);
            } else {
                b33Var.b0(1498258367);
            }
            b33Var.q(false);
            if (z8) {
                b33Var.b0(48331595);
                I(o32.M(), b33Var, 0);
            } else {
                b33Var.b0(1498317887);
            }
            b33Var.q(false);
            if (z4) {
                b33Var.b0(48334067);
                ll5 ll5VarM = l68.m(rr5.j0(il5.b, 0.0f, 0.0f, 2.0f, 0.0f, 11), 14.0f);
                b85 b85VarC = de0.c(t.n0, false);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarM);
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
                r55.b(null, 14.0f, 0L, b33Var, 48, 5);
                b33Var.q(true);
                b33Var.q(false);
            } else if (z5) {
                b33Var.b0(48338307);
                hl3 hl3VarQ = ym8.q();
                e86 e86Var3 = di3.a;
                I(di3.a("offline", new qy(hl3VarQ, (byte) 1)), b33Var, 0);
                b33Var.q(false);
            } else {
                b33Var.b0(1498674015);
                b33Var.q(false);
            }
            z7 = z8;
        } else {
            b33Var.V();
            z7 = z6;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(z, z2, z7, z4, z5, i, i2) { // from class: xe8
                public final /* synthetic */ boolean X;
                public final /* synthetic */ boolean Y;
                public final /* synthetic */ boolean Z;
                public final /* synthetic */ boolean h0;
                public final /* synthetic */ boolean i0;
                public final /* synthetic */ byte j0;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.j0 = i2;
                }

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(1);
                    gf8.z(this.X, this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT0, this.j0);
                    return dj9.a;
                }
            };
        }
    }
}
