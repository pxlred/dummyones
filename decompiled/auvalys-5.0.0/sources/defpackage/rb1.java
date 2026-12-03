package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class rb1 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ rb1(boolean z, f13 f13Var, f13 f13Var2, k76 k76Var) {
        this.X = (byte) 2;
        this.Y = z;
        this.h0 = f13Var;
        this.i0 = f13Var2;
        this.Z = k76Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        boolean z;
        boolean z2;
        long j;
        byte b = this.X;
        zh0 zh0Var = kf1.a;
        do3 do3Var = p74.W0;
        boolean z3 = this.Y;
        il5 il5Var = il5.b;
        float f = 1.0f;
        dj9 dj9Var = dj9.a;
        Object obj4 = this.Z;
        Object obj5 = this.i0;
        Object obj6 = this.h0;
        switch (b) {
            case 0:
                String str = (String) obj6;
                sp5 sp5Var = (sp5) obj5;
                Context context = (Context) obj4;
                oe0 oe0Var = (oe0) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                oe0Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((b33) lf1Var).g(oe0Var) ? 4 : 2;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    b33Var.V();
                    break;
                } else {
                    gf8.D(str, oe0Var.b(), 12.0f, null, b33Var, 384, 8);
                    if (z3) {
                        b33Var.b0(-2004870184);
                        gf8.a(oe0Var, yw5.b(), b33Var, iIntValue & 14);
                        z = false;
                    } else {
                        z = false;
                        b33Var.b0(-2021404728);
                    }
                    b33Var.q(z);
                    if (sp5Var instanceof bc) {
                        b33Var.b0(-2004868045);
                        boolean zI = b33Var.i(context) | b33Var.i(sp5Var);
                        Object objP = b33Var.P();
                        if (zI || objP == zh0Var) {
                            z2 = false;
                            objP = new zb1(context, sp5Var, false ? 1 : 0);
                            b33Var.k0(objP);
                        } else {
                            z2 = false;
                        }
                        gf8.b(oe0Var, (f13) objP, b33Var, iIntValue & 14);
                    } else {
                        z2 = false;
                        b33Var.b0(-2021312472);
                    }
                    b33Var.q(z2);
                    break;
                }
            case 1:
                boolean z4 = true;
                wp7 wp7Var = (wp7) obj6;
                Context context2 = (Context) obj4;
                ec ecVar = (ec) obj5;
                oe0 oe0Var2 = (oe0) obj;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                oe0Var2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((b33) lf1Var2).g(oe0Var2) ? 4 : 2;
                }
                if ((iIntValue2 & 19) == 18) {
                    z4 = false;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, z4)) {
                    b33Var2.V();
                    break;
                } else if (!z3) {
                    b33Var2.b0(999878542);
                    boolean zI2 = b33Var2.i(context2) | b33Var2.i(wp7Var) | b33Var2.i(ecVar);
                    Object objP2 = b33Var2.P();
                    if (zI2 || objP2 == zh0Var) {
                        objP2 = new wz3(context2, wp7Var, ecVar, (byte) 5);
                        b33Var2.k0(objP2);
                    }
                    o42.h(oe0Var2, (f13) objP2, b33Var2, iIntValue2 & 14);
                    b33Var2.q(false);
                    break;
                } else {
                    b33Var2.b0(999794098);
                    gf8.a(oe0Var2, wp7Var.b.e(), b33Var2, iIntValue2 & 14);
                    b33Var2.q(false);
                    break;
                }
            case 2:
                ne1 ne1Var = t.M0;
                ne1 ne1Var2 = t.P0;
                ne1 ne1Var3 = t.N0;
                ne1 ne1Var4 = t.O0;
                f13 f13Var = (f13) obj6;
                f13 f13Var2 = (f13) obj5;
                k76 k76Var = (k76) obj4;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    b33Var3.V();
                    break;
                } else {
                    ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 4.0f, 0.0f, 20.0f, 5);
                    ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var3, 0);
                    int iHashCode = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM = b33Var3.m();
                    ll5 ll5VarB = bi1.B(b33Var3, ll5VarJ0);
                    ff1.l.getClass();
                    b33Var3.e0();
                    if (b33Var3.T) {
                        b33Var3.l(do3Var);
                    } else {
                        b33Var3.n0();
                    }
                    nl8.B(b33Var3, ne1Var4, ka1VarA);
                    nl8.B(b33Var3, ne1Var3, sb6VarM);
                    fo0.t(iHashCode, b33Var3, ne1Var2, b33Var3);
                    nl8.B(b33Var3, ne1Var, ll5VarB);
                    k02.k(un9.i(R.string.live_rules_title, b33Var3), b33Var3, 0);
                    d6.j(b33Var3, l68.h(il5Var, 12.0f));
                    b33Var3.b0(167539530);
                    Iterator it = r55.Z(Integer.valueOf(R.string.live_rules_1), Integer.valueOf(R.string.live_rules_2), Integer.valueOf(R.string.live_rules_3), Integer.valueOf(R.string.live_rules_4), Integer.valueOf(R.string.live_rules_5)).iterator();
                    while (it.hasNext()) {
                        int iIntValue4 = ((Number) it.next()).intValue();
                        ll5 ll5VarG0 = rr5.g0(l68.f(il5Var, f), 20.0f, 6.0f);
                        el7 el7VarA = cl7.a(rw.c, t.s0, b33Var3, 48);
                        int iHashCode2 = Long.hashCode(b33Var3.U);
                        sb6 sb6VarM2 = b33Var3.m();
                        ll5 ll5VarB2 = bi1.B(b33Var3, ll5VarG0);
                        ff1.l.getClass();
                        b33Var3.e0();
                        if (b33Var3.T) {
                            b33Var3.l(do3Var);
                        } else {
                            b33Var3.n0();
                        }
                        nl8.B(b33Var3, ne1Var4, el7VarA);
                        nl8.B(b33Var3, ne1Var3, sb6VarM2);
                        fo0.t(iHashCode2, b33Var3, ne1Var2, b33Var3);
                        nl8.B(b33Var3, ne1Var, ll5VarB2);
                        rb2 rb2Var = i89.b;
                        z69.b("•", l68.o(il5Var, 18.0f), k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var3.k(rb2Var)).d, b33Var3, 54, 0, 131064);
                        z69.b(un9.i(iIntValue4, b33Var3), new e84(1.0f, true), k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var3.k(rb2Var)).d, b33Var3, 0, 0, 131064);
                        b33Var3.q(true);
                        f = 1.0f;
                    }
                    wl1.v(b33Var3, false, il5Var, 10.0f, b33Var3);
                    k02.f(un9.i(R.string.live_rules_note, b33Var3), 0L, b33Var3, 0);
                    d6.j(b33Var3, l68.h(il5Var, 20.0f));
                    if (z3) {
                        b33Var3.b0(899410097);
                        l80.o(un9.i(R.string.live_rules_agree, b33Var3), false, false, rr5.h0(il5Var, 20.0f, 0.0f, 2), f13Var, b33Var3, 3072, 6);
                        b33Var3.q(false);
                    } else {
                        b33Var3.b0(899569344);
                        n62.e(un9.i(R.string.look_ok, b33Var3), rr5.h0(l68.f(il5Var, 1.0f), 20.0f, 0.0f, 2), null, 52.0f, f13Var2, b33Var3, 24624, 12);
                        b33Var3.q(false);
                    }
                    b33Var3.q(true);
                    break;
                }
            case 3:
                List list = (List) obj6;
                h13 h13Var = (h13) obj5;
                h13 h13Var2 = (h13) obj4;
                lf1 lf1Var4 = (lf1) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var4 = (b33) lf1Var4;
                if (!b33Var4.S(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    b33Var4.V();
                    break;
                } else {
                    ll5 ll5VarJ02 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 4.0f, 0.0f, 16.0f, 5);
                    ka1 ka1VarA2 = ia1.a(rw.e, t.v0, b33Var4, 0);
                    int iHashCode3 = Long.hashCode(b33Var4.U);
                    sb6 sb6VarM3 = b33Var4.m();
                    ll5 ll5VarB3 = bi1.B(b33Var4, ll5VarJ02);
                    ff1.l.getClass();
                    b33Var4.e0();
                    if (b33Var4.T) {
                        b33Var4.l(do3Var);
                    } else {
                        b33Var4.n0();
                    }
                    ne1 ne1Var5 = t.O0;
                    nl8.B(b33Var4, ne1Var5, ka1VarA2);
                    ne1 ne1Var6 = t.N0;
                    nl8.B(b33Var4, ne1Var6, sb6VarM3);
                    Integer numValueOf = Integer.valueOf(iHashCode3);
                    ne1 ne1Var7 = t.P0;
                    nl8.B(b33Var4, ne1Var7, numValueOf);
                    nl8.y(b33Var4);
                    ne1 ne1Var8 = t.M0;
                    nl8.B(b33Var4, ne1Var8, ll5VarB3);
                    ll5 ll5VarH0 = rr5.h0(il5Var, 20.0f, 0.0f, 2);
                    el7 el7VarA2 = cl7.a(rw.c, t.t0, b33Var4, 48);
                    int iHashCode4 = Long.hashCode(b33Var4.U);
                    sb6 sb6VarM4 = b33Var4.m();
                    ll5 ll5VarB4 = bi1.B(b33Var4, ll5VarH0);
                    b33Var4.e0();
                    if (b33Var4.T) {
                        b33Var4.l(do3Var);
                    } else {
                        b33Var4.n0();
                    }
                    nl8.B(b33Var4, ne1Var5, el7VarA2);
                    nl8.B(b33Var4, ne1Var6, sb6VarM4);
                    fo0.t(iHashCode4, b33Var4, ne1Var7, b33Var4);
                    nl8.B(b33Var4, ne1Var8, ll5VarB4);
                    String strI = un9.i(R.string.live_usulan_title, b33Var4);
                    rb2 rb2Var2 = i89.b;
                    b89 b89Var = ((dh9) b33Var4.k(rb2Var2)).b;
                    rb2 rb2Var3 = i89.a;
                    z69.b(strI, null, ((k76) b33Var4.k(rb2Var3)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var4, 0, 0, 131066);
                    if (list.isEmpty()) {
                        b33Var4.b0(-732183229);
                        b33Var4.q(false);
                    } else {
                        fo0.s(10.0f, -732290861, b33Var4, b33Var4, il5Var);
                        ju4.b(list.size(), 0, b33Var4);
                        b33Var4.q(false);
                    }
                    b33Var4.q(true);
                    d6.j(b33Var4, l68.j(il5Var, 8.0f, 0.0f, 2));
                    if (list.isEmpty()) {
                        b33Var4.b0(813163517);
                        z69.b(un9.i(R.string.live_usulan_empty, b33Var4), rr5.g0(il5Var, 20.0f, 12.0f), ((k76) b33Var4.k(rb2Var3)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var4.k(rb2Var2)).e, b33Var4, 48, 0, 131064);
                        b33Var4.q(false);
                    } else {
                        b33Var4.b0(813341922);
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            ju4.f((au4) it2.next(), this.Y, h13Var, h13Var2, b33Var4, 8);
                        }
                        b33Var4.q(false);
                    }
                    b33Var4.q(true);
                    break;
                }
            case 4:
                p27 p27Var = (p27) obj6;
                k76 k76Var2 = (k76) obj5;
                f13 f13Var3 = (f13) obj4;
                lf1 lf1Var5 = (lf1) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((jo) obj).getClass();
                b33 b33Var5 = (b33) lf1Var5;
                if (!b33Var5.S(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    b33Var5.V();
                    break;
                } else {
                    Object objP3 = b33Var5.P();
                    Object obj7 = objP3;
                    if (objP3 == zh0Var) {
                        e86 e86VarN = n62.N(p27Var);
                        b33Var5.k0(e86VarN);
                        obj7 = e86VarN;
                    }
                    zq5 zq5Var = (zq5) obj7;
                    if (p27Var != null) {
                        zq5Var.setValue(p27Var);
                    }
                    p27 p27Var2 = (p27) zq5Var.getValue();
                    if (p27Var2 != null) {
                        long jC = z3 ? p81.c(-64145379515432960L, 0.92f) : k76Var2.c;
                        long j2 = z3 ? -4294967296L : k76Var2.e;
                        long jC2 = z3 ? p81.c(-4294967296L, 0.14f) : p81.c(k76Var2.e, 0.08f);
                        fk7 fk7VarB = hk7.b(20.0f);
                        ll5 ll5VarI0 = rr5.i0(bi1.j(bi1.h(rr5.B(l68.j(l68.f(rr5.g0(il5Var, 12.0f, 8.0f), 1.0f), 52.0f, 0.0f, 2), fk7VarB), jC, oz.z), z3 ? 0.5f : 1.0f, jC2, fk7VarB), 18.0f, 6.0f, 6.0f, 6.0f);
                        el7 el7VarA3 = cl7.a(rw.c, t.t0, b33Var5, 48);
                        int iHashCode5 = Long.hashCode(b33Var5.U);
                        sb6 sb6VarM5 = b33Var5.m();
                        ll5 ll5VarB5 = bi1.B(b33Var5, ll5VarI0);
                        ff1.l.getClass();
                        b33Var5.e0();
                        if (b33Var5.T) {
                            b33Var5.l(do3Var);
                        } else {
                            b33Var5.n0();
                        }
                        ne1 ne1Var9 = t.O0;
                        nl8.B(b33Var5, ne1Var9, el7VarA3);
                        ne1 ne1Var10 = t.N0;
                        nl8.B(b33Var5, ne1Var10, sb6VarM5);
                        Integer numValueOf2 = Integer.valueOf(iHashCode5);
                        ne1 ne1Var11 = t.P0;
                        nl8.B(b33Var5, ne1Var11, numValueOf2);
                        nl8.y(b33Var5);
                        ne1 ne1Var12 = t.M0;
                        nl8.B(b33Var5, ne1Var12, ll5VarB5);
                        String str2 = p27Var2.b;
                        rb2 rb2Var4 = i89.b;
                        z69.b(str2, rr5.h0(new e84(1.0f, true), 0.0f, 8.0f, 1), j2, 0L, null, 0L, null, 0L, 2, false, 2, 0, b89.a(((dh9) b33Var5.k(rb2Var4)).e, 0L, hk8.h(15), null, null, null, null, 0L, null, 0, 0L, null, 0, 16777213), b33Var5, 0, 24960, 110584);
                        if (p27Var2.c != null) {
                            b33Var5.b0(-1011439056);
                            String str3 = p27Var2.c;
                            b89 b89VarA = b89.a(((dh9) b33Var5.k(rb2Var4)).k, 0L, 0L, ax2.l0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211);
                            ll5 ll5VarB6 = rr5.B(il5Var, hk7.b(12.0f));
                            boolean zG = b33Var5.g(f13Var3) | b33Var5.g(p27Var2);
                            Object objP4 = b33Var5.P();
                            Object obj8 = objP4;
                            if (zG || objP4 == zh0Var) {
                                sf6 sf6Var = new sf6(f13Var3, p27Var2, (byte) 14);
                                b33Var5.k0(sf6Var);
                                obj8 = sf6Var;
                            }
                            z69.b(str3, rr5.f0(eh9.Z(ll5VarB6, false, null, null, (f13) obj8, 15), 12.0f), j2, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89VarA, b33Var5, 0, 0, 131064);
                            j = j2;
                            b33Var5.q(false);
                        } else {
                            j = j2;
                            b33Var5.b0(-1011135907);
                            b33Var5.q(false);
                        }
                        ll5 ll5VarZ = eh9.Z(rr5.B(l68.m(il5Var, 40.0f), hk7.a(50)), false, null, null, f13Var3, 15);
                        b85 b85VarC = de0.c(t.n0, false);
                        int iHashCode6 = Long.hashCode(b33Var5.U);
                        sb6 sb6VarM6 = b33Var5.m();
                        ll5 ll5VarB7 = bi1.B(b33Var5, ll5VarZ);
                        b33Var5.e0();
                        if (b33Var5.T) {
                            b33Var5.l(do3Var);
                        } else {
                            b33Var5.n0();
                        }
                        nl8.B(b33Var5, ne1Var9, b85VarC);
                        nl8.B(b33Var5, ne1Var10, sb6VarM6);
                        fo0.t(iHashCode6, b33Var5, ne1Var11, b33Var5);
                        nl8.B(b33Var5, ne1Var12, ll5VarB7);
                        hl3 hl3Var = tq1.e;
                        e86 e86Var = di3.a;
                        fi3.a(wl1.f(hl3Var, "close"), null, l68.m(il5Var, 20.0f), p81.c(j, 0.7f), b33Var5, 432, 0);
                        b33Var5.q(true);
                        b33Var5.q(true);
                        break;
                    }
                }
                break;
            case 5:
                rc8 rc8Var = (rc8) obj6;
                th6 th6Var = (th6) obj5;
                f13 f13Var4 = (f13) obj4;
                lf1 lf1Var6 = (lf1) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((jo) obj).getClass();
                b33 b33Var6 = (b33) lf1Var6;
                if (!b33Var6.S(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    b33Var6.V();
                    break;
                } else if (rc8Var != null) {
                    boolean zBooleanValue = ((Boolean) w05.f.getValue()).booleanValue();
                    if (z3 || zBooleanValue) {
                        b33Var6.b0(-806942611);
                        d6.j(b33Var6, l68.h(rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 14.0f, 0.0f, 0.0f, 13), 22.0f));
                    } else {
                        b33Var6.b0(-806940345);
                        o32.l(th6Var, rc8Var, f13Var4, b33Var6, 72);
                    }
                    b33Var6.q(false);
                    break;
                }
                break;
            default:
                v09 v09Var = (v09) obj6;
                f13 f13Var5 = (f13) obj5;
                f13 f13Var6 = (f13) obj4;
                lf1 lf1Var7 = (lf1) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var7 = (b33) lf1Var7;
                if (!b33Var7.S(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    b33Var7.V();
                    break;
                } else {
                    ll5 ll5VarJ03 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 4.0f, 0.0f, 20.0f, 5);
                    ka1 ka1VarA3 = ia1.a(rw.e, t.v0, b33Var7, 0);
                    int iHashCode7 = Long.hashCode(b33Var7.U);
                    sb6 sb6VarM7 = b33Var7.m();
                    ll5 ll5VarB8 = bi1.B(b33Var7, ll5VarJ03);
                    ff1.l.getClass();
                    b33Var7.e0();
                    if (b33Var7.T) {
                        b33Var7.l(do3Var);
                    } else {
                        b33Var7.n0();
                    }
                    nl8.B(b33Var7, t.O0, ka1VarA3);
                    nl8.B(b33Var7, t.N0, sb6VarM7);
                    nl8.B(b33Var7, t.P0, Integer.valueOf(iHashCode7));
                    nl8.y(b33Var7);
                    nl8.B(b33Var7, t.M0, ll5VarB8);
                    b33Var7.b0(132399713);
                    String strI2 = v09Var.b;
                    boolean z5 = v09Var.d;
                    if (rp8.e0(strI2)) {
                        strI2 = un9.i(R.string.temu_title, b33Var7);
                    }
                    b33Var7.q(false);
                    l80.q(un9.j(R.string.temu_join_title, new Object[]{strI2}, b33Var7), b33Var7, 0);
                    d6.j(b33Var7, l68.h(il5Var, 8.0f));
                    int i = v09Var.c;
                    l80.p(un9.h(R.plurals.temu_n_members, i, new Object[]{Integer.valueOf(i)}, b33Var7), null, b33Var7, 0);
                    l80.p(wl1.k(12.0f, R.string.temu_shared_line, b33Var7, b33Var7, il5Var), null, b33Var7, 0);
                    d6.j(b33Var7, l68.h(il5Var, 20.0f));
                    if (z5) {
                        b33Var7.b0(-190175919);
                        z69.b(un9.i(R.string.temu_err_full, b33Var7), rr5.h0(il5Var, 20.0f, 0.0f, 2), ((k76) b33Var7.k(i89.a)).m, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var7.k(i89.b)).i, b33Var7, 48, 0, 131064);
                        u06.x(il5Var, 16.0f, b33Var7, false);
                    } else {
                        b33Var7.b0(-189961616);
                        b33Var7.q(false);
                    }
                    l80.o(un9.i(R.string.temu_join, b33Var7), this.Y, !z5, rr5.h0(il5Var, 20.0f, 0.0f, 2), f13Var5, b33Var7, 3072, 0);
                    n62.e(wl1.k(10.0f, R.string.look_cancel, b33Var7, b33Var7, il5Var), rr5.h0(l68.f(il5Var, 1.0f), 20.0f, 0.0f, 2), null, 52.0f, f13Var6, b33Var7, 24624, 12);
                    b33Var7.q(true);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ rb1(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.h0 = obj;
        this.Y = z;
        this.i0 = obj2;
        this.Z = obj3;
    }

    public /* synthetic */ rb1(boolean z, wp7 wp7Var, Context context, ec ecVar) {
        this.X = (byte) 1;
        this.Y = z;
        this.h0 = wp7Var;
        this.Z = context;
        this.i0 = ecVar;
    }
}
