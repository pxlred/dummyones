package defpackage;

import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nv0 extends l23 implements Runnable {
    public hx Z;
    public final LinkedBlockingQueue h0 = new LinkedBlockingQueue(1);
    public final CountDownLatch i0 = new CountDownLatch(1);
    public tk4 j0;
    public volatile tk4 k0;

    public nv0(hx hxVar, tk4 tk4Var) {
        this.Z = hxVar;
        tk4Var.getClass();
        this.j0 = tk4Var;
    }

    public static Object b(LinkedBlockingQueue linkedBlockingQueue) {
        Object objTake;
        boolean z = false;
        while (true) {
            try {
                objTake = linkedBlockingQueue.take();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return objTake;
    }

    @Override // defpackage.l23, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        boolean z2 = false;
        if (!this.X.cancel(z)) {
            return false;
        }
        while (true) {
            try {
                this.h0.put(Boolean.valueOf(z));
                break;
            } catch (InterruptedException unused) {
                z2 = true;
            } catch (Throwable th) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        tk4 tk4Var = this.j0;
        if (tk4Var != null) {
            tk4Var.cancel(z);
        }
        tk4 tk4Var2 = this.k0;
        if (tk4Var2 != null) {
            tk4Var2.cancel(z);
        }
        return true;
    }

    @Override // defpackage.l23, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (!this.X.isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j = timeUnit2.convert(j, timeUnit);
                timeUnit = timeUnit2;
            }
            tk4 tk4Var = this.j0;
            if (tk4Var != null) {
                long jNanoTime = System.nanoTime();
                tk4Var.get(j, timeUnit);
                j -= Math.max(0L, System.nanoTime() - jNanoTime);
            }
            long jNanoTime2 = System.nanoTime();
            if (!this.i0.await(j, timeUnit)) {
                throw new TimeoutException();
            }
            j -= Math.max(0L, System.nanoTime() - jNanoTime2);
            tk4 tk4Var2 = this.k0;
            if (tk4Var2 != null) {
                tk4Var2.get(j, timeUnit);
            }
        }
        return this.X.get(j, timeUnit);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, l23, nv0] */
    /* JADX WARN: Type inference failed for: r5v1, types: [nv0] */
    /* JADX WARN: Type inference failed for: r5v3, types: [l23] */
    /* JADX WARN: Type inference failed for: r5v6, types: [l23] */
    /* JADX WARN: Type inference failed for: r5v7, types: [l23] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.concurrent.CountDownLatch] */
    @Override // java.lang.Runnable
    public final void run() {
        nv0 nv0Var;
        try {
            try {
                try {
                    try {
                        try {
                            tk4 tk4VarMo73apply = this.Z.mo73apply(r55.T(this.j0));
                            this.k0 = tk4VarMo73apply;
                            if (this.X.isCancelled()) {
                                tk4VarMo73apply.cancel(((Boolean) b(this.h0)).booleanValue());
                                this.k0 = null;
                            } else {
                                tk4VarMo73apply.a(new n23(this, tk4VarMo73apply, false, (byte) 1), a32.a());
                            }
                        } catch (Error e) {
                            qj0 qj0Var = this.Y;
                            nv0Var = this;
                            if (qj0Var != null) {
                                qj0Var.c(e);
                                nv0Var = this;
                            }
                        }
                    } catch (UndeclaredThrowableException e2) {
                        Throwable cause = e2.getCause();
                        qj0 qj0Var2 = this.Y;
                        nv0Var = this;
                        if (qj0Var2 != null) {
                            qj0Var2.c(cause);
                            nv0Var = this;
                        }
                    }
                } finally {
                    this.Z = null;
                    this.j0 = null;
                    this.i0.countDown();
                }
            } catch (CancellationException unused) {
                cancel(false);
            } catch (ExecutionException e3) {
                Throwable cause2 = e3.getCause();
                qj0 qj0Var3 = this.Y;
                if (qj0Var3 != null) {
                    qj0Var3.c(cause2);
                }
            }
        } catch (Exception e4) {
            qj0 qj0Var4 = this.Y;
            nv0Var = this;
            if (qj0Var4 != null) {
                qj0Var4.c(e4);
                nv0Var = this;
            }
        }
    }

    @Override // defpackage.l23, java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        if (!this.X.isDone()) {
            tk4 tk4Var = this.j0;
            if (tk4Var != null) {
                tk4Var.get();
            }
            this.i0.await();
            tk4 tk4Var2 = this.k0;
            if (tk4Var2 != null) {
                tk4Var2.get();
            }
        }
        return this.X.get();
    }
}
