package defpackage;

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lw implements y13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ wp7 Z;
    public final /* synthetic */ Context h0;

    public /* synthetic */ lw(List list, wp7 wp7Var, Context context, byte b) {
        this.X = b;
        this.Y = list;
        this.Z = wp7Var;
        this.h0 = context;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        List list = this.Y;
        Object obj5 = kf1.a;
        wp7 wp7Var = this.Z;
        Context context = this.h0;
        byte b2 = 0;
        byte b3 = 1;
        switch (b) {
            case 0:
                s84 s84Var = (s84) obj;
                int iIntValue = ((Number) obj2).intValue();
                lf1 lf1Var = (lf1) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i = iIntValue2 | (((b33) lf1Var).g(s84Var) ? 4 : 2);
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= ((b33) lf1Var).e(iIntValue) ? 32 : 16;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(i & 1, (i & 147) != 146)) {
                    b33Var.V();
                    break;
                } else {
                    dc dcVar = (dc) list.get(iIntValue);
                    b33Var.b0(319493781);
                    boolean zG = b33Var.g(dcVar);
                    Object objP = b33Var.P();
                    if (zG || objP == obj5) {
                        objP = xk1.e(dcVar);
                        b33Var.k0(objP);
                    }
                    bc bcVar = (bc) objP;
                    boolean zI = b33Var.i(wp7Var) | b33Var.i(bcVar);
                    Object objP2 = b33Var.P();
                    if (zI || objP2 == obj5) {
                        objP2 = new w8(wp7Var, bcVar, (byte) 1);
                        b33Var.k0(objP2);
                    }
                    f13 f13Var = (f13) objP2;
                    boolean zI2 = b33Var.i(bcVar);
                    Object objP3 = b33Var.P();
                    if (zI2 || objP3 == obj5) {
                        objP3 = new jw(bcVar, (byte) 0);
                        b33Var.k0(objP3);
                    }
                    f13 f13Var2 = (f13) objP3;
                    boolean zI3 = b33Var.i(context) | b33Var.i(bcVar);
                    Object objP4 = b33Var.P();
                    if (zI3 || objP4 == obj5) {
                        objP4 = new kw(context, bcVar, b2);
                        b33Var.k0(objP4);
                    }
                    a66.e(bcVar, f13Var, f13Var2, false, (f13) objP4, b33Var, 0, 8);
                    b33Var.q(false);
                    break;
                }
            default:
                s84 s84Var2 = (s84) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                lf1 lf1Var2 = (lf1) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                if ((iIntValue4 & 6) == 0) {
                    i2 = iIntValue4 | (((b33) lf1Var2).g(s84Var2) ? 4 : 2);
                } else {
                    i2 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i2 |= ((b33) lf1Var2).e(iIntValue3) ? 32 : 16;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(i2 & 1, (i2 & 147) != 146)) {
                    b33Var2.V();
                    break;
                } else {
                    sp5 sp5Var = (sp5) list.get(iIntValue3);
                    b33Var2.b0(-601070292);
                    boolean zI4 = b33Var2.i(wp7Var) | b33Var2.i(sp5Var);
                    Object objP5 = b33Var2.P();
                    if (zI4 || objP5 == obj5) {
                        objP5 = new x8(wp7Var, sp5Var, (byte) 1);
                        b33Var2.k0(objP5);
                    }
                    f13 f13Var3 = (f13) objP5;
                    boolean zI5 = b33Var2.i(sp5Var);
                    Object objP6 = b33Var2.P();
                    if (zI5 || objP6 == obj5) {
                        objP6 = new y8(sp5Var, (byte) 1);
                        b33Var2.k0(objP6);
                    }
                    f13 f13Var4 = (f13) objP6;
                    f13 f13Var5 = null;
                    bc bcVar2 = sp5Var instanceof bc ? (bc) sp5Var : null;
                    if (bcVar2 == null) {
                        b33Var2.b0(-600926175);
                    } else {
                        b33Var2.b0(-600926174);
                        boolean zI6 = b33Var2.i(context) | b33Var2.i(bcVar2);
                        Object objP7 = b33Var2.P();
                        if (zI6 || objP7 == obj5) {
                            objP7 = new kw(context, bcVar2, b3);
                            b33Var2.k0(objP7);
                        }
                        f13Var5 = (f13) objP7;
                    }
                    b33Var2.q(false);
                    a66.e(sp5Var, f13Var3, f13Var4, false, f13Var5, b33Var2, 0, 8);
                    b33Var2.q(false);
                    break;
                }
        }
        return dj9Var;
    }
}
