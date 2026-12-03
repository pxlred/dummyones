package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class g03 implements y13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;

    public /* synthetic */ g03(y13 y13Var, th6 th6Var, ai6 ai6Var, qe0 qe0Var, ej6 ej6Var, fc5 fc5Var, boolean z) {
        this.Z = y13Var;
        this.h0 = th6Var;
        this.i0 = ai6Var;
        this.j0 = qe0Var;
        this.k0 = ej6Var;
        this.l0 = fc5Var;
        this.Y = z;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean z;
        Object obj5;
        final xb8 xb8Var;
        b33 b33Var;
        va3 va3Var;
        int i;
        zq5 zq5Var;
        byte b = this.X;
        Object obj6 = kf1.a;
        dj9 dj9Var = dj9.a;
        Object obj7 = this.l0;
        Object obj8 = this.k0;
        Object obj9 = this.j0;
        Object obj10 = this.i0;
        Object obj11 = this.h0;
        Object obj12 = this.Z;
        switch (b) {
            case 0:
                ne1 ne1Var = t.M0;
                ne1 ne1Var2 = t.P0;
                ne1 ne1Var3 = t.N0;
                ne1 ne1Var4 = t.O0;
                y13 y13Var = (y13) obj12;
                th6 th6Var = (th6) obj11;
                ai6 ai6Var = (ai6) obj10;
                qe0 qe0Var = (qe0) obj9;
                ej6 ej6Var = (ej6) obj8;
                fc5 fc5Var = (fc5) obj7;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                lf1 lf1Var = (lf1) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((in) obj).getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= ((b33) lf1Var).h(zBooleanValue) ? 32 : 16;
                }
                int i2 = iIntValue;
                b33 b33Var2 = (b33) lf1Var;
                if (!b33Var2.S(i2 & 1, (i2 & 145) != 144)) {
                    b33Var2.V();
                    break;
                } else {
                    do3 do3Var = p74.W0;
                    if (zBooleanValue && y13Var != null) {
                        b33Var2.b0(-1391668959);
                        mp2 mp2Var = l68.c;
                        ll5 ll5VarJ0 = rr5.j0(rr5.h0(rr5.B(mp2Var, hk7.b(12.0f)), 24.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 12.0f, 7);
                        b85 b85VarC = de0.c(t.j0, false);
                        int iHashCode = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM = b33Var2.m();
                        ll5 ll5VarB = bi1.B(b33Var2, ll5VarJ0);
                        ff1.l.getClass();
                        b33Var2.e0();
                        if (b33Var2.T) {
                            b33Var2.l(do3Var);
                        } else {
                            b33Var2.n0();
                        }
                        nl8.B(b33Var2, ne1Var4, b85VarC);
                        nl8.B(b33Var2, ne1Var3, sb6VarM);
                        nl8.B(b33Var2, ne1Var2, Integer.valueOf(iHashCode));
                        nl8.y(b33Var2);
                        nl8.B(b33Var2, ne1Var, ll5VarB);
                        y13Var.j(th6Var, mp2Var, b33Var2, 56);
                        b33Var2.q(true);
                        b33Var2.q(false);
                        break;
                    } else {
                        b33Var2.b0(-1391454656);
                        ri9 ri9VarX = o32.X(th6Var, b33Var2);
                        if (ri9VarX != null) {
                            b33Var2.b0(-1391374645);
                            o32.h(th6Var, ri9VarX, ai6Var, rr5.f0(l68.c, 32.0f), b33Var2, 3080);
                            z = false;
                            b33Var2.q(false);
                        } else {
                            b33Var2.b0(-1391238989);
                            d72 d72Var = new d72((((d72) bd1.L0(new d72(qe0Var.d()), new d72(qe0Var.c()))).X - 40.0f) + 0.0f);
                            d72 d72Var2 = new d72(0.0f);
                            if (d72Var.compareTo(d72Var2) < 0) {
                                d72Var = d72Var2;
                            }
                            ll5 ll5VarM = l68.m(il5.b, d72Var.X + 40.0f + 0.0f);
                            b85 b85VarC2 = de0.c(t.n0, false);
                            int iHashCode2 = Long.hashCode(b33Var2.U);
                            sb6 sb6VarM2 = b33Var2.m();
                            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarM);
                            ff1.l.getClass();
                            b33Var2.e0();
                            if (b33Var2.T) {
                                b33Var2.l(do3Var);
                            } else {
                                b33Var2.n0();
                            }
                            nl8.B(b33Var2, ne1Var4, b85VarC2);
                            nl8.B(b33Var2, ne1Var3, sb6VarM2);
                            nl8.B(b33Var2, ne1Var2, Integer.valueOf(iHashCode2));
                            nl8.y(b33Var2);
                            nl8.B(b33Var2, ne1Var, ll5VarB2);
                            tt3.p(th6Var, ej6Var, fc5Var, this.Y, false, d72Var, null, b33Var2, 24584, 64);
                            b33Var2.q(true);
                            z = false;
                            b33Var2.q(false);
                        }
                        b33Var2.q(z);
                        break;
                    }
                }
            case 1:
                List list = (List) obj12;
                String str = (String) obj11;
                ny3 ny3Var = (ny3) obj10;
                b66 b66Var = (b66) obj9;
                bj1 bj1Var = (bj1) obj8;
                pj8 pj8Var = (pj8) obj7;
                int iIntValue2 = ((Integer) obj2).intValue();
                lf1 lf1Var2 = (lf1) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((o94) obj).getClass();
                if ((iIntValue3 & 48) == 0) {
                    iIntValue3 |= ((b33) lf1Var2).e(iIntValue2) ? 32 : 16;
                }
                b33 b33Var3 = (b33) lf1Var2;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                    b33Var3.V();
                    break;
                } else {
                    oc9 oc9Var = (oc9) list.get(iIntValue2);
                    String str2 = oc9Var.a;
                    boolean zO0 = tt3.o0(str2, str);
                    boolean zContains = ((s65) pj8Var.getValue()).a.contains(str2);
                    boolean zContains2 = ((s65) pj8Var.getValue()).c.contains(str2);
                    boolean zI = b33Var3.i(oc9Var) | b33Var3.g(str) | b33Var3.i(b66Var) | b33Var3.i(bj1Var) | b33Var3.i(list) | ((iIntValue3 & 112) == 32);
                    Object objP = b33Var3.P();
                    if (zI || objP == obj6) {
                        objP = new om(oc9Var, str, b66Var, bj1Var, list, iIntValue2);
                        b33Var3.k0(objP);
                    }
                    f13 f13Var = (f13) objP;
                    boolean zI2 = b33Var3.i(oc9Var);
                    Object objP2 = b33Var3.P();
                    if (zI2 || objP2 == obj6) {
                        objP2 = new su(oc9Var, (byte) 1);
                        b33Var3.k0(objP2);
                    }
                    a66.l(oc9Var, ny3Var, f13Var, (f13) objP2, null, zO0, zContains, true, zContains2, null, false, null, this.Y, false, null, b33Var3, 12582912, 0, 60944);
                    break;
                }
            default:
                lv4 lv4Var = (lv4) obj12;
                final String str3 = (String) obj11;
                final wp7 wp7Var = (wp7) obj10;
                final ArrayList arrayList = (ArrayList) obj9;
                pj8 pj8Var2 = (pj8) obj8;
                final zq5 zq5Var2 = (zq5) obj7;
                final int iIntValue4 = ((Integer) obj2).intValue();
                lf1 lf1Var3 = (lf1) obj3;
                int iIntValue5 = ((Integer) obj4).intValue();
                ((o94) obj).getClass();
                if ((iIntValue5 & 48) == 0) {
                    iIntValue5 |= ((b33) lf1Var3).e(iIntValue4) ? 32 : 16;
                }
                int i3 = iIntValue5;
                b33 b33Var4 = (b33) lf1Var3;
                if (!b33Var4.S(i3 & 1, (i3 & 145) != 144)) {
                    b33Var4.V();
                    break;
                } else {
                    final va3 va3Var2 = (va3) lv4Var.b.get(iIntValue4);
                    xb8 xb8Var2 = va3Var2.d;
                    String str4 = xb8Var2.a;
                    boolean zO02 = tt3.o0(str4, str3);
                    x42 x42Var = (x42) ((Map) pj8Var2.getValue()).get(str4);
                    if (x42Var == null) {
                        x42Var = x42.X;
                    }
                    x42 x42Var2 = x42Var;
                    boolean z2 = !((Set) zq5Var2.getValue()).isEmpty();
                    boolean zContains3 = ((Set) zq5Var2.getValue()).contains(Long.valueOf(va3Var2.a));
                    int i4 = i3 & 112;
                    boolean zI3 = b33Var4.i(va3Var2) | b33Var4.i(xb8Var2) | b33Var4.g(str3) | b33Var4.i(wp7Var) | b33Var4.i(arrayList) | (i4 == 32);
                    Object objP3 = b33Var4.P();
                    if (zI3 || objP3 == obj6) {
                        xb8Var = xb8Var2;
                        b33Var = b33Var4;
                        obj5 = new f13() { // from class: jb3
                            @Override // defpackage.f13
                            public final Object a() {
                                zq5 zq5Var3 = zq5Var2;
                                if (((Set) zq5Var3.getValue()).isEmpty()) {
                                    boolean zO03 = tt3.o0(xb8Var.a, str3);
                                    th6 th6Var2 = wp7Var.b;
                                    if (zO03) {
                                        th6Var2.u();
                                    } else {
                                        th6.j(th6Var2, arrayList, iIntValue4, 4);
                                    }
                                } else {
                                    Set set = (Set) zq5Var3.getValue();
                                    long j = va3Var2.a;
                                    zq5Var3.setValue(set.contains(Long.valueOf(j)) ? kz7.n0((Set) zq5Var3.getValue(), Long.valueOf(j)) : kz7.t0((Set) zq5Var3.getValue(), Long.valueOf(j)));
                                }
                                return dj9.a;
                            }
                        };
                        va3Var = va3Var2;
                        i = iIntValue4;
                        zq5Var = zq5Var2;
                        b33Var.k0(obj5);
                    } else {
                        va3Var = va3Var2;
                        xb8Var = xb8Var2;
                        b33Var = b33Var4;
                        i = iIntValue4;
                        obj5 = objP3;
                        zq5Var = zq5Var2;
                    }
                    f13 f13Var2 = (f13) obj5;
                    boolean zI4 = b33Var.i(va3Var);
                    Object objP4 = b33Var.P();
                    if (zI4 || objP4 == obj6) {
                        objP4 = new by1(va3Var, zq5Var, (byte) 13);
                        b33Var.k0(objP4);
                    }
                    f13 f13Var3 = (f13) objP4;
                    boolean zI5 = b33Var.i(arrayList) | (i4 == 32) | b33Var.i(va3Var);
                    Object objP5 = b33Var.P();
                    if (zI5 || objP5 == obj6) {
                        objP5 = new nc(arrayList, i, va3Var, (byte) 3);
                        b33Var.k0(objP5);
                    }
                    o42.E(xb8Var, null, zO02, this.Y, x42Var2, false, true, null, z2, zContains3, false, false, null, false, f13Var2, f13Var3, (f13) objP5, b33Var, 1572864, 0, 31138);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ g03(lv4 lv4Var, String str, boolean z, wp7 wp7Var, ArrayList arrayList, pj8 pj8Var, zq5 zq5Var) {
        this.Z = lv4Var;
        this.h0 = str;
        this.Y = z;
        this.i0 = wp7Var;
        this.j0 = arrayList;
        this.k0 = pj8Var;
        this.l0 = zq5Var;
    }

    public /* synthetic */ g03(List list, String str, ny3 ny3Var, b66 b66Var, bj1 bj1Var, boolean z, pj8 pj8Var) {
        this.Z = list;
        this.h0 = str;
        this.i0 = ny3Var;
        this.j0 = b66Var;
        this.k0 = bj1Var;
        this.Y = z;
        this.l0 = pj8Var;
    }
}
