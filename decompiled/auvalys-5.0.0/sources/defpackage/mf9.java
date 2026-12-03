package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mf9 extends z88 {
    public final z88 e;
    public final boolean f;
    public final boolean g;
    public h13 h;
    public final long i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mf9(z88 z88Var, h13 h13Var, boolean z, boolean z2) {
        h13 h13VarE;
        super(0L, d98.i0);
        fs7 fs7Var = g98.a;
        this.e = z88Var;
        this.f = z;
        this.g = z2;
        this.h = g98.i(h13Var, (z88Var == null || (h13VarE = z88Var.e()) == null) ? g98.j.e : h13VarE, z);
        this.i = jl8.d();
    }

    @Override // defpackage.z88
    public final void c() {
        z88 z88Var;
        this.c = true;
        if (!this.g || (z88Var = this.e) == null) {
            return;
        }
        z88Var.c();
    }

    @Override // defpackage.z88
    public final d98 d() {
        return v().d();
    }

    @Override // defpackage.z88
    public final h13 e() {
        return this.h;
    }

    @Override // defpackage.z88
    public final boolean f() {
        return v().f();
    }

    @Override // defpackage.z88
    public final long g() {
        return v().g();
    }

    @Override // defpackage.z88
    public final h13 i() {
        return null;
    }

    @Override // defpackage.z88
    public final void k() {
        sd0.u0();
        throw null;
    }

    @Override // defpackage.z88
    public final void l() {
        sd0.u0();
        throw null;
    }

    @Override // defpackage.z88
    public final void m() {
        v().m();
    }

    @Override // defpackage.z88
    public final void n(yj8 yj8Var) {
        v().n(yj8Var);
    }

    @Override // defpackage.z88
    public final z88 u(h13 h13Var) {
        h13 h13VarI = g98.i(h13Var, this.h, true);
        return !this.f ? g98.e(v().u(null), h13VarI, true) : v().u(h13VarI);
    }

    public final z88 v() {
        z88 z88Var = this.e;
        return z88Var == null ? g98.j : z88Var;
    }
}
