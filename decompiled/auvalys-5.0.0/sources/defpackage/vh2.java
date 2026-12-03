package defpackage;

import ai.onnxruntime.R;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class vh2 implements x13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ List Y;
    public final /* synthetic */ zq5 Z;

    public /* synthetic */ vh2(zq5 zq5Var, List list) {
        this.Z = zq5Var;
        this.Y = list;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        boolean z;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj4 = kf1.a;
        zq5 zq5Var = this.Z;
        List<pg5> list = this.Y;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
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
                    ll5 ll5VarJ0 = rr5.j0(l68.h(wl1.h(il5Var, 12.4f, b33Var, il5Var, 1.0f), 48.0f), 24.0f, 0.0f, 12.0f, 0.0f, 10);
                    mb0 mb0Var = t.t0;
                    us usVar = rw.c;
                    el7 el7VarA = cl7.a(usVar, mb0Var, b33Var, 48);
                    int iHashCode2 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM2 = b33Var.m();
                    ll5 ll5VarB2 = bi1.B(b33Var, ll5VarJ0);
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
                    String strI = un9.i(R.string.sound_eq_fine, b33Var);
                    b89 b89VarA = b89.a(((dh9) b33Var.k(i89.b)).e, 0L, 0L, ax2.k0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211);
                    long j = ((k76) b33Var.k(i89.a)).f;
                    if (1.0f <= 0.0d) {
                        eq3.a("invalid weight; must be greater than zero");
                    }
                    List list2 = list;
                    z69.b(strI, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), j, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89VarA, b33Var, 0, 0, 131064);
                    boolean zG = b33Var.g(zq5Var);
                    Object objP = b33Var.P();
                    if (zG || objP == obj4) {
                        objP = new za0(zq5Var, (byte) 29);
                        b33Var.k0(objP);
                    }
                    eh9.K((f13) objP, null, false, null, null, null, rw.Y(-1186163696, new o71(zq5Var, (byte) 3), b33Var), b33Var, 805306368, 510);
                    b33 b33Var2 = b33Var;
                    b33Var2.q(true);
                    if (((Boolean) zq5Var.getValue()).booleanValue()) {
                        b33Var2.b0(-1740232909);
                        ll5 ll5VarI0 = rr5.i0(l68.f(il5Var, 1.0f), 6.0f, 8.0f, 6.0f, 14.0f);
                        el7 el7VarA2 = cl7.a(usVar, t.s0, b33Var2, 0);
                        int iHashCode3 = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM3 = b33Var2.m();
                        ll5 ll5VarB3 = bi1.B(b33Var2, ll5VarI0);
                        b33Var2.e0();
                        if (b33Var2.T) {
                            b33Var2.l(do3Var);
                        } else {
                            b33Var2.n0();
                        }
                        nl8.B(b33Var2, ne1Var, el7VarA2);
                        nl8.B(b33Var2, ne1Var2, sb6VarM3);
                        fo0.t(iHashCode3, b33Var2, ne1Var3, b33Var2);
                        nl8.B(b33Var2, ne1Var4, ll5VarB3);
                        b33Var2.b0(2131882918);
                        Iterator it = rt.L0(ch2.a).iterator();
                        while (true) {
                            os3 os3Var = (os3) it;
                            if (os3Var.Z) {
                                int iNextInt = os3Var.nextInt();
                                String str = (String) mi2.a.get(iNextInt);
                                double d = ch2.a[iNextInt];
                                List list3 = list2;
                                double dDoubleValue = ((Number) list3.get(iNextInt)).doubleValue();
                                boolean zE = b33Var2.e(iNextInt);
                                Object objP2 = b33Var2.P();
                                if (zE || objP2 == obj4) {
                                    objP2 = new hg(iNextInt, (byte) 3);
                                    b33Var2.k0(objP2);
                                }
                                h13 h13Var = (h13) objP2;
                                if (1.0f <= 0.0d) {
                                    eq3.a("invalid weight; must be greater than zero");
                                }
                                b33 b33Var3 = b33Var2;
                                mi2.b(str, d, dDoubleValue, h13Var, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), b33Var3, 0);
                                list2 = list3;
                                b33Var2 = b33Var3;
                            } else {
                                z = true;
                                u06.w(b33Var2, false, true, false);
                            }
                        }
                    } else {
                        z = true;
                        b33Var2.b0(-1739433357);
                        b33Var2.q(false);
                    }
                    b33Var2.q(z);
                    break;
                } else {
                    b33Var.V();
                    break;
                }
            default:
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var4 = (b33) lf1Var2;
                if (b33Var4.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    for (pg5 pg5Var : list) {
                        String str2 = pg5Var.a;
                        boolean zG2 = b33Var4.g(pg5Var);
                        Object objP3 = b33Var4.P();
                        if (zG2 || objP3 == obj4) {
                            objP3 = new sf6(pg5Var, zq5Var, (byte) 13);
                            b33Var4.k0(objP3);
                        }
                        qv3.a(str2, (f13) objP3, pg5Var.b, null, null, false, true, false, 0L, null, null, null, b33Var4, 1572864, 0, 4024);
                    }
                    break;
                } else {
                    b33Var4.V();
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ vh2(List list, zq5 zq5Var) {
        this.Y = list;
        this.Z = zq5Var;
    }
}
