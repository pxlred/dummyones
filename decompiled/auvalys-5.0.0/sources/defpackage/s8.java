package defpackage;

import ai.onnxruntime.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class s8 implements x13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ s8(bj1 bj1Var, wp7 wp7Var, boolean z, zq5 zq5Var, zq5 zq5Var2) {
        this.i0 = bj1Var;
        this.j0 = wp7Var;
        this.Y = z;
        this.Z = zq5Var;
        this.h0 = zq5Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0518  */
    @Override // defpackage.x13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Object obj, Object obj2, Object obj3) {
        boolean z;
        boolean z2;
        boolean z3;
        ne1 ne1Var;
        ll5 ll5Var;
        long j;
        Object obj4;
        boolean zD;
        Object objP;
        boolean z4;
        boolean z5;
        fk7 fk7Var;
        aq5 aq5Var;
        ll5 ll5VarJ;
        hl3 hl3Var;
        String str;
        byte b = this.X;
        do3 do3Var = p74.W0;
        il5 il5Var = il5.b;
        boolean z6 = this.Y;
        Object obj5 = kf1.a;
        dj9 dj9Var = dj9.a;
        Object obj6 = this.h0;
        Object obj7 = this.j0;
        Object obj8 = this.Z;
        Object obj9 = this.i0;
        switch (b) {
            case 0:
                bj1 bj1Var = (bj1) obj9;
                wp7 wp7Var = (wp7) obj7;
                zq5 zq5Var = (zq5) obj8;
                zq5 zq5Var2 = (zq5) obj6;
                List list = (List) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                list.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? ((b33) lf1Var).g(list) : ((b33) lf1Var).i(list) ? 4 : 2;
                }
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    boolean zG = ((iIntValue & 14) == 4 || ((iIntValue & 8) != 0 && b33Var.g(list))) | b33Var.g(bj1Var);
                    Object objP2 = b33Var.P();
                    if (zG || objP2 == obj5) {
                        objP2 = bj1Var.a(list);
                        b33Var.k0(objP2);
                    }
                    List list2 = (List) objP2;
                    if (((u5) zq5Var.getValue()) == u5.Y) {
                        b33Var.b0(-892989171);
                        dt1.y(wp7Var, i81.m1(list, ((Number) zq5Var2.getValue()).intValue()), i81.F0(list, ((Number) zq5Var2.getValue()).intValue()), b33Var, 8);
                        b33Var.q(false);
                        break;
                    } else {
                        b33Var.b0(-892860397);
                        b33Var.q(false);
                        f73 f73Var = new f73(z6 ? 150.0f : 110.0f);
                        z46 z46Var = new z46(16.0f, 8.0f, 16.0f, wp7Var.h.a() + 8.0f + 0.0f);
                        ys ysVar = new ys(12.0f, true, new qi0((byte) 6));
                        ys ysVar2 = new ys(14.0f, true, new qi0((byte) 6));
                        boolean zI = b33Var.i(list2) | b33Var.i(wp7Var);
                        Object objP3 = b33Var.P();
                        if (zI || objP3 == obj5) {
                            objP3 = new t8((byte) 0, wp7Var, list2);
                            b33Var.k0(objP3);
                        }
                        o32.f(f73Var, null, null, z46Var, ysVar2, ysVar, null, false, null, null, (h13) objP3, b33Var, 1769472, 1942);
                        break;
                    }
                } else {
                    b33Var.V();
                    break;
                }
                break;
            case 1:
                List list3 = (List) obj9;
                zq5 zq5Var3 = (zq5) obj8;
                oh2 oh2Var = (oh2) obj7;
                zq5 zq5Var4 = (zq5) obj6;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    mi2.h(R.string.sound_eq_presets, 26.5f, 15.3f, b33Var2, 432);
                    z46 z46VarI = rr5.i(12.0f, 2);
                    ys ysVar3 = new ys(8.0f, true, new qi0((byte) 6));
                    boolean zH = b33Var2.h(z6) | b33Var2.i(list3) | b33Var2.g(zq5Var3);
                    Object objP4 = b33Var2.P();
                    if (zH || objP4 == obj5) {
                        objP4 = new yo1(z6, (Object) list3, (Object) zq5Var3, (byte) 1);
                        b33Var2.k0(objP4);
                    }
                    e32.c(null, null, z46VarI, ysVar3, null, null, false, null, (h13) objP4, b33Var2, 24960, 491);
                    if (!z6 || oh2Var == null) {
                        b33Var2.b0(1047138763);
                        b33Var2.q(false);
                        break;
                    } else {
                        b33Var2.b0(1046695742);
                        boolean zI2 = b33Var2.i(oh2Var);
                        Object objP5 = b33Var2.P();
                        if (zI2 || objP5 == obj5) {
                            objP5 = new th2(oh2Var, zq5Var4, (byte) 1);
                            b33Var2.k0(objP5);
                        }
                        eh9.K((f13) objP5, rr5.j0(il5.b, 8.0f, 4.0f, 0.0f, 0.0f, 12), false, null, null, null, oz.f, b33Var2, 805306416, 508);
                        b33Var2.q(false);
                        break;
                    }
                } else {
                    b33Var2.V();
                    break;
                }
            case 2:
                f5a f5aVar = (f5a) obj8;
                bj1 bj1Var2 = (bj1) obj9;
                wp7 wp7Var2 = (wp7) obj7;
                k94 k94Var = (k94) obj6;
                x46 x46Var = (x46) obj;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                x46Var.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((b33) lf1Var3).g(x46Var) ? 4 : 2;
                }
                b33 b33Var3 = (b33) lf1Var3;
                if (b33Var3.S(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    e5a e5aVarA = f5aVar.a();
                    boolean zI3 = b33Var3.i(f5aVar);
                    Object objP6 = b33Var3.P();
                    if (zI3 || objP6 == obj5) {
                        objP6 = new r8(f5aVar, (byte) 1);
                        b33Var3.k0(objP6);
                    }
                    r55.v(e5aVarA, (f13) objP6, rw.Y(1987540056, new wl2(x46Var, (byte) 0), b33Var3), rw.Y(-1795482592, new s8(bj1Var2, this.Y, wp7Var2, k94Var, x46Var), b33Var3), b33Var3, 3456, 0);
                    break;
                } else {
                    b33Var3.V();
                    break;
                }
            case 3:
                bj1 bj1Var3 = (bj1) obj9;
                wp7 wp7Var3 = (wp7) obj7;
                k94 k94Var2 = (k94) obj8;
                x46 x46Var2 = (x46) obj6;
                lf0 lf0Var = (lf0) obj;
                ((Integer) obj3).getClass();
                lf0Var.getClass();
                b33 b33Var4 = (b33) ((lf1) obj2);
                boolean zG2 = b33Var4.g(lf0Var) | b33Var4.g(bj1Var3) | b33Var4.h(z6);
                Object objP7 = b33Var4.P();
                Object obj10 = objP7;
                if (zG2 || objP7 == obj5) {
                    ArrayList arrayList = lf0Var.b;
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj11 = arrayList.get(i);
                        i++;
                        n81.v0(arrayList2, ((m38) obj11).b);
                    }
                    List listA = bj1Var3.a(arrayList2);
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj12 : listA) {
                        sp5 sp5Var = (sp5) obj12;
                        if (!z6 || (sp5Var instanceof bc) || (sp5Var instanceof nj6) || (sp5Var instanceof yt)) {
                            arrayList3.add(obj12);
                        }
                    }
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList4 = new ArrayList();
                    int size2 = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj13 = arrayList3.get(i2);
                        i2++;
                        if (hashSet.add(ah.E((sp5) obj13))) {
                            arrayList4.add(obj13);
                        }
                    }
                    b33Var4.k0(arrayList4);
                    obj10 = arrayList4;
                }
                List list4 = (List) obj10;
                boolean zG3 = b33Var4.g(list4);
                Object objP8 = b33Var4.P();
                Object obj14 = objP8;
                if (zG3 || objP8 == obj5) {
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj15 : list4) {
                        if (obj15 instanceof oc9) {
                            arrayList5.add(obj15);
                        }
                    }
                    b33Var4.k0(arrayList5);
                    obj14 = arrayList5;
                }
                ah.h(wp7Var3, list4, (List) obj14, k94Var2, x46Var2, true, b33Var4, 196616, 0);
                break;
            case 4:
                th6 th6Var = (th6) obj9;
                ej6 ej6Var = (ej6) obj7;
                fc5 fc5Var = (fc5) obj8;
                u15 u15Var = (u15) obj6;
                qe0 qe0Var = (qe0) obj;
                lf1 lf1Var4 = (lf1) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                qe0Var.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ((b33) lf1Var4).g(qe0Var) ? 4 : 2;
                }
                b33 b33Var5 = (b33) lf1Var4;
                if (b33Var5.S(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    Comparable comparableL0 = bd1.L0(new d72((qe0Var.d() - 40.0f) + 0.0f), new d72((qe0Var.c() - 8.0f) + 0.0f));
                    d72 d72Var = new d72(0.0f);
                    if (((d72) comparableL0).compareTo(d72Var) < 0) {
                        comparableL0 = d72Var;
                    }
                    boolean z7 = this.Y;
                    tt3.p(th6Var, ej6Var, fc5Var, z7, false, (d72) comparableL0, u15Var, b33Var5, 24584, 0);
                    if (z7) {
                        z = false;
                        b33Var5.b0(-815618240);
                    } else {
                        b33Var5.b0(-164860264);
                        s38.l0(th6Var, true, qe0Var.a(il5Var, t.q0), b33Var5, 56);
                        z = false;
                    }
                    b33Var5.q(z);
                    break;
                } else {
                    b33Var5.V();
                    break;
                }
            case 5:
                ne1 ne1Var2 = t.M0;
                ne1 ne1Var3 = t.P0;
                ne1 ne1Var4 = t.N0;
                ne1 ne1Var5 = t.O0;
                k76 k76Var = (k76) obj9;
                aj0 aj0Var = (aj0) obj7;
                f13 f13Var = (f13) obj8;
                pj8 pj8Var = (pj8) obj6;
                lf1 lf1Var5 = (lf1) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                Float fValueOf = Float.valueOf(0.5f);
                ((la1) obj).getClass();
                b33 b33Var6 = (b33) lf1Var5;
                if (b33Var6.S(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    ka1 ka1VarA = ia1.a(new ys(12.0f, true, new qi0((byte) 6)), t.v0, b33Var6, 6);
                    int iHashCode = Long.hashCode(b33Var6.U);
                    sb6 sb6VarM = b33Var6.m();
                    ll5 ll5VarB = bi1.B(b33Var6, il5Var);
                    ff1.l.getClass();
                    b33Var6.e0();
                    Object obj16 = obj5;
                    if (b33Var6.T) {
                        b33Var6.l(do3Var);
                    } else {
                        b33Var6.n0();
                    }
                    nl8.B(b33Var6, ne1Var5, ka1VarA);
                    nl8.B(b33Var6, ne1Var4, sb6VarM);
                    fo0.t(iHashCode, b33Var6, ne1Var3, b33Var6);
                    nl8.B(b33Var6, ne1Var2, ll5VarB);
                    b33Var6.b0(-319746090);
                    Iterator it = r55.Z(r55.Z(new g76(j78.X, Float.valueOf(0.35f)), new g76(j78.Y, fValueOf)), r55.Z(new g76(j78.Z, Float.valueOf(0.65f)), new g76(j78.h0, fValueOf)), r55.Y(new g76(j78.i0, Float.valueOf(0.45f)))).iterator();
                    while (it.hasNext()) {
                        List list5 = (List) it.next();
                        el7 el7VarA = cl7.a(new ys(12.0f, true, new qi0((byte) 6)), t.s0, b33Var6, 6);
                        int iHashCode2 = Long.hashCode(b33Var6.U);
                        sb6 sb6VarM2 = b33Var6.m();
                        ll5 ll5VarB2 = bi1.B(b33Var6, il5Var);
                        ff1.l.getClass();
                        b33Var6.e0();
                        Iterator it2 = it;
                        if (b33Var6.T) {
                            b33Var6.l(do3Var);
                        } else {
                            b33Var6.n0();
                        }
                        nl8.B(b33Var6, ne1Var5, el7VarA);
                        nl8.B(b33Var6, ne1Var4, sb6VarM2);
                        fo0.t(iHashCode2, b33Var6, ne1Var3, b33Var6);
                        nl8.B(b33Var6, ne1Var2, ll5VarB2);
                        b33Var6.b0(-600947340);
                        Iterator it3 = list5.iterator();
                        while (it3.hasNext()) {
                            g76 g76Var = (g76) it3.next();
                            j78 j78Var = (j78) g76Var.X;
                            float fFloatValue = ((Number) g76Var.Y).floatValue();
                            if (1.0f <= 0.0d) {
                                eq3.a("invalid weight; must be greater than zero");
                            }
                            e84 e84Var = new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                            Iterator it4 = it3;
                            ka1 ka1VarA2 = ia1.a(rw.e, t.w0, b33Var6, 48);
                            ne1 ne1Var6 = ne1Var2;
                            int iHashCode3 = Long.hashCode(b33Var6.U);
                            sb6 sb6VarM3 = b33Var6.m();
                            ll5 ll5VarB3 = bi1.B(b33Var6, e84Var);
                            ff1.l.getClass();
                            b33Var6.e0();
                            List list6 = list5;
                            if (b33Var6.T) {
                                b33Var6.l(do3Var);
                            } else {
                                b33Var6.n0();
                            }
                            nl8.B(b33Var6, ne1Var5, ka1VarA2);
                            nl8.B(b33Var6, ne1Var4, sb6VarM3);
                            fo0.t(iHashCode3, b33Var6, ne1Var3, b33Var6);
                            nl8.B(b33Var6, ne1Var6, ll5VarB3);
                            ll5 ll5VarB4 = rr5.B(oz.X(l68.f(il5Var, 1.0f), 1.0f, false), hk7.b(16.0f));
                            if (j78Var == ((j78) pj8Var.getValue())) {
                                ll5Var = ll5VarB4;
                                j = k76Var.e;
                            } else {
                                ll5Var = ll5VarB4;
                                j = k76Var.d;
                            }
                            il5 il5Var2 = il5Var;
                            ll5 ll5VarJ2 = bi1.j(ll5Var, 1.0f, j, hk7.b(16.0f));
                            boolean zI4 = b33Var6.i(aj0Var) | b33Var6.e(j78Var.ordinal()) | b33Var6.g(f13Var);
                            Object objP9 = b33Var6.P();
                            if (zI4) {
                                obj4 = obj16;
                            } else {
                                obj4 = obj16;
                                if (objP9 == obj4) {
                                }
                                ll5 ll5VarF0 = rr5.f0(eh9.Z(ll5VarJ2, false, null, null, (f13) objP9, 15), 12.0f);
                                b85 b85VarC = de0.c(t.n0, false);
                                int iHashCode4 = Long.hashCode(b33Var6.U);
                                sb6 sb6VarM4 = b33Var6.m();
                                ll5 ll5VarB5 = bi1.B(b33Var6, ll5VarF0);
                                b33Var6.e0();
                                if (b33Var6.T) {
                                    b33Var6.n0();
                                } else {
                                    b33Var6.l(do3Var);
                                }
                                nl8.B(b33Var6, ne1Var5, b85VarC);
                                nl8.B(b33Var6, ne1Var4, sb6VarM4);
                                fo0.t(iHashCode4, b33Var6, ne1Var3, b33Var6);
                                nl8.B(b33Var6, ne1Var6, ll5VarB5);
                                long j2 = k76Var.e;
                                long jC = p81.c(j2, 0.25f);
                                zD = b33Var6.d(fFloatValue);
                                objP = b33Var6.P();
                                if (!zD || objP == obj4) {
                                    objP = new az4(fFloatValue);
                                    b33Var6.k0(objP);
                                }
                                w02.o((f13) objP, j78Var, this.Y, j2, jC, null, 28.0f, false, null, null, b33Var6, 113246256);
                                il5Var = il5Var2;
                                wl1.v(b33Var6, true, il5Var, 6.0f, b33Var6);
                                zy4 zy4Var = zy4.a;
                                z69.b(un9.i(zy4.b(j78Var), b33Var6), null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var6.k(i89.b)).j, b33Var6, 0, 0, 131066);
                                b33Var6.q(true);
                                obj16 = obj4;
                                ne1Var2 = ne1Var6;
                                it3 = it4;
                                list5 = list6;
                            }
                            objP9 = new wz3(aj0Var, j78Var, f13Var, (byte) 18);
                            b33Var6.k0(objP9);
                            ll5 ll5VarF02 = rr5.f0(eh9.Z(ll5VarJ2, false, null, null, (f13) objP9, 15), 12.0f);
                            b85 b85VarC2 = de0.c(t.n0, false);
                            int iHashCode42 = Long.hashCode(b33Var6.U);
                            sb6 sb6VarM42 = b33Var6.m();
                            ll5 ll5VarB52 = bi1.B(b33Var6, ll5VarF02);
                            b33Var6.e0();
                            if (b33Var6.T) {
                            }
                            nl8.B(b33Var6, ne1Var5, b85VarC2);
                            nl8.B(b33Var6, ne1Var4, sb6VarM42);
                            fo0.t(iHashCode42, b33Var6, ne1Var3, b33Var6);
                            nl8.B(b33Var6, ne1Var6, ll5VarB52);
                            long j22 = k76Var.e;
                            long jC2 = p81.c(j22, 0.25f);
                            zD = b33Var6.d(fFloatValue);
                            objP = b33Var6.P();
                            if (!zD) {
                                objP = new az4(fFloatValue);
                                b33Var6.k0(objP);
                            }
                            w02.o((f13) objP, j78Var, this.Y, j22, jC2, null, 28.0f, false, null, null, b33Var6, 113246256);
                            il5Var = il5Var2;
                            wl1.v(b33Var6, true, il5Var, 6.0f, b33Var6);
                            zy4 zy4Var2 = zy4.a;
                            z69.b(un9.i(zy4.b(j78Var), b33Var6), null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var6.k(i89.b)).j, b33Var6, 0, 0, 131066);
                            b33Var6.q(true);
                            obj16 = obj4;
                            ne1Var2 = ne1Var6;
                            it3 = it4;
                            list5 = list6;
                        }
                        ne1 ne1Var7 = ne1Var2;
                        Object obj17 = obj16;
                        b33Var6.q(false);
                        if (list5.size() == 1) {
                            b33Var6.b0(-600906348);
                            ne1Var = ne1Var4;
                            if (1.0f <= 0.0d) {
                                eq3.a("invalid weight; must be greater than zero");
                            }
                            z2 = true;
                            d6.j(b33Var6, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                            z3 = false;
                        } else {
                            z2 = true;
                            z3 = false;
                            ne1Var = ne1Var4;
                            b33Var6.b0(-1448201655);
                        }
                        b33Var6.q(z3);
                        b33Var6.q(z2);
                        obj16 = obj17;
                        ne1Var4 = ne1Var;
                        ne1Var2 = ne1Var7;
                        it = it2;
                    }
                    b33Var6.q(false);
                    b33Var6.q(true);
                    break;
                } else {
                    b33Var6.V();
                    break;
                }
            default:
                j67 j67Var = (j67) obj9;
                String str2 = (String) obj8;
                wp7 wp7Var4 = (wp7) obj7;
                k76 k76Var2 = (k76) obj6;
                o94 o94Var = (o94) obj;
                lf1 lf1Var6 = (lf1) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                o94Var.getClass();
                if ((iIntValue6 & 6) == 0) {
                    z4 = true;
                    iIntValue6 |= ((b33) lf1Var6).g(o94Var) ? 4 : 2;
                } else {
                    z4 = true;
                }
                b33 b33Var7 = (b33) lf1Var6;
                if (b33Var7.S(iIntValue6 & 1, (iIntValue6 & 19) != 18 ? z4 : false)) {
                    List listM1 = i81.m1(j67Var.a, 25);
                    ArrayList arrayList6 = new ArrayList(j81.r0(listM1, 10));
                    Iterator it5 = listM1.iterator();
                    while (it5.hasNext()) {
                        arrayList6.add(((f67) it5.next()).f);
                    }
                    if (str2 == null || arrayList6.isEmpty()) {
                        z5 = false;
                    } else {
                        int size3 = arrayList6.size();
                        int i3 = 0;
                        while (i3 < size3) {
                            Object obj18 = arrayList6.get(i3);
                            i3++;
                            if (tt3.o0(((oc9) obj18).a, str2)) {
                                z5 = z4;
                            }
                        }
                        z5 = false;
                    }
                    boolean z8 = (z5 && wp7Var4.b.e()) ? z4 : false;
                    ll5 ll5VarG0 = rr5.g0(eh9.P(80, 48, b33Var7, o94.a(o94Var, l68.f(il5Var, 1.0f))), 16.0f, 6.0f);
                    ka1 ka1VarA3 = ia1.a(new ys(10.0f, z4, new qi0((byte) 6)), t.v0, b33Var7, 6);
                    int iHashCode5 = Long.hashCode(b33Var7.U);
                    sb6 sb6VarM5 = b33Var7.m();
                    ll5 ll5VarB6 = bi1.B(b33Var7, ll5VarG0);
                    ff1.l.getClass();
                    b33Var7.e0();
                    if (b33Var7.T) {
                        b33Var7.l(do3Var);
                    } else {
                        b33Var7.n0();
                    }
                    ne1 ne1Var8 = t.O0;
                    nl8.B(b33Var7, ne1Var8, ka1VarA3);
                    ne1 ne1Var9 = t.N0;
                    nl8.B(b33Var7, ne1Var9, sb6VarM5);
                    Integer numValueOf = Integer.valueOf(iHashCode5);
                    ne1 ne1Var10 = t.P0;
                    nl8.B(b33Var7, ne1Var10, numValueOf);
                    nl8.y(b33Var7);
                    ne1 ne1Var11 = t.M0;
                    nl8.B(b33Var7, ne1Var11, ll5VarB6);
                    Object objP10 = b33Var7.P();
                    if (objP10 == obj5) {
                        objP10 = fo0.h(b33Var7);
                    }
                    aq5 aq5Var2 = (aq5) objP10;
                    boolean z9 = z8;
                    ll5 ll5VarQ = t32.Q(l68.h(l68.f(il5Var, 1.0f), 50.0f), aq5Var2, 0.97f, b33Var7, 438);
                    if (z6) {
                        b33Var7.b0(596380256);
                        fk7Var = sy.a;
                        ll5VarJ = t32.o(il5Var, fk7Var, b33Var7, 2);
                        b33Var7.q(false);
                        aq5Var = aq5Var2;
                    } else {
                        b33Var7.b0(596381577);
                        b33Var7.q(false);
                        long j3 = k76Var2.g;
                        fk7Var = sy.a;
                        aq5Var = aq5Var2;
                        ll5VarJ = bi1.j(il5Var, 1.0f, j3, fk7Var);
                    }
                    ll5 ll5VarB7 = rr5.B(ll5VarQ.c(ll5VarJ), fk7Var);
                    xi7 xi7VarA = li7.a(false, 0.0f, k76Var2.e, null, 251);
                    boolean zH2 = b33Var7.h(z5) | b33Var7.i(wp7Var4) | b33Var7.i(arrayList6);
                    Object objP11 = b33Var7.P();
                    if (zH2 || objP11 == obj5) {
                        objP11 = new xu(z5, wp7Var4, arrayList6, (byte) 8);
                        b33Var7.k0(objP11);
                    }
                    ll5 ll5VarY = eh9.Y(ll5VarB7, aq5Var, xi7VarA, false, null, null, (f13) objP11, 28);
                    el7 el7VarA2 = cl7.a(rw.g, t.t0, b33Var7, 54);
                    int iHashCode6 = Long.hashCode(b33Var7.U);
                    sb6 sb6VarM6 = b33Var7.m();
                    ll5 ll5VarB8 = bi1.B(b33Var7, ll5VarY);
                    b33Var7.e0();
                    if (b33Var7.T) {
                        b33Var7.l(do3Var);
                    } else {
                        b33Var7.n0();
                    }
                    nl8.B(b33Var7, ne1Var8, el7VarA2);
                    nl8.B(b33Var7, ne1Var9, sb6VarM6);
                    fo0.t(iHashCode6, b33Var7, ne1Var10, b33Var7);
                    nl8.B(b33Var7, ne1Var11, ll5VarB8);
                    if (z9) {
                        hl3Var = tq1.h;
                        e86 e86Var = di3.a;
                        str = "pause";
                    } else {
                        hl3Var = tq1.g;
                        e86 e86Var2 = di3.a;
                        str = "play";
                    }
                    fi3.a(wl1.f(hl3Var, str), null, l68.m(il5Var, 22.0f), k76Var2.e, b33Var7, 432, 0);
                    d6.j(b33Var7, l68.o(il5Var, 10.0f));
                    z69.b(un9.i(z9 ? R.string.you_pause_recap : z5 ? R.string.you_resume_recap : R.string.you_play_recap, b33Var7), null, k76Var2.e, 0L, null, 0L, null, 0L, 0, false, 1, 0, eh9.r0(b89.a(((dh9) b33Var7.k(i89.b)).k, 0L, 0L, ax2.l0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211)), b33Var7, 0, 24576, 114682);
                    b33Var7.q(true);
                    b33Var7.q(true);
                    break;
                } else {
                    b33Var7.V();
                    break;
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ s8(bj1 bj1Var, boolean z, wp7 wp7Var, k94 k94Var, x46 x46Var) {
        this.i0 = bj1Var;
        this.Y = z;
        this.j0 = wp7Var;
        this.Z = k94Var;
        this.h0 = x46Var;
    }

    public /* synthetic */ s8(k76 k76Var, aj0 aj0Var, f13 f13Var, pj8 pj8Var, boolean z) {
        this.i0 = k76Var;
        this.j0 = aj0Var;
        this.Z = f13Var;
        this.h0 = pj8Var;
        this.Y = z;
    }

    public /* synthetic */ s8(th6 th6Var, ej6 ej6Var, fc5 fc5Var, boolean z, u15 u15Var) {
        this.i0 = th6Var;
        this.j0 = ej6Var;
        this.Z = fc5Var;
        this.Y = z;
        this.h0 = u15Var;
    }

    public /* synthetic */ s8(j67 j67Var, String str, wp7 wp7Var, boolean z, k76 k76Var) {
        this.i0 = j67Var;
        this.Z = str;
        this.j0 = wp7Var;
        this.Y = z;
        this.h0 = k76Var;
    }

    public /* synthetic */ s8(f5a f5aVar, bj1 bj1Var, boolean z, wp7 wp7Var, k94 k94Var) {
        this.Z = f5aVar;
        this.i0 = bj1Var;
        this.Y = z;
        this.j0 = wp7Var;
        this.h0 = k94Var;
    }

    public /* synthetic */ s8(boolean z, List list, zq5 zq5Var, oh2 oh2Var, zq5 zq5Var2) {
        this.Y = z;
        this.i0 = list;
        this.Z = zq5Var;
        this.j0 = oh2Var;
        this.h0 = zq5Var2;
    }
}
