package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class g56 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ArrayList Y;
    public final /* synthetic */ fk6 Z;
    public final /* synthetic */ h13 h0;
    public final /* synthetic */ f13 i0;
    public final /* synthetic */ Context j0;
    public final /* synthetic */ wp7 k0;
    public final /* synthetic */ ArrayList l0;
    public final /* synthetic */ ArrayList m0;
    public final /* synthetic */ bq n0;
    public final /* synthetic */ f13 o0;
    public final /* synthetic */ pj8 p0;

    public /* synthetic */ g56(ArrayList arrayList, fk6 fk6Var, h13 h13Var, f13 f13Var, Context context, wp7 wp7Var, ArrayList arrayList2, ArrayList arrayList3, bq bqVar, f13 f13Var2, pj8 pj8Var, byte b) {
        this.X = b;
        this.Y = arrayList;
        this.Z = fk6Var;
        this.h0 = h13Var;
        this.i0 = f13Var;
        this.j0 = context;
        this.k0 = wp7Var;
        this.l0 = arrayList2;
        this.m0 = arrayList3;
        this.n0 = bqVar;
        this.o0 = f13Var2;
        this.p0 = pj8Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        kk7 kk7Var;
        byte b;
        Object obj4;
        wp7 wp7Var;
        dj9 dj9Var;
        fk6 fk6Var;
        h13 h13Var;
        ArrayList arrayList;
        bq bqVar;
        Context context;
        f13 f13Var;
        Context context2;
        wp7 wp7Var2;
        bq bqVar2;
        fk6 fk6Var2;
        ArrayList arrayList2;
        boolean z;
        byte b2 = this.X;
        dj9 dj9Var2 = dj9.a;
        switch (b2) {
            case 0:
                boolean z2 = false;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                if ((iIntValue & 17) != 16) {
                    z2 = true;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, z2)) {
                    b33Var.V();
                    break;
                } else {
                    kz7.m(rw.Y(-1107201463, new g56(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, (byte) 1), b33Var), b33Var, 6);
                    break;
                }
            default:
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    ArrayList arrayList3 = this.Y;
                    ArrayList arrayList4 = new ArrayList(j81.r0(arrayList3, 10));
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList3.get(i);
                        i++;
                        arrayList4.add(((xb8) obj5).a);
                    }
                    if (arrayList4.isEmpty() || eo2.d("poster") == null) {
                        kk7Var = null;
                    } else {
                        Map mapSingletonMap = Collections.singletonMap("songs", i81.Q0(arrayList4, ",", null, null, null, 62));
                        mapSingletonMap.getClass();
                        kk7Var = new kk7("poster", mapSingletonMap);
                    }
                    f13 f13Var2 = this.i0;
                    wp7 wp7Var3 = this.k0;
                    Object obj6 = kf1.a;
                    if (kk7Var == null) {
                        b33Var2.b0(710125370);
                        b33Var2.q(false);
                        b = 1;
                        wp7Var = wp7Var3;
                        obj4 = obj6;
                    } else {
                        b33Var2.b0(710125371);
                        hl3 hl3Var = cd4.a;
                        hl3 hl3VarH = cd4.h();
                        String strI = un9.i(R.string.menus_make_poster, b33Var2);
                        String strI2 = un9.i(R.string.menus_desc_poster, b33Var2);
                        boolean zG = b33Var2.g(f13Var2) | b33Var2.i(wp7Var3) | b33Var2.i(kk7Var);
                        Object objP = b33Var2.P();
                        if (zG || objP == obj6) {
                            objP = new d04(f13Var2, wp7Var3, kk7Var, (byte) 2);
                            b33Var2.k0(objP);
                        }
                        b = 1;
                        obj4 = obj6;
                        wp7Var = wp7Var3;
                        kz7.p(hl3VarH, strI, strI2, false, 0L, null, null, false, (f13) objP, b33Var2, 0, 504);
                        b33Var2 = b33Var2;
                        b33Var2.q(false);
                    }
                    fk6 fk6Var3 = this.Z;
                    boolean z3 = fk6Var3.f;
                    h13 h13Var2 = this.h0;
                    if (z3) {
                        b33Var2.b0(1131296300);
                        hl3 hl3Var2 = cd4.a;
                        hl3 hl3VarD = cd4.d();
                        String strI3 = un9.i(R.string.menus_rename, b33Var2);
                        boolean zG2 = b33Var2.g(h13Var2) | b33Var2.i(fk6Var3);
                        Object objP2 = b33Var2.P();
                        if (zG2 || objP2 == obj4) {
                            objP2 = new tb(h13Var2, fk6Var3, (byte) 2);
                            b33Var2.k0(objP2);
                        }
                        h13Var = h13Var2;
                        b33 b33Var3 = b33Var2;
                        dj9Var = dj9Var2;
                        fk6Var = fk6Var3;
                        kz7.p(hl3VarD, strI3, null, false, 0L, null, null, false, (f13) objP2, b33Var3, 0, 508);
                        b33Var2 = b33Var3;
                    } else {
                        dj9Var = dj9Var2;
                        fk6Var = fk6Var3;
                        h13Var = h13Var2;
                        b33Var2.b0(710542073);
                    }
                    b33Var2.q(false);
                    String str = fk6Var.e;
                    Context context3 = this.j0;
                    bq bqVar3 = this.n0;
                    if (str == null) {
                        b33Var2.b0(710610830);
                        b33Var2.q(false);
                        arrayList = arrayList3;
                        context = context3;
                        bqVar = bqVar3;
                    } else {
                        b33Var2.b0(710610831);
                        hl3 hl3VarG = jl8.g();
                        e86 e86Var = di3.a;
                        hl3 hl3VarD2 = um2.d(hl3VarG, "sync");
                        String strI4 = un9.i(R.string.menus_sync, b33Var2);
                        String strI5 = un9.i(R.string.menus_desc_sync, b33Var2);
                        boolean zG3 = b33Var2.g(f13Var2) | b33Var2.i(bqVar3) | b33Var2.i(context3) | b33Var2.g(str);
                        Object objP3 = b33Var2.P();
                        if (zG3 || objP3 == obj4) {
                            objP3 = new sz3(f13Var2, bqVar3, context3, str);
                            b33Var2.k0(objP3);
                        }
                        b33 b33Var4 = b33Var2;
                        arrayList = arrayList3;
                        bqVar = bqVar3;
                        context = context3;
                        kz7.p(hl3VarD2, strI4, strI5, false, 0L, null, null, false, (f13) objP3, b33Var4, 0, 504);
                        b33Var2 = b33Var4;
                        b33Var2.q(false);
                    }
                    hl3 hl3Var3 = tq1.n;
                    e86 e86Var2 = di3.a;
                    hl3 hl3VarF = wl1.f(hl3Var3, "queue");
                    String strI6 = un9.i(R.string.menus_add_to_queue, b33Var2);
                    boolean z4 = !arrayList.isEmpty();
                    boolean zG4 = b33Var2.g(f13Var2) | b33Var2.i(context) | b33Var2.i(wp7Var);
                    ArrayList arrayList5 = this.l0;
                    boolean zI = zG4 | b33Var2.i(arrayList5);
                    Object objP4 = b33Var2.P();
                    if (zI || objP4 == obj4) {
                        Context context4 = context;
                        wp7 wp7Var4 = wp7Var;
                        f56 f56Var = new f56(f13Var2, context4, wp7Var4, arrayList5, (byte) 0);
                        f13Var = f13Var2;
                        context2 = context4;
                        wp7Var2 = wp7Var4;
                        b33Var2.k0(f56Var);
                        objP4 = f56Var;
                    } else {
                        wp7Var2 = wp7Var;
                        context2 = context;
                        f13Var = f13Var2;
                    }
                    b33 b33Var5 = b33Var2;
                    kz7.p(hl3VarF, strI6, null, z4, 0L, null, null, false, (f13) objP4, b33Var5, 0, 500);
                    ArrayList arrayList6 = this.m0;
                    if (arrayList6.isEmpty()) {
                        bqVar2 = bqVar;
                        b33Var5.b0(712330649);
                        b33Var5.q(false);
                    } else {
                        b33Var5.b0(711927029);
                        String str2 = fk6Var.b;
                        pj8 pj8Var = this.p0;
                        x42 x42VarS = o42.S(arrayList6, (Map) pj8Var.getValue());
                        Map map = (Map) pj8Var.getValue();
                        bq bqVar4 = bqVar;
                        boolean zI2 = b33Var5.i(fk6Var) | b33Var5.i(bqVar4);
                        Object objP5 = b33Var5.P();
                        if (zI2 || objP5 == obj4) {
                            objP5 = new cz3(fk6Var, bqVar4);
                            b33Var5.k0(objP5);
                        }
                        bqVar2 = bqVar4;
                        kz7.k(wp7Var2, str2, arrayList6, x42VarS, map, h13Var, true, (f13) objP5, b33Var5, 1572872, 0);
                        b33Var5.q(false);
                    }
                    hl3 hl3Var4 = cd4.a;
                    hl3 hl3VarK = cd4.k();
                    String strI7 = un9.i(R.string.menus_share, b33Var5);
                    String strI8 = un9.i(R.string.menus_desc_share_local, b33Var5);
                    ArrayList arrayList7 = arrayList;
                    boolean zG5 = b33Var5.g(f13Var) | b33Var5.i(fk6Var) | b33Var5.i(context2) | b33Var5.i(arrayList7);
                    Object objP6 = b33Var5.P();
                    if (zG5 || objP6 == obj4) {
                        fk6 fk6Var4 = fk6Var;
                        yz3 yz3Var = new yz3(f13Var, fk6Var4, context2, arrayList7, (byte) 1);
                        fk6Var2 = fk6Var4;
                        arrayList2 = arrayList7;
                        b33Var5.k0(yz3Var);
                        objP6 = yz3Var;
                    } else {
                        fk6Var2 = fk6Var;
                        arrayList2 = arrayList7;
                    }
                    h13 h13Var3 = h13Var;
                    kz7.p(hl3VarK, strI7, strI8, false, 0L, null, null, false, (f13) objP6, b33Var5, 0, 504);
                    b33 b33Var6 = b33Var5;
                    if (arrayList2.isEmpty()) {
                        z = false;
                        b33Var6.b0(713228409);
                    } else {
                        b33Var6.b0(1131381995);
                        hl3 hl3VarE = cd4.e();
                        String strI9 = un9.i(R.string.menus_export, b33Var6);
                        boolean zG6 = b33Var6.g(h13Var3) | b33Var6.i(fk6Var2) | b33Var6.i(arrayList2);
                        Object objP7 = b33Var6.P();
                        if (zG6 || objP7 == obj4) {
                            objP7 = new sy3(h13Var3, fk6Var2, arrayList2, b);
                            b33Var6.k0(objP7);
                        }
                        kz7.p(hl3VarE, strI9, null, false, 0L, null, null, false, (f13) objP7, b33Var6, 0, 508);
                        b33Var6 = b33Var6;
                        z = false;
                    }
                    b33Var6.q(z);
                    hl3 hl3VarC = cd4.c();
                    String strI10 = un9.i(R.string.menus_delete_playlist, b33Var6);
                    boolean zG7 = b33Var6.g(h13Var3) | b33Var6.i(context2) | b33Var6.i(fk6Var2) | b33Var6.i(bqVar2);
                    f13 f13Var3 = this.o0;
                    boolean zG8 = b33Var6.g(f13Var3) | zG7;
                    Object objP8 = b33Var6.P();
                    if (zG8 || objP8 == obj4) {
                        objP8 = new qh((Object) h13Var3, (Object) context2, (Object) fk6Var2, bqVar2, f13Var3, (byte) 20);
                        b33Var6.k0(objP8);
                    }
                    kz7.p(hl3VarC, strI10, null, false, 0L, null, null, true, (f13) objP8, b33Var6, 100663296, 252);
                    break;
                }
                break;
        }
        return dj9Var2;
    }
}
