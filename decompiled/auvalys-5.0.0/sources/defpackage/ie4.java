package defpackage;

import ai.onnxruntime.R;
import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ie4 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ bq Y;
    public final /* synthetic */ wm6 Z;
    public final /* synthetic */ Context h0;
    public final /* synthetic */ f13 i0;
    public final /* synthetic */ pj8 j0;

    public /* synthetic */ ie4(bq bqVar, wm6 wm6Var, Context context, f13 f13Var, pj8 pj8Var, byte b) {
        this.X = b;
        this.Y = bqVar;
        this.Z = wm6Var;
        this.h0 = context;
        this.i0 = f13Var;
        this.j0 = pj8Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        Object y40Var;
        bq bqVar;
        wm6 wm6Var;
        Context context;
        hl3 hl3VarA;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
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
                    hl3 hl3Var = cd4.a;
                    hl3 hl3VarC = cd4.c();
                    String strI = un9.i(R.string.menus_remove_library, b33Var);
                    bq bqVar2 = this.Y;
                    boolean zI = b33Var.i(bqVar2);
                    wm6 wm6Var2 = this.Z;
                    boolean zI2 = zI | b33Var.i(wm6Var2);
                    Context context2 = this.h0;
                    boolean zI3 = zI2 | b33Var.i(context2);
                    f13 f13Var = this.i0;
                    boolean zG = zI3 | b33Var.g(f13Var);
                    Object objP = b33Var.P();
                    zh0 zh0Var = kf1.a;
                    if (zG || objP == zh0Var) {
                        y40Var = new y40((Object) bqVar2, (Object) f13Var, (Object) wm6Var2, context2, (byte) 20);
                        bqVar = bqVar2;
                        wm6Var = wm6Var2;
                        context = context2;
                        b33Var.k0(y40Var);
                    } else {
                        y40Var = objP;
                        bqVar = bqVar2;
                        wm6Var = wm6Var2;
                        context = context2;
                    }
                    kz7.p(hl3VarC, strI, null, false, 0L, null, null, true, (f13) y40Var, b33Var, 100663296, 252);
                    hl3 hl3VarK = cd4.k();
                    String strI2 = un9.i(R.string.menus_share, b33Var);
                    boolean zG2 = b33Var.g(f13Var) | b33Var.i(context) | b33Var.i(wm6Var);
                    Object objP2 = b33Var.P();
                    if (zG2 || objP2 == zh0Var) {
                        objP2 = new wz3(f13Var, context, wm6Var, (byte) 4);
                        b33Var.k0(objP2);
                    }
                    kz7.p(hl3VarK, strI2, null, false, 0L, null, null, false, (f13) objP2, b33Var, 0, 508);
                    pj8 pj8Var = this.j0;
                    if (((Boolean) pj8Var.getValue()).booleanValue()) {
                        hl3VarA = cd4.j;
                    } else {
                        e86 e86Var = di3.a;
                        hl3VarA = di3.a("pin", new bd4((byte) 8));
                    }
                    String strI3 = un9.i(((Boolean) pj8Var.getValue()).booleanValue() ? R.string.menus_unpin : R.string.menus_pin, b33Var);
                    boolean zI4 = b33Var.i(bqVar) | b33Var.i(wm6Var) | b33Var.g(pj8Var) | b33Var.g(f13Var);
                    Object objP3 = b33Var.P();
                    if (zI4 || objP3 == zh0Var) {
                        objP3 = new y40((Object) bqVar, (Object) f13Var, (Object) wm6Var, (Object) pj8Var, (byte) 21);
                        b33Var.k0(objP3);
                    }
                    kz7.p(hl3VarA, strI3, null, false, 0L, null, null, false, (f13) objP3, b33Var, 0, 508);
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
                    kz7.m(rw.Y(217403902, new ie4(this.Y, this.Z, this.h0, this.i0, this.j0, (byte) 0), b33Var2), b33Var2, 6);
                    break;
                }
        }
        return dj9Var;
    }
}
