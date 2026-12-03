package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lf9 extends yq5 {
    public final yq5 o;
    public final boolean p;
    public final boolean q;
    public h13 r;
    public h13 s;
    public final long t;

    /* JADX WARN: Illegal instructions before constructor call */
    public lf9(yq5 yq5Var, h13 h13Var, h13 h13Var2, boolean z, boolean z2) {
        h13 h13VarI;
        h13 h13VarY;
        fs7 fs7Var = g98.a;
        super(0L, d98.i0, g98.i(h13Var, (yq5Var == null || (h13VarY = yq5Var.e()) == null) ? g98.j.e : h13VarY, z), g98.j(h13Var2, (yq5Var == null || (h13VarI = yq5Var.i()) == null) ? g98.j.f : h13VarI));
        this.o = yq5Var;
        this.p = z;
        this.q = z2;
        this.r = this.e;
        this.s = this.f;
        this.t = jl8.d();
    }

    @Override // defpackage.yq5
    public final void B(uq5 uq5Var) {
        sd0.u0();
        throw null;
    }

    @Override // defpackage.yq5
    public final yq5 C(h13 h13Var, h13 h13Var2) {
        h13 h13VarI = g98.i(h13Var, this.r, true);
        h13 h13VarJ = g98.j(h13Var2, this.s);
        return !this.p ? new lf9(D().C(null, h13VarJ), h13VarI, h13VarJ, false, true) : D().C(h13VarI, h13VarJ);
    }

    public final yq5 D() {
        yq5 yq5Var = this.o;
        return yq5Var == null ? g98.j : yq5Var;
    }

    @Override // defpackage.yq5, defpackage.z88
    public final void c() {
        yq5 yq5Var;
        this.c = true;
        if (!this.q || (yq5Var = this.o) == null) {
            return;
        }
        yq5Var.c();
    }

    @Override // defpackage.z88
    public final d98 d() {
        return D().d();
    }

    @Override // defpackage.yq5, defpackage.z88
    public final h13 e() {
        return this.r;
    }

    @Override // defpackage.z88
    public final boolean f() {
        return D().f();
    }

    @Override // defpackage.z88
    public final long g() {
        return D().g();
    }

    @Override // defpackage.yq5, defpackage.z88
    public final int h() {
        return D().h();
    }

    @Override // defpackage.yq5, defpackage.z88
    public final h13 i() {
        return this.s;
    }

    @Override // defpackage.yq5, defpackage.z88
    public final void k() {
        sd0.u0();
        throw null;
    }

    @Override // defpackage.yq5, defpackage.z88
    public final void l() {
        sd0.u0();
        throw null;
    }

    @Override // defpackage.yq5, defpackage.z88
    public final void m() {
        D().m();
    }

    @Override // defpackage.yq5, defpackage.z88
    public final void n(yj8 yj8Var) {
        D().n(yj8Var);
    }

    @Override // defpackage.z88
    public final void r(d98 d98Var) {
        sd0.u0();
        throw null;
    }

    @Override // defpackage.z88
    public final void s(long j) {
        sd0.u0();
        throw null;
    }

    @Override // defpackage.yq5, defpackage.z88
    public final void t(int i) {
        D().t(i);
    }

    @Override // defpackage.yq5, defpackage.z88
    public final z88 u(h13 h13Var) {
        h13 h13VarI = g98.i(h13Var, this.r, true);
        return !this.p ? g98.e(D().u(null), h13VarI, true) : D().u(h13VarI);
    }

    @Override // defpackage.yq5
    public final o42 w() {
        return D().w();
    }

    @Override // defpackage.yq5
    public final uq5 x() {
        return D().x();
    }

    @Override // defpackage.yq5
    /* renamed from: y */
    public final h13 e() {
        return this.r;
    }
}
