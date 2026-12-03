package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class wc implements h13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ List Y;
    public final /* synthetic */ List Z;
    public final /* synthetic */ String h0;
    public final /* synthetic */ boolean i0;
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
    public final /* synthetic */ Object t0;
    public final /* synthetic */ Object u0;

    public /* synthetic */ wc(ta7 ta7Var, j67 j67Var, List list, List list2, p97 p97Var, zq5 zq5Var, zq5 zq5Var2, t87 t87Var, f13 f13Var, zq5 zq5Var3, zq5 zq5Var4, zq5 zq5Var5, String str, wp7 wp7Var, boolean z, k76 k76Var) {
        this.j0 = ta7Var;
        this.k0 = j67Var;
        this.Y = list;
        this.Z = list2;
        this.l0 = p97Var;
        this.m0 = zq5Var;
        this.n0 = zq5Var2;
        this.o0 = t87Var;
        this.p0 = f13Var;
        this.q0 = zq5Var3;
        this.r0 = zq5Var4;
        this.s0 = zq5Var5;
        this.h0 = str;
        this.t0 = wp7Var;
        this.i0 = z;
        this.u0 = k76Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        int i;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.u0;
        Object obj3 = this.t0;
        Object obj4 = this.s0;
        Object obj5 = this.r0;
        Object obj6 = this.q0;
        Object obj7 = this.p0;
        Object obj8 = this.o0;
        Object obj9 = this.n0;
        Object obj10 = this.m0;
        Object obj11 = this.l0;
        Object obj12 = this.k0;
        Object obj13 = this.j0;
        byte b2 = 1;
        switch (b) {
            case 0:
                md mdVar = (md) obj11;
                List list = (List) obj13;
                final String str = (String) obj9;
                final List list2 = (List) obj12;
                final b66 b66Var = (b66) obj6;
                final mu7 mu7Var = (mu7) obj4;
                final ny3 ny3Var = (ny3) obj3;
                final pj8 pj8Var = (pj8) obj2;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                String str2 = this.h0;
                final List list3 = this.Y;
                final boolean z = this.i0;
                lb4.b0(lb4Var, "header", new ce1(-146568984, true, new jc((bc) obj10, str2, (h13) obj8, list3, (Context) obj7, str, list2, z, b66Var, (dc) obj5, mdVar)), 2);
                if (list3.isEmpty() && !((Boolean) mdVar.g.getValue()).booleanValue()) {
                    lb4.b0(lb4Var, "none", sg0.g, 2);
                }
                final List list4 = this.Z;
                lb4Var.c0(list4.size(), new kc(list4, (byte) 0), new a6((byte) 19), new ce1(-609997135, true, new y13() { // from class: lc
                    @Override // defpackage.y13
                    public final Object j(Object obj14, Object obj15, Object obj16, Object obj17) {
                        final int iIntValue = ((Integer) obj15).intValue();
                        lf1 lf1Var = (lf1) obj16;
                        int iIntValue2 = ((Integer) obj17).intValue();
                        ((o94) obj14).getClass();
                        if ((iIntValue2 & 48) == 0) {
                            iIntValue2 |= ((b33) lf1Var).e(iIntValue) ? 32 : 16;
                        }
                        b33 b33Var = (b33) lf1Var;
                        if (b33Var.S(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                            List list5 = list4;
                            final int iIntValue3 = ((Number) list5.get(iIntValue)).intValue();
                            final oc9 oc9Var = (oc9) list3.get(iIntValue3);
                            int i2 = iIntValue3 + 1;
                            String str3 = oc9Var.a;
                            final String str4 = str;
                            boolean zO0 = tt3.o0(str3, str4);
                            pj8 pj8Var2 = pj8Var;
                            boolean zContains = ((s65) pj8Var2.getValue()).a.contains(str3);
                            boolean zContains2 = ((s65) pj8Var2.getValue()).b.contains(str3);
                            boolean zContains3 = ((s65) pj8Var2.getValue()).c.contains(str3);
                            final mu7 mu7Var2 = mu7Var;
                            Boolean boolValueOf = mu7Var2.a() ? Boolean.valueOf(mu7Var2.b().contains(Integer.valueOf(iIntValue3))) : null;
                            String strV = a66.v(oc9Var);
                            boolean zG = b33Var.g(mu7Var2) | b33Var.e(iIntValue3) | b33Var.i(oc9Var) | b33Var.g(str4);
                            final b66 b66Var2 = b66Var;
                            boolean zI = zG | b33Var.i(b66Var2);
                            final List list6 = list2;
                            boolean zI2 = zI | b33Var.i(list6) | ((iIntValue2 & 112) == 32);
                            Object objP = b33Var.P();
                            zh0 zh0Var = kf1.a;
                            if (zI2 || objP == zh0Var) {
                                f13 f13Var = new f13() { // from class: mc
                                    @Override // defpackage.f13
                                    public final Object a() {
                                        mu7 mu7Var3 = mu7Var2;
                                        if (mu7Var3.a()) {
                                            mu7Var3.e(iIntValue3);
                                        } else {
                                            boolean zO02 = tt3.o0(oc9Var.a, str4);
                                            b66 b66Var3 = b66Var2;
                                            if (zO02) {
                                                b66Var3.c();
                                            } else {
                                                b66.b(b66Var3, list6, iIntValue, 4);
                                            }
                                        }
                                        return dj9.a;
                                    }
                                };
                                b33Var.k0(f13Var);
                                objP = f13Var;
                            }
                            f13 f13Var2 = (f13) objP;
                            boolean zG2 = b33Var.g(mu7Var2) | b33Var.e(iIntValue3) | b33Var.i(list5);
                            Object objP2 = b33Var.P();
                            if (zG2 || objP2 == zh0Var) {
                                objP2 = new nc(mu7Var2, iIntValue3, list5, (byte) 0);
                                b33Var.k0(objP2);
                            }
                            f13 f13Var3 = (f13) objP2;
                            Integer numValueOf = Integer.valueOf(i2);
                            boolean zG3 = b33Var.g(mu7Var2) | b33Var.e(iIntValue3);
                            Object objP3 = b33Var.P();
                            if (zG3 || objP3 == zh0Var) {
                                objP3 = new oc(mu7Var2, iIntValue3, (byte) 0);
                                b33Var.k0(objP3);
                            }
                            a66.l(oc9Var, ny3Var, f13Var2, f13Var3, numValueOf, zO0, zContains, zContains2, zContains3, boolValueOf, false, strV, z, false, (h13) objP3, b33Var, 0, 3072, 17408);
                        } else {
                            b33Var.V();
                        }
                        return dj9.a;
                    }
                }));
                if (!list.isEmpty()) {
                    lb4.b0(lb4Var, "versions", new ce1(-548363846, true, new w(list, ny3Var, (byte) 4)), 2);
                    break;
                }
                break;
            default:
                ta7 ta7Var = (ta7) obj13;
                j67 j67Var = (j67) obj12;
                p97 p97Var = (p97) obj11;
                zq5 zq5Var = (zq5) obj10;
                zq5 zq5Var2 = (zq5) obj9;
                f13 f13Var = (f13) obj7;
                zq5 zq5Var3 = (zq5) obj4;
                wp7 wp7Var = (wp7) obj3;
                k76 k76Var = (k76) obj2;
                lb4 lb4Var2 = (lb4) obj;
                lb4Var2.getClass();
                lb4.b0(lb4Var2, "periods", new ce1(250263549, true, new la4(this.Z, (Object) p97Var, zq5Var, zq5Var2, (byte) 22)), 2);
                lb4.b0(lb4Var2, "hero", new ce1(-726466074, true, new x40(j67Var, p97Var, (t87) obj8, ta7Var, f13Var, (zq5) obj6, (zq5) obj5)), 2);
                if (ta7Var != null) {
                    lb4.b0(lb4Var2, "pair", new ce1(942629698, true, new w(ta7Var, f13Var, (byte) 28)), 2);
                }
                if (j67Var != null) {
                    byte b3 = 25;
                    if (!j67Var.a()) {
                        lb4.b0(lb4Var2, "actions", new ce1(-484640548, true, new s8(j67Var, this.h0, wp7Var, this.i0, k76Var)), 2);
                        List list5 = this.Y;
                        if (!list5.isEmpty()) {
                            lb4.b0(lb4Var2, "highlights", new ce1(745279969, true, new ew(list5, (byte) 3)), 2);
                        }
                        List listM1 = i81.m1(j67Var.a, 25);
                        ArrayList arrayList = new ArrayList(j81.r0(listM1, 10));
                        Iterator it = listM1.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((f67) it.next()).f);
                        }
                        lb4.b0(lb4Var2, "songs", new ce1(-905661563, true, new mu((Object) j67Var, (Object) zq5Var2, (Object) wp7Var, (Object) arrayList, (Object) k76Var, (byte) 10)), 2);
                        if (!j67Var.b.isEmpty()) {
                            lb4.b0(lb4Var2, "artists", new ce1(-68051126, true, new x97(j67Var, wp7Var, (byte) 0)), 2);
                        }
                        if (j67Var.c.isEmpty()) {
                            i = 2;
                        } else {
                            i = 2;
                            lb4.b0(lb4Var2, "albums", new ce1(1643227241, true, new x97(j67Var, wp7Var, b2)), 2);
                        }
                        lb4.b0(lb4Var2, "end", rr5.t, i);
                        break;
                    } else {
                        lb4.b0(lb4Var2, "empty", new ce1(-1974677380, true, new z6(p97Var, zq5Var, zq5Var3, b3)), 2);
                        break;
                    }
                } else {
                    lb4.b0(lb4Var2, "loading", rr5.s, 2);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ wc(List list, md mdVar, List list2, List list3, bc bcVar, String str, h13 h13Var, Context context, String str2, List list4, boolean z, b66 b66Var, dc dcVar, mu7 mu7Var, ny3 ny3Var, zq5 zq5Var) {
        this.Y = list;
        this.l0 = mdVar;
        this.Z = list2;
        this.j0 = list3;
        this.m0 = bcVar;
        this.h0 = str;
        this.o0 = h13Var;
        this.p0 = context;
        this.n0 = str2;
        this.k0 = list4;
        this.i0 = z;
        this.q0 = b66Var;
        this.r0 = dcVar;
        this.s0 = mu7Var;
        this.t0 = ny3Var;
        this.u0 = zq5Var;
    }
}
