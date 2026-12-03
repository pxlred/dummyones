package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gw7 implements fn5 {
    public long a = 0;
    public final /* synthetic */ f13 b;
    public final /* synthetic */ hw7 c;
    public final /* synthetic */ f13 d;

    public gw7(dw7 dw7Var, hw7 hw7Var, f13 f13Var) {
        this.b = dw7Var;
        this.c = hw7Var;
        this.d = f13Var;
    }

    @Override // defpackage.fn5
    public final boolean a(long j) {
        x64 x64Var = (x64) this.d.a();
        if (x64Var == null) {
            return true;
        }
        if (!x64Var.N() || !f()) {
            return false;
        }
        if (!this.c.b(x64Var, j, this.a, s57.u0, false)) {
            return true;
        }
        this.a = j;
        return true;
    }

    @Override // defpackage.fn5
    public final void b() {
        this.c.c();
    }

    @Override // defpackage.fn5
    public final boolean c(long j, ou7 ou7Var, int i) {
        x64 x64Var = (x64) this.d.a();
        if (x64Var == null || !x64Var.N()) {
            return false;
        }
        this.c.d(x64Var, j, ou7Var, false);
        this.a = j;
        return f();
    }

    @Override // defpackage.fn5
    public final boolean d(long j, ou7 ou7Var) {
        x64 x64Var = (x64) this.d.a();
        if (x64Var == null) {
            return true;
        }
        if (!x64Var.N() || !f()) {
            return false;
        }
        if (!this.c.b(x64Var, j, this.a, ou7Var, false)) {
            return true;
        }
        this.a = j;
        return true;
    }

    @Override // defpackage.fn5
    public final boolean e(long j) {
        x64 x64Var = (x64) this.d.a();
        if (x64Var == null || !x64Var.N()) {
            return false;
        }
        if (this.c.b(x64Var, j, this.a, s57.u0, false)) {
            this.a = j;
        }
        return f();
    }

    public final boolean f() {
        f13 f13Var = this.b;
        if (f13Var == null) {
            return true;
        }
        return iw7.a(this.c, ((Number) f13Var.a()).longValue());
    }
}
