package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xv2 extends c02 implements ow7, gg1, sx5 {
    public aq5 u0;
    public final h13 v0;
    public nu2 w0;
    public ta4 x0;
    public final sv2 y0;

    public xv2(aq5 aq5Var, int i, l0 l0Var) {
        this.u0 = aq5Var;
        this.v0 = l0Var;
        sv2 sv2Var = new sv2(i, new bm0(2, this, xv2.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0, (byte) 2), 10);
        r1(sv2Var);
        this.y0 = sv2Var;
    }

    @Override // defpackage.sx5
    public final void J0() {
        ad7 ad7Var = new ad7();
        f72.P(this, new by1(ad7Var, this, (byte) 10));
        ta4 ta4Var = (ta4) ad7Var.X;
        if (this.y0.w1().b()) {
            ta4 ta4Var2 = this.x0;
            if (ta4Var2 != null) {
                ta4Var2.b();
            }
            if (ta4Var != null) {
                ta4Var.a();
            } else {
                ta4Var = null;
            }
            this.x0 = ta4Var;
        }
    }

    @Override // defpackage.ow7
    public final void Z0(ww7 ww7Var) {
        boolean zB = this.y0.w1().b();
        v44[] v44VarArr = uw7.a;
        vw7 vw7Var = tw7.l;
        v44 v44Var = uw7.a[5];
        Boolean boolValueOf = Boolean.valueOf(zB);
        vw7Var.getClass();
        ww7Var.a(vw7Var, boolValueOf);
        ww7Var.a(kw7.w, new u3(null, new de(0, this, xv2.class, "requestFocus", "requestFocus()Z", 0, (byte) 11)));
    }

    @Override // defpackage.kl5
    public final boolean g1() {
        return false;
    }

    @Override // defpackage.kl5
    public final void l1() {
        ta4 ta4Var = this.x0;
        if (ta4Var != null) {
            ta4Var.b();
        }
        this.x0 = null;
    }

    public final void u1(aq5 aq5Var, pu2 pu2Var) {
        if (!this.r0) {
            aq5Var.b(pu2Var);
            return;
        }
        t14 t14Var = (t14) ((ck1) f1()).X.k0(u02.t0);
        rr5.Y(f1(), null, null, new m0((Object) aq5Var, (Object) pu2Var, (Object) (t14Var != null ? t14Var.n0(new jr2(aq5Var, pu2Var, (byte) 2)) : null), (ek1) null, (byte) 29), 3);
    }

    public final void v1(aq5 aq5Var) {
        nu2 nu2Var;
        if (tt3.o0(this.u0, aq5Var)) {
            return;
        }
        aq5 aq5Var2 = this.u0;
        if (aq5Var2 != null && (nu2Var = this.w0) != null) {
            aq5Var2.b(new ou2(nu2Var));
        }
        this.w0 = null;
        this.u0 = aq5Var;
    }
}
