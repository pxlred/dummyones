package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o3 extends wt2 implements Runnable {
    public tk4 l0;
    public Object m0;

    public static o3 o(tk4 tk4Var, r13 r13Var) {
        o3 o3Var = new o3();
        tk4Var.getClass();
        o3Var.l0 = tk4Var;
        o3Var.m0 = r13Var;
        tk4Var.a(o3Var, z22.X);
        return o3Var;
    }

    @Override // defpackage.p1
    public final void c() {
        tk4 tk4Var = this.l0;
        boolean z = false;
        if ((tk4Var != null) & (this.X instanceof d1)) {
            Object obj = this.X;
            if ((obj instanceof d1) && ((d1) obj).a) {
                z = true;
            }
            tk4Var.cancel(z);
        }
        this.l0 = null;
        this.m0 = null;
    }

    @Override // defpackage.p1
    public final String i() {
        String str;
        tk4 tk4Var = this.l0;
        Object obj = this.m0;
        String strI = super.i();
        if (tk4Var != null) {
            str = "inputFuture=[" + tk4Var + "], ";
        } else {
            str = "";
        }
        if (obj == null) {
            if (strI != null) {
                return str.concat(strI);
            }
            return null;
        }
        return str + "function=[" + obj + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        tk4 tk4Var = this.l0;
        Object obj = this.m0;
        if (((this.X instanceof d1) | (tk4Var == null)) || (obj == null)) {
            return;
        }
        this.l0 = null;
        if (tk4Var.isCancelled()) {
            m(tk4Var);
            return;
        }
        try {
            try {
                Object objApply = ((r13) obj).apply(w22.u(tk4Var));
                this.m0 = null;
                k(objApply);
            } catch (Throwable th) {
                try {
                    if (th instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    l(th);
                } finally {
                    this.m0 = null;
                }
            }
        } catch (Error e) {
            l(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            l(e2.getCause());
        } catch (Exception e3) {
            l(e3);
        }
    }
}
