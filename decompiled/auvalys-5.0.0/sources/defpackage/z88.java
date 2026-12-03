package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class z88 {
    public d98 a;
    public long b;
    public boolean c;
    public int d;

    public z88(long j, d98 d98Var) {
        int iA;
        int iNumberOfTrailingZeros;
        this.a = d98Var;
        this.b = j;
        fs7 fs7Var = g98.a;
        if (j != 0) {
            d98 d98VarD = d();
            long j2 = d98VarD.Z;
            long[] jArr = d98VarD.h0;
            if (jArr != null) {
                j = jArr[0];
            } else {
                long j3 = d98VarD.Y;
                if (j3 != 0) {
                    iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j3);
                } else {
                    long j4 = d98VarD.X;
                    if (j4 != 0) {
                        j2 += 64;
                        iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j4);
                    }
                }
                j = iNumberOfTrailingZeros + j2;
            }
            synchronized (g98.c) {
                iA = g98.f.a(j);
            }
        } else {
            iA = -1;
        }
        this.d = iA;
    }

    public static void q(z88 z88Var) {
        g98.b.N(z88Var);
    }

    public final void a() {
        synchronized (g98.c) {
            b();
            p();
        }
    }

    public void b() {
        g98.d = g98.d.b(g());
    }

    public abstract void c();

    public d98 d() {
        return this.a;
    }

    public abstract h13 e();

    public boolean f() {
        return false;
    }

    public long g() {
        return this.b;
    }

    public int h() {
        return 0;
    }

    public h13 i() {
        return null;
    }

    public final z88 j() {
        z44 z44Var = g98.b;
        z88 z88Var = (z88) z44Var.s();
        z44Var.N(this);
        return z88Var;
    }

    public void k() {
        sd0.u0();
        throw null;
    }

    public void l() {
        sd0.u0();
        throw null;
    }

    public void n(yj8 yj8Var) {
        fs7 fs7Var = g98.a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    public final void o() {
        int i = this.d;
        if (i >= 0) {
            g98.t(i);
            this.d = -1;
        }
    }

    public void p() {
        o();
    }

    public void r(d98 d98Var) {
        this.a = d98Var;
    }

    public void s(long j) {
        this.b = j;
    }

    public void t(int i) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract z88 u(h13 h13Var);

    public void m() {
    }
}
