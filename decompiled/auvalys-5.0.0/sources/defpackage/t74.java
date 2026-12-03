package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t74 {
    public final p74 a;
    public boolean b;
    public boolean c;
    public boolean e;
    public boolean f;
    public boolean g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public int l;
    public boolean m;
    public boolean n;
    public int o;
    public oz4 q;
    public l74 d = l74.i0;
    public final a85 p = new a85(this);

    public t74(p74 p74Var) {
        this.a = p74Var;
    }

    public final yv5 a() {
        return (yv5) this.a.J0.e;
    }

    public final void b() {
        l74 l74Var = this.a.K0.d;
        l74 l74Var2 = l74.Z;
        l74 l74Var3 = l74.h0;
        if (l74Var == l74Var2 || l74Var == l74Var3) {
            if (this.p.F0) {
                g(true);
            } else {
                f(true);
            }
        }
        if (l74Var == l74Var3) {
            oz4 oz4Var = this.q;
            if (oz4Var == null || !oz4Var.z0) {
                h(true);
            } else {
                i(true);
            }
        }
    }

    public final void c(long j) {
        oz4 oz4Var = this.q;
        if (oz4Var != null) {
            t74 t74Var = oz4Var.j0;
            t74Var.d = l74.Y;
            p74 p74Var = t74Var.a;
            t74Var.e = false;
            oz4Var.D0 = j;
            s46 snapshotObserver = ((rg) s74.a(p74Var)).getSnapshotObserver();
            mz4 mz4Var = oz4Var.E0;
            snapshotObserver.a.c(p74Var, snapshotObserver.b, mz4Var);
            t74Var.f = true;
            t74Var.g = true;
            boolean zM0 = y12.m0(p74Var);
            a85 a85Var = t74Var.p;
            if (zM0) {
                a85Var.A0 = true;
                a85Var.B0 = true;
            } else {
                a85Var.z0 = true;
            }
            t74Var.d = l74.i0;
        }
    }

    public final void d(int i) {
        int i2 = this.l;
        this.l = i;
        if ((i2 == 0) != (i == 0)) {
            p74 p74VarU = this.a.u();
            t74 t74Var = p74VarU != null ? p74VarU.K0 : null;
            if (t74Var != null) {
                int i3 = t74Var.l;
                if (i == 0) {
                    t74Var.d(i3 - 1);
                } else {
                    t74Var.d(i3 + 1);
                }
            }
        }
    }

    public final void e(int i) {
        int i2 = this.o;
        this.o = i;
        if ((i2 == 0) != (i == 0)) {
            p74 p74VarU = this.a.u();
            t74 t74Var = p74VarU != null ? p74VarU.K0 : null;
            if (t74Var != null) {
                int i3 = t74Var.o;
                if (i == 0) {
                    t74Var.e(i3 - 1);
                } else {
                    t74Var.e(i3 + 1);
                }
            }
        }
    }

    public final void f(boolean z) {
        if (this.k != z) {
            this.k = z;
            if (z && !this.j) {
                d(this.l + 1);
            } else {
                if (z || this.j) {
                    return;
                }
                d(this.l - 1);
            }
        }
    }

    public final void g(boolean z) {
        if (this.j != z) {
            this.j = z;
            if (z && !this.k) {
                d(this.l + 1);
            } else {
                if (z || this.k) {
                    return;
                }
                d(this.l - 1);
            }
        }
    }

    public final void h(boolean z) {
        if (this.n != z) {
            this.n = z;
            if (z && !this.m) {
                e(this.o + 1);
            } else {
                if (z || this.m) {
                    return;
                }
                e(this.o - 1);
            }
        }
    }

    public final void i(boolean z) {
        if (this.m != z) {
            this.m = z;
            if (z && !this.n) {
                e(this.o + 1);
            } else {
                if (z || this.n) {
                    return;
                }
                e(this.o - 1);
            }
        }
    }

    public final void j() {
        a85 a85Var = this.p;
        t74 t74Var = a85Var.j0;
        Object obj = a85Var.w0;
        p74 p74Var = this.a;
        if ((obj != null || t74Var.a().Z() != null) && a85Var.v0) {
            a85Var.v0 = false;
            a85Var.w0 = t74Var.a().Z();
            p74 p74VarU = p74Var.u();
            if (p74VarU != null) {
                p74.W(p74VarU, false, 7);
            }
        }
        oz4 oz4Var = this.q;
        if (oz4Var != null) {
            t74 t74Var2 = oz4Var.j0;
            if (oz4Var.C0 == null) {
                kz4 kz4VarY1 = t74Var2.a().y1();
                kz4VarY1.getClass();
                if (kz4VarY1.y0.Z() == null) {
                    return;
                }
            }
            if (oz4Var.B0) {
                oz4Var.B0 = false;
                kz4 kz4VarY12 = t74Var2.a().y1();
                kz4VarY12.getClass();
                oz4Var.C0 = kz4VarY12.y0.Z();
                if (y12.m0(p74Var)) {
                    p74 p74VarU2 = p74Var.u();
                    if (p74VarU2 != null) {
                        p74.W(p74VarU2, false, 7);
                        return;
                    }
                    return;
                }
                p74 p74VarU3 = p74Var.u();
                if (p74VarU3 != null) {
                    p74.U(p74VarU3, false, 7);
                }
            }
        }
    }
}
