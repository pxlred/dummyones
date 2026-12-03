package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z14 extends x14 {
    public final g24 i0;
    public final a24 j0;
    public final gy0 k0;
    public final Object l0;

    public z14(g24 g24Var, a24 a24Var, gy0 gy0Var, Object obj) {
        this.i0 = g24Var;
        this.j0 = a24Var;
        this.k0 = gy0Var;
        this.l0 = obj;
    }

    @Override // defpackage.x14
    public final boolean m() {
        return false;
    }

    @Override // defpackage.x14
    public final void n(Throwable th) {
        gy0 gy0Var = this.k0;
        gy0 gy0VarA0 = g24.a0(gy0Var);
        g24 g24Var = this.i0;
        a24 a24Var = this.j0;
        Object obj = this.l0;
        if (gy0VarA0 == null || !g24Var.p0(a24Var, gy0VarA0, obj)) {
            a24Var.X.e(new lk4(2), 2);
            gy0 gy0VarA02 = g24.a0(gy0Var);
            if (gy0VarA02 == null || !g24Var.p0(a24Var, gy0VarA02, obj)) {
                g24Var.c(g24Var.F(a24Var, obj));
            }
        }
    }
}
