package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class je7 implements im1, ge7 {
    public static final gt0 h0 = new gt0((byte) 0);
    public final zl1 X;
    public final je7 Y = this;
    public volatile zl1 Z;

    public je7(zl1 zl1Var) {
        this.X = zl1Var;
    }

    @Override // defpackage.im1
    public final zl1 H() {
        zl1 zl1VarF0;
        zl1 zl1Var = this.Z;
        if (zl1Var == null || zl1Var == h0) {
            dg1 dg1Var = (dg1) this.X.k0(dg1.Y);
            zl1 ie7Var = dg1Var != null ? new ie7(dg1Var, this) : de2.X;
            synchronized (this.Y) {
                try {
                    zl1 zl1Var2 = this.Z;
                    if (zl1Var2 == null) {
                        zl1 zl1Var3 = this.X;
                        zl1VarF0 = zl1Var3.f0(new v14((t14) zl1Var3.k0(u02.t0))).f0(de2.X).f0(ie7Var);
                    } else if (zl1Var2 == h0) {
                        zl1 zl1Var4 = this.X;
                        v14 v14Var = new v14((t14) zl1Var4.k0(u02.t0));
                        v14Var.h(new ak2());
                        zl1VarF0 = zl1Var4.f0(v14Var).f0(de2.X).f0(ie7Var);
                    } else {
                        zl1VarF0 = zl1Var2;
                    }
                    this.Z = zl1VarF0;
                } catch (Throwable th) {
                    throw th;
                }
            }
            zl1Var = zl1VarF0;
        }
        zl1Var.getClass();
        return zl1Var;
    }

    public final void a() {
        synchronized (this.Y) {
            try {
                zl1 zl1Var = this.Z;
                if (zl1Var == null) {
                    this.Z = h0;
                } else {
                    y12.K(zl1Var, new ak2());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ge7
    public final void b() {
        a();
    }

    @Override // defpackage.ge7
    public final void f() {
        a();
    }

    @Override // defpackage.ge7
    public final void i() {
    }
}
