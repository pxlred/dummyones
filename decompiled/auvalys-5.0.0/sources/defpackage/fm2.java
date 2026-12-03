package defpackage;

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fm2 implements y13 {
    public final /* synthetic */ List X;
    public final /* synthetic */ wp7 Y;
    public final /* synthetic */ List Z;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ Context i0;

    public fm2(List list, wp7 wp7Var, List list2, boolean z, Context context) {
        this.X = list;
        this.Y = wp7Var;
        this.Z = list2;
        this.h0 = z;
        this.i0 = context;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        s84 s84Var = (s84) obj;
        int iIntValue = ((Number) obj2).intValue();
        lf1 lf1Var = (lf1) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (((b33) lf1Var).g(s84Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= ((b33) lf1Var).e(iIntValue) ? 32 : 16;
        }
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(i & 1, (i & 147) != 146)) {
            sp5 sp5Var = (sp5) this.X.get(iIntValue);
            b33Var.b0(-1051167146);
            Object obj5 = this.Y;
            boolean zI = b33Var.i(obj5) | b33Var.i(sp5Var);
            Object obj6 = this.Z;
            boolean zI2 = zI | b33Var.i(obj6);
            Object objP = b33Var.P();
            Object obj7 = kf1.a;
            if (zI2 || objP == obj7) {
                objP = new em2(obj5, sp5Var, obj6, (byte) 0);
                b33Var.k0(objP);
            }
            f13 f13Var = (f13) objP;
            boolean zI3 = b33Var.i(sp5Var);
            Object objP2 = b33Var.P();
            if (zI3 || objP2 == obj7) {
                objP2 = new y8(sp5Var, (byte) 2);
                b33Var.k0(objP2);
            }
            f13 f13Var2 = (f13) objP2;
            boolean z = this.h0 && (sp5Var instanceof oc9);
            f13 f13Var3 = null;
            bc bcVar = sp5Var instanceof bc ? (bc) sp5Var : null;
            if (bcVar == null) {
                b33Var.b0(-1050811082);
            } else {
                b33Var.b0(-1050811081);
                Context context = this.i0;
                boolean zI4 = b33Var.i(context) | b33Var.i(bcVar);
                Object objP3 = b33Var.P();
                if (zI4 || objP3 == obj7) {
                    objP3 = new kw(context, bcVar, (byte) 2);
                    b33Var.k0(objP3);
                }
                f13Var3 = (f13) objP3;
            }
            b33Var.q(false);
            a66.e(sp5Var, f13Var, f13Var2, z, f13Var3, b33Var, 0, 0);
            b33Var.q(false);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }
}
