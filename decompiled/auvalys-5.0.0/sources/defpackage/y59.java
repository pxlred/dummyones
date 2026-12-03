package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y59 implements fn5 {
    public boolean a = true;
    public q79 b;
    public final /* synthetic */ b69 c;

    public y59(b69 b69Var) {
        this.c = b69Var;
    }

    @Override // defpackage.fn5
    public final boolean a(long j) {
        rc4 rc4Var;
        b69 b69Var = this.c;
        if (!b69Var.i() || b69Var.l().a.Y.length() == 0 || (rc4Var = b69Var.d) == null || rc4Var.d() == null) {
            return false;
        }
        f(b69Var.l(), j, false, s57.u0);
        return true;
    }

    @Override // defpackage.fn5
    public final void b() {
        if (this.a) {
            this.c.n(this.b);
        }
    }

    @Override // defpackage.fn5
    public final boolean c(long j, ou7 ou7Var, int i) {
        rc4 rc4Var;
        b69 b69Var = this.c;
        if (!b69Var.i() || b69Var.l().a.Y.length() == 0 || (rc4Var = b69Var.d) == null || rc4Var.d() == null) {
            return false;
        }
        kv2 kv2Var = b69Var.k;
        if (kv2Var != null) {
            kv2.a(kv2Var);
        }
        b69Var.n = j;
        b69Var.s = -1;
        b69Var.e(true);
        long jF = f(b69Var.l(), b69Var.n, true, ou7Var);
        if (i >= 2) {
            this.a = true;
            this.b = new q79(jF);
        }
        return true;
    }

    @Override // defpackage.fn5
    public final boolean d(long j, ou7 ou7Var) {
        rc4 rc4Var;
        b69 b69Var = this.c;
        if (!b69Var.i() || b69Var.l().a.Y.length() == 0 || (rc4Var = b69Var.d) == null || rc4Var.d() == null) {
            return false;
        }
        f(b69Var.l(), j, false, ou7Var);
        return true;
    }

    @Override // defpackage.fn5
    public final boolean e(long j) {
        b69 b69Var = this.c;
        rc4 rc4Var = b69Var.d;
        if (rc4Var == null || rc4Var.d() == null || !b69Var.i()) {
            return false;
        }
        b69Var.s = -1;
        kv2 kv2Var = b69Var.k;
        if (kv2Var != null) {
            kv2.a(kv2Var);
        }
        f(b69Var.l(), j, false, s57.u0);
        return true;
    }

    public final long f(h69 h69Var, long j, boolean z, ou7 ou7Var) {
        b69 b69Var = this.c;
        long jV = b69Var.v(h69Var, j, z, false, ou7Var, false, null);
        if (!q79.a(jV, this.b)) {
            this.a = false;
        }
        b69Var.r(q79.c(jV) ? o83.Z : o83.Y);
        return jV;
    }
}
