package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rz1 implements zl1 {
    public final zl1 X;

    public rz1(zl1 zl1Var) {
        this.X = zl1Var;
    }

    @Override // defpackage.zl1
    public final Object E(v13 v13Var, Object obj) {
        return this.X.E(v13Var, obj);
    }

    @Override // defpackage.zl1
    public final zl1 K(yl1 yl1Var) {
        zl1 zl1VarK = this.X.K(yl1Var);
        int i = co9.b;
        t tVar = t.U0;
        xl1 xl1VarK0 = k0(tVar);
        bm1 bm1Var = xl1VarK0 instanceof bm1 ? (bm1) xl1VarK0 : null;
        xl1 xl1VarK02 = zl1VarK.k0(tVar);
        bm1 bm1Var2 = xl1VarK02 instanceof bm1 ? (bm1) xl1VarK02 : null;
        if ((bm1Var instanceof sz1) && bm1Var != bm1Var2) {
            ((sz1) bm1Var).h0 = 0;
        }
        return new rz1(zl1VarK);
    }

    public final boolean equals(Object obj) {
        return tt3.o0(this.X, obj);
    }

    @Override // defpackage.zl1
    public final zl1 f0(zl1 zl1Var) {
        zl1 zl1VarF0 = this.X.f0(zl1Var);
        int i = co9.b;
        t tVar = t.U0;
        xl1 xl1VarK0 = k0(tVar);
        bm1 bm1Var = xl1VarK0 instanceof bm1 ? (bm1) xl1VarK0 : null;
        xl1 xl1VarK02 = zl1VarF0.k0(tVar);
        bm1 bm1Var2 = xl1VarK02 instanceof bm1 ? (bm1) xl1VarK02 : null;
        if ((bm1Var instanceof sz1) && bm1Var != bm1Var2) {
            ((sz1) bm1Var).h0 = 0;
        }
        return new rz1(zl1VarF0);
    }

    public final int hashCode() {
        return this.X.hashCode();
    }

    @Override // defpackage.zl1
    public final xl1 k0(yl1 yl1Var) {
        return this.X.k0(yl1Var);
    }

    public final String toString() {
        return "ForwardingCoroutineContext(delegate=" + this.X + ")";
    }
}
