package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ij3 extends dj3 {
    public final Object A0 = new Object();
    public nk3 B0;
    public hj3 C0;
    public final Executor z0;

    public ij3(Executor executor) {
        this.z0 = executor;
    }

    @Override // defpackage.dj3
    public final nk3 a(rk3 rk3Var) {
        return rk3Var.c();
    }

    @Override // defpackage.dj3
    public final void c() {
        synchronized (this.A0) {
            try {
                nk3 nk3Var = this.B0;
                if (nk3Var != null) {
                    nk3Var.close();
                    this.B0 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.dj3
    public final void e(nk3 nk3Var) {
        synchronized (this.A0) {
            try {
                if (!this.y0) {
                    nk3Var.close();
                    return;
                }
                if (this.C0 != null) {
                    if (nk3Var.Y().g() <= this.C0.Y.Y().g()) {
                        nk3Var.close();
                    } else {
                        nk3 nk3Var2 = this.B0;
                        if (nk3Var2 != null) {
                            nk3Var2.close();
                        }
                        this.B0 = nk3Var;
                    }
                    return;
                }
                hj3 hj3Var = new hj3(nk3Var, this);
                this.C0 = hj3Var;
                tk4 tk4VarB = b(hj3Var);
                or1 or1Var = new or1((Object) hj3Var, (byte) 19);
                tk4VarB.a(new n23(tk4VarB, or1Var, (byte) 0), a32.a());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
