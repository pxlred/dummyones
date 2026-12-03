package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class sr3 extends nr3 implements h74 {
    public zy9 u0;

    public sr3(zy9 zy9Var) {
        this.u0 = zy9Var;
    }

    @Override // defpackage.h74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        int iD = this.t0.d(e85Var, e85Var.getLayoutDirection()) - this.s0.d(e85Var, e85Var.getLayoutDirection());
        int iA = this.t0.a(e85Var) - this.s0.a(e85Var);
        int iB = (this.t0.b(e85Var, e85Var.getLayoutDirection()) - this.s0.b(e85Var, e85Var.getLayoutDirection())) + iD;
        int iC = (this.t0.c(e85Var) - this.s0.c(e85Var)) + iA;
        ud6 ud6VarS = x75Var.S(ri1.i(j, -iB, -iC));
        return e85Var.c0(ri1.g(ud6VarS.X + iB, j), ri1.f(ud6VarS.Y + iC, j), he2.X, new rr3(ud6VarS, iD, iA, (byte) 0));
    }

    @Override // defpackage.nr3
    public final void r1() {
        this.t0 = new bj9(this.s0, this.u0);
        zl8.j(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new mr3(this, (byte) 0));
        d6.O(this);
    }
}
