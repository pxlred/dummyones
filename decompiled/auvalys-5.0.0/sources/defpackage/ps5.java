package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ps5 implements x13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ List Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ zq5 i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ Object p0;
    public final /* synthetic */ Object q0;
    public final /* synthetic */ Object r0;
    public final /* synthetic */ Object s0;

    public /* synthetic */ ps5(r02 r02Var, um umVar, List list, boolean z, um umVar2, um umVar3, fk7 fk7Var, k76 k76Var, zt5 zt5Var, lx8 lx8Var, zq5 zq5Var, ArrayList arrayList, boolean z2, b89 b89Var) {
        this.j0 = r02Var;
        this.k0 = umVar;
        this.Y = list;
        this.Z = z;
        this.l0 = umVar2;
        this.m0 = umVar3;
        this.n0 = fk7Var;
        this.o0 = k76Var;
        this.p0 = zt5Var;
        this.q0 = lx8Var;
        this.i0 = zq5Var;
        this.r0 = arrayList;
        this.h0 = z2;
        this.s0 = b89Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x05a8  */
    @Override // defpackage.x13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Object obj, Object obj2, Object obj3) {
        float f;
        float f2;
        zt5 zt5Var;
        boolean z;
        dj9 dj9Var;
        ll5 ll5VarB;
        ne1 ne1Var;
        final um umVar;
        final float f3;
        dj9 dj9Var2;
        zq5 zq5Var;
        s09 s09Var;
        zq5 zq5Var2;
        ps5 ps5Var = this;
        byte b = ps5Var.X;
        dj9 dj9Var3 = dj9.a;
        zh0 zh0Var = kf1.a;
        Object obj4 = ps5Var.s0;
        Object obj5 = ps5Var.r0;
        Object obj6 = ps5Var.q0;
        Object obj7 = ps5Var.p0;
        Object obj8 = ps5Var.o0;
        Object obj9 = ps5Var.n0;
        Object obj10 = ps5Var.m0;
        Object obj11 = ps5Var.l0;
        Object obj12 = ps5Var.k0;
        Object obj13 = ps5Var.j0;
        boolean z2 = true;
        switch (b) {
            case 0:
                dj9 dj9Var4 = dj9Var3;
                ne1 ne1Var2 = t.M0;
                ne1 ne1Var3 = t.P0;
                ne1 ne1Var4 = t.N0;
                ne1 ne1Var5 = t.O0;
                r02 r02Var = (r02) obj13;
                final um umVar2 = (um) obj12;
                um umVar3 = (um) obj11;
                um umVar4 = (um) obj10;
                fk7 fk7Var = (fk7) obj9;
                k76 k76Var = (k76) obj8;
                zt5 zt5Var2 = (zt5) obj7;
                lx8 lx8Var = (lx8) obj6;
                b89 b89Var = (b89) obj4;
                final qe0 qe0Var = (qe0) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ArrayList arrayList = (ArrayList) obj5;
                us usVar = rw.c;
                qe0Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((b33) lf1Var).g(qe0Var) ? 4 : 2;
                }
                zt5 zt5Var3 = zt5Var2;
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    final float fH = qi1.h(qe0Var.b) / 4.0f;
                    final float fD0 = r02Var.D0(8.0f);
                    final float fD02 = r02Var.D0(46.0f);
                    boolean zD = b33Var.d(fD02) | b33Var.i(umVar2);
                    final List list = ps5Var.Y;
                    boolean zI = zD | b33Var.i(list) | b33Var.d(fD0) | b33Var.d(fH);
                    final boolean z3 = ps5Var.Z;
                    byte b2 = 14;
                    boolean zH = ((iIntValue & 14) == 4) | zI | b33Var.h(z3);
                    Object objP = b33Var.P();
                    if (zH || objP == zh0Var) {
                        objP = new x13() { // from class: qs5
                            @Override // defpackage.x13
                            public final Object d(Object obj14, Object obj15, Object obj16) {
                                um umVar5;
                                e85 e85Var = (e85) obj14;
                                x75 x75Var = (x75) obj15;
                                qi1 qi1Var = (qi1) obj16;
                                e85Var.getClass();
                                x75Var.getClass();
                                float fFloatValue = fD02;
                                int i = 0;
                                while (true) {
                                    umVar5 = umVar2;
                                    if (i >= 4) {
                                        break;
                                    }
                                    fFloatValue += (((Number) list.get(i)).floatValue() + fD0) * ot5.b(umVar5, i);
                                    i++;
                                }
                                int iM0 = k75.m0(fFloatValue);
                                int iG = qi1.g(qi1Var.a);
                                if (!((iG >= 0) & (iM0 >= 0))) {
                                    iq3.a("width and height must be >= 0");
                                }
                                return e85Var.c0(iM0, qi1.g(qi1Var.a), he2.X, new wb1(umVar5, fH, z3, qe0Var, iM0, x75Var.S(ri1.h(iM0, iM0, iG, iG))));
                            }
                        };
                        f = fD0;
                        b33Var.k0(objP);
                    } else {
                        f = fD0;
                    }
                    il5 il5Var = il5.b;
                    ll5 ll5VarO = y76.O(il5Var, (x13) objP);
                    boolean zI2 = b33Var.i(umVar3) | b33Var.i(umVar4);
                    Object objP2 = b33Var.P();
                    if (zI2 || objP2 == zh0Var) {
                        f2 = f;
                        objP2 = new ho1(umVar3, umVar4, (byte) 3);
                        b33Var.k0(objP2);
                    } else {
                        f2 = f;
                    }
                    ll5 ll5VarB2 = rr5.B(yd5.C(ll5VarO, (h13) objP2), fk7Var);
                    long j = k76Var.e;
                    um umVar5 = umVar2;
                    long j2 = k76Var.e;
                    de0.a(bi1.j(bi1.h(ll5VarB2, p81.c(j, 0.07f), oz.z), 1.0f, p81.c(j2, 0.16f), fk7Var), b33Var, 0);
                    mp2 mp2Var = l68.c;
                    el7 el7VarA = cl7.a(usVar, t.s0, b33Var, 0);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB3 = bi1.B(b33Var, mp2Var);
                    ff1.l.getClass();
                    b33Var.e0();
                    boolean z4 = b33Var.T;
                    do3 do3Var = p74.W0;
                    if (z4) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var5, el7VarA);
                    nl8.B(b33Var, ne1Var4, sb6VarM);
                    fo0.t(iHashCode, b33Var, ne1Var3, b33Var);
                    nl8.B(b33Var, ne1Var2, ll5VarB3);
                    b33Var.b0(-1656649322);
                    final int i = 0;
                    while (i < 4) {
                        if (!((Boolean) ps5Var.i0.getValue()).booleanValue()) {
                            zt5Var = zt5Var3;
                            z = zt5Var.c.h() == i ? z2 : false;
                        } else if (k75.m0(((Number) umVar5.e()).floatValue()) == i) {
                            z = z2;
                            zt5Var = zt5Var3;
                        } else {
                            zt5Var = zt5Var3;
                        }
                        b33 b33Var2 = b33Var;
                        zt5Var3 = zt5Var;
                        long j3 = j2;
                        vm vmVarA = w58.a(z ? j2 : p81.c(j2, 0.62f), rw.h0(180, 0, null, 6), "tint", b33Var2, 432, 8);
                        vm vmVarB = wm.b(z ? 1.12f : 1.0f, rw.f0(0.45f, 1500.0f, null, 4), "tab", b33Var2, 3120, 20);
                        ll5 ll5VarC = l68.c(new e84(1.0f, z2), 1.0f);
                        Object objP3 = b33Var2.P();
                        if (objP3 == zh0Var) {
                            objP3 = new lj5((byte) 11);
                            b33Var2.k0(objP3);
                        }
                        ll5 ll5VarB4 = nw7.b(ll5VarC, false, (h13) objP3);
                        if (i == 0) {
                            dj9Var = dj9Var4;
                            ll5VarB = xt8.b(il5Var, dj9Var, new zh(lx8Var.b, (byte) 2));
                        } else {
                            dj9Var = dj9Var4;
                            ll5VarB = il5Var;
                        }
                        ll5 ll5VarC2 = ll5VarB4.c(ll5VarB);
                        b85 b85VarC = de0.c(t.n0, false);
                        dj9Var4 = dj9Var;
                        int iHashCode2 = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM2 = b33Var2.m();
                        ll5 ll5VarB5 = bi1.B(b33Var2, ll5VarC2);
                        ff1.l.getClass();
                        b33Var2.e0();
                        zh0 zh0Var2 = zh0Var;
                        if (b33Var2.T) {
                            b33Var2.l(do3Var);
                        } else {
                            b33Var2.n0();
                        }
                        nl8.B(b33Var2, ne1Var5, b85VarC);
                        nl8.B(b33Var2, ne1Var4, sb6VarM2);
                        fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
                        nl8.B(b33Var2, ne1Var2, ll5VarB5);
                        ll5 ll5VarO2 = y76.O(il5Var, new rf4((byte) 15));
                        el7 el7VarA2 = cl7.a(usVar, t.t0, b33Var2, 48);
                        int iHashCode3 = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM3 = b33Var2.m();
                        ll5 ll5VarB6 = bi1.B(b33Var2, ll5VarO2);
                        b33Var2.e0();
                        if (b33Var2.T) {
                            b33Var2.l(do3Var);
                        } else {
                            b33Var2.n0();
                        }
                        nl8.B(b33Var2, ne1Var5, el7VarA2);
                        nl8.B(b33Var2, ne1Var4, sb6VarM3);
                        fo0.t(iHashCode3, b33Var2, ne1Var3, b33Var2);
                        nl8.B(b33Var2, ne1Var2, ll5VarB6);
                        hl3 hl3VarL = ot5.l(i, z);
                        ArrayList arrayList2 = arrayList;
                        String str = (String) arrayList2.get(i);
                        long j4 = ((p81) vmVarA.getValue()).a;
                        ll5 ll5VarM = l68.m(il5Var, 24.0f);
                        boolean zG = b33Var2.g(vmVarB);
                        Object objP4 = b33Var2.P();
                        if (zG) {
                            zh0Var = zh0Var2;
                        } else {
                            zh0Var = zh0Var2;
                            if (objP4 != zh0Var) {
                                ne1Var = ne1Var3;
                            }
                            fi3.a(hl3VarL, str, yd5.C(ll5VarM, (h13) objP4), j4, b33Var2, 0, 0);
                            if (this.h0) {
                                b33Var2.b0(-1271226655);
                                String str2 = (String) arrayList2.get(i);
                                long j5 = ((p81) vmVarA.getValue()).a;
                                umVar = umVar5;
                                f3 = f2;
                                boolean zI3 = b33Var2.i(umVar) | b33Var2.e(i) | b33Var2.d(f3);
                                arrayList = arrayList2;
                                Object objP5 = b33Var2.P();
                                if (zI3 || objP5 == zh0Var) {
                                    objP5 = new x13() { // from class: rs5
                                        @Override // defpackage.x13
                                        public final Object d(Object obj14, Object obj15, Object obj16) {
                                            e85 e85Var = (e85) obj14;
                                            x75 x75Var = (x75) obj15;
                                            e85Var.getClass();
                                            x75Var.getClass();
                                            float fB = ot5.b(umVar, i);
                                            ud6 ud6VarS = x75Var.S(ri1.b(0, 0, 0, 0, 15));
                                            float f4 = ud6VarS.X;
                                            float f5 = f3;
                                            return e85Var.c0(k75.m0((f4 + f5) * fB), ud6VarS.Y, he2.X, new ms5(ud6VarS, f5, fB));
                                        }
                                    };
                                    b33Var2.k0(objP5);
                                }
                                ll5 ll5VarO3 = y76.O(il5Var, (x13) objP5);
                                boolean zI4 = b33Var2.i(umVar) | b33Var2.e(i);
                                Object objP6 = b33Var2.P();
                                if (zI4 || objP6 == zh0Var) {
                                    objP6 = new oc(i, (Object) umVar, (byte) 8);
                                    b33Var2.k0(objP6);
                                }
                                z69.b(str2, yd5.C(ll5VarO3, (h13) objP6), j5, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89Var, b33Var2, 0, 27648, 106488);
                                b33Var2.q(false);
                            } else {
                                umVar = umVar5;
                                arrayList = arrayList2;
                                f3 = f2;
                                b33Var2.b0(-1270227246);
                                b33Var2.q(false);
                            }
                            b33Var2.q(true);
                            b33Var2.q(true);
                            i++;
                            ps5Var = this;
                            f2 = f3;
                            b33Var = b33Var2;
                            umVar5 = umVar;
                            z2 = true;
                            ne1Var3 = ne1Var;
                            j2 = j3;
                            b2 = 14;
                        }
                        ne1Var = ne1Var3;
                        objP4 = new lq(vmVarB, b2);
                        b33Var2.k0(objP4);
                        fi3.a(hl3VarL, str, yd5.C(ll5VarM, (h13) objP4), j4, b33Var2, 0, 0);
                        if (this.h0) {
                        }
                        b33Var2.q(true);
                        b33Var2.q(true);
                        i++;
                        ps5Var = this;
                        f2 = f3;
                        b33Var = b33Var2;
                        umVar5 = umVar;
                        z2 = true;
                        ne1Var3 = ne1Var;
                        j2 = j3;
                        b2 = 14;
                    }
                    b33 b33Var3 = b33Var;
                    b33Var3.q(false);
                    b33Var3.q(z2);
                } else {
                    b33Var.V();
                }
                return dj9Var4;
            default:
                s09 s09Var2 = (s09) obj13;
                bq bqVar = (bq) obj12;
                String str3 = (String) obj11;
                Context context = (Context) obj10;
                String str4 = (String) obj9;
                o29 o29Var = (o29) obj8;
                v19 v19Var = (v19) obj7;
                zq5 zq5Var3 = (zq5) obj6;
                zq5 zq5Var4 = (zq5) obj5;
                zq5 zq5Var5 = (zq5) obj4;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var4 = (b33) lf1Var2;
                if (!b33Var4.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var4.V();
                    return dj9Var3;
                }
                String strI = un9.i(R.string.temu_menu_invite, b33Var4);
                Object objP7 = b33Var4.P();
                zq5 zq5Var6 = ps5Var.i0;
                if (objP7 == zh0Var) {
                    dj9Var2 = dj9Var3;
                    objP7 = new q71(zq5Var6, zq5Var3, (byte) 25);
                    b33Var4.k0(objP7);
                } else {
                    dj9Var2 = dj9Var3;
                }
                qv3.a(strI, (f13) objP7, l80.K(null, "add"), null, null, false, false, s09Var2 != null, 0L, null, null, null, b33Var4, 48, 0, 3960);
                String strI2 = un9.i(R.string.temu_menu_save, b33Var4);
                boolean zI5 = b33Var4.i(bqVar) | b33Var4.g(str3);
                List list2 = ps5Var.Y;
                boolean zI6 = zI5 | b33Var4.i(list2) | b33Var4.i(context);
                Object objP8 = b33Var4.P();
                if (zI6 || objP8 == zh0Var) {
                    zq5Var = zq5Var6;
                    objP8 = new qh((Object) bqVar, (Object) zq5Var, (Object) str3, (Object) list2, (Object) context, (byte) 29);
                    b33Var4.k0(objP8);
                } else {
                    zq5Var = zq5Var6;
                }
                qv3.a(strI2, (f13) objP8, l80.K(null, "playlist_add"), null, null, false, false, ps5Var.Z, 0L, null, null, null, b33Var4, 0, 0, 3960);
                String strI3 = un9.i(R.string.temu_menu_card, b33Var4);
                boolean zI7 = b33Var4.i(s09Var2) | b33Var4.i(bqVar) | b33Var4.i(context) | b33Var4.g(str4) | b33Var4.i(o29Var);
                boolean z5 = ps5Var.h0;
                boolean zH2 = zI7 | b33Var4.h(z5);
                Object objP9 = b33Var4.P();
                if (zH2 || objP9 == zh0Var) {
                    s09Var = s09Var2;
                    zq5 zq5Var7 = zq5Var;
                    objP9 = new yy3(s09Var, bqVar, zq5Var7, context, str4, o29Var, z5);
                    zq5Var2 = zq5Var7;
                    b33Var4.k0(objP9);
                } else {
                    s09Var = s09Var2;
                    zq5Var2 = zq5Var;
                }
                qv3.a(strI3, (f13) objP9, l80.K(null, "share"), null, null, false, false, s09Var != null, 0L, null, null, null, b33Var4, 0, 0, 3960);
                String strI4 = un9.i(R.string.temu_menu_members, b33Var4);
                Object objP10 = b33Var4.P();
                if (objP10 == zh0Var) {
                    objP10 = new q71(zq5Var2, zq5Var4, (byte) 26);
                    b33Var4.k0(objP10);
                }
                qv3.a(strI4, (f13) objP10, l80.K(null, "user"), null, null, false, false, ((p09) v19Var.c.getValue()) != null, 0L, null, null, null, b33Var4, 48, 0, 3960);
                qv3.g(0, b33Var4);
                String strI5 = un9.i(R.string.temu_menu_leave, b33Var4);
                Object objP11 = b33Var4.P();
                if (objP11 == zh0Var) {
                    objP11 = new q71(zq5Var2, zq5Var5, (byte) 27);
                    b33Var4.k0(objP11);
                }
                qv3.a(strI5, (f13) objP11, l80.K(null, "logout"), null, null, false, true, false, 0L, null, null, null, b33Var4, 1572912, 0, 4024);
                return dj9Var2;
        }
    }

    public /* synthetic */ ps5(s09 s09Var, bq bqVar, String str, List list, Context context, boolean z, String str2, o29 o29Var, boolean z2, v19 v19Var, zq5 zq5Var, zq5 zq5Var2, zq5 zq5Var3, zq5 zq5Var4) {
        this.j0 = s09Var;
        this.k0 = bqVar;
        this.l0 = str;
        this.Y = list;
        this.m0 = context;
        this.Z = z;
        this.n0 = str2;
        this.o0 = o29Var;
        this.h0 = z2;
        this.p0 = v19Var;
        this.i0 = zq5Var;
        this.q0 = zq5Var2;
        this.r0 = zq5Var3;
        this.s0 = zq5Var4;
    }
}
