package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xw1 implements z85 {
    public final aj8 X;
    public final ol2 Y;
    public ha0 Z;
    public z85 h0;
    public boolean i0 = true;
    public boolean j0;

    public xw1(ol2 ol2Var, zw8 zw8Var) {
        this.Y = ol2Var;
        this.X = new aj8(zw8Var);
    }

    public final void a(ha0 ha0Var) {
        z85 z85Var;
        z85 z85VarH = ha0Var.h();
        if (z85VarH == null || z85VarH == (z85Var = this.h0)) {
            return;
        }
        if (z85Var != null) {
            throw new hk2(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.h0 = z85VarH;
        this.Z = ha0Var;
        z85VarH.b(this.X.i0);
    }

    @Override // defpackage.z85
    public final void b(cg6 cg6Var) {
        z85 z85Var = this.h0;
        if (z85Var != null) {
            z85Var.b(cg6Var);
            cg6Var = this.h0.d();
        }
        this.X.b(cg6Var);
    }

    @Override // defpackage.z85
    public final cg6 d() {
        z85 z85Var = this.h0;
        return z85Var != null ? z85Var.d() : this.X.i0;
    }

    @Override // defpackage.z85
    public final long o() {
        if (this.i0) {
            return this.X.o();
        }
        z85 z85Var = this.h0;
        z85Var.getClass();
        return z85Var.o();
    }

    @Override // defpackage.z85
    public final boolean s() {
        if (this.i0) {
            return false;
        }
        z85 z85Var = this.h0;
        z85Var.getClass();
        return z85Var.s();
    }
}
