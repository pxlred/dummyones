package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kg9 extends AtomicReference implements Runnable {
    public static final td2 Z;
    public static final td2 h0;
    public final Callable X;
    public final /* synthetic */ lg9 Y;

    static {
        byte b = 2;
        Z = new td2(b);
        h0 = new td2(b);
    }

    public kg9(lg9 lg9Var, Callable callable) {
        this.Y = lg9Var;
        callable.getClass();
        this.X = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        gt3 gt3Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof gt3;
            td2 td2Var = h0;
            if (!z2 && runnable != td2Var) {
                break;
            }
            if (z2) {
                gt3Var = (gt3) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == td2Var || compareAndSet(runnable, td2Var)) {
                z = Thread.interrupted() || z;
                LockSupport.park(gt3Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        Object objCall = null;
        if (compareAndSet(null, threadCurrentThread)) {
            lg9 lg9Var = this.Y;
            boolean zIsDone = lg9Var.isDone();
            td2 td2Var = Z;
            if (!zIsDone) {
                try {
                    objCall = this.X.call();
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(threadCurrentThread, td2Var)) {
                            a(threadCurrentThread);
                        }
                        if (zIsDone) {
                            return;
                        }
                        lg9Var.l(th);
                        return;
                    } finally {
                        if (!compareAndSet(threadCurrentThread, td2Var)) {
                            a(threadCurrentThread);
                        }
                        if (!zIsDone) {
                            lg9Var.k(null);
                        }
                    }
                }
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = (Runnable) get();
        if (runnable == Z) {
            str = "running=[DONE]";
        } else if (runnable instanceof gt3) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
        } else {
            str = "running=[NOT STARTED YET]";
        }
        return str + ", " + this.X.toString();
    }
}
