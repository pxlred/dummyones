package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kf8 implements gd5, fd5 {
    public final gd5 X;
    public final z44 Y;
    public final long Z;
    public fd5 h0;

    public kf8(gd5 gd5Var, z44 z44Var, long j) {
        this.X = gd5Var;
        this.Y = z44Var;
        this.Z = j;
    }

    @Override // defpackage.fd5
    public final void a(gd5 gd5Var) {
        fd5 fd5Var = this.h0;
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
            jf8 jf8Var = (jf8) in7VarArr[i];
            if (jf8Var != null) {
                in7Var = jf8Var.X;
            }
            in7VarArr2[i] = in7Var;
            i++;
        }
        gd5 gd5Var = this.X;
        z44 z44Var = this.Y;
        long j2 = this.Z;
        long jB = gd5Var.b(rl2VarArr, zArr, in7VarArr2, zArr2, lf8.D(j, z44Var, j2));
        for (int i2 = 0; i2 < in7VarArr.length; i2++) {
            in7 in7Var2 = in7VarArr2[i2];
            if (in7Var2 == null) {
                in7VarArr[i2] = null;
            } else {
                in7 in7Var3 = in7VarArr[i2];
                if (in7Var3 == null || ((jf8) in7Var3).X != in7Var2) {
                    in7VarArr[i2] = new jf8(in7Var2, z44Var, j2);
                }
            }
        }
        return lf8.C(jB, z44Var, j2);
    }

    @Override // defpackage.lx7
    public final long c() {
        return lf8.C(this.X.c(), this.Y, this.Z);
    }

    @Override // defpackage.gd5
    public final long d(long j, it7 it7Var) {
        z44 z44Var = this.Y;
        long j2 = this.Z;
        return lf8.C(this.X.d(lf8.D(j, z44Var, j2), it7Var), z44Var, j2);
    }

    @Override // defpackage.fd5
    public final void e(lx7 lx7Var) {
        fd5 fd5Var = this.h0;
        fd5Var.getClass();
        fd5Var.e(this);
    }

    @Override // defpackage.gd5
    public final void f() {
        this.X.f();
    }

    @Override // defpackage.gd5
    public final long g(long j) {
        z44 z44Var = this.Y;
        long j2 = this.Z;
        return lf8.C(this.X.g(lf8.D(j, z44Var, j2)), z44Var, j2);
    }

    @Override // defpackage.lx7
    public final boolean h() {
        return this.X.h();
    }

    @Override // defpackage.gd5
    public final long j() {
        return lf8.C(this.X.j(), this.Y, this.Z);
    }

    @Override // defpackage.gd5
    public final void k(fd5 fd5Var, long j) {
        this.h0 = fd5Var;
        this.X.k(this, lf8.D(j, this.Y, this.Z));
    }

    @Override // defpackage.gd5
    public final tc9 l() {
        return this.X.l();
    }

    @Override // defpackage.lx7
    public final boolean m(xu4 xu4Var) {
        wu4 wu4Var = new wu4();
        long j = xu4Var.a;
        wu4Var.a = j;
        wu4Var.b = xu4Var.b;
        wu4Var.c = xu4Var.c;
        wu4Var.a = lf8.D(j, this.Y, this.Z);
        return this.X.m(new xu4(wu4Var));
    }

    @Override // defpackage.lx7
    public final long n() {
        return lf8.C(this.X.n(), this.Y, this.Z);
    }

    @Override // defpackage.gd5
    public final void o(long j, boolean z) {
        this.X.o(lf8.D(j, this.Y, this.Z), z);
    }

    @Override // defpackage.lx7
    public final void q(long j) {
        this.X.q(lf8.D(j, this.Y, this.Z));
    }
}
