package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lg9 extends wt2 implements RunnableFuture {
    public volatile kg9 l0;

    public lg9(Callable callable) {
        this.l0 = new kg9(this, callable);
    }

    @Override // defpackage.p1
    public final void c() {
        kg9 kg9Var;
        Object obj = this.X;
        if ((obj instanceof d1) && ((d1) obj).a && (kg9Var = this.l0) != null) {
            td2 td2Var = kg9.h0;
            td2 td2Var2 = kg9.Z;
            Runnable runnable = (Runnable) kg9Var.get();
            if (runnable instanceof Thread) {
                gt3 gt3Var = new gt3(kg9Var);
                gt3Var.a(Thread.currentThread());
                if (kg9Var.compareAndSet(runnable, gt3Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) kg9Var.getAndSet(td2Var2)) == td2Var) {
                            LockSupport.unpark((Thread) runnable);
                        }
                    }
                }
            }
        }
        this.l0 = null;
    }

    @Override // defpackage.p1
    public final String i() {
        kg9 kg9Var = this.l0;
        if (kg9Var == null) {
            return super.i();
        }
        return "task=[" + kg9Var + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        kg9 kg9Var = this.l0;
        if (kg9Var != null) {
            kg9Var.run();
        }
        this.l0 = null;
    }
}
