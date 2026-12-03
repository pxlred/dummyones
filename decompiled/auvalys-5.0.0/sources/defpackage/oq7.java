package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oq7 extends c02 implements gg1, sx5 {
    public hf0 A0;
    public boolean B0;
    public i46 C0;
    public vq7 D0;
    public b02 E0;
    public j46 F0;
    public i46 G0;
    public boolean H0;
    public wq7 u0;
    public q26 v0;
    public boolean w0;
    public boolean x0;
    public tr2 y0;
    public aq5 z0;

    @Override // defpackage.sx5
    public final void J0() {
        j46 j46Var = (j46) dt1.M(this, k46.a);
        if (tt3.o0(j46Var, this.F0)) {
            return;
        }
        this.F0 = j46Var;
        this.G0 = null;
        b02 b02Var = this.E0;
        if (b02Var != null) {
            s1(b02Var);
        }
        this.E0 = null;
        u1();
        vq7 vq7Var = this.D0;
        if (vq7Var != null) {
            wq7 wq7Var = this.u0;
            q26 q26Var = this.v0;
            i46 i46Var = this.B0 ? this.G0 : this.C0;
            vq7Var.M1(this.A0, this.y0, this.z0, q26Var, i46Var, wq7Var, this.w0, this.H0);
        }
    }

    @Override // defpackage.kl5
    public final boolean g1() {
        return false;
    }

    @Override // defpackage.kl5
    public final void j1() {
        this.H0 = v1();
        u1();
        if (this.D0 == null) {
            wq7 wq7Var = this.u0;
            i46 i46Var = this.B0 ? this.G0 : this.C0;
            vq7 vq7Var = new vq7(this.A0, this.y0, this.z0, this.v0, i46Var, wq7Var, this.w0, this.H0);
            r1(vq7Var);
            this.D0 = vq7Var;
        }
    }

    @Override // defpackage.kl5
    public final void k1() {
        b02 b02Var = this.E0;
        if (b02Var != null) {
            s1(b02Var);
        }
    }

    @Override // defpackage.b02
    public final void m0() {
        boolean zV1 = v1();
        if (this.H0 != zV1) {
            this.H0 = zV1;
            wq7 wq7Var = this.u0;
            q26 q26Var = this.v0;
            boolean z = this.B0;
            i46 i46Var = z ? this.G0 : this.C0;
            w1(this.A0, this.y0, this.z0, q26Var, i46Var, wq7Var, z, this.w0, this.x0);
        }
    }

    public final void u1() {
        b02 b02Var = this.E0;
        if (b02Var != null) {
            if (((kl5) b02Var).X.r0) {
                return;
            }
            r1(b02Var);
            return;
        }
        if (this.B0) {
            f72.P(this, new vy5(this, (byte) 22));
        }
        i46 i46Var = this.B0 ? this.G0 : this.C0;
        if (i46Var != null) {
            b02 b02VarC = i46Var.c();
            if (((kl5) b02VarC).X.r0) {
                return;
            }
            r1(b02VarC);
            this.E0 = b02VarC;
        }
    }

    public final boolean v1() {
        y64 y64Var = this.r0 ? eh9.A0(this).D0 : y64.X;
        q26 q26Var = this.v0;
        boolean z = this.x0;
        return (y64Var != y64.Y || q26Var == q26.X) ? !z : z;
    }

    public final void w1(hf0 hf0Var, tr2 tr2Var, aq5 aq5Var, q26 q26Var, i46 i46Var, wq7 wq7Var, boolean z, boolean z2, boolean z3) {
        boolean z4;
        this.u0 = wq7Var;
        this.v0 = q26Var;
        boolean z5 = true;
        if (this.B0 != z) {
            this.B0 = z;
            z4 = true;
        } else {
            z4 = false;
        }
        if (tt3.o0(this.C0, i46Var)) {
            z5 = false;
        } else {
            this.C0 = i46Var;
        }
        if (z4 || (z5 && !z)) {
            b02 b02Var = this.E0;
            if (b02Var != null) {
                s1(b02Var);
            }
            this.E0 = null;
            u1();
        }
        this.w0 = z2;
        this.x0 = z3;
        this.y0 = tr2Var;
        this.z0 = aq5Var;
        this.A0 = hf0Var;
        boolean zV1 = v1();
        this.H0 = zV1;
        vq7 vq7Var = this.D0;
        if (vq7Var != null) {
            vq7Var.M1(hf0Var, tr2Var, aq5Var, q26Var, this.B0 ? this.G0 : this.C0, wq7Var, z2, zV1);
        }
    }
}
