package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nu5 extends kl5 implements of9, gu5 {
    public gu5 s0;
    public ju5 t0;
    public nu5 u0;
    public final String v0;

    public nu5(gu5 gu5Var, ju5 ju5Var) {
        this.s0 = gu5Var;
        this.t0 = ju5Var == null ? new ju5() : ju5Var;
        this.v0 = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    @Override // defpackage.of9
    public final Object E() {
        return this.v0;
    }

    @Override // defpackage.gu5
    public final long U0(long j, long j2, int i) {
        long jU0 = this.s0.U0(j, j2, i);
        nu5 nu5VarS1 = this.r0 ? s1() : null;
        return dy5.f(jU0, nu5VarS1 != null ? nu5VarS1.U0(dy5.f(j, jU0), dy5.e(j2, jU0), i) : 0L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
    
        if (r9 == r5) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.gu5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object X(long j, ek1 ek1Var) {
        mu5 mu5Var;
        long j2;
        long j3;
        if (ek1Var instanceof mu5) {
            mu5Var = (mu5) ek1Var;
            int i = mu5Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                mu5Var.k0 = i - Integer.MIN_VALUE;
            } else {
                mu5Var = new mu5(this, (fk1) ek1Var);
            }
        }
        Object objX = mu5Var.i0;
        int i2 = mu5Var.k0;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objX);
            nu5 nu5VarS1 = this.r0 ? s1() : null;
            if (nu5VarS1 == null) {
                j2 = 0;
                gu5 gu5Var = this.s0;
                long jD = gp9.d(j, j2);
                mu5Var.h0 = j2;
                mu5Var.k0 = 2;
                objX = gu5Var.X(jD, mu5Var);
                if (objX != jm1Var) {
                    j3 = j2;
                    return new gp9(gp9.e(j3, ((gp9) objX).a));
                }
                return jm1Var;
            }
            mu5Var.h0 = j;
            mu5Var.k0 = 1;
            objX = nu5VarS1.X(j, mu5Var);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j3 = mu5Var.h0;
                x32.R(objX);
                return new gp9(gp9.e(j3, ((gp9) objX).a));
            }
            j = mu5Var.h0;
            x32.R(objX);
        }
        j2 = ((gp9) objX).a;
        gu5 gu5Var2 = this.s0;
        long jD2 = gp9.d(j, j2);
        mu5Var.h0 = j2;
        mu5Var.k0 = 2;
        objX = gu5Var2.X(jD2, mu5Var);
        if (objX != jm1Var) {
        }
        return jm1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @Override // defpackage.gu5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object Y0(long j, long j2, ek1 ek1Var) {
        lu5 lu5Var;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        if (ek1Var instanceof lu5) {
            lu5Var = (lu5) ek1Var;
            int i = lu5Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                lu5Var.l0 = i - Integer.MIN_VALUE;
            } else {
                lu5Var = new lu5(this, (fk1) ek1Var);
            }
        }
        lu5 lu5Var2 = lu5Var;
        Object objY0 = lu5Var2.j0;
        int i2 = lu5Var2.l0;
        nu5 nu5VarS1 = null;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objY0);
            gu5 gu5Var = this.s0;
            lu5Var2.h0 = j;
            lu5Var2.i0 = j2;
            lu5Var2.l0 = 1;
            objY0 = gu5Var.Y0(j, j2, lu5Var2);
            if (objY0 != jm1Var) {
                j3 = j;
                j4 = j2;
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j7 = lu5Var2.h0;
            x32.R(objY0);
            j6 = ((gp9) objY0).a;
            j5 = j7;
            return new gp9(gp9.e(j5, j6));
        }
        j4 = lu5Var2.i0;
        j3 = lu5Var2.h0;
        x32.R(objY0);
        j5 = ((gp9) objY0).a;
        boolean z = this.r0;
        if (!z) {
            nu5VarS1 = this.u0;
        } else if (z) {
            nu5VarS1 = s1();
        }
        if (nu5VarS1 == null) {
            j6 = 0;
            return new gp9(gp9.e(j5, j6));
        }
        long jE = gp9.e(j3, j5);
        long jD = gp9.d(j4, j5);
        lu5Var2.h0 = j5;
        lu5Var2.l0 = 2;
        objY0 = nu5VarS1.Y0(jE, jD, lu5Var2);
        if (objY0 != jm1Var) {
            j7 = j5;
            j6 = ((gp9) objY0).a;
            j5 = j7;
            return new gp9(gp9.e(j5, j6));
        }
        return jm1Var;
    }

    @Override // defpackage.gu5
    public final long e0(int i, long j) {
        nu5 nu5VarS1 = this.r0 ? s1() : null;
        long jE0 = nu5VarS1 != null ? nu5VarS1.e0(i, j) : 0L;
        return dy5.f(jE0, this.s0.e0(i, dy5.e(j, jE0)));
    }

    @Override // defpackage.kl5
    public final void j1() {
        ju5 ju5Var = this.t0;
        ju5Var.a = this;
        ju5Var.b = null;
        this.u0 = null;
        ju5Var.c = new il1(this, (byte) 28);
        ju5Var.d = f1();
    }

    @Override // defpackage.kl5
    public final void k1() {
        ou5 ou5Var = pu5.a;
        ad7 ad7Var = new ad7();
        zl8.i(this, new eg(ad7Var, (byte) 4));
        nu5 nu5Var = (nu5) ((of9) ad7Var.X);
        this.u0 = nu5Var;
        ju5 ju5Var = this.t0;
        ju5Var.b = nu5Var;
        if (ju5Var.a == this) {
            ju5Var.a = null;
            ju5Var.d = null;
            ju5Var.c = pu5.a;
        }
    }

    public final im1 r1() {
        nu5 nu5VarS1 = s1();
        im1 im1VarR1 = nu5VarS1 != null ? nu5VarS1.r1() : null;
        return (im1VarR1 == null || !r55.X(im1VarR1)) ? this.t0.d : im1VarR1;
    }

    public final nu5 s1() {
        go0 go0Var;
        of9 of9Var = null;
        if (!this.r0) {
            return null;
        }
        if (!this.X.r0) {
            gq3.b("visitAncestors called on an unattached node");
        }
        kl5 kl5Var = this.X.i0;
        p74 p74VarA0 = eh9.A0(this);
        loop0: while (true) {
            if (p74VarA0 == null) {
                break;
            }
            if ((((kl5) p74VarA0.J0.g).h0 & 262144) != 0) {
                while (kl5Var != null) {
                    if ((kl5Var.Z & 262144) != 0) {
                        kl5 kl5VarT0 = kl5Var;
                        dr5 dr5Var = null;
                        while (kl5VarT0 != null) {
                            if (kl5VarT0 instanceof of9) {
                                of9 of9Var2 = (of9) kl5VarT0;
                                if (tt3.o0(this.v0, of9Var2.E()) && nu5.class == of9Var2.getClass()) {
                                    of9Var = of9Var2;
                                    break loop0;
                                }
                            }
                            if ((kl5VarT0.Z & 262144) != 0 && (kl5VarT0 instanceof c02)) {
                                int i = 0;
                                for (kl5 kl5Var2 = ((c02) kl5VarT0).t0; kl5Var2 != null; kl5Var2 = kl5Var2.j0) {
                                    if ((kl5Var2.Z & 262144) != 0) {
                                        i++;
                                        if (i == 1) {
                                            kl5VarT0 = kl5Var2;
                                        } else {
                                            if (dr5Var == null) {
                                                dr5Var = new dr5(new kl5[16]);
                                            }
                                            if (kl5VarT0 != null) {
                                                dr5Var.b(kl5VarT0);
                                                kl5VarT0 = null;
                                            }
                                            dr5Var.b(kl5Var2);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            kl5VarT0 = eh9.t0(dr5Var);
                        }
                    }
                    kl5Var = kl5Var.i0;
                }
            }
            p74VarA0 = p74VarA0.u();
            kl5Var = (p74VarA0 == null || (go0Var = p74VarA0.J0) == null) ? null : (wx8) go0Var.f;
        }
        return (nu5) of9Var;
    }
}
