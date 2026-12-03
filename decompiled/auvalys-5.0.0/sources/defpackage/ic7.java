package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ic7 implements ps {
    public final xp5 X = new xp5();
    public final lq5 Y = new lq5();
    public final Object Z;

    public ic7(Object obj) {
        this.Z = obj;
    }

    @Override // defpackage.ps
    public final void a(int i, Object obj) {
        xp5 xp5Var = this.X;
        xp5Var.a(5);
        xp5Var.a(i);
        this.Y.a(obj);
    }

    public final void b(pi9 pi9Var, fe7 fe7Var) {
        Exception exc;
        xp5 xp5Var = this.X;
        int i = xp5Var.b;
        lq5 lq5Var = new lq5();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            lq5 lq5Var2 = this.Y;
            if (i2 >= i) {
                if (i3 != lq5Var2.b) {
                    pf1.a("Applier operation size mismatch");
                }
                lq5Var2.d();
                xp5Var.b = 0;
                pi9Var.l();
                return;
            }
            int i4 = i2 + 1;
            try {
                try {
                    switch (xp5Var.c(i2)) {
                        case 0:
                            pi9Var.i();
                            i2 = i4;
                        case 1:
                            int i5 = i3 + 1;
                            pi9Var.d(lq5Var2.g(i3));
                            i3 = i5;
                            i2 = i4;
                        case 2:
                            int i6 = i2 + 2;
                            i2 += 3;
                            pi9Var.g(xp5Var.c(i4), xp5Var.c(i6));
                        case 3:
                            int i7 = i2 + 2;
                            try {
                                int i8 = i2 + 3;
                                try {
                                    i2 += 4;
                                    pi9Var.f(xp5Var.c(i4), xp5Var.c(i7), xp5Var.c(i8));
                                } catch (Exception e) {
                                    exc = e;
                                    i2 = i8;
                                    break;
                                }
                            } catch (Exception e2) {
                                exc = e2;
                                i2 = i7;
                                break;
                            }
                        case 4:
                            pi9Var.b();
                            i2 = i4;
                        case 5:
                            i2 += 2;
                            int i9 = i3 + 1;
                            pi9Var.a(xp5Var.c(i4), lq5Var2.g(i3));
                            i3 = i9;
                        case 6:
                            i2 += 2;
                            try {
                                xp5Var.c(i4);
                                int i10 = i3 + 1;
                                i3 = i10;
                            } catch (Exception e3) {
                                exc = e3;
                                break;
                            }
                        case 7:
                            int i11 = i3 + 1;
                            Object objG = lq5Var2.g(i3);
                            objG.getClass();
                            eh9.U(2, objG);
                            i3 += 2;
                            pi9Var.n((v13) objG, lq5Var2.g(i11));
                            i2 = i4;
                        case 8:
                            Object obj = pi9Var.Z;
                            if (obj instanceof se1) {
                                se1 se1Var = (se1) obj;
                                if (((dr5) fe7Var.e).j(se1Var)) {
                                    se1Var.b();
                                }
                            }
                            lq5Var.a(obj);
                            pi9Var.e();
                            i2 = i4;
                        default:
                            i2 = i4;
                    }
                } catch (Exception e4) {
                    exc = e4;
                    i2 = i4;
                }
            } catch (Throwable th) {
                pi9Var.l();
                throw th;
            }
            exc = e3;
            throw new ue1(lq5Var2, lq5Var, xp5Var, i2 - 1, exc);
        }
    }

    @Override // defpackage.ps
    public final void d(Object obj) {
        this.X.a(1);
        this.Y.a(obj);
    }

    @Override // defpackage.ps
    public final void e() {
        this.X.a(8);
    }

    @Override // defpackage.ps
    public final void f(int i, int i2, int i3) {
        xp5 xp5Var = this.X;
        xp5Var.a(3);
        xp5Var.a(i);
        xp5Var.a(i2);
        xp5Var.a(i3);
    }

    @Override // defpackage.ps
    public final void g(int i, int i2) {
        xp5 xp5Var = this.X;
        xp5Var.a(2);
        xp5Var.a(i);
        xp5Var.a(i2);
    }

    @Override // defpackage.ps
    public final void i() {
        this.X.a(0);
    }

    @Override // defpackage.ps
    public final void j(int i, Object obj) {
        xp5 xp5Var = this.X;
        xp5Var.a(6);
        xp5Var.a(i);
        this.Y.a(obj);
    }

    @Override // defpackage.ps
    public final Object m() {
        return this.Z;
    }

    @Override // defpackage.ps
    public final void n(v13 v13Var, Object obj) {
        this.X.a(7);
        lq5 lq5Var = this.Y;
        lq5Var.a(v13Var);
        lq5Var.a(obj);
    }
}
