package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ck2 extends ha0 {
    public jx2 A0;
    public jx2 B0;
    public final uy0 C0;
    public final zw D0;
    public final ut1 E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public long w0;
    public en7 x0;
    public y61 y0;
    public boolean z0;

    public ck2(int i, uy0 uy0Var, zw zwVar) {
        super(i);
        this.C0 = uy0Var;
        this.D0 = zwVar;
        this.E0 = new ut1(0);
    }

    @Override // defpackage.ha0
    public final int D(jx2 jx2Var) {
        return ha0.c(tj5.f(jx2Var.o) == this.Y ? 4 : 0, 0, 0, 0);
    }

    public final boolean G() {
        if (this.x0 != null) {
            return true;
        }
        jx2 jx2VarM = this.B0;
        if (jx2VarM == null) {
            if (this.y0 == null || jl8.f(this.A0.o) != 1) {
                jx2VarM = M(this.A0);
                this.B0 = jx2VarM;
            } else {
                jx2 jx2VarD = this.y0.d();
                if (jx2VarD == null) {
                    return false;
                }
                jx2VarM = M(jx2VarD);
                this.B0 = jx2VarM;
            }
        }
        en7 en7VarD = this.D0.d(jx2VarM);
        if (en7VarD == null) {
            return false;
        }
        this.x0 = en7VarD;
        return true;
    }

    public abstract boolean H();

    public abstract void I(jx2 jx2Var);

    public final boolean N(ut1 ut1Var) {
        yq3 yq3Var = this.Z;
        yq3Var.O();
        int iY = y(yq3Var, ut1Var, 0);
        if (iY == -5) {
            qi0.p("Format changes are not supported.");
            return false;
        }
        if (iY != -4) {
            return false;
        }
        ut1Var.h();
        if (ut1Var.c(4)) {
            return true;
        }
        this.C0.G(this.Y, ut1Var.k0);
        return true;
    }

    public final boolean O() {
        jx2 jx2Var = this.A0;
        if (jx2Var == null || this.G0) {
            if (jx2Var == null) {
                yq3 yq3Var = this.Z;
                yq3Var.O();
                ut1 ut1Var = this.E0;
                int iY = y(yq3Var, ut1Var, 2);
                if (iY != -4 || !ut1Var.c(4)) {
                    if (iY == -5) {
                    }
                    return false;
                }
                jx2[] jx2VarArr = this.n0;
                jx2VarArr.getClass();
                yq3Var.Z = jx2VarArr[0];
                jx2 jx2Var2 = (jx2) yq3Var.Z;
                jx2Var2.getClass();
                jx2 jx2VarL = L(jx2Var2);
                this.A0 = jx2VarL;
                K(jx2VarL);
                jx2 jx2Var3 = this.A0;
                if (jx2Var3 != null) {
                    this.G0 = this.D0.h(3, jx2Var3) && !Q(this.A0);
                }
                return false;
            }
            if (this.G0) {
                if (jl8.f(this.A0.o) != 2 || G()) {
                    I(this.A0);
                    this.G0 = false;
                }
                return false;
            }
        }
        return true;
    }

    public boolean P(ut1 ut1Var) {
        if (ut1Var.c(4)) {
            return false;
        }
        long j = ut1Var.k0 - this.w0;
        ut1Var.k0 = j;
        if (this.y0 == null || j >= 0) {
            return false;
        }
        ut1Var.d();
        return true;
    }

    public boolean Q(jx2 jx2Var) {
        return false;
    }

    @Override // defpackage.ha0
    public final z85 h() {
        return this.C0;
    }

    @Override // defpackage.ha0
    public final boolean k() {
        return this.z0;
    }

    @Override // defpackage.ha0
    public final boolean m() {
        return true;
    }

    @Override // defpackage.ha0
    public final void p(boolean z, boolean z2) {
        this.C0.G(this.Y, 0L);
    }

    @Override // defpackage.ha0
    public final void t() {
        y61 y61Var = this.y0;
        if (y61Var != null) {
            y61Var.a();
        }
    }

    @Override // defpackage.ha0
    public final void u() {
        this.F0 = true;
    }

    @Override // defpackage.ha0
    public final void v() {
        this.F0 = false;
    }

    @Override // defpackage.ha0
    public final void w(jx2[] jx2VarArr, long j, long j2, tf5 tf5Var) {
        this.w0 = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080 A[Catch: gm2 -> 0x0021, TRY_LEAVE, TryCatch #0 {gm2 -> 0x0021, blocks: (B:3:0x0001, B:5:0x0005, B:7:0x0009, B:10:0x0011, B:12:0x0016, B:14:0x001c, B:18:0x0025, B:28:0x0049, B:21:0x0031, B:24:0x0038, B:27:0x0040, B:31:0x004d, B:33:0x0053, B:36:0x005d, B:38:0x0061, B:41:0x0068, B:44:0x0070, B:45:0x0072, B:48:0x0080), top: B:55:0x0001 }] */
    @Override // defpackage.ha0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(long j, long j2) {
        boolean z;
        boolean zH;
        boolean z2;
        try {
            if (this.F0 && !this.z0 && O()) {
                if (this.y0 != null) {
                    do {
                        zH = G() ? H() : false;
                        y61 y61Var = this.y0;
                        ut1 ut1Var = this.E0;
                        if (y61Var.g(ut1Var) && N(ut1Var)) {
                            if (!P(ut1Var)) {
                                J(ut1Var);
                                this.y0.j(ut1Var);
                            }
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } while (zH | z2);
                    return;
                }
                if (G()) {
                    do {
                        ut1 ut1VarA = this.x0.a();
                        if (ut1VarA == null) {
                            z = false;
                        } else if (this.H0) {
                            boolean zC = ut1VarA.c(4);
                            if (this.x0.f()) {
                                z = false;
                            } else {
                                this.H0 = false;
                                this.z0 = zC;
                                z = !zC;
                            }
                        } else if (!N(ut1VarA)) {
                            z = false;
                        } else if (P(ut1VarA)) {
                            z = true;
                        } else {
                            this.H0 = true;
                            boolean zC2 = ut1VarA.c(4);
                            if (this.x0.f()) {
                            }
                        }
                    } while (z);
                }
            }
        } catch (gm2 e) {
            this.F0 = false;
            this.D0.b(e);
        }
    }

    public void J(ut1 ut1Var) {
    }

    public void K(jx2 jx2Var) {
    }

    public jx2 L(jx2 jx2Var) {
        return jx2Var;
    }

    public jx2 M(jx2 jx2Var) {
        return jx2Var;
    }
}
