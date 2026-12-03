package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class h56 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ArrayList Y;
    public final /* synthetic */ f13 Z;
    public final /* synthetic */ Context h0;
    public final /* synthetic */ wp7 i0;
    public final /* synthetic */ ArrayList j0;
    public final /* synthetic */ e56 k0;
    public final /* synthetic */ h13 l0;
    public final /* synthetic */ String m0;
    public final /* synthetic */ ArrayList n0;
    public final /* synthetic */ pj8 o0;

    public /* synthetic */ h56(ArrayList arrayList, f13 f13Var, Context context, wp7 wp7Var, ArrayList arrayList2, e56 e56Var, h13 h13Var, String str, ArrayList arrayList3, pj8 pj8Var, byte b) {
        this.X = b;
        this.Y = arrayList;
        this.Z = f13Var;
        this.h0 = context;
        this.i0 = wp7Var;
        this.j0 = arrayList2;
        this.k0 = e56Var;
        this.l0 = h13Var;
        this.m0 = str;
        this.n0 = arrayList3;
        this.o0 = pj8Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        wp7 wp7Var;
        dj9 dj9Var;
        e56 e56Var;
        h13 h13Var;
        String str;
        kk7 kk7Var;
        byte b = this.X;
        dj9 dj9Var2 = dj9.a;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b33Var.V();
                    break;
                } else {
                    kz7.m(rw.Y(1181386028, new h56(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, (byte) 1), b33Var), b33Var, 6);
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
                    hl3 hl3Var = tq1.n;
                    e86 e86Var = di3.a;
                    hl3 hl3VarF = wl1.f(hl3Var, "queue");
                    String strI = un9.i(R.string.menus_add_to_queue, b33Var2);
                    ArrayList arrayList = this.Y;
                    boolean z = !arrayList.isEmpty();
                    f13 f13Var = this.Z;
                    boolean zG = b33Var2.g(f13Var);
                    Context context = this.h0;
                    boolean zI = zG | b33Var2.i(context);
                    wp7 wp7Var2 = this.i0;
                    boolean zI2 = zI | b33Var2.i(wp7Var2);
                    ArrayList arrayList2 = this.j0;
                    boolean zI3 = zI2 | b33Var2.i(arrayList2);
                    Object objP = b33Var2.P();
                    zh0 zh0Var = kf1.a;
                    if (zI3 || objP == zh0Var) {
                        objP = new f56(f13Var, context, wp7Var2, arrayList2, (byte) 1);
                        wp7Var = wp7Var2;
                        b33Var2.k0(objP);
                    } else {
                        wp7Var = wp7Var2;
                    }
                    kz7.p(hl3VarF, strI, null, z, 0L, null, null, false, (f13) objP, b33Var2, 0, 500);
                    b33 b33Var3 = b33Var2;
                    e56 e56Var2 = e56.X;
                    e56 e56Var3 = this.k0;
                    h13 h13Var2 = this.l0;
                    String str2 = this.m0;
                    if (e56Var3 != e56Var2 || arrayList.isEmpty()) {
                        dj9Var = dj9Var2;
                        e56Var = e56Var3;
                        h13Var = h13Var2;
                        str = str2;
                        b33Var3.b0(1709628758);
                        b33Var3.q(false);
                    } else {
                        b33Var3.b0(1709466349);
                        hl3 hl3Var2 = cd4.a;
                        hl3 hl3VarE = cd4.e();
                        String strI2 = un9.i(R.string.menus_export, b33Var3);
                        boolean zG2 = b33Var3.g(h13Var2) | b33Var3.g(str2) | b33Var3.i(arrayList);
                        Object objP2 = b33Var3.P();
                        if (zG2 || objP2 == zh0Var) {
                            objP2 = new i56(h13Var2, str2, arrayList, (byte) 0);
                            b33Var3.k0(objP2);
                        }
                        str = str2;
                        h13Var = h13Var2;
                        dj9Var = dj9Var2;
                        e56Var = e56Var3;
                        kz7.p(hl3VarE, strI2, null, false, 0L, null, null, false, (f13) objP2, b33Var3, 0, 508);
                        b33Var3 = b33Var3;
                        b33Var3.q(false);
                    }
                    if (e56Var != e56.Z) {
                        b33Var3.b0(1440626974);
                        ArrayList arrayList3 = new ArrayList(j81.r0(arrayList, 10));
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj4 = arrayList.get(i);
                            i++;
                            arrayList3.add(((xb8) obj4).a);
                        }
                        if (arrayList3.isEmpty() || eo2.d("poster") == null) {
                            kk7Var = null;
                        } else {
                            Map mapSingletonMap = Collections.singletonMap("songs", i81.Q0(arrayList3, ",", null, null, null, 62));
                            mapSingletonMap.getClass();
                            kk7Var = new kk7("poster", mapSingletonMap);
                        }
                        if (kk7Var == null) {
                            b33Var3.b0(1709763235);
                            b33Var3.q(false);
                        } else {
                            b33Var3.b0(1709763236);
                            hl3 hl3Var3 = cd4.a;
                            hl3 hl3VarH = cd4.h();
                            String strI3 = un9.i(R.string.menus_make_poster, b33Var3);
                            String strI4 = un9.i(R.string.menus_desc_poster, b33Var3);
                            boolean zG3 = b33Var3.g(f13Var) | b33Var3.i(wp7Var) | b33Var3.i(kk7Var);
                            Object objP3 = b33Var3.P();
                            if (zG3 || objP3 == zh0Var) {
                                objP3 = new d04(f13Var, wp7Var, kk7Var, (byte) 1);
                                b33Var3.k0(objP3);
                            }
                            b33 b33Var4 = b33Var3;
                            kz7.p(hl3VarH, strI3, strI4, false, 0L, null, null, false, (f13) objP3, b33Var4, 0, 504);
                            b33Var3 = b33Var4;
                            b33Var3.q(false);
                        }
                        b33Var3.q(false);
                    } else {
                        b33Var3.b0(1710079126);
                        b33Var3.q(false);
                    }
                    ArrayList arrayList4 = this.n0;
                    if (arrayList4.isEmpty()) {
                        b33Var3.b0(1710236854);
                    } else {
                        b33Var3.b0(1440638842);
                        pj8 pj8Var = this.o0;
                        kz7.k(wp7Var, str, arrayList4, o42.S(arrayList4, (Map) pj8Var.getValue()), (Map) pj8Var.getValue(), h13Var, true, null, b33Var3, 1572872, 128);
                    }
                    b33Var3.q(false);
                    break;
                }
                break;
        }
        return dj9Var2;
    }
}
