package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y67 implements qj8, js2, i23 {
    public final /* synthetic */ qj8 X;
    private final t14 job;

    public y67(sj8 sj8Var, yi8 yi8Var) {
        this.X = sj8Var;
        this.job = yi8Var;
    }

    @Override // defpackage.js2
    public final Object a(ks2 ks2Var, ek1 ek1Var) {
        return this.X.a(ks2Var, ek1Var);
    }

    @Override // defpackage.i23
    public final js2 b(zl1 zl1Var, int i, xf0 xf0Var) {
        return (((i < 0 || i >= 2) && i != -2) || xf0Var != xf0.Y) ? eh9.g0(this, zl1Var, i, xf0Var) : this;
    }

    @Override // defpackage.qj8
    public final Object getValue() {
        return this.X.getValue();
    }
}
