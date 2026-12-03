package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b24 extends x14 {
    public final xt7 i0;
    public final /* synthetic */ g24 j0;

    public b24(g24 g24Var, xt7 xt7Var) {
        this.j0 = g24Var;
        this.i0 = xt7Var;
    }

    @Override // defpackage.x14
    public final boolean m() {
        return false;
    }

    @Override // defpackage.x14
    public final void n(Throwable th) {
        g24 g24Var = this.j0;
        Object objQ = g24Var.Q();
        if (!(objQ instanceof hd1)) {
            objQ = dt1.q0(objQ);
        }
        this.i0.j(g24Var, objQ);
    }
}
