package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vh7 implements z63 {
    public int X;
    public float i0;
    public float j0;
    public float k0;
    public float n0;
    public boolean r0;
    public le7 x0;
    public m52 z0;
    public float Y = 1.0f;
    public float Z = 1.0f;
    public float h0 = 1.0f;
    public long l0 = -72057594037927936L;
    public long m0 = -72057594037927936L;
    public float o0 = 8.0f;
    public long p0 = ut8.a(0.5f, 0.5f);
    public p08 q0 = oz.z;
    public int s0 = 0;
    public long t0 = 9205357640488583168L;
    public t64 u0 = t64.a;
    public r02 v0 = w02.g();
    public y64 w0 = y64.X;
    public byte y0 = 3;

    @Override // defpackage.z63
    public final void B0(p08 p08Var) {
        if (tt3.o0(this.q0, p08Var)) {
            return;
        }
        this.X |= 8192;
        this.q0 = p08Var;
    }

    @Override // defpackage.z63
    public final void N0(long j) {
        if (qd9.a(this.p0, j)) {
            return;
        }
        this.X |= 4096;
        this.p0 = j;
    }

    @Override // defpackage.z63
    public final void W(int i) {
        if (this.s0 == i) {
            return;
        }
        this.X |= 32768;
        this.s0 = i;
    }

    @Override // defpackage.r02
    public final float a() {
        return this.v0.a();
    }

    @Override // defpackage.z63
    public final long b() {
        return this.t0;
    }

    @Override // defpackage.z63
    public final void c(float f) {
        if (this.k0 == f) {
            return;
        }
        this.X |= 32;
        this.k0 = f;
    }

    @Override // defpackage.z63
    public final void c1(t64 t64Var) {
        if (tt3.o0(this.u0, t64Var)) {
            return;
        }
        this.X |= 1048576;
        this.u0 = t64Var;
    }

    public final void d() {
        q(1.0f);
        i(1.0f);
        m(1.0f);
        s(0.0f);
        f(0.0f);
        c(0.0f);
        o(-72057594037927936L);
        t(-72057594037927936L);
        e(0.0f);
        v(8.0f);
        N0(ut8.a(0.5f, 0.5f));
        B0(oz.z);
        r(false);
        g(null);
        h(3);
        W(0);
        c1(t64.a);
        this.t0 = 9205357640488583168L;
        this.z0 = null;
        this.X = 0;
    }

    @Override // defpackage.z63
    public final void e(float f) {
        if (this.n0 == f) {
            return;
        }
        this.X |= 1024;
        this.n0 = f;
    }

    @Override // defpackage.z63
    public final void f(float f) {
        if (this.j0 == f) {
            return;
        }
        this.X |= 16;
        this.j0 = f;
    }

    @Override // defpackage.z63
    public final void g(le7 le7Var) {
        if (tt3.o0(this.x0, le7Var)) {
            return;
        }
        this.X |= 131072;
        this.x0 = le7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.z63
    public final void h(int i) {
        if (this.y0 == i) {
            return;
        }
        this.X |= 524288;
        this.y0 = i;
    }

    @Override // defpackage.z63
    public final void i(float f) {
        if (this.Z == f) {
            return;
        }
        this.X |= 2;
        this.Z = f;
    }

    @Override // defpackage.z63
    public final void m(float f) {
        if (this.h0 == f) {
            return;
        }
        this.X |= 4;
        this.h0 = f;
    }

    @Override // defpackage.z63
    public final void o(long j) {
        if (di9.a(this.l0, j)) {
            return;
        }
        this.X |= 64;
        this.l0 = j;
    }

    @Override // defpackage.z63
    public final void q(float f) {
        if (this.Y == f) {
            return;
        }
        this.X |= 1;
        this.Y = f;
    }

    @Override // defpackage.z63
    public final void r(boolean z) {
        if (this.r0 != z) {
            this.X |= 16384;
            this.r0 = z;
        }
    }

    @Override // defpackage.z63
    public final void s(float f) {
        if (this.i0 == f) {
            return;
        }
        this.X |= 8;
        this.i0 = f;
    }

    @Override // defpackage.z63
    public final void t(long j) {
        if (di9.a(this.m0, j)) {
            return;
        }
        this.X |= 128;
        this.m0 = j;
    }

    @Override // defpackage.z63
    public final void v(float f) {
        if (this.o0 == f) {
            return;
        }
        this.X |= 2048;
        this.o0 = f;
    }

    @Override // defpackage.r02
    public final float w0() {
        return this.v0.w0();
    }

    @Override // defpackage.z63
    public final void k() {
    }

    @Override // defpackage.z63
    public final void n() {
    }

    @Override // defpackage.z63
    public final void p() {
    }
}
