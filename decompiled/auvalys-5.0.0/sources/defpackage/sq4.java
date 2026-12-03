package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sq4 implements v13 {
    public final /* synthetic */ boolean X;
    public final /* synthetic */ k76 Y;

    public sq4(boolean z, k76 k76Var) {
        this.X = z;
        this.Y = k76Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        lf1 lf1Var = (lf1) obj;
        int iIntValue = ((Number) obj2).intValue();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
            il5 il5Var = il5.b;
            ll5 ll5VarM = l68.m(il5Var, 36.0f);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarM);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            boolean z = this.X;
            k76 k76Var = this.Y;
            if (z) {
                b33Var.b0(-282254435);
                e86 e86Var = di3.a;
                fi3.a(wl1.f(null, "check"), un9.i(R.string.live_search_done_one, b33Var), l68.m(il5Var, 22.0f), k76Var.h, b33Var, 384, 0);
                b33Var.q(false);
            } else {
                b33Var.b0(-282055415);
                e86 e86Var2 = di3.a;
                fi3.a(wl1.f(null, "add"), null, l68.m(il5Var, 22.0f), k76Var.f, b33Var, 432, 0);
                b33Var.q(false);
            }
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }
}
