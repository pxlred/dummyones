package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zz3 implements x13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ ArrayList Y;
    public final /* synthetic */ f13 Z;
    public final /* synthetic */ Context h0;
    public final /* synthetic */ String i0;
    public final /* synthetic */ String j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ Object p0;
    public final /* synthetic */ Object q0;
    public final /* synthetic */ Object r0;
    public final /* synthetic */ Object s0;

    public /* synthetic */ zz3(li6 li6Var, ArrayList arrayList, List list, f13 f13Var, f13 f13Var2, oh6 oh6Var, f13 f13Var3, Context context, g9 g9Var, fc5 fc5Var, th6 th6Var, String str, String str2, String str3) {
        this.k0 = li6Var;
        this.Y = arrayList;
        this.l0 = list;
        this.Z = f13Var;
        this.m0 = f13Var2;
        this.n0 = oh6Var;
        this.o0 = f13Var3;
        this.h0 = context;
        this.p0 = g9Var;
        this.q0 = fc5Var;
        this.r0 = th6Var;
        this.i0 = str;
        this.j0 = str2;
        this.s0 = str3;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        boolean z;
        boolean z2;
        th6 th6Var;
        g9 g9Var;
        f13 f13Var;
        oh6 oh6Var;
        List list;
        b33 b33Var;
        f13 f13Var2;
        l76 l76Var;
        ArrayList arrayList;
        Object y40Var;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj4 = kf1.a;
        Object obj5 = this.s0;
        Object obj6 = this.r0;
        Object obj7 = this.q0;
        Object obj8 = this.p0;
        Object obj9 = this.o0;
        Object obj10 = this.n0;
        Object obj11 = this.m0;
        Object obj12 = this.l0;
        Object obj13 = this.k0;
        switch (b) {
            case 0:
                hl3 hl3Var = cd4.a;
                fk6 fk6Var = (fk6) obj13;
                h13 h13Var = (h13) obj12;
                bq bqVar = (bq) obj11;
                Object obj14 = (pj8) obj10;
                pj8 pj8Var = (pj8) obj9;
                wp7 wp7Var = (wp7) obj6;
                x42 x42Var = (x42) obj5;
                ArrayList arrayList2 = (ArrayList) obj7;
                pj8 pj8Var2 = (pj8) obj8;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var2 = (b33) lf1Var;
                if (b33Var2.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    if (fk6Var.f) {
                        b33Var2.b0(-1778026304);
                        hl3 hl3VarD = cd4.d();
                        String strI = un9.i(R.string.menus_rename, b33Var2);
                        boolean zG = b33Var2.g(h13Var) | b33Var2.i(fk6Var);
                        Object objP = b33Var2.P();
                        if (zG || objP == obj4) {
                            objP = new tb(h13Var, fk6Var, (byte) 1);
                            b33Var2.k0(objP);
                        }
                        kz7.p(hl3VarD, strI, null, false, 0L, null, null, false, (f13) objP, b33Var2, 0, 508);
                        z = false;
                    } else {
                        z = false;
                        b33Var2.b0(715847838);
                    }
                    b33Var2.q(z);
                    hl3 hl3VarJ = ((Boolean) pj8Var.getValue()).booleanValue() ? cd4.A : cd4.j();
                    String strI2 = un9.i(((Boolean) pj8Var.getValue()).booleanValue() ? R.string.menus_unpin : R.string.menus_pin, b33Var2);
                    boolean zI = b33Var2.i(bqVar);
                    String str = this.i0;
                    boolean zG2 = zI | b33Var2.g(str);
                    String str2 = this.j0;
                    boolean zG3 = zG2 | b33Var2.g(str2) | b33Var2.i(fk6Var) | b33Var2.g(obj14) | b33Var2.g(pj8Var);
                    f13 f13Var3 = this.Z;
                    boolean zG4 = zG3 | b33Var2.g(f13Var3);
                    Object objP2 = b33Var2.P();
                    if (zG4 || objP2 == obj4) {
                        Object u01Var = new u01(bqVar, f13Var3, str, str2, fk6Var, obj14, pj8Var, (byte) 1);
                        b33Var2.k0(u01Var);
                        objP2 = u01Var;
                    }
                    kz7.p(hl3VarJ, strI2, null, false, 0L, null, null, false, (f13) objP2, b33Var2, 0, 508);
                    ArrayList arrayList3 = this.Y;
                    if (arrayList3.isEmpty()) {
                        b33Var2.b0(716310110);
                        b33Var2.q(false);
                    } else {
                        b33Var2.b0(716221698);
                        kz7.k(wp7Var, fk6Var.b, arrayList3, x42Var, (Map) pj8Var2.getValue(), h13Var, false, null, b33Var2, 8, 192);
                        b33Var2.q(false);
                    }
                    if (arrayList2.isEmpty()) {
                        z2 = false;
                        b33Var2.b0(716468830);
                    } else {
                        b33Var2.b0(-1778007233);
                        hl3 hl3VarE = cd4.e();
                        String strI3 = un9.i(R.string.menus_export, b33Var2);
                        boolean zG5 = b33Var2.g(h13Var) | b33Var2.i(fk6Var) | b33Var2.i(arrayList2);
                        Object objP3 = b33Var2.P();
                        if (zG5 || objP3 == obj4) {
                            objP3 = new sy3(h13Var, fk6Var, arrayList2, (byte) 0);
                            b33Var2.k0(objP3);
                        }
                        kz7.p(hl3VarE, strI3, null, false, 0L, null, null, false, (f13) objP3, b33Var2, 0, 508);
                        z2 = false;
                    }
                    b33Var2.q(z2);
                    hl3 hl3VarC = cd4.c();
                    String strI4 = un9.i(R.string.menus_delete_playlist, b33Var2);
                    boolean zG6 = b33Var2.g(h13Var);
                    Context context = this.h0;
                    boolean zI2 = b33Var2.i(context) | zG6 | b33Var2.i(fk6Var) | b33Var2.i(bqVar);
                    Object objP4 = b33Var2.P();
                    if (zI2 || objP4 == obj4) {
                        Object y40Var2 = new y40((Object) h13Var, context, (Object) fk6Var, (Object) bqVar, (byte) 14);
                        b33Var2.k0(y40Var2);
                        objP4 = y40Var2;
                    }
                    kz7.p(hl3VarC, strI4, null, false, 0L, null, null, true, (f13) objP4, b33Var2, 100663296, 252);
                    break;
                } else {
                    b33Var2.V();
                    break;
                }
            default:
                li6 li6Var = (li6) obj13;
                List list2 = (List) obj12;
                f13 f13Var4 = (f13) obj11;
                oh6 oh6Var2 = (oh6) obj10;
                f13 f13Var5 = (f13) obj9;
                g9 g9Var2 = (g9) obj8;
                fc5 fc5Var = (fc5) obj7;
                th6 th6Var2 = (th6) obj6;
                String str3 = (String) obj5;
                la1 la1Var = (la1) obj;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                la1Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((b33) lf1Var2).g(la1Var) ? 4 : 2;
                }
                int i = iIntValue2;
                b33 b33Var3 = (b33) lf1Var2;
                if (!b33Var3.S(i & 1, (i & 19) != 18)) {
                    b33Var3.V();
                    break;
                } else {
                    oh6 oh6VarX = o42.x("sleep_timer", list2);
                    b33Var3.b0(-68580786);
                    List list3 = li6.f;
                    ArrayList arrayList4 = new ArrayList(j81.r0(list3, 10));
                    Iterator it = list3.iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        Iterator it2 = it;
                        f13 f13Var6 = this.Z;
                        Context context2 = this.h0;
                        if (!zHasNext) {
                            th6 th6Var3 = th6Var2;
                            g9 g9Var3 = g9Var2;
                            List list4 = list2;
                            b33 b33Var4 = b33Var3;
                            b33Var4.q(false);
                            qv3.c(arrayList4, 0, b33Var4, 0, 2);
                            qv3.g(0, b33Var4);
                            String strI5 = un9.i(R.string.pm_section_song, b33Var4);
                            List list5 = li6.g;
                            ArrayList arrayList5 = new ArrayList();
                            for (Object obj15 : list5) {
                                if (li6Var.a((bi6) obj15)) {
                                    arrayList5.add(obj15);
                                }
                            }
                            x40 x40Var = new x40(f13Var6, this.j0, g9Var3, str3, context2, fc5Var, list4);
                            g9 g9Var4 = g9Var3;
                            o42.B(strI5, arrayList5, rw.Y(1683039338, x40Var, b33Var4), b33Var4, 384);
                            qv3.g(0, b33Var4);
                            String strI6 = un9.i(R.string.pm_section_sound, b33Var4);
                            List list6 = li6.h;
                            ArrayList arrayList6 = new ArrayList();
                            for (Object obj16 : list6) {
                                if (li6Var.a((bi6) obj16)) {
                                    arrayList6.add(obj16);
                                }
                            }
                            o42.B(strI6, arrayList6, rw.Y(-660600671, new sz7(g9Var4, la1Var, f13Var6, th6Var3, context2, list4), b33Var4), b33Var4, 384);
                            qv3.g(0, b33Var4);
                            b33Var4.b0(-68401390);
                            ArrayList arrayList7 = this.Y;
                            int size = arrayList7.size();
                            int i2 = 0;
                            while (i2 < size) {
                                Object obj17 = arrayList7.get(i2);
                                i2++;
                                oh6 oh6Var3 = (oh6) obj17;
                                g9 g9Var5 = g9Var4;
                                o42.e(oh6Var3, oh6Var3.b, g9Var5, f13Var6, null, b33Var4, 512, 16);
                                g9Var4 = g9Var5;
                            }
                            b33Var4.q(false);
                            List list7 = li6.i;
                            ArrayList arrayList8 = new ArrayList();
                            for (Object obj18 : list7) {
                                if (li6Var.a((bi6) obj18)) {
                                    arrayList8.add(obj18);
                                }
                            }
                            int size2 = arrayList8.size();
                            int i3 = 0;
                            while (i3 < size2) {
                                Object obj19 = arrayList8.get(i3);
                                i3++;
                                String strI7 = un9.i(R.string.look_more_actions, b33Var4);
                                boolean zG7 = b33Var4.g(f13Var6) | b33Var4.i(fc5Var);
                                Object objP5 = b33Var4.P();
                                if (zG7 || objP5 == obj4) {
                                    objP5 = new di6(f13Var6, fc5Var, (byte) 0);
                                    b33Var4.k0(objP5);
                                }
                                qv3.a(strI7, (f13) objP5, o42.f0(bi6.s0, b33Var4), null, null, false, false, false, 0L, null, null, null, b33Var4, 0, 0, 4088);
                            }
                            break;
                        } else {
                            ArrayList arrayList9 = arrayList4;
                            bi6 bi6Var = (bi6) it2.next();
                            f13 f13Var7 = f13Var4;
                            int iOrdinal = bi6Var.ordinal();
                            if (iOrdinal != 0) {
                                list = list2;
                                if (iOrdinal == 1) {
                                    th6Var = th6Var2;
                                    b33Var = b33Var3;
                                    b33Var.b0(-195459319);
                                    hl3 hl3VarF0 = o42.f0(bi6.Y, b33Var);
                                    String strI8 = un9.i(R.string.look_share, b33Var);
                                    boolean zA = li6Var.a(bi6Var);
                                    boolean zG8 = b33Var.g(f13Var6) | b33Var.i(oh6Var2) | b33Var.g(f13Var5) | b33Var.i(context2) | b33Var.i(g9Var2) | b33Var.i(list) | b33Var.i(fc5Var);
                                    Object objP6 = b33Var.P();
                                    if (zG8 || objP6 == obj4) {
                                        list = list;
                                        g9 g9Var6 = g9Var2;
                                        f13Var = f13Var5;
                                        oh6Var = oh6Var2;
                                        Object u01Var2 = new u01(f13Var6, oh6Var, f13Var, context2, g9Var6, list, fc5Var);
                                        g9Var = g9Var6;
                                        b33Var.k0(u01Var2);
                                        objP6 = u01Var2;
                                    } else {
                                        g9Var = g9Var2;
                                        f13Var = f13Var5;
                                        oh6Var = oh6Var2;
                                        list = list;
                                    }
                                    l76Var = new l76(hl3VarF0, strI8, zA, (f13) objP6, 8);
                                    b33Var.q(false);
                                } else if (iOrdinal != 2) {
                                    b33Var3.b0(-195428663);
                                    hl3 hl3VarF02 = o42.f0(bi6.h0, b33Var3);
                                    String strI9 = un9.i(R.string.pm_cap_timer, b33Var3);
                                    strI9.getClass();
                                    String str4 = this.i0;
                                    if (str4 != null) {
                                        strI9 = u06.n(strI9, "\n", str4);
                                    }
                                    String str5 = strI9;
                                    boolean z3 = oh6VarX != null;
                                    boolean z4 = str4 != null;
                                    boolean zG9 = b33Var3.g(f13Var6) | b33Var3.i(oh6VarX) | ((i & 14) == 4) | b33Var3.i(g9Var2);
                                    Object objP7 = b33Var3.P();
                                    if (zG9 || objP7 == obj4) {
                                        objP7 = new ci6(f13Var6, oh6VarX, la1Var, g9Var2);
                                        b33Var3.k0(objP7);
                                    }
                                    l76Var = new l76(hl3VarF02, str5, z3, z4, (f13) objP7);
                                    b33Var3.q(false);
                                    th6Var = th6Var2;
                                    g9Var = g9Var2;
                                    f13Var = f13Var5;
                                    oh6Var = oh6Var2;
                                    b33Var = b33Var3;
                                } else {
                                    b33Var3.b0(-195444270);
                                    hl3 hl3VarF03 = o42.f0(bi6.Z, b33Var3);
                                    String strI10 = un9.i(R.string.pm_cap_radio, b33Var3);
                                    boolean zA2 = li6Var.a(bi6Var);
                                    boolean zG10 = b33Var3.g(f13Var6) | b33Var3.i(th6Var2) | b33Var3.i(fc5Var) | b33Var3.i(context2);
                                    Object objP8 = b33Var3.P();
                                    if (zG10 || objP8 == obj4) {
                                        th6 th6Var4 = th6Var2;
                                        b33Var = b33Var3;
                                        y40Var = new y40((Object) f13Var6, (Object) th6Var4, (Object) fc5Var, context2, (byte) 28);
                                        th6Var = th6Var4;
                                        b33Var.k0(y40Var);
                                    } else {
                                        th6Var = th6Var2;
                                        b33Var = b33Var3;
                                        y40Var = objP8;
                                    }
                                    l76Var = new l76(hl3VarF03, strI10, zA2, (f13) y40Var, 8);
                                    b33Var.q(false);
                                    g9Var = g9Var2;
                                    f13Var = f13Var5;
                                    oh6Var = oh6Var2;
                                }
                                arrayList = arrayList9;
                                f13Var2 = f13Var7;
                            } else {
                                th6Var = th6Var2;
                                g9Var = g9Var2;
                                f13Var = f13Var5;
                                oh6Var = oh6Var2;
                                list = list2;
                                b33Var = b33Var3;
                                b33Var.b0(-195468937);
                                hl3 hl3VarF04 = o42.f0(bi6.X, b33Var);
                                String strI11 = un9.i(R.string.pm_cap_playlist, b33Var);
                                boolean zA3 = li6Var.a(bi6Var);
                                f13Var2 = f13Var7;
                                boolean zG11 = b33Var.g(f13Var6) | b33Var.g(f13Var2);
                                Object objP9 = b33Var.P();
                                if (zG11 || objP9 == obj4) {
                                    objP9 = new az3(f13Var6, f13Var2, (byte) 6);
                                    b33Var.k0(objP9);
                                }
                                l76Var = new l76(hl3VarF04, strI11, zA3, (f13) objP9, 8);
                                b33Var.q(false);
                                arrayList = arrayList9;
                            }
                            arrayList.add(l76Var);
                            b33Var3 = b33Var;
                            arrayList4 = arrayList;
                            th6Var2 = th6Var;
                            oh6Var2 = oh6Var;
                            f13Var5 = f13Var;
                            list2 = list;
                            it = it2;
                            f13Var4 = f13Var2;
                            g9Var2 = g9Var;
                        }
                    }
                }
        }
        return dj9Var;
    }

    public /* synthetic */ zz3(fk6 fk6Var, h13 h13Var, bq bqVar, String str, String str2, pj8 pj8Var, pj8 pj8Var2, f13 f13Var, ArrayList arrayList, wp7 wp7Var, x42 x42Var, ArrayList arrayList2, Context context, pj8 pj8Var3) {
        this.k0 = fk6Var;
        this.l0 = h13Var;
        this.m0 = bqVar;
        this.i0 = str;
        this.j0 = str2;
        this.n0 = pj8Var;
        this.o0 = pj8Var2;
        this.Z = f13Var;
        this.Y = arrayList;
        this.r0 = wp7Var;
        this.s0 = x42Var;
        this.q0 = arrayList2;
        this.h0 = context;
        this.p0 = pj8Var3;
    }
}
