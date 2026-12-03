package defpackage;

import android.view.autofill.AutofillValue;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sb9 extends t21 {
    public boolean Q0;
    public h13 R0;
    public final qg8 S0;

    public sb9(boolean z, aq5 aq5Var, ep3 ep3Var, boolean z2, zi7 zi7Var, h13 h13Var) {
        super(aq5Var, ep3Var, false, z2, null, zi7Var, new z10(h13Var, z, (byte) 5));
        this.Q0 = z;
        this.R0 = h13Var;
        this.S0 = new qg8((Object) this, (byte) 15);
    }

    @Override // defpackage.s0
    public final void u1(ww7 ww7Var) {
        uw7.p(ww7Var, qp8.b(this.Q0));
        uw7.e(ww7Var, t.T0);
        uw7.h(ww7Var, new fi(AutofillValue.forToggle(this.Q0)));
        uw7.c(ww7Var, new hy0(ww7Var, (byte) 1));
    }
}
