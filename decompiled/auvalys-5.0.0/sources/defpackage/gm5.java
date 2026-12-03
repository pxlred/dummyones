package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gm5 extends dm5 implements ScheduledExecutorService {
    public final ScheduledExecutorService Y;

    public gm5(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.Y = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        lg9 lg9Var = new lg9(Executors.callable(runnable, null));
        return new em5(lg9Var, this.Y.schedule(lg9Var, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        fm5 fm5Var = new fm5(runnable);
        return new em5(fm5Var, this.Y.scheduleAtFixedRate(fm5Var, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        fm5 fm5Var = new fm5(runnable);
        return new em5(fm5Var, this.Y.scheduleWithFixedDelay(fm5Var, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        lg9 lg9Var = new lg9(callable);
        return new em5(lg9Var, this.Y.schedule(lg9Var, j, timeUnit));
    }
}
