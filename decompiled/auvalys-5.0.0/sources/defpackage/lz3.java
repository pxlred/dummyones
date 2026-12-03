package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class lz3 implements x13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ f13 Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ wp7 h0;
    public final /* synthetic */ h13 i0;
    public final /* synthetic */ zq5 j0;
    public final /* synthetic */ bq k0;
    public final /* synthetic */ String l0;
    public final /* synthetic */ String m0;
    public final /* synthetic */ String n0;
    public final /* synthetic */ pj8 o0;
    public final /* synthetic */ Object p0;
    public final /* synthetic */ Object q0;
    public final /* synthetic */ Object r0;

    public /* synthetic */ lz3(f13 f13Var, Context context, wp7 wp7Var, bq bqVar, String str, String str2, zq5 zq5Var, h13 h13Var, nj6 nj6Var, String str3, zq5 zq5Var2, bh5 bh5Var, pj8 pj8Var) {
        this.Y = f13Var;
        this.Z = context;
        this.h0 = wp7Var;
        this.k0 = bqVar;
        this.l0 = str;
        this.m0 = str2;
        this.j0 = zq5Var;
        this.i0 = h13Var;
        this.p0 = nj6Var;
        this.n0 = str3;
        this.o0 = zq5Var2;
        this.r0 = bh5Var;
        this.q0 = pj8Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        final zq5 zq5Var;
        Context context;
        bq bqVar;
        String str;
        wp7 wp7Var;
        String str2;
        kk7 kk7Var;
        Object wy3Var;
        zq5 zq5Var2;
        wp7 wp7Var2;
        f13 f13Var;
        b33 b33Var;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj4 = kf1.a;
        Object obj5 = this.r0;
        Object obj6 = this.q0;
        Object obj7 = this.p0;
        switch (b) {
            case 0:
                nj6 nj6Var = (nj6) obj7;
                bh5 bh5Var = (bh5) obj5;
                pj8 pj8Var = (pj8) obj6;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var2 = (b33) lf1Var;
                if (!b33Var2.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    hl3 hl3Var = tq1.g;
                    e86 e86Var = di3.a;
                    hl3 hl3VarF = wl1.f(hl3Var, "play");
                    String strI = un9.i(R.string.menus_play, b33Var2);
                    final f13 f13Var2 = this.Y;
                    boolean zG = b33Var2.g(f13Var2);
                    final Context context2 = this.Z;
                    boolean zI = zG | b33Var2.i(context2);
                    final wp7 wp7Var3 = this.h0;
                    boolean zI2 = zI | b33Var2.i(wp7Var3);
                    final bq bqVar2 = this.k0;
                    boolean zI3 = zI2 | b33Var2.i(bqVar2);
                    final String str3 = this.l0;
                    boolean zG2 = zI3 | b33Var2.g(str3);
                    final String str4 = this.m0;
                    boolean zG3 = zG2 | b33Var2.g(str4);
                    Object objP = b33Var2.P();
                    zq5 zq5Var3 = this.j0;
                    if (zG3 || objP == obj4) {
                        final byte b2 = 0;
                        zq5Var = zq5Var3;
                        objP = new f13() { // from class: uz3
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b3 = b2;
                                dj9 dj9Var2 = dj9.a;
                                f13 f13Var3 = f13Var2;
                                switch (b3) {
                                    case 0:
                                        f13Var3.a();
                                        j04 j04Var = new j04(bqVar2, str3, zq5Var, null, (byte) 0);
                                        Context context3 = context2;
                                        context3.getClass();
                                        rr5.Y(qh5.a, null, null, new h04(context3, wp7Var3, false, str4, j04Var, null), 3);
                                        break;
                                    default:
                                        f13Var3.a();
                                        j04 j04Var2 = new j04(bqVar2, str3, zq5Var, null, (byte) 1);
                                        Context context4 = context2;
                                        context4.getClass();
                                        rr5.Y(qh5.a, null, null, new h04(context4, wp7Var3, true, str4, j04Var2, null), 3);
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        context = context2;
                        b33Var2.k0(objP);
                    } else {
                        context = context2;
                        zq5Var = zq5Var3;
                    }
                    b57 b57Var = new b57(hl3VarF, strI, false, (f13) objP, 12);
                    hl3 hl3VarF2 = wl1.f(tq1.k, "shuffle");
                    String strI2 = un9.i(R.string.menus_shuffle, b33Var2);
                    boolean zG4 = b33Var2.g(f13Var2) | b33Var2.i(context) | b33Var2.i(wp7Var3) | b33Var2.i(bqVar2) | b33Var2.g(str3) | b33Var2.g(str4);
                    Object objP2 = b33Var2.P();
                    if (zG4 || objP2 == obj4) {
                        final byte b3 = 1;
                        final Context context3 = context;
                        objP2 = new f13() { // from class: uz3
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b32 = b3;
                                dj9 dj9Var2 = dj9.a;
                                f13 f13Var3 = f13Var2;
                                switch (b32) {
                                    case 0:
                                        f13Var3.a();
                                        j04 j04Var = new j04(bqVar2, str3, zq5Var, null, (byte) 0);
                                        Context context32 = context3;
                                        context32.getClass();
                                        rr5.Y(qh5.a, null, null, new h04(context32, wp7Var3, false, str4, j04Var, null), 3);
                                        break;
                                    default:
                                        f13Var3.a();
                                        j04 j04Var2 = new j04(bqVar2, str3, zq5Var, null, (byte) 1);
                                        Context context4 = context3;
                                        context4.getClass();
                                        rr5.Y(qh5.a, null, null, new h04(context4, wp7Var3, true, str4, j04Var2, null), 3);
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var2.k0(objP2);
                    }
                    b57 b57Var2 = new b57(hl3VarF2, strI2, false, (f13) objP2, 12);
                    hl3 hl3VarF3 = wl1.f(tq1.o, "radio");
                    String strI3 = un9.i(R.string.menus_start_radio, b33Var2);
                    boolean zG5 = b33Var2.g(f13Var2) | b33Var2.i(context) | b33Var2.i(wp7Var3) | b33Var2.i(bqVar2) | b33Var2.g(str3) | b33Var2.g(str4);
                    Object objP3 = b33Var2.P();
                    if (zG5 || objP3 == obj4) {
                        bqVar = bqVar2;
                        str = str3;
                        wp7Var = wp7Var3;
                        str2 = str4;
                        objP3 = new dk(f13Var2, context, wp7Var, str2, bqVar, str);
                        b33Var2.k0(objP3);
                    } else {
                        bqVar = bqVar2;
                        str = str3;
                        wp7Var = wp7Var3;
                        str2 = str4;
                    }
                    kz7.y(r55.Z(b57Var, b57Var2, new b57(hl3VarF3, strI3, false, (f13) objP3, 12)), 0, b33Var2, 0);
                    h13 h13Var = this.i0;
                    Context context4 = context;
                    kz7.m(rw.Y(1043680763, new xq(f13Var2, context4, wp7Var, bqVar, str, h13Var, str2, nj6Var, this.n0, this.o0, zq5Var), b33Var2), b33Var2, 6);
                    kz7.m(rw.Y(627422642, new vz3(wp7Var, str2, h13Var, bqVar, str, context4, f13Var2, bh5Var, zq5Var, pj8Var), b33Var2), b33Var2, 6);
                    break;
                }
            default:
                ArrayList arrayList = (ArrayList) obj7;
                f13 f13Var3 = (f13) obj6;
                String str5 = (String) obj5;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var3 = (b33) lf1Var2;
                if (!b33Var3.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var3.V();
                    break;
                } else {
                    if (arrayList.isEmpty() || eo2.d("poster") == null) {
                        kk7Var = null;
                    } else {
                        Map mapSingletonMap = Collections.singletonMap("songs", i81.Q0(arrayList, ",", null, null, null, 62));
                        mapSingletonMap.getClass();
                        kk7Var = new kk7("poster", mapSingletonMap);
                    }
                    f13 f13Var4 = this.Y;
                    wp7 wp7Var4 = this.h0;
                    if (kk7Var == null) {
                        b33Var3.b0(-1141395124);
                        b33Var3.q(false);
                    } else {
                        b33Var3.b0(-1141395123);
                        hl3 hl3Var2 = cd4.a;
                        hl3 hl3VarH = cd4.h();
                        String strI4 = un9.i(R.string.menus_make_poster, b33Var3);
                        String strI5 = un9.i(R.string.menus_desc_poster, b33Var3);
                        boolean zG6 = b33Var3.g(f13Var4) | b33Var3.i(wp7Var4) | b33Var3.i(kk7Var);
                        Object objP4 = b33Var3.P();
                        if (zG6 || objP4 == obj4) {
                            objP4 = new d04(f13Var4, wp7Var4, kk7Var, (byte) 0);
                            b33Var3.k0(objP4);
                        }
                        kz7.p(hl3VarH, strI4, strI5, false, 0L, null, null, false, (f13) objP4, b33Var3, 0, 504);
                        b33Var3.q(false);
                    }
                    hl3 hl3VarD = n72.D();
                    e86 e86Var2 = di3.a;
                    hl3 hl3VarD2 = um2.d(hl3VarD, "playlist_play");
                    String strI6 = un9.i(R.string.menus_play_next, b33Var3);
                    zq5 zq5Var4 = this.j0;
                    boolean z = ((List) zq5Var4.getValue()) != null;
                    boolean zG7 = b33Var3.g(f13Var4);
                    Context context5 = this.Z;
                    boolean zI4 = zG7 | b33Var3.i(context5) | b33Var3.i(wp7Var4) | b33Var3.g(f13Var3);
                    Object objP5 = b33Var3.P();
                    if (zI4 || objP5 == obj4) {
                        zq5Var2 = zq5Var4;
                        wp7Var2 = wp7Var4;
                        wy3Var = new wy3(f13Var4, context5, wp7Var2, f13Var3, (byte) 2);
                        f13Var = f13Var4;
                        b33Var3.k0(wy3Var);
                    } else {
                        f13Var = f13Var4;
                        zq5Var2 = zq5Var4;
                        wy3Var = objP5;
                        wp7Var2 = wp7Var4;
                    }
                    wp7 wp7Var5 = wp7Var2;
                    kz7.p(hl3VarD2, strI6, null, z, 0L, null, null, false, (f13) wy3Var, b33Var3, 0, 500);
                    hl3 hl3VarF4 = wl1.f(tq1.n, "queue");
                    String strI7 = un9.i(R.string.menus_add_to_queue, b33Var3);
                    boolean z2 = ((List) zq5Var2.getValue()) != null;
                    boolean zG8 = b33Var3.g(f13Var) | b33Var3.i(context5) | b33Var3.i(wp7Var5) | b33Var3.g(f13Var3);
                    Object objP6 = b33Var3.P();
                    if (zG8 || objP6 == obj4) {
                        b33Var = b33Var3;
                        wy3 wy3Var2 = new wy3(f13Var, context5, wp7Var5, f13Var3, (byte) 3);
                        b33Var.k0(wy3Var2);
                        objP6 = wy3Var2;
                    } else {
                        b33Var = b33Var3;
                    }
                    kz7.p(hl3VarF4, strI7, null, z2, 0L, null, null, false, (f13) objP6, b33Var, 0, 500);
                    hl3 hl3Var3 = cd4.a;
                    hl3 hl3VarI = cd4.i();
                    String strI8 = un9.i(R.string.menus_add_to_playlist, b33Var);
                    boolean z3 = ((List) zq5Var2.getValue()) != null;
                    h13 h13Var2 = this.i0;
                    boolean zG9 = b33Var.g(h13Var2) | b33Var.g(zq5Var2);
                    Object objP7 = b33Var.P();
                    if (zG9 || objP7 == obj4) {
                        objP7 = new ub(h13Var2, zq5Var2, (byte) 3);
                        b33Var.k0(objP7);
                    }
                    kz7.p(hl3VarI, strI8, null, z3, 0L, null, null, false, (f13) objP7, b33Var, 0, 500);
                    pj8 pj8Var2 = this.o0;
                    hl3 hl3VarJ = ((Boolean) pj8Var2.getValue()).booleanValue() ? cd4.A : cd4.j();
                    String strI9 = un9.i(((Boolean) pj8Var2.getValue()).booleanValue() ? R.string.menus_unpin : R.string.menus_pin, b33Var);
                    bq bqVar3 = this.k0;
                    boolean zI5 = b33Var.i(bqVar3);
                    String str6 = this.l0;
                    boolean zG10 = zI5 | b33Var.g(str6);
                    String str7 = this.m0;
                    boolean zG11 = zG10 | b33Var.g(str7);
                    String str8 = this.n0;
                    boolean zG12 = zG11 | b33Var.g(str8) | b33Var.g(str5) | b33Var.g(pj8Var2) | b33Var.g(f13Var);
                    Object objP8 = b33Var.P();
                    if (zG12 || objP8 == obj4) {
                        u01 u01Var = new u01(bqVar3, f13Var, str6, str7, str8, str5, pj8Var2, (byte) 4);
                        b33Var.k0(u01Var);
                        objP8 = u01Var;
                    }
                    kz7.p(hl3VarJ, strI9, null, false, 0L, null, null, false, (f13) objP8, b33Var, 0, 508);
                    break;
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ lz3(ArrayList arrayList, f13 f13Var, Context context, wp7 wp7Var, f13 f13Var2, h13 h13Var, zq5 zq5Var, bq bqVar, String str, String str2, String str3, String str4, pj8 pj8Var) {
        this.p0 = arrayList;
        this.Y = f13Var;
        this.Z = context;
        this.h0 = wp7Var;
        this.q0 = f13Var2;
        this.i0 = h13Var;
        this.j0 = zq5Var;
        this.k0 = bqVar;
        this.l0 = str;
        this.m0 = str2;
        this.n0 = str3;
        this.r0 = str4;
        this.o0 = pj8Var;
    }
}
