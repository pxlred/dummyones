package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class tk8 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ wp7 Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ float i0;

    public /* synthetic */ tk8(j67 j67Var, wp7 wp7Var, Context context, float f) {
        this.X = (byte) 1;
        this.Y = j67Var;
        this.Z = wp7Var;
        this.h0 = context;
        this.i0 = f;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.X;
        float f = this.i0;
        wp7 wp7Var = this.Z;
        dj9 dj9Var = dj9.a;
        zh0 zh0Var = kf1.a;
        Object obj4 = this.h0;
        Object obj5 = this.Y;
        switch (b) {
            case 0:
                j67 j67Var = (j67) obj5;
                Context context = (Context) obj4;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b33Var.V();
                    break;
                } else {
                    z46 z46VarI = rr5.i(8.0f, 2);
                    boolean zG = b33Var.g(j67Var) | b33Var.i(context) | b33Var.d(f) | b33Var.i(wp7Var);
                    Object objP = b33Var.P();
                    if (zG || objP == zh0Var) {
                        objP = new yk8(j67Var, context, f, wp7Var);
                        b33Var.k0(objP);
                    }
                    e32.c(null, null, z46VarI, null, null, null, false, null, (h13) objP, b33Var, 384, 507);
                    break;
                }
            case 1:
                j67 j67Var2 = (j67) obj5;
                Context context2 = (Context) obj4;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    b33Var2.V();
                    break;
                } else {
                    z46 z46VarI2 = rr5.i(8.0f, 2);
                    boolean zG2 = b33Var2.g(j67Var2) | b33Var2.i(wp7Var) | b33Var2.i(context2) | b33Var2.d(f);
                    Object objP2 = b33Var2.P();
                    if (zG2 || objP2 == zh0Var) {
                        objP2 = new yk8(j67Var2, wp7Var, context2, f);
                        b33Var2.k0(objP2);
                    }
                    e32.c(null, null, z46VarI2, null, null, null, false, null, (h13) objP2, b33Var2, 384, 507);
                    break;
                }
            default:
                ArrayList arrayList = (ArrayList) obj5;
                bq bqVar = (bq) obj4;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    b33Var3.V();
                    break;
                } else {
                    z46 z46VarI3 = rr5.i(4.0f, 2);
                    boolean zI = b33Var3.i(arrayList) | b33Var3.i(bqVar);
                    float f2 = this.i0;
                    boolean zD = zI | b33Var3.d(f2);
                    wp7 wp7Var2 = this.Z;
                    boolean zI2 = zD | b33Var3.i(wp7Var2);
                    Object objP3 = b33Var3.P();
                    if (zI2 || objP3 == zh0Var) {
                        je4 je4Var = new je4(arrayList, f2, wp7Var2, bqVar, (byte) 3);
                        b33Var3.k0(je4Var);
                        objP3 = je4Var;
                    }
                    e32.c(null, null, z46VarI3, null, null, null, false, null, (h13) objP3, b33Var3, 384, 507);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ tk8(Object obj, Object obj2, float f, wp7 wp7Var, byte b) {
        this.X = b;
        this.Y = obj;
        this.h0 = obj2;
        this.i0 = f;
        this.Z = wp7Var;
    }
}
