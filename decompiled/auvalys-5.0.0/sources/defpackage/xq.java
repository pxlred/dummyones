package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xq implements x13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ bq Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ Object p0;

    public /* synthetic */ xq(f13 f13Var, Context context, wp7 wp7Var, bq bqVar, String str, h13 h13Var, String str2, nj6 nj6Var, String str3, pj8 pj8Var, zq5 zq5Var) {
        this.h0 = f13Var;
        this.i0 = context;
        this.j0 = wp7Var;
        this.Y = bqVar;
        this.Z = str;
        this.k0 = h13Var;
        this.l0 = str2;
        this.m0 = nj6Var;
        this.n0 = str3;
        this.o0 = pj8Var;
        this.p0 = zq5Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        dj9 dj9Var;
        zq5 zq5Var;
        pj8 pj8Var;
        kk7 kk7Var;
        zh0 zh0Var;
        Object qhVar;
        bq bqVar;
        boolean z;
        byte b = this.X;
        dj9 dj9Var2 = dj9.a;
        Object obj4 = this.p0;
        Object obj5 = this.o0;
        Object obj6 = this.n0;
        Object obj7 = this.m0;
        Object obj8 = this.l0;
        Object obj9 = this.k0;
        Object obj10 = this.j0;
        Object obj11 = this.i0;
        Object obj12 = this.h0;
        switch (b) {
            case 0:
                a08 a08Var = (a08) obj12;
                k76 k76Var = (k76) obj11;
                nn7 nn7Var = (nn7) obj10;
                aj0 aj0Var = (aj0) obj9;
                ny3 ny3Var = (ny3) obj8;
                zt5 zt5Var = (zt5) obj6;
                z46 z46Var = (z46) obj5;
                ny3 ny3Var2 = (ny3) obj7;
                th6 th6Var = (th6) obj4;
                zf2 zf2Var = (zf2) obj;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                zf2Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? ((b33) lf1Var).g(zf2Var) : ((b33) lf1Var).i(zf2Var) ? 4 : 2;
                }
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                    ll5 ll5VarH = bi1.h(l68.c, a08Var.d ? 0L : k76Var.a, oz.z);
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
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
                    nn7Var.b(zf2Var.b, rw.Y(-1211108061, new cr(zf2Var, aj0Var, ny3Var, zt5Var, z46Var, ny3Var2, th6Var, this.Z, this.Y), b33Var), b33Var, 48);
                    b33Var.q(true);
                    break;
                } else {
                    b33Var.V();
                    break;
                }
            default:
                final f13 f13Var = (f13) obj12;
                final Context context = (Context) obj11;
                final wp7 wp7Var = (wp7) obj10;
                h13 h13Var = (h13) obj9;
                String str = (String) obj8;
                nj6 nj6Var = (nj6) obj7;
                String str2 = (String) obj6;
                pj8 pj8Var2 = (pj8) obj5;
                zq5 zq5Var2 = (zq5) obj4;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    List list = (List) zq5Var2.getValue();
                    bq bqVar2 = this.Y;
                    zh0 zh0Var2 = kf1.a;
                    if (list == null) {
                        b33Var2.b0(1025390037);
                        b33Var2.q(false);
                        dj9Var = dj9Var2;
                        bqVar = bqVar2;
                        zq5Var = zq5Var2;
                        pj8Var = pj8Var2;
                        zh0Var = zh0Var2;
                    } else {
                        b33Var2.b0(1025390038);
                        dj9Var = dj9Var2;
                        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                        for (Iterator it = list.iterator(); it.hasNext(); it = it) {
                            arrayList.add(((oc9) it.next()).a);
                        }
                        if (arrayList.isEmpty() || eo2.d("poster") == null) {
                            zq5Var = zq5Var2;
                            pj8Var = pj8Var2;
                            kk7Var = null;
                        } else {
                            zq5Var = zq5Var2;
                            pj8Var = pj8Var2;
                            Map mapSingletonMap = Collections.singletonMap("songs", i81.Q0(arrayList, ",", null, null, null, 62));
                            mapSingletonMap.getClass();
                            kk7Var = new kk7("poster", mapSingletonMap);
                        }
                        if (kk7Var == null) {
                            b33Var2.b0(1841377410);
                            b33Var2.q(false);
                            z = false;
                            bqVar = bqVar2;
                            zh0Var = zh0Var2;
                        } else {
                            b33Var2.b0(1841377411);
                            hl3 hl3Var = cd4.a;
                            hl3 hl3VarH = cd4.h();
                            String strI = un9.i(R.string.menus_make_poster, b33Var2);
                            String strI2 = un9.i(R.string.menus_desc_poster, b33Var2);
                            boolean zG = b33Var2.g(f13Var) | b33Var2.i(bqVar2) | b33Var2.i(list) | b33Var2.i(wp7Var) | b33Var2.i(kk7Var);
                            Object objP = b33Var2.P();
                            if (zG || objP == zh0Var2) {
                                zh0Var = zh0Var2;
                                qhVar = new qh(f13Var, (Object) bqVar2, (Object) wp7Var, (Object) kk7Var, (Object) list, (byte) 7);
                                bqVar = bqVar2;
                                b33Var2.k0(qhVar);
                            } else {
                                qhVar = objP;
                                zh0Var = zh0Var2;
                                bqVar = bqVar2;
                            }
                            kz7.p(hl3VarH, strI, strI2, false, 0L, null, null, false, (f13) qhVar, b33Var2, 0, 504);
                            z = false;
                            b33Var2.q(false);
                        }
                        b33Var2.q(z);
                    }
                    hl3 hl3VarD = n72.D();
                    e86 e86Var = di3.a;
                    hl3 hl3VarD2 = um2.d(hl3VarD, "playlist_play");
                    String strI3 = un9.i(R.string.menus_play_next, b33Var2);
                    boolean zG2 = b33Var2.g(f13Var) | b33Var2.i(context) | b33Var2.i(wp7Var) | b33Var2.i(bqVar);
                    final String str3 = this.Z;
                    boolean zG3 = zG2 | b33Var2.g(str3);
                    Object objP2 = b33Var2.P();
                    if (zG3 || objP2 == zh0Var) {
                        final byte b2 = 0;
                        final bq bqVar3 = bqVar;
                        final zq5 zq5Var3 = zq5Var;
                        f13 f13Var2 = new f13() { // from class: vy3
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b3 = b2;
                                dj9 dj9Var3 = dj9.a;
                                f13 f13Var3 = f13Var;
                                switch (b3) {
                                    case 0:
                                        f13Var3.a();
                                        j04 j04Var = new j04(bqVar3, str3, zq5Var3, null, (byte) 2);
                                        Context context2 = context;
                                        context2.getClass();
                                        rr5.Y(qh5.a, null, null, new rg5(context2, wp7Var, j04Var, null, (byte) 1), 3);
                                        break;
                                    default:
                                        f13Var3.a();
                                        j04 j04Var2 = new j04(bqVar3, str3, zq5Var3, null, (byte) 3);
                                        Context context3 = context;
                                        context3.getClass();
                                        rr5.Y(qh5.a, null, null, new rg5(context3, wp7Var, j04Var2, null, (byte) 0), 3);
                                        break;
                                }
                                return dj9Var3;
                            }
                        };
                        b33Var2.k0(f13Var2);
                        objP2 = f13Var2;
                    }
                    kz7.p(hl3VarD2, strI3, null, false, 0L, null, null, false, (f13) objP2, b33Var2, 0, 508);
                    hl3 hl3VarF = wl1.f(tq1.n, "queue");
                    String strI4 = un9.i(R.string.menus_add_to_queue, b33Var2);
                    boolean zG4 = b33Var2.g(f13Var) | b33Var2.i(context) | b33Var2.i(wp7Var) | b33Var2.i(bqVar) | b33Var2.g(str3);
                    Object objP3 = b33Var2.P();
                    if (zG4 || objP3 == zh0Var) {
                        final byte b3 = 1;
                        final bq bqVar4 = bqVar;
                        final zq5 zq5Var4 = zq5Var;
                        f13 f13Var3 = new f13() { // from class: vy3
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b32 = b3;
                                dj9 dj9Var3 = dj9.a;
                                f13 f13Var32 = f13Var;
                                switch (b32) {
                                    case 0:
                                        f13Var32.a();
                                        j04 j04Var = new j04(bqVar4, str3, zq5Var4, null, (byte) 2);
                                        Context context2 = context;
                                        context2.getClass();
                                        rr5.Y(qh5.a, null, null, new rg5(context2, wp7Var, j04Var, null, (byte) 1), 3);
                                        break;
                                    default:
                                        f13Var32.a();
                                        j04 j04Var2 = new j04(bqVar4, str3, zq5Var4, null, (byte) 3);
                                        Context context3 = context;
                                        context3.getClass();
                                        rr5.Y(qh5.a, null, null, new rg5(context3, wp7Var, j04Var2, null, (byte) 0), 3);
                                        break;
                                }
                                return dj9Var3;
                            }
                        };
                        b33Var2.k0(f13Var3);
                        objP3 = f13Var3;
                    }
                    kz7.p(hl3VarF, strI4, null, false, 0L, null, null, false, (f13) objP3, b33Var2, 0, 508);
                    hl3 hl3Var2 = cd4.a;
                    hl3 hl3VarI = cd4.i();
                    String strI5 = un9.i(R.string.menus_add_to_playlist, b33Var2);
                    boolean zG5 = b33Var2.g(h13Var) | b33Var2.i(bqVar) | b33Var2.g(str3);
                    Object objP4 = b33Var2.P();
                    if (zG5 || objP4 == zh0Var) {
                        objP4 = new y40(h13Var, bqVar, str3, zq5Var, (byte) 15);
                        b33Var2.k0(objP4);
                    }
                    kz7.p(hl3VarI, strI5, null, false, 0L, null, null, false, (f13) objP4, b33Var2, 0, 508);
                    hl3 hl3VarJ = ((Boolean) pj8Var.getValue()).booleanValue() ? cd4.A : cd4.j();
                    String strI6 = un9.i(((Boolean) pj8Var.getValue()).booleanValue() ? R.string.menus_unpin : R.string.menus_pin, b33Var2);
                    pj8 pj8Var3 = pj8Var;
                    boolean zI = b33Var2.i(bqVar) | b33Var2.g(str3) | b33Var2.g(str) | b33Var2.i(nj6Var) | b33Var2.g(str2) | b33Var2.g(pj8Var3) | b33Var2.g(f13Var);
                    Object objP5 = b33Var2.P();
                    if (zI || objP5 == zh0Var) {
                        u01 u01Var = new u01(bqVar, f13Var, str3, str, nj6Var, str2, pj8Var3, (byte) 2);
                        b33Var2.k0(u01Var);
                        objP5 = u01Var;
                    }
                    kz7.p(hl3VarJ, strI6, null, false, 0L, null, null, false, (f13) objP5, b33Var2, 0, 508);
                    break;
                } else {
                    b33Var2.V();
                    break;
                }
                break;
        }
        return dj9Var2;
    }

    public /* synthetic */ xq(a08 a08Var, k76 k76Var, nn7 nn7Var, aj0 aj0Var, ny3 ny3Var, zt5 zt5Var, z46 z46Var, ny3 ny3Var2, th6 th6Var, String str, bq bqVar) {
        this.h0 = a08Var;
        this.i0 = k76Var;
        this.j0 = nn7Var;
        this.k0 = aj0Var;
        this.l0 = ny3Var;
        this.n0 = zt5Var;
        this.o0 = z46Var;
        this.m0 = ny3Var2;
        this.p0 = th6Var;
        this.Z = str;
        this.Y = bqVar;
    }
}
