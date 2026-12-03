package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yi9 extends rp7 {
    public final ThreadLocal j0;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public yi9(ek1 ek1Var, zl1 zl1Var) {
        gt0 gt0Var = gt0.h0;
        super(ek1Var, zl1Var.k0(gt0Var) == null ? zl1Var.f0(gt0Var) : zl1Var);
        this.j0 = new ThreadLocal();
        if (ek1Var.z().k0(t.U0) instanceof bm1) {
            return;
        }
        Object objO0 = r55.o0(zl1Var, null);
        r55.g0(zl1Var, objO0);
        w0(zl1Var, objO0);
    }

    @Override // defpackage.rp7, defpackage.g24
    public final void f(Object obj) {
        v0();
        Object objL = ah.L(obj);
        ek1 ek1Var = this.i0;
        zl1 zl1VarZ = ek1Var.z();
        Object objO0 = r55.o0(zl1VarZ, null);
        yi9 yi9VarR0 = objO0 != r55.r ? dt1.r0(ek1Var, zl1VarZ, objO0) : null;
        try {
            ek1Var.u(objL);
            if (yi9VarR0 == null || yi9VarR0.u0()) {
                r55.g0(zl1VarZ, objO0);
            }
        } catch (Throwable th) {
            if (yi9VarR0 == null || yi9VarR0.u0()) {
                r55.g0(zl1VarZ, objO0);
            }
            throw th;
        }
    }

    @Override // defpackage.rp7
    public final void t0() {
        v0();
    }

    public final boolean u0() {
        boolean z = this.threadLocalIsSet && this.j0.get() == null;
        this.j0.remove();
        return !z;
    }

    public final void v0() {
        if (this.threadLocalIsSet) {
            g76 g76Var = (g76) this.j0.get();
            if (g76Var != null) {
                r55.g0((zl1) g76Var.X, g76Var.Y);
            }
            this.j0.remove();
        }
    }

    public final void w0(zl1 zl1Var, Object obj) {
        this.threadLocalIsSet = true;
        this.j0.set(new g76(zl1Var, obj));
    }
}
