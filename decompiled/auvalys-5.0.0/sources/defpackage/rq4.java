package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rq4 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ k76 Y;

    public /* synthetic */ rq4(k76 k76Var, byte b) {
        this.X = b;
        this.Y = k76Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        k76 k76Var = this.Y;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Number) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    e86 e86Var = di3.a;
                    fi3.a(wl1.f(null, "chevron_right"), null, l68.m(rr5.j0(il5.b, 0.0f, 0.0f, 4.0f, 0.0f, 11), 20.0f), k76Var.f, b33Var, 432, 0);
                    break;
                }
            default:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    e86 e86Var2 = di3.a;
                    fi3.a(wl1.f(null, "more_horiz"), un9.i(R.string.library_more, b33Var2), l68.m(il5.b, 20.0f), k76Var.f, b33Var2, 384, 0);
                    break;
                }
        }
        return dj9Var;
    }
}
