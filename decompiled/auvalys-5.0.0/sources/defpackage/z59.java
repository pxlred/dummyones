package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z59 implements o49 {
    public q79 b;
    public final /* synthetic */ b69 d;
    public boolean a = true;
    public ou7 c = s57.u0;

    public z59(b69 b69Var) {
        this.d = b69Var;
    }

    @Override // defpackage.o49
    public final void a(long j, ou7 ou7Var) {
        long j2;
        d79 d79VarD;
        d79 d79VarD2;
        b69 b69Var = this.d;
        if (b69Var.i() && ((m83) b69Var.q.getValue()) == null) {
            b69Var.q(m83.Z);
            b69Var.s = -1;
            this.a = true;
            this.c = ou7Var;
            b69Var.m();
            rc4 rc4Var = b69Var.d;
            if (rc4Var == null || (d79VarD2 = rc4Var.d()) == null || !d79VarD2.c(j)) {
                j2 = j;
                rc4 rc4Var2 = b69Var.d;
                if (rc4Var2 != null && (d79VarD = rc4Var2.d()) != null) {
                    int i = b69Var.b.i(d79VarD.b(j2, true));
                    h69 h69VarB = b69.b(b69Var.l().a, or8.a(i, i));
                    b69Var.e(false);
                    z83 z83Var = b69Var.j;
                    if (z83Var != null) {
                        ((de6) z83Var).a(0);
                    }
                    b69Var.c.b(h69VarB);
                    b69Var.v = new q79(h69VarB.b);
                }
                this.a = false;
            } else {
                if (b69Var.l().a.Y.length() == 0) {
                    return;
                }
                b69Var.e(false);
                long jV = b69Var.v(h69.a(b69Var.l(), null, q79.b, 5), j, true, false, this.c, true, new a93(0));
                j2 = j;
                b69Var.o = new q79(jV);
                this.b = new q79(jV);
            }
            b69Var.r(o83.X);
            b69Var.n = j2;
            b69Var.p(new dy5(j2));
            b69Var.p = 0L;
        }
    }

    @Override // defpackage.o49
    public final void b() {
        f();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0094  */
    @Override // defpackage.o49
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(long j) {
        d79 d79VarD;
        long jV;
        b69 b69Var = this.d;
        if (!b69Var.i() || b69Var.l().a.Y.length() == 0) {
            return;
        }
        b69Var.p = dy5.f(b69Var.p, j);
        rc4 rc4Var = b69Var.d;
        if (rc4Var != null && (d79VarD = rc4Var.d()) != null) {
            b69Var.p(new dy5(dy5.f(b69Var.n, b69Var.p)));
            if (b69Var.o == null) {
                dy5 dy5VarG = b69Var.g();
                dy5VarG.getClass();
                if (d79VarD.c(dy5VarG.a)) {
                    q79 q79Var = b69Var.o;
                    int iB = q79Var != null ? (int) (q79Var.a >> 32) : d79VarD.b(b69Var.n, false);
                    dy5 dy5VarG2 = b69Var.g();
                    dy5VarG2.getClass();
                    int iB2 = d79VarD.b(dy5VarG2.a, false);
                    if (b69Var.o == null && iB == iB2) {
                        return;
                    }
                    h69 h69VarL = b69Var.l();
                    dy5 dy5VarG3 = b69Var.g();
                    dy5VarG3.getClass();
                    jV = b69Var.v(h69VarL, dy5VarG3.a, false, false, this.c, true, new a93(9));
                } else {
                    int i = b69Var.b.i(d79VarD.b(b69Var.n, true));
                    gy5 gy5Var = b69Var.b;
                    dy5 dy5VarG4 = b69Var.g();
                    dy5VarG4.getClass();
                    ou7 ou7Var = i == gy5Var.i(d79VarD.b(dy5VarG4.a, true)) ? s57.u0 : s57.v0;
                    h69 h69VarL2 = b69Var.l();
                    dy5 dy5VarG5 = b69Var.g();
                    dy5VarG5.getClass();
                    jV = b69Var.v(h69VarL2, dy5VarG5.a, false, false, ou7Var, true, new a93(9));
                }
                this.b = new q79(jV);
                if (!q79.a(jV, b69Var.o)) {
                    this.a = false;
                }
            }
        }
        b69Var.u(false);
    }

    public final void f() {
        b69 b69Var = this.d;
        b69Var.q(null);
        b69Var.p(null);
        this.c = s57.u0;
        b69Var.u(true);
        q79 q79Var = this.b;
        boolean zC = q79.c(q79Var != null ? q79Var.a : b69Var.l().b);
        b69Var.r(zC ? o83.Z : o83.Y);
        rc4 rc4Var = b69Var.d;
        if (rc4Var != null) {
            rc4Var.m.setValue(Boolean.valueOf(!zC && lo8.f(b69Var, true)));
        }
        rc4 rc4Var2 = b69Var.d;
        if (rc4Var2 != null) {
            rc4Var2.n.setValue(Boolean.valueOf(!zC && lo8.f(b69Var, false)));
        }
        rc4 rc4Var3 = b69Var.d;
        if (rc4Var3 != null) {
            rc4Var3.o.setValue(Boolean.valueOf(zC && lo8.f(b69Var, true)));
        }
        if (this.a) {
            b69Var.n(b69Var.o);
        }
        b69Var.o = null;
    }

    @Override // defpackage.o49
    public final void onCancel() {
        f();
    }

    @Override // defpackage.o49
    public final void c() {
    }

    @Override // defpackage.o49
    public final void d() {
    }
}
