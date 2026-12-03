package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hz3 implements x13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ ArrayList Y;
    public final /* synthetic */ wp7 Z;
    public final /* synthetic */ String h0;
    public final /* synthetic */ h13 i0;
    public final /* synthetic */ Context j0;
    public final /* synthetic */ bq k0;
    public final /* synthetic */ ArrayList l0;
    public final /* synthetic */ f13 m0;
    public final /* synthetic */ f13 n0;
    public final /* synthetic */ String o0;
    public final /* synthetic */ pj8 p0;
    public final /* synthetic */ Object q0;
    public final /* synthetic */ Object r0;
    public final /* synthetic */ Object s0;
    public final /* synthetic */ Object t0;

    public /* synthetic */ hz3(ArrayList arrayList, f13 f13Var, Context context, wp7 wp7Var, f13 f13Var2, fk6 fk6Var, bq bqVar, h13 h13Var, String str, String str2, zq5 zq5Var, zq5 zq5Var2, ArrayList arrayList2, x42 x42Var, pj8 pj8Var) {
        this.Y = arrayList;
        this.m0 = f13Var;
        this.j0 = context;
        this.Z = wp7Var;
        this.n0 = f13Var2;
        this.q0 = fk6Var;
        this.k0 = bqVar;
        this.i0 = h13Var;
        this.h0 = str;
        this.o0 = str2;
        this.p0 = zq5Var;
        this.r0 = zq5Var2;
        this.l0 = arrayList2;
        this.t0 = x42Var;
        this.s0 = pj8Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        f13 f13Var;
        f13 f13Var2;
        boolean z;
        Context context;
        f13 f13Var3;
        b33 b33Var;
        ArrayList arrayList;
        f13 f13Var4;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj4 = kf1.a;
        Object obj5 = this.t0;
        Object obj6 = this.s0;
        Object obj7 = this.r0;
        Object obj8 = this.q0;
        switch (b) {
            case 0:
                fk6 fk6Var = (fk6) obj8;
                pj8 pj8Var = (pj8) obj7;
                x42 x42Var = (x42) obj5;
                pj8 pj8Var2 = (pj8) obj6;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var2 = (b33) lf1Var;
                if (!b33Var2.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    hl3 hl3Var = tq1.k;
                    e86 e86Var = di3.a;
                    hl3 hl3VarF = wl1.f(hl3Var, "shuffle");
                    String strI = un9.i(R.string.menus_shuffle, b33Var2);
                    ArrayList arrayList2 = this.Y;
                    boolean zIsEmpty = true ^ arrayList2.isEmpty();
                    f13 f13Var5 = this.m0;
                    boolean zG = b33Var2.g(f13Var5);
                    Context context2 = this.j0;
                    boolean zI = zG | b33Var2.i(context2);
                    wp7 wp7Var = this.Z;
                    boolean zI2 = zI | b33Var2.i(wp7Var);
                    f13 f13Var6 = this.n0;
                    boolean zG2 = zI2 | b33Var2.g(f13Var6) | b33Var2.i(fk6Var);
                    Object objP = b33Var2.P();
                    if (zG2 || objP == obj4) {
                        objP = new qh(f13Var5, (Object) context2, (Object) wp7Var, (Object) fk6Var, (Object) f13Var6, (byte) 12);
                        f13Var = f13Var5;
                        fk6Var = fk6Var;
                        f13Var2 = f13Var6;
                        z = zIsEmpty;
                        context = context2;
                        b33Var2.k0(objP);
                    } else {
                        f13Var = f13Var5;
                        f13Var2 = f13Var6;
                        z = zIsEmpty;
                        context = context2;
                    }
                    b57 b57Var = new b57(hl3VarF, strI, z, (f13) objP, 8);
                    hl3 hl3Var2 = cd4.a;
                    hl3 hl3VarK = cd4.k();
                    String strI2 = un9.i(R.string.menus_share, b33Var2);
                    boolean zG3 = b33Var2.g(f13Var) | b33Var2.i(fk6Var) | b33Var2.i(context) | b33Var2.i(arrayList2);
                    Object objP2 = b33Var2.P();
                    if (zG3 || objP2 == obj4) {
                        f13Var3 = f13Var;
                        b33Var = b33Var2;
                        objP2 = new yz3(f13Var3, fk6Var, context, arrayList2, (byte) 0);
                        arrayList = arrayList2;
                        b33Var.k0(objP2);
                    } else {
                        b33Var = b33Var2;
                        arrayList = arrayList2;
                        f13Var3 = f13Var;
                    }
                    kz7.y(r55.Z(b57Var, new b57(hl3VarK, strI2, false, (f13) objP2, 12)), 0, b33Var, 0);
                    bq bqVar = this.k0;
                    kz7.m(rw.Y(697669613, new x40(fk6Var, arrayList, f13Var3, context, wp7Var, f13Var2, bqVar), b33Var), b33Var, 6);
                    kz7.m(rw.Y(1700941220, new zz3(fk6Var, this.i0, bqVar, this.h0, this.o0, this.p0, pj8Var, f13Var3, this.l0, wp7Var, x42Var, arrayList, context, pj8Var2), b33Var), b33Var, 6);
                    break;
                }
            default:
                jv7 jv7Var = (jv7) obj8;
                List list = (List) obj7;
                ArrayList arrayList3 = (ArrayList) obj6;
                zq5 zq5Var = (zq5) obj5;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var3 = (b33) lf1Var2;
                if (!b33Var3.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var3.V();
                    break;
                } else {
                    ArrayList arrayList4 = this.Y;
                    if (arrayList4.isEmpty()) {
                        b33Var3.b0(-813758069);
                        b33Var3.q(false);
                    } else {
                        b33Var3.b0(-813884921);
                        pj8 pj8Var3 = this.p0;
                        kz7.k(this.Z, this.h0, arrayList4, o42.S(arrayList4, (Map) pj8Var3.getValue()), (Map) pj8Var3.getValue(), this.i0, false, null, b33Var3, 8, 192);
                        b33Var3.q(false);
                    }
                    jv7 jv7Var2 = jv7.Y;
                    Context context3 = this.j0;
                    bq bqVar2 = this.k0;
                    f13 f13Var7 = this.m0;
                    f13 f13Var8 = this.n0;
                    if (jv7Var == jv7Var2) {
                        b33Var3.b0(-813693217);
                        hl3 hl3Var3 = cd4.a;
                        hl3 hl3VarC = cd4.c();
                        String strI3 = un9.i(R.string.menus_remove_cache, b33Var3);
                        boolean zI3 = b33Var3.i(context3) | b33Var3.i(bqVar2);
                        ArrayList arrayList5 = this.l0;
                        boolean zI4 = zI3 | b33Var3.i(arrayList5) | b33Var3.g(f13Var7) | b33Var3.g(f13Var8);
                        Object objP3 = b33Var3.P();
                        if (zI4 || objP3 == obj4) {
                            objP3 = new qh((Object) context3, (Object) bqVar2, (Object) arrayList5, f13Var7, (Object) f13Var8, (byte) 24);
                            f13Var4 = f13Var8;
                            b33Var3.k0(objP3);
                        } else {
                            f13Var4 = f13Var8;
                        }
                        kz7.p(hl3VarC, strI3, null, false, 0L, null, null, true, (f13) objP3, b33Var3, 100663296, 252);
                        b33Var3.q(false);
                    } else {
                        f13Var4 = f13Var8;
                        b33Var3.b0(-813343413);
                        b33Var3.q(false);
                    }
                    String str = this.o0;
                    if (str == null || list.isEmpty()) {
                        b33Var3.b0(-812878165);
                        b33Var3.q(false);
                    } else {
                        b33Var3.b0(-813260643);
                        hl3 hl3Var4 = cd4.a;
                        hl3 hl3VarC2 = cd4.c();
                        String strI4 = un9.i(R.string.menus_remove_from_playlist, b33Var3);
                        boolean zI5 = b33Var3.i(bqVar2) | b33Var3.g(str) | b33Var3.i(list) | b33Var3.i(context3) | b33Var3.g(f13Var7) | b33Var3.g(f13Var4);
                        Object objP4 = b33Var3.P();
                        if (zI5 || objP4 == obj4) {
                            objP4 = new dk((Object) bqVar2, (Object) context3, (Object) str, (Object) list, f13Var7, (Object) f13Var4, (byte) 14);
                            b33Var3.k0(objP4);
                        }
                        kz7.p(hl3VarC2, strI4, null, false, 0L, null, null, true, (f13) objP4, b33Var3, 100663296, 252);
                        b33Var3.q(false);
                    }
                    if (jv7Var == jv7.Z && !arrayList3.isEmpty()) {
                        b33Var3.b0(-812794682);
                        hl3 hl3Var5 = cd4.a;
                        hl3 hl3VarC3 = cd4.c();
                        String strI5 = un9.i(R.string.menus_delete_uploads, b33Var3);
                        Object objP5 = b33Var3.P();
                        if (objP5 == obj4) {
                            objP5 = new f37(zq5Var, (byte) 20);
                            b33Var3.k0(objP5);
                        }
                        kz7.p(hl3VarC3, strI5, null, false, 0L, null, null, true, (f13) objP5, b33Var3, 905969664, 252);
                        b33Var3.q(false);
                        break;
                    } else {
                        b33Var3.b0(-812636117);
                        b33Var3.q(false);
                        break;
                    }
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ hz3(ArrayList arrayList, wp7 wp7Var, String str, h13 h13Var, jv7 jv7Var, Context context, bq bqVar, ArrayList arrayList2, f13 f13Var, f13 f13Var2, String str2, List list, ArrayList arrayList3, pj8 pj8Var, zq5 zq5Var) {
        this.Y = arrayList;
        this.Z = wp7Var;
        this.h0 = str;
        this.i0 = h13Var;
        this.q0 = jv7Var;
        this.j0 = context;
        this.k0 = bqVar;
        this.l0 = arrayList2;
        this.m0 = f13Var;
        this.n0 = f13Var2;
        this.o0 = str2;
        this.r0 = list;
        this.s0 = arrayList3;
        this.p0 = pj8Var;
        this.t0 = zq5Var;
    }
}
