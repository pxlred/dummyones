package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class nr3 extends kl5 implements of9 {
    public zy9 s0;
    public zy9 t0;

    public nr3() {
        nq2 nq2Var = sd0.r;
        this.s0 = nq2Var;
        this.t0 = nq2Var;
    }

    @Override // defpackage.of9
    public final Object E() {
        return "androidx.compose.foundation.layout.ConsumedInsetsProvider";
    }

    @Override // defpackage.kl5
    public void j1() {
        zl8.h(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new mr3(this, (byte) 1));
        r1();
    }

    @Override // defpackage.kl5
    public void k1() {
        this.t0 = this.s0;
        zl8.j(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new mr3(this, (byte) 0));
    }

    @Override // defpackage.kl5
    public final void l1() {
        this.s0 = sd0.r;
    }

    public abstract void r1();
}
