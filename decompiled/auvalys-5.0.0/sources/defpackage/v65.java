package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v65 extends kl5 implements h74, m92, eu2 {
    public v63 A0;
    public final e86 B0;
    public final j12 E0;
    public int s0;
    public int u0;
    public float v0;
    public yi8 z0;
    public short t0 = 1200;
    public final b86 w0 = new b86(0);
    public final b86 x0 = new b86(0);
    public final e86 y0 = n62.N(Boolean.FALSE);
    public final e86 C0 = n62.N(new t65());
    public final um D0 = rr5.a(0.0f);

    public v65(int i, int i2, w65 w65Var, float f) {
        this.s0 = i;
        this.u0 = i2;
        this.v0 = f;
        this.B0 = n62.N(w65Var);
        this.E0 = o98.b(new ra4(w65Var, this, (byte) 19));
    }

    @Override // defpackage.h74
    public final int G0(iz4 iz4Var, x75 x75Var, int i) {
        return x75Var.s0(Integer.MAX_VALUE);
    }

    @Override // defpackage.m92
    public final void K0(r74 r74Var) throws Throwable {
        float fH;
        float fFloatValue;
        int iH;
        long j;
        long j2;
        lt0 lt0Var = r74Var.X;
        int iA = d72.a(this.v0, 0.0f);
        b86 b86Var = this.x0;
        um umVar = this.D0;
        b86 b86Var2 = this.w0;
        if (iA > 0) {
            int iOrdinal = r74Var.getLayoutDirection().ordinal();
            if (iOrdinal == 0) {
                fH = ((Number) umVar.e()).floatValue();
            } else if (iOrdinal != 1) {
                k91.d();
                return;
            } else {
                fFloatValue = (-((Number) umVar.e()).floatValue()) + (b86Var2.h() * 2) + r1();
                iH = b86Var.h();
                fH = fFloatValue - iH;
            }
        } else {
            int iOrdinal2 = r74Var.getLayoutDirection().ordinal();
            if (iOrdinal2 == 0) {
                fH = (-((Number) umVar.e()).floatValue()) + b86Var2.h() + r1();
            } else if (iOrdinal2 != 1) {
                k91.d();
                return;
            } else {
                fFloatValue = ((Number) umVar.e()).floatValue() + b86Var2.h();
                iH = b86Var.h();
                fH = fFloatValue - iH;
            }
        }
        boolean z = fH < ((float) b86Var2.h());
        boolean z2 = ((float) b86Var.h()) + fH > ((float) (r1() + b86Var2.h()));
        float fR1 = r1() + b86Var2.h();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (lt0Var.b() & 4294967295L));
        v63 v63Var = this.A0;
        if (v63Var != null) {
            j = 4294967295L;
            r74Var.J((k75.m0(fIntBitsToFloat) & 4294967295L) | (b86Var2.h() << 32), new g94(r74Var, (byte) 17), v63Var);
        } else {
            j = 4294967295L;
        }
        float fH2 = b86Var.h();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lt0Var.b() & j));
        eq eqVar = lt0Var.Y;
        long jF = eqVar.F();
        eqVar.z().i();
        try {
            try {
                ((n85) eqVar.Y).x(0.0f, 0.0f, fH2, fIntBitsToFloat2, 1);
                float f = -fH;
                ((n85) lt0Var.Y.Y).J(f, 0.0f);
                try {
                    v63 v63Var2 = this.A0;
                    if (v63Var2 != null) {
                        if (z) {
                            a52.y(r74Var, v63Var2);
                        }
                        if (z2) {
                            ((n85) lt0Var.Y.Y).J(fR1, 0.0f);
                            try {
                                a52.y(r74Var, v63Var2);
                                ((n85) lt0Var.Y.Y).J(-fR1, -0.0f);
                            } finally {
                            }
                        }
                    } else {
                        if (z) {
                            r74Var.d();
                        }
                        if (z2) {
                            ((n85) lt0Var.Y.Y).J(fR1, 0.0f);
                            try {
                                r74Var.d();
                                ((n85) lt0Var.Y.Y).J(-fR1, -0.0f);
                            } finally {
                            }
                        }
                    }
                    ((n85) lt0Var.Y.Y).J(-f, -0.0f);
                    wl1.t(eqVar, jF);
                } catch (Throwable th) {
                    j2 = jF;
                    try {
                        ((n85) lt0Var.Y.Y).J(-f, -0.0f);
                        throw th;
                    } catch (Throwable th2) {
                        th = th2;
                        wl1.t(eqVar, j2);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                j2 = jF;
            }
        } catch (Throwable th4) {
            th = th4;
            j2 = jF;
        }
    }

    @Override // defpackage.h74
    public final int O0(iz4 iz4Var, x75 x75Var, int i) {
        return 0;
    }

    @Override // defpackage.eu2
    public final void U(ov2 ov2Var) {
        this.y0.setValue(Boolean.valueOf(ov2Var.a()));
    }

    @Override // defpackage.h74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        ud6 ud6VarS = x75Var.S(qi1.a(0, Integer.MAX_VALUE, 0, 0, 13, j));
        int iG = ri1.g(ud6VarS.X, j);
        b86 b86Var = this.x0;
        b86Var.i(iG);
        this.w0.i(ud6VarS.X);
        return e85Var.c0(b86Var.h(), ud6VarS.Y, he2.X, new z0(ud6VarS, (byte) 16));
    }

    @Override // defpackage.kl5
    public final void j1() {
        v63 v63Var = this.A0;
        t63 t63VarY0 = eh9.y0(this);
        if (v63Var != null) {
            t63VarY0.a(v63Var);
        }
        this.A0 = t63VarY0.b();
        s1();
    }

    @Override // defpackage.kl5
    public final void k1() {
        yi8 yi8Var = this.z0;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        this.z0 = null;
        v63 v63Var = this.A0;
        if (v63Var != null) {
            eh9.y0(this).a(v63Var);
            this.A0 = null;
        }
    }

    public final int r1() {
        return ((Number) this.E0.getValue()).intValue();
    }

    public final void s1() {
        yi8 yi8Var = this.z0;
        ek1 ek1Var = null;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        if (this.r0) {
            this.z0 = rr5.Y(f1(), null, null, new d7(yi8Var, this, ek1Var, (byte) 13), 3);
        }
    }

    @Override // defpackage.h74
    public final int u(iz4 iz4Var, x75 x75Var, int i) {
        return x75Var.P(i);
    }

    @Override // defpackage.h74
    public final int x0(iz4 iz4Var, x75 x75Var, int i) {
        return x75Var.j(Integer.MAX_VALUE);
    }
}
