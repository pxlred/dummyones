package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jc4 extends kl5 implements gg1, d53 {
    public dj s0;
    public rc4 t0;
    public b69 u0;
    public final e86 v0 = n62.N(null);

    public jc4(dj djVar, rc4 rc4Var, b69 b69Var) {
        this.s0 = djVar;
        this.t0 = rc4Var;
        this.u0 = b69Var;
    }

    @Override // defpackage.d53
    public final void A0(yv5 yv5Var) {
        this.v0.setValue(yv5Var);
    }

    @Override // defpackage.kl5
    public final void j1() {
        dj djVar = this.s0;
        if (djVar.a != null) {
            jq3.c("Expected textInputModifierNode to be null");
        }
        djVar.a = this;
    }

    @Override // defpackage.kl5
    public final void k1() {
        this.s0.k(this);
    }
}
