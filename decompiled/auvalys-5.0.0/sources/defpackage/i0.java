package defpackage;

import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i0 extends wt2 implements Runnable {
    public tk4 l0;
    public Class m0;
    public Object n0;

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
        this.n0 = null;
    }

    @Override // defpackage.p1
    public final String i() {
        String str;
        tk4 tk4Var = this.l0;
        Class cls = this.m0;
        Object obj = this.n0;
        String strI = super.i();
        if (tk4Var != null) {
            str = "inputFuture=[" + tk4Var + "], ";
        } else {
            str = "";
        }
        if (cls == null || obj == null) {
            if (strI != null) {
                return str.concat(strI);
            }
            return null;
        }
        return str + "exceptionType=[" + cls + "], fallback=[" + obj + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        tk4 tk4Var = this.l0;
        Class cls = this.m0;
        Object obj = this.n0;
        if (((obj == null) || ((tk4Var == null) | (cls == null))) || (this.X instanceof d1)) {
            return;
        }
        this.l0 = null;
        try {
            th = tk4Var instanceof p1 ? ((p1) tk4Var).n() : null;
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                cause = new NullPointerException("Future type " + tk4Var.getClass() + " threw " + e.getClass() + " without a cause");
            }
            th = cause;
        } catch (Throwable th) {
            th = th;
        }
        Object objU = th == null ? w22.u(tk4Var) : null;
        if (th == null) {
            k(objU);
            return;
        }
        if (!cls.isInstance(th)) {
            m(tk4Var);
            return;
        }
        try {
            Object objApply = ((r13) obj).apply(th);
            this.m0 = null;
            this.n0 = null;
            k(objApply);
        } catch (Throwable th2) {
            try {
                if (th2 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                l(th2);
            } finally {
                this.m0 = null;
                this.n0 = null;
            }
        }
    }
}
