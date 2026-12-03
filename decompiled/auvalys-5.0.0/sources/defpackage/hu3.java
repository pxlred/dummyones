package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hu3 implements z63 {
    public long X;
    public float Y;
    public float Z;
    public float h0;
    public float i0;
    public float j0;
    public float[] k0;

    @Override // defpackage.z63
    public final void B0(p08 p08Var) {
        p08Var.getClass();
    }

    @Override // defpackage.r02
    public final float a() {
        return this.Y;
    }

    @Override // defpackage.z63
    public final long b() {
        return this.X;
    }

    public final void d(n85 n85Var, r02 r02Var, h13 h13Var) {
        r02Var.getClass();
        h13Var.getClass();
        eq eqVar = (eq) n85Var.Y;
        this.X = eqVar.F();
        this.Y = r02Var.a();
        this.Z = r02Var.w0();
        h13Var.b(this);
        float f = this.j0;
        float f2 = this.h0;
        float f3 = this.i0;
        if (f == 0.0f) {
            if (f2 == 0.0f || f3 == 0.0f) {
                return;
            }
            n85Var.I(1.0f / f2, 1.0f / f3, 0L);
            return;
        }
        float[] fArrA = this.k0;
        if (fArrA == null) {
            fArrA = l75.a();
            this.k0 = fArrA;
        }
        if (fArrA.length < 16) {
            return;
        }
        double d = f * 0.017453292519943295d;
        float fSin = (float) Math.sin(d);
        float fCos = (float) Math.cos(d);
        float f4 = fCos * f2;
        float f5 = fSin * f3;
        float f6 = (-fSin) * f2;
        float f7 = fCos * f3;
        float f8 = (f4 * f7) - (f5 * f6);
        if (f8 == 0.0f) {
            return;
        }
        float f9 = 1.0f / f8;
        fArrA[0] = f7 * f9;
        fArrA[1] = (-f5) * f9;
        fArrA[4] = (-f6) * f9;
        fArrA[5] = f4 * f9;
        eqVar.z().k(fArrA);
    }

    @Override // defpackage.z63
    public final void e(float f) {
        this.j0 = f;
    }

    @Override // defpackage.z63
    public final void i(float f) {
        this.i0 = f;
    }

    @Override // defpackage.z63
    public final void q(float f) {
        this.h0 = f;
    }

    @Override // defpackage.r02
    public final float w0() {
        return this.Z;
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

    @Override // defpackage.z63
    public final void N0(long j) {
    }

    @Override // defpackage.z63
    public final void W(int i) {
    }

    @Override // defpackage.z63
    public final void c(float f) {
    }

    @Override // defpackage.z63
    public final void f(float f) {
    }

    @Override // defpackage.z63
    public final void g(le7 le7Var) {
    }

    @Override // defpackage.z63
    public final void h(int i) {
    }

    @Override // defpackage.z63
    public final void m(float f) {
    }

    @Override // defpackage.z63
    public final void o(long j) {
    }

    @Override // defpackage.z63
    public final void r(boolean z) {
    }

    @Override // defpackage.z63
    public final void s(float f) {
    }

    @Override // defpackage.z63
    public final void t(long j) {
    }

    @Override // defpackage.z63
    public final void v(float f) {
    }
}
