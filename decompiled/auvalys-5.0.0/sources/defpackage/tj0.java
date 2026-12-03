package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tj0 implements tk4 {
    public final WeakReference X;
    public final sj0 Y = new sj0(this);

    public tj0(qj0 qj0Var) {
        this.X = new WeakReference(qj0Var);
    }

    @Override // defpackage.tk4
    public final void a(Runnable runnable, Executor executor) {
        this.Y.a(runnable, executor);
    }

    public final boolean b(Throwable th) {
        return this.Y.i(th);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        qj0 qj0Var = (qj0) this.X.get();
        boolean zCancel = this.Y.cancel(z);
        if (zCancel && qj0Var != null) {
            qj0Var.a = null;
            qj0Var.b = null;
            qj0Var.c.j(null);
        }
        return zCancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.Y.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.Y.X instanceof z2;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.Y.isDone();
    }

    public final String toString() {
        return this.Y.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.Y.get(j, timeUnit);
    }
}
