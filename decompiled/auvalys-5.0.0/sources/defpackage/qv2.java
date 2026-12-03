package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qv2 extends c02 implements sx5, gg1 {
    public final sv2 u0;
    public ta4 v0;

    public qv2() {
        sv2 sv2Var = new sv2(0, new bm0(2, this, qv2.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0, (byte) 1), 9);
        r1(sv2Var);
        this.u0 = sv2Var;
    }

    @Override // defpackage.sx5
    public final void J0() {
        ad7 ad7Var = new ad7();
        f72.P(this, new by1(ad7Var, this, (byte) 8));
        ta4 ta4Var = (ta4) ad7Var.X;
        if (this.u0.w1().b()) {
            ta4 ta4Var2 = this.v0;
            if (ta4Var2 != null) {
                ta4Var2.b();
            }
            if (ta4Var != null) {
                ta4Var.a();
            } else {
                ta4Var = null;
            }
            this.v0 = ta4Var;
        }
    }
}
