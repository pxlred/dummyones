package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class w59 implements o49 {
    public final /* synthetic */ b69 a;

    public w59(b69 b69Var) {
        this.a = b69Var;
    }

    @Override // defpackage.o49
    public final void a(long j, ou7 ou7Var) {
        d79 d79VarD;
        b69 b69Var = this.a;
        long jA = iv7.a(b69Var.j(true));
        rc4 rc4Var = b69Var.d;
        if (rc4Var == null || (d79VarD = rc4Var.d()) == null) {
            return;
        }
        long jE = d79VarD.e(jA);
        b69Var.n = jE;
        b69Var.p(new dy5(jE));
        b69Var.p = 0L;
        b69Var.q(m83.X);
        b69Var.u(false);
    }

    @Override // defpackage.o49
    public final void b() {
        b69 b69Var = this.a;
        b69Var.q(null);
        b69Var.p(null);
    }

    @Override // defpackage.o49
    public final void c() {
        b69 b69Var = this.a;
        b69Var.q(null);
        b69Var.p(null);
    }

    @Override // defpackage.o49
    public final void e(long j) {
        d79 d79VarD;
        z83 z83Var;
        b69 b69Var = this.a;
        b69Var.p = dy5.f(b69Var.p, j);
        rc4 rc4Var = b69Var.d;
        if (rc4Var == null || (d79VarD = rc4Var.d()) == null) {
            return;
        }
        b69Var.p(new dy5(dy5.f(b69Var.n, b69Var.p)));
        gy5 gy5Var = b69Var.b;
        dy5 dy5VarG = b69Var.g();
        dy5VarG.getClass();
        int i = gy5Var.i(d79VarD.b(dy5VarG.a, true));
        long jA = or8.a(i, i);
        if (q79.b(jA, b69Var.l().b)) {
            return;
        }
        rc4 rc4Var2 = b69Var.d;
        if ((rc4Var2 == null || ((Boolean) rc4Var2.q.getValue()).booleanValue()) && (z83Var = b69Var.j) != null) {
            ((de6) z83Var).a(9);
        }
        b69Var.c.b(b69.b(b69Var.l().a, jA));
        b69Var.v = new q79(jA);
    }

    @Override // defpackage.o49
    public final void d() {
    }

    @Override // defpackage.o49
    public final void onCancel() {
    }
}
