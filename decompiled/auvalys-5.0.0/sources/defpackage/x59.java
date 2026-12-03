package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x59 implements o49 {
    public final /* synthetic */ b69 a;
    public final /* synthetic */ boolean b;

    public x59(b69 b69Var, boolean z) {
        this.a = b69Var;
        this.b = z;
    }

    @Override // defpackage.o49
    public final void b() {
        b69 b69Var = this.a;
        b69Var.q(null);
        b69Var.p(null);
        b69Var.u(true);
    }

    @Override // defpackage.o49
    public final void c() {
        b69 b69Var = this.a;
        b69Var.q(null);
        b69Var.p(null);
        b69Var.u(true);
    }

    @Override // defpackage.o49
    public final void d() {
        d79 d79VarD;
        boolean z = this.b;
        m83 m83Var = z ? m83.Y : m83.Z;
        b69 b69Var = this.a;
        b69Var.q(m83Var);
        long jA = iv7.a(b69Var.j(z));
        rc4 rc4Var = b69Var.d;
        if (rc4Var == null || (d79VarD = rc4Var.d()) == null) {
            return;
        }
        long jE = d79VarD.e(jA);
        b69Var.n = jE;
        b69Var.p(new dy5(jE));
        b69Var.p = 0L;
        b69Var.s = -1;
        rc4 rc4Var2 = b69Var.d;
        if (rc4Var2 != null) {
            rc4Var2.q.setValue(Boolean.TRUE);
        }
        b69Var.u(false);
    }

    @Override // defpackage.o49
    public final void e(long j) {
        b69 b69Var = this.a;
        long jF = dy5.f(b69Var.p, j);
        b69Var.p = jF;
        b69Var.p(new dy5(dy5.f(b69Var.n, jF)));
        h69 h69VarL = b69Var.l();
        dy5 dy5VarG = b69Var.g();
        dy5VarG.getClass();
        b69Var.v(h69VarL, dy5VarG.a, false, this.b, s57.x0, true, new a93(9));
        b69Var.u(false);
    }

    @Override // defpackage.o49
    public final void onCancel() {
    }

    @Override // defpackage.o49
    public final void a(long j, ou7 ou7Var) {
    }
}
