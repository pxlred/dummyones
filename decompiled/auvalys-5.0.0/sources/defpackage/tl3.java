package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tl3 implements tk4 {
    public static final tl3 Y = new tl3(null);
    public static final zb4 Z = new zb4(tl3.class);
    public final Object X;

    public tl3(Object obj) {
        this.X = obj;
    }

    @Override // defpackage.tk4
    public final void a(Runnable runnable, Executor executor) {
        w02.F("Executor was null.", executor);
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            Z.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.X;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.X + "]]";
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.X;
    }
}
