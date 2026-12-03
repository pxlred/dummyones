package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hc3 implements y13 {
    public final /* synthetic */ List X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ ny3 Z;
    public final /* synthetic */ List h0;
    public final /* synthetic */ float i0;

    public hc3(List list, float f, ny3 ny3Var, List list2, float f2) {
        this.X = list;
        this.Y = f;
        this.Z = ny3Var;
        this.h0 = list2;
        this.i0 = f2;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        o94 o94Var = (o94) obj;
        int iIntValue = ((Number) obj2).intValue();
        lf1 lf1Var = (lf1) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (((b33) lf1Var).g(o94Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= ((b33) lf1Var).e(iIntValue) ? 32 : 16;
        }
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(i & 1, (i & 147) != 146)) {
            sp5 sp5Var = (sp5) this.X.get(iIntValue);
            b33Var.b0(-569217300);
            s38.h(sp5Var, this.Y, this.Z, this.h0, this.i0, b33Var, 0);
            b33Var.q(false);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }
}
