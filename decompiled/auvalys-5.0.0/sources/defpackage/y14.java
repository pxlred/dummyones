package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y14 extends dt0 {
    public final g24 m0;

    public y14(ek1 ek1Var, g24 g24Var) {
        super(1, ek1Var);
        this.m0 = g24Var;
    }

    @Override // defpackage.dt0
    public final Throwable n(g24 g24Var) {
        Throwable thB;
        Object objQ = this.m0.Q();
        return (!(objQ instanceof a24) || (thB = ((a24) objQ).b()) == null) ? objQ instanceof hd1 ? ((hd1) objQ).a : g24Var.B() : thB;
    }

    @Override // defpackage.dt0
    public final String y() {
        return "AwaitContinuation";
    }
}
