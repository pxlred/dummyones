package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n1a extends kl5 implements h74 {
    public d32 s0;
    public boolean t0;
    public v13 u0;

    @Override // defpackage.h74
    public final c85 j(final e85 e85Var, x75 x75Var, long j) {
        d32 d32Var = this.s0;
        d32 d32Var2 = d32.X;
        int iJ = d32Var != d32Var2 ? 0 : qi1.j(j);
        d32 d32Var3 = this.s0;
        d32 d32Var4 = d32.Y;
        final ud6 ud6VarS = x75Var.S(ri1.a(iJ, (this.s0 == d32Var2 || !this.t0) ? qi1.h(j) : Integer.MAX_VALUE, d32Var3 == d32Var4 ? qi1.i(j) : 0, (this.s0 == d32Var4 || !this.t0) ? qi1.g(j) : Integer.MAX_VALUE));
        final int iB = v62.B(ud6VarS.X, qi1.j(j), qi1.h(j));
        final int iB2 = v62.B(ud6VarS.Y, qi1.i(j), qi1.g(j));
        return e85Var.c0(iB, iB2, he2.X, new h13() { // from class: m1a
            @Override // defpackage.h13
            public final Object b(Object obj) {
                v13 v13Var = this.X.u0;
                td6.z((td6) obj, ud6VarS, ((ms3) v13Var.l(new us3(((iB - r1.X) << 32) | ((iB2 - r1.Y) & 4294967295L)), e85Var.getLayoutDirection())).a);
                return dj9.a;
            }
        });
    }
}
