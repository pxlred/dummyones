package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qp3 implements z82 {
    public final t82 X;
    public lp3 Y;
    public op3 Z;
    public np3 h0;
    public mp3 i0;
    public f72 j0;
    public jp9 k0;
    public long l0 = 0;
    public long m0 = 9205357640488583168L;
    public uy0 n0;

    public qp3(t82 t82Var) {
        this.X = t82Var;
    }

    public static void c(qp3 qp3Var, jp3 jp3Var, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = 0;
        }
        t82 t82Var = qp3Var.X;
        np3 np3Var = qp3Var.h0;
        if (np3Var == null) {
            np3Var = new np3();
            np3Var.f = null;
            np3Var.g = Long.MAX_VALUE;
            np3Var.h = false;
            qp3Var.h0 = np3Var;
        }
        np3Var.f = jp3Var;
        np3Var.g = j;
        uy0 uy0Var = qp3Var.n0;
        q26 q26Var = t82Var.u0;
        if (uy0Var == null) {
            qp3Var.n0 = new uy0(q26Var, 2);
        } else {
            uy0Var.Y = q26Var;
            uy0Var.X = j2;
        }
        np3Var.h = false;
        qp3Var.j0 = np3Var;
    }

    public final void a() {
        lp3 lp3Var = this.Y;
        kp3 kp3Var = kp3.Z;
        if (lp3Var == null) {
            lp3Var = new lp3();
            lp3Var.f = kp3Var;
            lp3Var.g = false;
            lp3Var.h = false;
            this.Y = lp3Var;
        }
        lp3Var.f = kp3Var;
        lp3Var.g = false;
        lp3Var.h = false;
        this.j0 = lp3Var;
    }

    public final void b(jp3 jp3Var, long j, uy0 uy0Var) {
        mp3 mp3Var = this.i0;
        if (mp3Var == null) {
            mp3Var = new mp3();
            mp3Var.f = null;
            mp3Var.g = Long.MAX_VALUE;
            this.i0 = mp3Var;
        }
        mp3Var.f = jp3Var;
        mp3Var.g = j;
        uy0Var.X = 0L;
        this.j0 = mp3Var;
    }

    public final jp9 d() {
        jp9 jp9Var = this.k0;
        if (jp9Var != null) {
            return jp9Var;
        }
        qi0.n("Velocity Tracker not initialized.");
        return null;
    }

    public final void e(jp3 jp3Var, ip3 ip3Var, long j) {
        t82 t82Var = this.X;
        long jR = w02.T(eh9.z0(t82Var)).R(0L);
        if (!dy5.c(this.m0, 9205357640488583168L) && !dy5.c(jR, this.m0)) {
            this.l0 = dy5.f(this.l0, dy5.e(jR, this.m0));
        }
        this.m0 = jR;
        q26 q26Var = t82Var.u0;
        q26Var.getClass();
        a92 a92Var = b92.a;
        if (Math.abs(Float.intBitsToFloat((int) (q26Var == q26.X ? 4294967295L & j : j >> 32))) > 2.0f) {
            jp9 jp9VarD = d();
            q26 q26Var2 = t82Var.u0;
            jp9VarD.a(jp3Var.b, dy5.f(n72.Q(jp3Var, q26Var2, ip3Var), this.l0));
            t82Var.z1(new v72(j, true));
        }
    }

    public final void f(jp3 jp3Var, jp3 jp3Var2, ip3 ip3Var, long j) {
        if (this.k0 == null) {
            this.k0 = new jp9();
        }
        this.l0 = 0L;
        jp9 jp9VarD = d();
        t82 t82Var = this.X;
        q26 q26Var = t82Var.u0;
        long j2 = this.l0;
        jp9VarD.a(jp3Var.b, dy5.f(n72.Q(jp3Var, q26Var, ip3Var), j2));
        long jE = dy5.e(n72.Q(jp3Var2, t82Var.u0, ip3Var), j);
        if (((Boolean) t82Var.v0.b(new ao6(1))).booleanValue()) {
            this.m0 = w02.T(eh9.z0(t82Var)).R(0L);
            t82Var.z1(new w72(jE));
        }
    }

    @Override // defpackage.v33
    public final String i0() {
        f72 f72Var = this.j0;
        return f72Var instanceof lp3 ? ((lp3) f72Var).h ? "waiting" : "idle" : ((f72Var instanceof np3) || (f72Var instanceof mp3)) ? "waiting" : f72Var instanceof op3 ? "recognized" : "idle";
    }

    @Override // defpackage.z82
    public final q26 s0() {
        return this.X.u0;
    }
}
