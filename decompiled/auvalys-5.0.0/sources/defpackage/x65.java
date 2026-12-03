package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x65 implements gd5, fd5 {
    public final tf5 X;
    public final long Y;
    public final be Z;
    public ga0 h0;
    public gd5 i0;
    public fd5 j0;
    public long k0 = -9223372036854775807L;

    public x65(tf5 tf5Var, be beVar, long j) {
        this.X = tf5Var;
        this.Z = beVar;
        this.Y = j;
    }

    @Override // defpackage.fd5
    public final void a(gd5 gd5Var) {
        fd5 fd5Var = this.j0;
        String str = ao9.a;
        fd5Var.a(this);
    }

    @Override // defpackage.gd5
    public final long b(rl2[] rl2VarArr, boolean[] zArr, in7[] in7VarArr, boolean[] zArr2, long j) {
        long j2 = this.k0;
        if (j2 != -9223372036854775807L && j == this.Y) {
            j = j2;
        }
        this.k0 = -9223372036854775807L;
        gd5 gd5Var = this.i0;
        String str = ao9.a;
        return gd5Var.b(rl2VarArr, zArr, in7VarArr, zArr2, j);
    }

    @Override // defpackage.lx7
    public final long c() {
        gd5 gd5Var = this.i0;
        String str = ao9.a;
        return gd5Var.c();
    }

    @Override // defpackage.gd5
    public final long d(long j, it7 it7Var) {
        gd5 gd5Var = this.i0;
        String str = ao9.a;
        return gd5Var.d(j, it7Var);
    }

    @Override // defpackage.fd5
    public final void e(lx7 lx7Var) {
        fd5 fd5Var = this.j0;
        String str = ao9.a;
        fd5Var.e(this);
    }

    @Override // defpackage.gd5
    public final void f() {
        gd5 gd5Var = this.i0;
        if (gd5Var != null) {
            gd5Var.f();
            return;
        }
        ga0 ga0Var = this.h0;
        if (ga0Var != null) {
            ga0Var.j();
        }
    }

    @Override // defpackage.gd5
    public final long g(long j) {
        gd5 gd5Var = this.i0;
        String str = ao9.a;
        return gd5Var.g(j);
    }

    @Override // defpackage.lx7
    public final boolean h() {
        gd5 gd5Var = this.i0;
        return gd5Var != null && gd5Var.h();
    }

    public final void i(tf5 tf5Var) {
        long j = this.k0;
        if (j == -9223372036854775807L) {
            j = this.Y;
        }
        ga0 ga0Var = this.h0;
        ga0Var.getClass();
        gd5 gd5VarB = ga0Var.b(tf5Var, this.Z, j);
        this.i0 = gd5VarB;
        if (this.j0 != null) {
            gd5VarB.k(this, j);
        }
    }

    @Override // defpackage.gd5
    public final long j() {
        gd5 gd5Var = this.i0;
        String str = ao9.a;
        return gd5Var.j();
    }

    @Override // defpackage.gd5
    public final void k(fd5 fd5Var, long j) {
        this.j0 = fd5Var;
        gd5 gd5Var = this.i0;
        if (gd5Var != null) {
            long j2 = this.k0;
            if (j2 == -9223372036854775807L) {
                j2 = this.Y;
            }
            gd5Var.k(this, j2);
        }
    }

    @Override // defpackage.gd5
    public final tc9 l() {
        gd5 gd5Var = this.i0;
        String str = ao9.a;
        return gd5Var.l();
    }

    @Override // defpackage.lx7
    public final boolean m(xu4 xu4Var) {
        gd5 gd5Var = this.i0;
        return gd5Var != null && gd5Var.m(xu4Var);
    }

    @Override // defpackage.lx7
    public final long n() {
        gd5 gd5Var = this.i0;
        String str = ao9.a;
        return gd5Var.n();
    }

    @Override // defpackage.gd5
    public final void o(long j, boolean z) {
        gd5 gd5Var = this.i0;
        String str = ao9.a;
        gd5Var.o(j, z);
    }

    @Override // defpackage.lx7
    public final void q(long j) {
        gd5 gd5Var = this.i0;
        String str = ao9.a;
        gd5Var.q(j);
    }
}
