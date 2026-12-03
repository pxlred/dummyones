package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q70 extends kl5 {
    public y89 s0;
    public final /* synthetic */ r70 t0;

    public q70(r70 r70Var) {
        this.t0 = r70Var;
    }

    @Override // defpackage.kl5
    public final void j1() {
        r70 r70Var = this.t0;
        r70Var.b = this;
        if (r70Var.c != null) {
            this.s0 = d6.W(this, new p70(this, r70Var, (byte) 0));
        }
    }

    @Override // defpackage.kl5
    public final void k1() {
        r70 r70Var = this.t0;
        if (r70Var.b == this) {
            r70Var.b = null;
        }
        y89 y89Var = this.s0;
        if (y89Var != null) {
            y89Var.b();
        }
        this.s0 = null;
    }
}
