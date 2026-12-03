package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ha0 implements mi6 {
    public final byte Y;
    public qe7 h0;
    public int i0;
    public wh6 j0;
    public zw8 k0;
    public byte l0;
    public in7 m0;
    public jx2[] n0;
    public long o0;
    public long p0;
    public boolean r0;
    public boolean s0;
    public tf5 u0;
    public ty1 v0;
    public final Object X = new Object();
    public final yq3 Z = new yq3((byte) 24, false);
    public long q0 = Long.MIN_VALUE;
    public la9 t0 = la9.a;

    /* JADX WARN: Multi-variable type inference failed */
    public ha0(int i) {
        this.Y = i;
    }

    public static int c(int i, int i2, int i3, int i4) {
        return i | i2 | i3 | 128 | i4;
    }

    public static boolean l(int i, boolean z) {
        int i2 = i & 7;
        if (i2 != 4) {
            return z && i2 == 3;
        }
        return true;
    }

    public final void A(jx2[] jx2VarArr, in7 in7Var, long j, long j2, tf5 tf5Var) {
        w02.L(!this.r0);
        this.m0 = in7Var;
        this.u0 = tf5Var;
        if (this.q0 == Long.MIN_VALUE) {
            this.q0 = j;
        }
        this.n0 = jx2VarArr;
        this.o0 = j2;
        w(jx2VarArr, j, j2, tf5Var);
    }

    public final void B(long j, boolean z, boolean z2) {
        this.r0 = false;
        this.p0 = j;
        this.q0 = j;
        if (!z2) {
            in7 in7Var = this.m0;
            in7Var.getClass();
            z2 = in7Var.m(j - this.o0) != 0;
        }
        q(j, z, z2);
    }

    public int D(jx2 jx2Var) {
        return "application/x-camera-motion".equals(jx2Var.o) ? c(4, 0, 0, 0) : c(0, 0, 0, 0);
    }

    public int E() {
        return 0;
    }

    public boolean F(long j) {
        return false;
    }

    public final hk2 e(Throwable th, jx2 jx2Var, boolean z, int i) {
        int iD;
        if (jx2Var == null || this.s0) {
            iD = 4;
        } else {
            this.s0 = true;
            try {
                iD = D(jx2Var) & 7;
            } catch (hk2 unused) {
            } finally {
                this.s0 = false;
            }
        }
        return new hk2(1, th, i, i(), this.i0, jx2Var, jx2Var == null ? 4 : iD, this.u0, z);
    }

    public long g(long j, long j2) {
        if (this.l0 == 1) {
            return (m() || k()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    public z85 h() {
        return null;
    }

    public String i() {
        return "CameraMotionRenderer";
    }

    public final boolean j() {
        return this.q0 == Long.MIN_VALUE;
    }

    public boolean k() {
        return j();
    }

    public boolean m() {
        return true;
    }

    public final int y(yq3 yq3Var, ut1 ut1Var, int i) {
        in7 in7Var = this.m0;
        in7Var.getClass();
        int I = in7Var.I(yq3Var, ut1Var, i);
        if (I == -4) {
            if (ut1Var.c(4)) {
                this.q0 = Long.MIN_VALUE;
                return this.r0 ? -4 : -3;
            }
            long j = ut1Var.k0 + this.o0;
            ut1Var.k0 = j;
            this.q0 = Math.max(this.q0, j);
            return I;
        }
        if (I == -5) {
            jx2 jx2Var = (jx2) yq3Var.Z;
            jx2Var.getClass();
            long j2 = jx2Var.t;
            if (j2 != Long.MAX_VALUE) {
                ix2 ix2VarA = jx2Var.a();
                ix2VarA.s = j2 + this.o0;
                yq3Var.Z = new jx2(ix2VarA);
            }
        }
        return I;
    }

    public abstract void z(long j, long j2);

    public void f() {
    }

    public void n() {
    }

    public void r() {
    }

    public void t() {
    }

    public void u() {
    }

    public void v() {
    }

    public void x() {
    }

    public void C(float f, float f2) {
    }

    @Override // defpackage.mi6
    public void a(int i, Object obj) {
    }

    public void p(boolean z, boolean z2) {
    }

    public void q(long j, boolean z, boolean z2) {
    }

    public void w(jx2[] jx2VarArr, long j, long j2, tf5 tf5Var) {
    }
}
