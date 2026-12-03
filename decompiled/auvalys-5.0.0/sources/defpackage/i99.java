package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i99 implements gd5, fd5 {
    public final gd5 X;
    public final long Y;
    public fd5 Z;

    public i99(gd5 gd5Var, long j) {
        this.X = gd5Var;
        this.Y = j;
    }

    @Override // defpackage.fd5
    public final void a(gd5 gd5Var) {
        fd5 fd5Var = this.Z;
        fd5Var.getClass();
        fd5Var.a(this);
    }

    @Override // defpackage.gd5
    public final long b(rl2[] rl2VarArr, boolean[] zArr, in7[] in7VarArr, boolean[] zArr2, long j) {
        in7[] in7VarArr2 = new in7[in7VarArr.length];
        int i = 0;
        while (true) {
            in7 in7Var = null;
            if (i >= in7VarArr.length) {
                break;
            }
            h99 h99Var = (h99) in7VarArr[i];
            if (h99Var != null) {
                in7Var = h99Var.X;
            }
            in7VarArr2[i] = in7Var;
            i++;
        }
        gd5 gd5Var = this.X;
        long j2 = this.Y;
        long jB = gd5Var.b(rl2VarArr, zArr, in7VarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < in7VarArr.length; i2++) {
            in7 in7Var2 = in7VarArr2[i2];
            if (in7Var2 == null) {
                in7VarArr[i2] = null;
            } else {
                in7 in7Var3 = in7VarArr[i2];
                if (in7Var3 == null || ((h99) in7Var3).X != in7Var2) {
                    in7VarArr[i2] = new h99(in7Var2, j2);
                }
            }
        }
        return jB + j2;
    }

    @Override // defpackage.lx7
    public final long c() {
        long jC = this.X.c();
        if (jC == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jC + this.Y;
    }

    @Override // defpackage.gd5
    public final long d(long j, it7 it7Var) {
        long j2 = this.Y;
        return this.X.d(j - j2, it7Var) + j2;
    }

    @Override // defpackage.fd5
    public final void e(lx7 lx7Var) {
        fd5 fd5Var = this.Z;
        fd5Var.getClass();
        fd5Var.e(this);
    }

    @Override // defpackage.gd5
    public final void f() {
        this.X.f();
    }

    @Override // defpackage.gd5
    public final long g(long j) {
        long j2 = this.Y;
        return this.X.g(j - j2) + j2;
    }

    @Override // defpackage.lx7
    public final boolean h() {
        return this.X.h();
    }

    @Override // defpackage.gd5
    public final long j() {
        long j = this.X.j();
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j + this.Y;
    }

    @Override // defpackage.gd5
    public final void k(fd5 fd5Var, long j) {
        this.Z = fd5Var;
        this.X.k(this, j - this.Y);
    }

    @Override // defpackage.gd5
    public final tc9 l() {
        return this.X.l();
    }

    @Override // defpackage.lx7
    public final boolean m(xu4 xu4Var) {
        wu4 wu4Var = new wu4();
        long j = xu4Var.a;
        wu4Var.b = xu4Var.b;
        wu4Var.c = xu4Var.c;
        wu4Var.a = j - this.Y;
        return this.X.m(new xu4(wu4Var));
    }

    @Override // defpackage.lx7
    public final long n() {
        long jN = this.X.n();
        if (jN == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jN + this.Y;
    }

    @Override // defpackage.gd5
    public final void o(long j, boolean z) {
        this.X.o(j - this.Y, z);
    }

    @Override // defpackage.lx7
    public final void q(long j) {
        this.X.q(j - this.Y);
    }
}
