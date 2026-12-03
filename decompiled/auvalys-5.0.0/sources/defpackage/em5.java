package defpackage;

import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class em5 extends w02 implements ScheduledFuture, tk4, Future {
    public final p1 k0;
    public final ScheduledFuture l0;

    public em5(p1 p1Var, ScheduledFuture scheduledFuture) {
        super((byte) 5);
        this.k0 = p1Var;
        this.l0 = scheduledFuture;
    }

    public final boolean J0(boolean z) {
        return this.k0.cancel(z);
    }

    @Override // defpackage.w02
    public final Object O() {
        return this.k0;
    }

    @Override // defpackage.tk4
    public final void a(Runnable runnable, Executor executor) {
        this.k0.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        boolean zJ0 = J0(z);
        if (zJ0) {
            this.l0.cancel(z);
        }
        return zJ0;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.l0.compareTo(delayed);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.k0.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.l0.getDelay(timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.k0.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.k0.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.k0.get(j, timeUnit);
    }
}
