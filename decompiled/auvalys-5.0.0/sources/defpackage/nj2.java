package defpackage;

import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nj2 extends mj2 implements zz1 {
    public final Executor Z;

    public nj2(Executor executor) {
        Method method;
        this.Z = executor;
        Method method2 = rg1.a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = rg1.a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.bm1
    public final void C0(zl1 zl1Var, Runnable runnable) {
        try {
            this.Z.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            y12.K(zl1Var, cancellationException);
            px1 px1Var = w32.a;
            mw1.Z.C0(zl1Var, runnable);
        }
    }

    @Override // defpackage.zz1
    public final m42 H(long j, Runnable runnable, zl1 zl1Var) {
        Executor executor = this.Z;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                y12.K(zl1Var, cancellationException);
            }
        }
        return scheduledFutureSchedule != null ? new l42(scheduledFutureSchedule) : xv1.o0.H(j, runnable, zl1Var);
    }

    @Override // defpackage.zz1
    public final void b0(long j, dt0 dt0Var) {
        Executor executor = this.Z;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            m23 m23Var = new m23(this, dt0Var, (byte) 6);
            zl1 zl1Var = dt0Var.i0;
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(m23Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                y12.K(zl1Var, cancellationException);
            }
        }
        if (scheduledFutureSchedule != null) {
            dt0Var.t(new ys0(scheduledFutureSchedule, (byte) 0));
        } else {
            xv1.o0.b0(j, dt0Var);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.Z;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof nj2) && ((nj2) obj).Z == this.Z;
    }

    public final int hashCode() {
        return System.identityHashCode(this.Z);
    }

    @Override // defpackage.bm1
    public final String toString() {
        return this.Z.toString();
    }
}
