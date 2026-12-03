package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a56 extends kl5 implements h74 {
    public x46 s0;

    @Override // defpackage.h74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        float fB = this.s0.b(e85Var.getLayoutDirection());
        float fD = this.s0.d();
        float fC = this.s0.c(e85Var.getLayoutDirection());
        float fA = this.s0.a();
        if (!((d72.a(fB, 0.0f) >= 0) & (d72.a(fD, 0.0f) >= 0) & (d72.a(fC, 0.0f) >= 0) & (d72.a(fA, 0.0f) >= 0))) {
            eq3.a("Padding must be non-negative");
        }
        int iM0 = e85Var.M0(fB);
        int iM02 = e85Var.M0(fC) + iM0;
        int iM03 = e85Var.M0(fD);
        int iM04 = e85Var.M0(fA) + iM03;
        ud6 ud6VarS = x75Var.S(ri1.i(j, -iM02, -iM04));
        return e85Var.c0(ri1.g(ud6VarS.X + iM02, j), ri1.f(ud6VarS.Y + iM04, j), he2.X, new rr3(ud6VarS, iM0, iM03, (byte) 2));
    }
}
