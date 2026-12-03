package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f12 extends nr3 implements h74 {
    public zy9 u0;
    public w57 v0;
    public zy9 w0;

    @Override // defpackage.h74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        int iA;
        w57 w57Var = this.v0;
        zy9 zy9Var = this.w0;
        switch (w57Var.X) {
            case 22:
                iA = zy9Var.a(e85Var);
                break;
            default:
                iA = zy9Var.c(e85Var);
                break;
        }
        int i = iA;
        he2 he2Var = he2.X;
        if (i == 0) {
            return e85Var.c0(0, 0, he2Var, new ip1((byte) 28));
        }
        ud6 ud6VarS = x75Var.S(qi1.a(0, 0, i, i, 3, j));
        return e85Var.c0(ud6VarS.X, i, he2Var, new z0(ud6VarS, (byte) 6));
    }

    @Override // defpackage.nr3
    public final void r1() {
        zy9 zy9Var = this.u0;
        zy9 zy9Var2 = this.s0;
        this.w0 = new jj2(zy9Var, zy9Var2);
        this.t0 = zy9Var2;
        zl8.j(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new mr3(this, (byte) 0));
        d6.O(this);
    }
}
