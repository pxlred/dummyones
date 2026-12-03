package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class vz3 implements x13 {
    public final /* synthetic */ byte X = 2;
    public final /* synthetic */ Serializable Y;
    public final /* synthetic */ bq Z;
    public final /* synthetic */ pj8 h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Context j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;

    public /* synthetic */ vz3(f13 f13Var, ArrayList arrayList, fk6 fk6Var, Context context, wp7 wp7Var, ArrayList arrayList2, ArrayList arrayList3, bq bqVar, f13 f13Var2, pj8 pj8Var) {
        this.m0 = f13Var;
        this.Y = arrayList;
        this.i0 = fk6Var;
        this.j0 = context;
        this.k0 = wp7Var;
        this.l0 = arrayList2;
        this.n0 = arrayList3;
        this.Z = bqVar;
        this.o0 = f13Var2;
        this.h0 = pj8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00e8  */
    @Override // defpackage.x13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList;
        List list;
        b33 b33Var;
        hl3 hl3VarF;
        byte b = this.X;
        Object obj4 = kf1.a;
        dj9 dj9Var = dj9.a;
        Object obj5 = this.o0;
        Object obj6 = this.n0;
        Object obj7 = this.l0;
        Object obj8 = this.k0;
        Object obj9 = this.i0;
        Serializable serializable = this.Y;
        Object obj10 = this.m0;
        switch (b) {
            case 0:
                wp7 wp7Var = (wp7) obj8;
                String str = (String) serializable;
                h13 h13Var = (h13) obj7;
                String str2 = (String) obj9;
                f13 f13Var = (f13) obj10;
                bh5 bh5Var = (bh5) obj6;
                zq5 zq5Var = (zq5) obj5;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var2 = (b33) lf1Var;
                if (!b33Var2.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    List list2 = (List) zq5Var.getValue();
                    if (list2 != null) {
                        arrayList = new ArrayList(j81.r0(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((oc9) it.next()).a);
                        }
                    } else {
                        arrayList = null;
                    }
                    pj8 pj8Var = this.h0;
                    kz7.k(wp7Var, str, arrayList == null ? ge2.X : arrayList, arrayList == null ? x42.X : o42.S(arrayList, (Map) pj8Var.getValue()), (Map) pj8Var.getValue(), h13Var, false, null, b33Var2, 8, 192);
                    bq bqVar = this.Z;
                    if (arrayList == null) {
                        b33Var2.b0(-149384458);
                        boolean zI = b33Var2.i(bqVar) | b33Var2.g(str2);
                        Object objP = b33Var2.P();
                        if (zI || objP == obj4) {
                            objP = new yb(bqVar, str2, zq5Var, (ek1) null);
                            b33Var2.k0(objP);
                        }
                        mj7.W(b33Var2, (v13) objP, dj9Var);
                        b33Var2.q(false);
                    } else {
                        b33Var2.b0(-149174960);
                        b33Var2.q(false);
                    }
                    hl3 hl3Var = cd4.a;
                    hl3 hl3VarE = cd4.e();
                    String strI = un9.i(R.string.menus_export, b33Var2);
                    boolean zI2 = b33Var2.i(bqVar) | b33Var2.g(str2);
                    Context context = this.j0;
                    boolean zI3 = zI2 | b33Var2.i(context) | b33Var2.g(h13Var) | b33Var2.g(str);
                    Object objP2 = b33Var2.P();
                    if (zI3 || objP2 == obj4) {
                        objP2 = new dk((Object) bqVar, (Object) context, (Object) h13Var, (Object) str, (Object) str2, (Object) zq5Var, (byte) 4);
                        b33Var2.k0(objP2);
                    }
                    kz7.p(hl3VarE, strI, null, false, 0L, null, null, false, (f13) objP2, b33Var2, 0, 508);
                    hl3 hl3VarK = cd4.k();
                    String strI2 = un9.i(R.string.menus_share, b33Var2);
                    boolean zG = b33Var2.g(f13Var) | b33Var2.i(context) | b33Var2.g(str2) | b33Var2.g(str);
                    Object objP3 = b33Var2.P();
                    if (zG || objP3 == obj4) {
                        objP3 = new zy3(f13Var, context, str2, str, (byte) 0);
                        b33Var2.k0(objP3);
                    }
                    kz7.p(hl3VarK, strI2, null, false, 0L, null, null, false, (f13) objP3, b33Var2, 0, 508);
                    f13 f13Var2 = bh5Var.f;
                    if (f13Var2 != null) {
                        b33Var2.b0(-148552883);
                        hl3 hl3Var2 = cd4.B;
                        String strI3 = un9.i(R.string.menus_select_all, b33Var2);
                        boolean zG2 = b33Var2.g(f13Var) | b33Var2.g(f13Var2);
                        Object objP4 = b33Var2.P();
                        if (zG2 || objP4 == obj4) {
                            objP4 = new az3(f13Var, f13Var2, (byte) 0);
                            b33Var2.k0(objP4);
                        }
                        kz7.p(hl3Var2, strI3, null, false, 0L, null, null, false, (f13) objP4, b33Var2, 0, 508);
                        b33Var2.q(false);
                        break;
                    } else {
                        b33Var2.b0(-148552884);
                        b33Var2.q(false);
                        break;
                    }
                }
            case 1:
                String str3 = (String) serializable;
                String str4 = (String) obj9;
                pk6 pk6Var = (pk6) obj8;
                j06 j06Var = (j06) obj7;
                nj6 nj6Var = (nj6) obj10;
                ku7 ku7Var = (ku7) obj6;
                List list3 = (List) obj5;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var3 = (b33) lf1Var2;
                if (!b33Var3.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var3.V();
                    break;
                } else if (!str3.equals("LM")) {
                    pj8 pj8Var2 = this.h0;
                    fk6 fk6Var = (fk6) pj8Var2.getValue();
                    if (fk6Var == null || !fk6Var.f) {
                        b33Var3.b0(402772710);
                        if (((fk6) pj8Var2.getValue()) != null) {
                            hl3 hl3Var3 = cd4.a;
                            hl3VarF = cd4.g();
                        } else {
                            hl3 hl3Var4 = cd4.a;
                            hl3VarF = cd4.f();
                        }
                        hl3 hl3Var5 = hl3VarF;
                        String strI4 = un9.i(R.string.menus_like, b33Var3);
                        list = list3;
                        bq bqVar2 = this.Z;
                        boolean zI4 = b33Var3.i(bqVar2) | b33Var3.g(pj8Var2) | b33Var3.g(str3) | b33Var3.g(str4) | b33Var3.i(pk6Var) | b33Var3.i(j06Var);
                        Context context2 = this.j0;
                        boolean zI5 = zI4 | b33Var3.i(context2);
                        Object objP5 = b33Var3.P();
                        if (zI5 || objP5 == obj4) {
                            b33Var = b33Var3;
                            Object u01Var = new u01(bqVar2, pj8Var2, str3, str4, pk6Var, j06Var, context2);
                            b33Var.k0(u01Var);
                            objP5 = u01Var;
                        } else {
                            b33Var = b33Var3;
                        }
                        gf8.j(hl3Var5, strI4, null, 0.0f, 0.0f, false, (f13) objP5, b33Var, 0, 124);
                        b33Var.q(false);
                    } else {
                        list = list3;
                        b33Var = b33Var3;
                        b33Var.b0(403663557);
                        b33Var.q(false);
                    }
                    e86 e86Var = di3.a;
                    hl3 hl3VarF2 = wl1.f(null, "more_horiz");
                    String strI5 = un9.i(R.string.library_more, b33Var);
                    boolean zI6 = b33Var.i(nj6Var) | b33Var.i(ku7Var) | b33Var.i(list);
                    Object objP6 = b33Var.P();
                    if (zI6 || objP6 == obj4) {
                        objP6 = new wz3(nj6Var, ku7Var, list, (byte) 27);
                        b33Var.k0(objP6);
                    }
                    gf8.j(hl3VarF2, strI5, null, 0.0f, 0.0f, false, (f13) objP6, b33Var, 0, 124);
                    break;
                }
                break;
            default:
                f13 f13Var3 = (f13) obj10;
                ArrayList arrayList2 = (ArrayList) serializable;
                fk6 fk6Var2 = (fk6) obj9;
                wp7 wp7Var2 = (wp7) obj8;
                ArrayList arrayList3 = (ArrayList) obj7;
                ArrayList arrayList4 = (ArrayList) obj6;
                f13 f13Var4 = (f13) obj5;
                h13 h13Var2 = (h13) obj;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                h13Var2.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((b33) lf1Var3).i(h13Var2) ? 4 : 2;
                }
                b33 b33Var4 = (b33) lf1Var3;
                if (!b33Var4.S(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    b33Var4.V();
                    break;
                } else {
                    kz7.q(f13Var3, null, rw.Y(-621495324, new g56(arrayList2, fk6Var2, h13Var2, f13Var3, this.j0, wp7Var2, arrayList3, arrayList4, this.Z, f13Var4, this.h0, (byte) 0), b33Var4), b33Var4, 384, 2);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ vz3(wp7 wp7Var, String str, h13 h13Var, bq bqVar, String str2, Context context, f13 f13Var, bh5 bh5Var, zq5 zq5Var, pj8 pj8Var) {
        this.k0 = wp7Var;
        this.Y = str;
        this.l0 = h13Var;
        this.Z = bqVar;
        this.i0 = str2;
        this.j0 = context;
        this.m0 = f13Var;
        this.n0 = bh5Var;
        this.o0 = zq5Var;
        this.h0 = pj8Var;
    }

    public /* synthetic */ vz3(String str, bq bqVar, pj8 pj8Var, String str2, pk6 pk6Var, j06 j06Var, Context context, nj6 nj6Var, ku7 ku7Var, List list) {
        this.Y = str;
        this.Z = bqVar;
        this.h0 = pj8Var;
        this.i0 = str2;
        this.k0 = pk6Var;
        this.l0 = j06Var;
        this.j0 = context;
        this.m0 = nj6Var;
        this.n0 = ku7Var;
        this.o0 = list;
    }
}
