package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h31 implements gd5, fd5 {
    public final gd5 X;
    public fd5 Y;
    public g31[] Z = new g31[0];
    public long h0;
    public long i0;
    public long j0;
    public long k0;
    public k31 l0;

    public h31(gd5 gd5Var, boolean z, long j, long j2, int i) {
        this.X = gd5Var;
        this.h0 = z ? j : -9223372036854775807L;
        this.i0 = -9223372036854775807L;
        this.j0 = j;
        this.k0 = j2;
    }

    @Override // defpackage.fd5
    public final void a(gd5 gd5Var) {
        if (this.l0 != null) {
            return;
        }
        fd5 fd5Var = this.Y;
        fd5Var.getClass();
        fd5Var.a(this);
    }

    @Override // defpackage.gd5
    public final long b(rl2[] rl2VarArr, boolean[] zArr, in7[] in7VarArr, boolean[] zArr2, long j) {
        long j2;
        this.Z = new g31[in7VarArr.length];
        in7[] in7VarArr2 = new in7[in7VarArr.length];
        for (int i = 0; i < in7VarArr.length; i++) {
            g31[] g31VarArr = this.Z;
            g31 g31Var = (g31) in7VarArr[i];
            g31VarArr[i] = g31Var;
            in7VarArr2[i] = g31Var != null ? g31Var.X : null;
        }
        long jB = this.X.b(rl2VarArr, zArr, in7VarArr2, zArr2, j);
        long j3 = this.k0;
        long jMax = Math.max(jB, j);
        if (j3 != Long.MIN_VALUE) {
            jMax = Math.min(jMax, j3);
        }
        if (i()) {
            if (jB >= j) {
                if (jB != 0) {
                    for (rl2 rl2Var : rl2VarArr) {
                        if (rl2Var != null) {
                            jx2 jx2VarH = rl2Var.h();
                            if (!tj5.a(jx2VarH.o, jx2VarH.k)) {
                            }
                        }
                    }
                }
                j2 = -9223372036854775807L;
            }
            j2 = jMax;
            break;
        } else {
            j2 = -9223372036854775807L;
        }
        this.h0 = j2;
        for (int i2 = 0; i2 < in7VarArr.length; i2++) {
            in7 in7Var = in7VarArr2[i2];
            g31[] g31VarArr2 = this.Z;
            if (in7Var == null) {
                g31VarArr2[i2] = null;
            } else {
                g31 g31Var2 = g31VarArr2[i2];
                if (g31Var2 == null || g31Var2.X != in7Var) {
                    g31VarArr2[i2] = new g31(this, in7Var);
                }
            }
            in7VarArr[i2] = g31VarArr2[i2];
        }
        return jMax;
    }

    @Override // defpackage.lx7
    public final long c() {
        long jC = this.X.c();
        if (jC != Long.MIN_VALUE) {
            long j = this.k0;
            if (j == Long.MIN_VALUE || jC < j) {
                return jC;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.gd5
    public final long d(long j, it7 it7Var) {
        long j2 = this.j0;
        if (j == j2) {
            return j2;
        }
        long jI = ao9.i(it7Var.a, 0L, j - j2);
        long j3 = it7Var.b;
        long j4 = this.k0;
        long jI2 = ao9.i(j3, 0L, j4 == Long.MIN_VALUE ? Long.MAX_VALUE : j4 - j);
        if (jI != it7Var.a || jI2 != it7Var.b) {
            it7Var = new it7(jI, jI2);
        }
        return this.X.d(j, it7Var);
    }

    @Override // defpackage.fd5
    public final void e(lx7 lx7Var) {
        fd5 fd5Var = this.Y;
        fd5Var.getClass();
        fd5Var.e(this);
    }

    @Override // defpackage.gd5
    public final void f() throws k31 {
        k31 k31Var = this.l0;
        if (k31Var != null) {
            throw k31Var;
        }
        this.X.f();
    }

    @Override // defpackage.gd5
    public final long g(long j) {
        this.h0 = -9223372036854775807L;
        for (g31 g31Var : this.Z) {
            if (g31Var != null) {
                g31Var.Y = false;
            }
        }
        long jG = this.X.g(j);
        long j2 = this.j0;
        long j3 = this.k0;
        long jMax = Math.max(jG, j2);
        return j3 != Long.MIN_VALUE ? Math.min(jMax, j3) : jMax;
    }

    @Override // defpackage.lx7
    public final boolean h() {
        return this.X.h();
    }

    public final boolean i() {
        return this.h0 != -9223372036854775807L;
    }

    @Override // defpackage.gd5
    public final long j() {
        if (i()) {
            long j = this.h0;
            this.h0 = -9223372036854775807L;
            this.i0 = j;
            long j2 = j();
            return j2 != -9223372036854775807L ? j2 : j;
        }
        long j3 = this.X.j();
        if (j3 != -9223372036854775807L) {
            long j4 = this.j0;
            long j5 = this.k0;
            long jMax = Math.max(j3, j4);
            if (j5 != Long.MIN_VALUE) {
                jMax = Math.min(jMax, j5);
            }
            if (jMax != this.i0) {
                this.i0 = jMax;
                return jMax;
            }
        }
        return -9223372036854775807L;
    }

    @Override // defpackage.gd5
    public final void k(fd5 fd5Var, long j) {
        this.Y = fd5Var;
        this.X.k(this, j);
    }

    @Override // defpackage.gd5
    public final tc9 l() {
        return this.X.l();
    }

    @Override // defpackage.lx7
    public final boolean m(xu4 xu4Var) {
        return this.X.m(xu4Var);
    }

    @Override // defpackage.lx7
    public final long n() {
        long jN = this.X.n();
        if (jN != Long.MIN_VALUE) {
            long j = this.k0;
            if (j == Long.MIN_VALUE || jN < j) {
                return jN;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.gd5
    public final void o(long j, boolean z) {
        this.X.o(j, z);
    }

    @Override // defpackage.lx7
    public final void q(long j) {
        this.X.q(j);
    }
}
