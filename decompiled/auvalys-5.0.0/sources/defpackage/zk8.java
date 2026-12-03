package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zk8 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ zk8(zq5 zq5Var, k76 k76Var, zq5 zq5Var2, zq5 zq5Var3) {
        this.X = (byte) 3;
        this.Z = zq5Var;
        this.h0 = k76Var;
        this.Y = zq5Var2;
        this.i0 = zq5Var3;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        int i;
        boolean z;
        long j;
        ne1 ne1Var = t.M0;
        ne1 ne1Var2 = t.P0;
        ne1 ne1Var3 = t.N0;
        ne1 ne1Var4 = t.O0;
        k76 k76Var = (k76) this.Z;
        aj0 aj0Var = (aj0) this.h0;
        pj8 pj8Var = (pj8) this.i0;
        pj8 pj8Var2 = (pj8) this.Y;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        mb0 mb0Var = t.s0;
        ((la1) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            n69 n69Var = aq.j0;
            String str = (String) pj8Var.getValue();
            n69Var.getClass();
            aq aqVarV = n69.v(str);
            boolean zE = b33Var.e(aqVarV.ordinal());
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zE || objP == zh0Var) {
                objP = dx2.a(aqVarV);
                b33Var.k0(objP);
            }
            aw2 aw2Var = (aw2) objP;
            l89.a.a(un9.i(R.string.look_font, b33Var), b33Var, 48);
            il5 il5Var = il5.b;
            d6.j(b33Var, l68.h(il5Var, 12.0f));
            ax2 ax2Var = new ax2(v62.B((((Number) pj8Var2.getValue()).intValue() * 100) + 400, 100, 900));
            z69.b("Auvalys", null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, new b89(0L, hk8.h(28), new ax2(v62.B((((Number) pj8Var2.getValue()).intValue() * 100) + 700, 100, 900)), aw2Var, 0L, null, 0, 0L, null, 16777177), b33Var, 6, 0, 131066);
            z69.b(un9.i(R.string.look_font_pangram, b33Var), null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, new b89(0L, hk8.h(16), ax2Var, aw2Var, 0L, null, 0, hk8.h(22), null, 16646105), b33Var, 0, 0, 131066);
            z69.b("Aa Bb Cc 0123456789", null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, new b89(0L, hk8.h(16), ax2Var, aw2Var, 0L, null, 0, 0L, null, 16777177), b33Var, 6, 0, 131066);
            b33 b33Var2 = b33Var;
            ll5 ll5VarG = st3.G(wl1.h(il5Var, 12.0f, b33Var2, il5Var, 1.0f), st3.E(b33Var2), true, false);
            el7 el7VarA = cl7.a(new ys(8.0f, true, new qi0((byte) 6)), mb0Var, b33Var2, 6);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarG);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z2 = b33Var2.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var4, el7VarA);
            nl8.B(b33Var2, ne1Var3, sb6VarM);
            fo0.t(iHashCode, b33Var2, ne1Var2, b33Var2);
            nl8.B(b33Var2, ne1Var, ll5VarB);
            b33Var2.b0(471202644);
            Iterator it = aq.n0.iterator();
            while (it.hasNext()) {
                aq aqVar = (aq) it.next();
                boolean zE2 = b33Var2.e(aqVar.ordinal());
                Object objP2 = b33Var2.P();
                if (zE2 || objP2 == zh0Var) {
                    objP2 = dx2.a(aqVar);
                    b33Var2.k0(objP2);
                }
                aw2 aw2Var2 = (aw2) objP2;
                boolean z3 = aqVar == aqVarV;
                ll5 ll5VarB2 = rr5.B(il5Var, hk7.a(50));
                if (z3) {
                    i = 50;
                    z = z3;
                    j = k76Var.k;
                } else {
                    i = 50;
                    z = z3;
                    j = k76Var.c;
                }
                Iterator it2 = it;
                ne1 ne1Var5 = ne1Var;
                ne1 ne1Var6 = ne1Var2;
                ll5 ll5VarJ = bi1.j(bi1.h(ll5VarB2, j, oz.z), z ? 1.5f : 0.0f, z ? k76Var.e : 0L, hk7.a(i));
                boolean zI = b33Var2.i(aj0Var) | b33Var2.e(aqVar.ordinal());
                Object objP3 = b33Var2.P();
                if (zI || objP3 == zh0Var) {
                    objP3 = new w78(aj0Var, aqVar, (byte) 19);
                    b33Var2.k0(objP3);
                }
                ll5 ll5VarG0 = rr5.g0(eh9.Z(ll5VarJ, false, null, null, (f13) objP3, 15), 14.0f, 8.0f);
                b85 b85VarC = de0.c(t.j0, false);
                int iHashCode2 = Long.hashCode(b33Var2.U);
                sb6 sb6VarM2 = b33Var2.m();
                ll5 ll5VarB3 = bi1.B(b33Var2, ll5VarG0);
                ff1.l.getClass();
                b33Var2.e0();
                if (b33Var2.T) {
                    b33Var2.l(do3Var);
                } else {
                    b33Var2.n0();
                }
                nl8.B(b33Var2, ne1Var4, b85VarC);
                nl8.B(b33Var2, ne1Var3, sb6VarM2);
                fo0.t(iHashCode2, b33Var2, ne1Var6, b33Var2);
                nl8.B(b33Var2, ne1Var5, ll5VarB3);
                b33 b33Var3 = b33Var2;
                z69.b(aqVar.h0, null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 1, 0, new b89(0L, hk8.h(14), ax2.j0, aw2Var2, 0L, null, 0, 0L, null, 16777177), b33Var3, 0, 24576, 114682);
                b33Var2 = b33Var3;
                b33Var2.q(true);
                ne1Var2 = ne1Var6;
                ne1Var = ne1Var5;
                it = it2;
            }
            ne1 ne1Var7 = ne1Var;
            ne1 ne1Var8 = ne1Var2;
            b33Var2.q(false);
            b33Var2.q(true);
            d6.j(b33Var2, l68.h(il5Var, 6.0f));
            String str2 = aqVarV.i0;
            rb2 rb2Var = i89.b;
            z69.b(str2, null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var2.k(rb2Var)).j, 0L, 0L, ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var2, 0, 0, 131066);
            ll5 ll5VarH = wl1.h(il5Var, 16.0f, b33Var2, il5Var, 1.0f);
            mb0 mb0Var2 = t.t0;
            us usVar = rw.c;
            el7 el7VarA2 = cl7.a(usVar, mb0Var2, b33Var2, 48);
            int iHashCode3 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM3 = b33Var2.m();
            ll5 ll5VarB4 = bi1.B(b33Var2, ll5VarH);
            ff1.l.getClass();
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var4, el7VarA2);
            nl8.B(b33Var2, ne1Var3, sb6VarM3);
            fo0.t(iHashCode3, b33Var2, ne1Var8, b33Var2);
            nl8.B(b33Var2, ne1Var7, ll5VarB4);
            String strI = un9.i(R.string.look_font_weight, b33Var2);
            b89 b89Var = ((dh9) b33Var2.k(rb2Var)).d;
            long j2 = k76Var.e;
            if (1.0f <= 0.0d) {
                eq3.a("invalid weight; must be greater than zero");
            }
            z69.b(strI, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), j2, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var2, 0, 0, 131064);
            int iIntValue2 = ((Number) pj8Var2.getValue()).intValue();
            z69.b(iIntValue2 != -3 ? iIntValue2 != -2 ? iIntValue2 != -1 ? iIntValue2 != 1 ? iIntValue2 != 2 ? iIntValue2 != 3 ? "Default" : "Black" : "Bold" : "Medium" : "Slightly light" : "Light" : "Thin", null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(rb2Var)).e, b33Var2, 0, 0, 131066);
            b33Var2.q(true);
            float fIntValue = ((Number) pj8Var2.getValue()).intValue();
            boolean zI2 = b33Var2.i(aj0Var);
            Object objP4 = b33Var2.P();
            if (zI2 || objP4 == zh0Var) {
                objP4 = new sf4(aj0Var, (byte) 5);
                b33Var2.k0(objP4);
            }
            rw.b(fIntValue, (h13) objP4, null, new x31(-3.0f, 3.0f), 5, false, null, 0L, 0L, 0L, b33Var2, 24576, 4068);
            ll5 ll5VarF = l68.f(il5Var, 1.0f);
            el7 el7VarA3 = cl7.a(usVar, mb0Var, b33Var2, 0);
            int iHashCode4 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM4 = b33Var2.m();
            ll5 ll5VarB5 = bi1.B(b33Var2, ll5VarF);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var4, el7VarA3);
            nl8.B(b33Var2, ne1Var3, sb6VarM4);
            fo0.t(iHashCode4, b33Var2, ne1Var8, b33Var2);
            nl8.B(b33Var2, ne1Var7, ll5VarB5);
            String strI2 = un9.i(R.string.look_weight_thin, b33Var2);
            b89 b89Var2 = ((dh9) b33Var2.k(rb2Var)).j;
            long j3 = k76Var.f;
            if (1.0f <= 0.0d) {
                eq3.a("invalid weight; must be greater than zero");
            }
            b33 b33Var4 = b33Var2;
            z69.b(strI2, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), j3, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var2, b33Var4, 0, 0, 131064);
            z69.b(un9.i(R.string.look_weight_thick, b33Var2), null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(rb2Var)).j, b33Var4, 0, 0, 131066);
            wl1.v(b33Var2, true, il5Var, 12.0f, b33Var2);
            ll5 ll5VarJ2 = bi1.j(rr5.B(l68.h(l68.f(il5Var, 1.0f), 44.0f), hk7.a(50)), 1.0f, k76Var.g, hk7.a(50));
            boolean zI3 = b33Var2.i(aj0Var);
            Object objP5 = b33Var2.P();
            if (zI3 || objP5 == zh0Var) {
                objP5 = new mr(aj0Var, (byte) 1);
                b33Var2.k0(objP5);
            }
            ll5 ll5VarZ = eh9.Z(ll5VarJ2, false, null, null, (f13) objP5, 15);
            b85 b85VarC2 = de0.c(t.n0, false);
            int iHashCode5 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM5 = b33Var2.m();
            ll5 ll5VarB6 = bi1.B(b33Var2, ll5VarZ);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var4, b85VarC2);
            nl8.B(b33Var2, ne1Var3, sb6VarM5);
            fo0.t(iHashCode5, b33Var2, ne1Var8, b33Var2);
            nl8.B(b33Var2, ne1Var7, ll5VarB6);
            z69.b(un9.i(R.string.look_font_reset, b33Var2), null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(rb2Var)).k, b33Var2, 0, 0, 131066);
            b33Var2.q(true);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        Object obj4;
        byte b = this.X;
        do3 do3Var = p74.W0;
        zh0 zh0Var = kf1.a;
        dj9 dj9Var = dj9.a;
        byte b2 = 16;
        il5 il5Var = il5.b;
        Object obj5 = this.Y;
        Object obj6 = this.Z;
        Object obj7 = this.i0;
        Object obj8 = this.h0;
        switch (b) {
            case 0:
                List list = (List) obj6;
                h13 h13Var = (h13) obj8;
                ob6 ob6Var = (ob6) obj7;
                zq5 zq5Var = (zq5) obj5;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    Iterator it = ob6.Z.iterator();
                    while (it.hasNext()) {
                        ob6 ob6Var2 = (ob6) it.next();
                        String strI = un9.i(((Number) list.get(ob6Var2.ordinal())).intValue(), b33Var);
                        boolean zG = b33Var.g(h13Var) | b33Var.e(ob6Var2.ordinal());
                        Object objP = b33Var.P();
                        if (zG || objP == zh0Var) {
                            objP = new i56((Object) h13Var, (Object) ob6Var2, (Object) zq5Var, (byte) 27);
                            b33Var.k0(objP);
                        }
                        gf8.G(strI, (f13) objP, Boolean.valueOf(ob6Var2 == ob6Var), false, b33Var, 0, 24);
                    }
                } else {
                    b33Var.V();
                }
                return dj9Var;
            case 1:
                k76 k76Var = (k76) obj6;
                in8 in8Var = (in8) obj8;
                xq2 xq2Var = (xq2) obj7;
                zq5 zq5Var2 = (zq5) obj5;
                la1 la1Var = (la1) obj;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                la1Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((b33) lf1Var2).g(la1Var) ? 4 : 2;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    ll5 ll5VarA = la1Var.a(l68.f(il5Var, 1.0f), 1.0f, true);
                    z46 z46VarJ = rr5.j(16.0f, 0.0f, 16.0f, 16.0f, 2);
                    ys ysVar = new ys(12.0f, true, new qi0((byte) 6));
                    boolean zG2 = b33Var2.g(k76Var) | b33Var2.g(in8Var) | b33Var2.g(xq2Var);
                    Object objP2 = b33Var2.P();
                    if (zG2 || objP2 == zh0Var) {
                        wx9 wx9Var = new wx9(k76Var, in8Var, xq2Var, zq5Var2, (byte) 1);
                        b33Var2.k0(wx9Var);
                        objP2 = wx9Var;
                    }
                    e32.b(ll5VarA, null, z46VarJ, false, ysVar, null, null, false, null, (h13) objP2, b33Var2, 24960, 490);
                } else {
                    b33Var2.V();
                }
                return dj9Var;
            case 2:
                k76 k76Var2 = (k76) obj6;
                im1 im1Var = (im1) obj8;
                bq bqVar = (bq) obj7;
                pj8 pj8Var = (pj8) obj5;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var3 = (b33) lf1Var3;
                if (b33Var3.S(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    ll5 ll5VarG0 = rr5.g0(l68.f(il5Var, 1.0f), 32.0f, 40.0f);
                    ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var3, 48);
                    int iHashCode = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM = b33Var3.m();
                    ll5 ll5VarB = bi1.B(b33Var3, ll5VarG0);
                    ff1.l.getClass();
                    b33Var3.e0();
                    if (b33Var3.T) {
                        b33Var3.l(do3Var);
                    } else {
                        b33Var3.n0();
                    }
                    nl8.B(b33Var3, t.O0, ka1VarA);
                    nl8.B(b33Var3, t.N0, sb6VarM);
                    nl8.B(b33Var3, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var3);
                    nl8.B(b33Var3, t.M0, ll5VarB);
                    gb8 gb8Var = ((x19) pj8Var.getValue()).c;
                    gb8Var.getClass();
                    if (gb8Var != gb8.j0) {
                        gb8 gb8Var2 = gb8.i0;
                    }
                    z69.b(un9.i(gb8Var == gb8.k0 ? R.string.temu_err_full : gb8Var == gb8.l0 ? R.string.temu_err_too_many : ua8.b(gb8Var), b33Var3), null, k76Var2.e, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var3.k(i89.b)).d, b33Var3, 0, 0, 130042);
                    String strK = wl1.k(12.0f, R.string.temu_retry, b33Var3, b33Var3, il5Var);
                    boolean zI = b33Var3.i(im1Var) | b33Var3.i(bqVar);
                    Object objP3 = b33Var3.P();
                    if (zI || objP3 == zh0Var) {
                        objP3 = new n8(im1Var, bqVar, (byte) 2);
                        b33Var3.k0(objP3);
                    }
                    gf8.m(strK, (f13) objP3, null, 0L, b33Var3, 0, 12);
                    b33Var3.q(true);
                } else {
                    b33Var3.V();
                }
                return dj9Var;
            case 3:
                pj8 pj8Var2 = (pj8) obj6;
                k76 k76Var3 = (k76) obj8;
                zq5 zq5Var3 = (zq5) obj5;
                zq5 zq5Var4 = (zq5) obj7;
                lf1 lf1Var4 = (lf1) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var4 = (b33) lf1Var4;
                if (!b33Var4.S(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    b33Var4.V();
                } else if (((hb8) pj8Var2.getValue()) != null) {
                    b33Var4.b0(-711226346);
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode2 = Long.hashCode(b33Var4.U);
                    sb6 sb6VarM2 = b33Var4.m();
                    ll5 ll5VarB2 = bi1.B(b33Var4, il5Var);
                    ff1.l.getClass();
                    b33Var4.e0();
                    if (b33Var4.T) {
                        b33Var4.l(do3Var);
                    } else {
                        b33Var4.n0();
                    }
                    nl8.B(b33Var4, t.O0, b85VarC);
                    nl8.B(b33Var4, t.N0, sb6VarM2);
                    nl8.B(b33Var4, t.P0, Integer.valueOf(iHashCode2));
                    nl8.y(b33Var4);
                    nl8.B(b33Var4, t.M0, ll5VarB2);
                    e86 e86Var = di3.a;
                    hl3 hl3VarF = wl1.f(null, "more_horiz");
                    String strI2 = un9.i(R.string.library_more, b33Var4);
                    long j = k76Var3.e;
                    Object objP4 = b33Var4.P();
                    if (objP4 == zh0Var) {
                        objP4 = new xm8(zq5Var3, (byte) 15);
                        b33Var4.k0(objP4);
                    }
                    gf8.c(24576, 4, j, b33Var4, (f13) objP4, hl3VarF, strI2, false);
                    boolean zBooleanValue = ((Boolean) zq5Var3.getValue()).booleanValue();
                    Object objP5 = b33Var4.P();
                    if (objP5 == zh0Var) {
                        objP5 = new xm8(zq5Var3, b2);
                        b33Var4.k0(objP5);
                    }
                    qv3.e(zBooleanValue, (f13) objP5, 0.0f, rw.Y(950181762, new sk8(zq5Var3, zq5Var4, (byte) 1), b33Var4), b33Var4, 3120);
                    b33Var4.q(true);
                    b33Var4.q(false);
                } else {
                    b33Var4.b0(-710728548);
                    b33Var4.q(false);
                }
                return dj9Var;
            case 4:
                k76 k76Var4 = (k76) obj6;
                s09 s09Var = (s09) obj8;
                String str = (String) obj7;
                Context context = (Context) obj5;
                lf1 lf1Var5 = (lf1) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var5 = (b33) lf1Var5;
                if (b33Var5.S(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 4.0f, 0.0f, 20.0f, 5);
                    ka1 ka1VarA2 = ia1.a(rw.e, t.w0, b33Var5, 48);
                    int iHashCode3 = Long.hashCode(b33Var5.U);
                    sb6 sb6VarM3 = b33Var5.m();
                    ll5 ll5VarB3 = bi1.B(b33Var5, ll5VarJ0);
                    ff1.l.getClass();
                    b33Var5.e0();
                    if (b33Var5.T) {
                        b33Var5.l(do3Var);
                    } else {
                        b33Var5.n0();
                    }
                    nl8.B(b33Var5, t.O0, ka1VarA2);
                    nl8.B(b33Var5, t.N0, sb6VarM3);
                    nl8.B(b33Var5, t.P0, Integer.valueOf(iHashCode3));
                    nl8.y(b33Var5);
                    nl8.B(b33Var5, t.M0, ll5VarB3);
                    String strI3 = un9.i(R.string.temu_invite_title, b33Var5);
                    rb2 rb2Var = i89.b;
                    z69.b(strI3, rr5.h0(l68.f(il5Var, 1.0f), 20.0f, 0.0f, 2), k76Var4.e, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var5.k(rb2Var)).b, b33Var5, 48, 0, 130040);
                    d6.j(b33Var5, l68.h(il5Var, 4.0f));
                    z69.b(un9.j(R.string.temu_invite_count, new Object[]{Integer.valueOf(s09Var.e.size()), 10}, b33Var5), null, k76Var4.f, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var5.k(rb2Var)).e, b33Var5, 0, 0, 130042);
                    d6.j(b33Var5, l68.h(il5Var, 18.0f));
                    String strN = s09Var.b;
                    strN.getClass();
                    if (strN.length() == 8) {
                        strN = u06.n(strN.substring(0, 4), " ", strN.substring(4));
                    }
                    z69.b(strN, null, k76Var4.e, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89.a(((dh9) b33Var5.k(rb2Var)).m, 0L, hk8.h(40), null, null, null, "tnum", hk8.h(2), null, 0, hk8.h(46), null, 0, 16645949), b33Var5, 0, 24576, 114682);
                    d6.j(b33Var5, l68.h(il5Var, 18.0f));
                    l80.k(str, l68.m(il5Var, 208.0f), b33Var5, 48);
                    String strK2 = wl1.k(22.0f, R.string.temu_invite_share, b33Var5, b33Var5, il5Var);
                    ll5 ll5VarH0 = rr5.h0(il5Var, 20.0f, 0.0f, 2);
                    boolean zI2 = b33Var5.i(context) | b33Var5.g(str);
                    Object objP6 = b33Var5.P();
                    if (zI2 || objP6 == zh0Var) {
                        objP6 = new ru(context, str, (byte) 3);
                        b33Var5.k0(objP6);
                    }
                    l80.o(strK2, false, false, ll5VarH0, (f13) objP6, b33Var5, 3072, 6);
                    String strK3 = wl1.k(10.0f, R.string.temu_invite_copy, b33Var5, b33Var5, il5Var);
                    ll5 ll5VarH02 = rr5.h0(l68.f(il5Var, 1.0f), 20.0f, 0.0f, 2);
                    e86 e86Var2 = di3.a;
                    hl3 hl3VarF2 = wl1.f(null, "copy");
                    boolean zI3 = b33Var5.i(context) | b33Var5.i(s09Var);
                    Object objP7 = b33Var5.P();
                    if (zI3 || objP7 == zh0Var) {
                        objP7 = new w78(context, s09Var, (byte) 12);
                        b33Var5.k0(objP7);
                    }
                    n62.e(strK3, ll5VarH02, hl3VarF2, 52.0f, (f13) objP7, b33Var5, 24624, 8);
                    b33Var5.q(true);
                } else {
                    b33Var5.V();
                }
                return dj9Var;
            case 5:
                nb8 nb8Var = (nb8) obj6;
                rc4 rc4Var = (rc4) obj8;
                h69 h69Var = (h69) obj7;
                gy5 gy5Var = (gy5) obj5;
                ll5 ll5Var = (ll5) obj;
                ((Integer) obj3).getClass();
                b33 b33Var6 = (b33) ((lf1) obj2);
                b33Var6.b0(-84507373);
                boolean zBooleanValue2 = ((Boolean) b33Var6.k(jg1.A)).booleanValue();
                boolean zH = b33Var6.h(zBooleanValue2);
                Object objP8 = b33Var6.P();
                if (zH || objP8 == zh0Var) {
                    objP8 = new qq1(zBooleanValue2);
                    b33Var6.k0(objP8);
                }
                qq1 qq1Var = (qq1) objP8;
                boolean z = nb8Var.a != 16;
                if (((hc4) ((xy9) b33Var6.k(jg1.w))).a() && rc4Var.b() && q79.c(h69Var.b) && z) {
                    b33Var6.b0(-707487962);
                    cp cpVar = h69Var.a;
                    q79 q79Var = new q79(h69Var.b);
                    boolean zI4 = b33Var6.i(qq1Var);
                    Object objP9 = b33Var6.P();
                    if (zI4 || objP9 == zh0Var) {
                        objP9 = new c07((Object) qq1Var, (ek1) null, (byte) 9);
                        b33Var6.k0(objP9);
                    }
                    mj7.X(cpVar, q79Var, (v13) objP9, b33Var6);
                    boolean zI5 = b33Var6.i(qq1Var) | b33Var6.i(gy5Var) | b33Var6.g(h69Var) | b33Var6.i(rc4Var) | b33Var6.g(nb8Var);
                    Object objP10 = b33Var6.P();
                    if (zI5 || objP10 == zh0Var) {
                        aa aaVar = new aa((Object) qq1Var, (Object) gy5Var, (Object) h69Var, (Object) rc4Var, (Object) nb8Var, (byte) 17);
                        b33Var6.k0(aaVar);
                        objP10 = aaVar;
                    }
                    Object objM = y06.M(ll5Var, (h13) objP10);
                    b33Var6.q(false);
                    obj4 = objM;
                } else {
                    b33Var6.b0(-705473241);
                    b33Var6.q(false);
                    obj4 = il5Var;
                }
                b33Var6.q(false);
                return obj4;
            case 6:
                return e(obj, obj2, obj3);
            default:
                k76 k76Var5 = (k76) obj8;
                String str2 = (String) obj7;
                List<g76> list2 = (List) obj6;
                String str3 = (String) obj5;
                lf1 lf1Var6 = (lf1) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var7 = (b33) lf1Var6;
                if (b33Var7.S(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    ka1 ka1VarA3 = ia1.a(rw.e, t.v0, b33Var7, 0);
                    int iHashCode4 = Long.hashCode(b33Var7.U);
                    sb6 sb6VarM4 = b33Var7.m();
                    ll5 ll5VarB4 = bi1.B(b33Var7, il5Var);
                    ff1.l.getClass();
                    b33Var7.e0();
                    if (b33Var7.T) {
                        b33Var7.l(do3Var);
                    } else {
                        b33Var7.n0();
                    }
                    nl8.B(b33Var7, t.O0, ka1VarA3);
                    nl8.B(b33Var7, t.N0, sb6VarM4);
                    nl8.B(b33Var7, t.P0, Integer.valueOf(iHashCode4));
                    nl8.y(b33Var7);
                    nl8.B(b33Var7, t.M0, ll5VarB4);
                    z69.b(str2, null, k76Var5.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var7.k(i89.b)).e, 0L, 0L, ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var7, 0, 0, 131066);
                    b33Var7.b0(-103915553);
                    for (g76 g76Var : list2) {
                        String str4 = (String) g76Var.X;
                        String str5 = (String) g76Var.Y;
                        d6.j(b33Var7, l68.h(il5Var, 8.0f));
                        ap apVar = new ap();
                        int iG = apVar.g(new ke8(0L, 0L, ax2.k0, (ww2) null, (xw2) null, (aw2) null, (String) null, 0L, (la0) null, (m69) null, (vw4) null, 0L, (l49) null, (g08) null, 65531));
                        try {
                            apVar.c(str4 + ": ");
                            apVar.e(iG);
                            apVar.c(String.format(str3, Arrays.copyOf(new Object[]{str4}, 1)).concat(" "));
                            int iF = apVar.f(new mj4(str5, new h79(new ke8(k76Var5.h, 0L, (ax2) null, (ww2) null, (xw2) null, (aw2) null, (String) null, 0L, (la0) null, (m69) null, (vw4) null, 0L, l49.c, (g08) null, 61438), null, null, null), null));
                            try {
                                apVar.c(rp8.m0(str5, "https://"));
                                apVar.e(iF);
                                z69.c(apVar.h(), null, k76Var5.e, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, b89.a(((dh9) b33Var7.k(i89.b)).e, 0L, 0L, ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var7, 0, 0, 262138);
                            } catch (Throwable th) {
                                apVar.e(iF);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            apVar.e(iG);
                            throw th2;
                        }
                    }
                    b33Var7.q(false);
                    b33Var7.q(true);
                } else {
                    b33Var7.V();
                }
                return dj9Var;
        }
    }

    public /* synthetic */ zk8(k76 k76Var, String str, List list, String str2) {
        this.X = (byte) 7;
        this.h0 = k76Var;
        this.i0 = str;
        this.Z = list;
        this.Y = str2;
    }

    public /* synthetic */ zk8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.i0 = obj3;
        this.Y = obj4;
    }
}
