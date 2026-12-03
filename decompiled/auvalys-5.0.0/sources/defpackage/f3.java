package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class f3 implements tk4 {
    public static final boolean h0 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger i0 = Logger.getLogger(f3.class.getName());
    public static final rw j0;
    public static final Object k0;
    public volatile Object X;
    public volatile b3 Y;
    public volatile e3 Z;

    static {
        rw d3Var;
        try {
            d3Var = new c3(AtomicReferenceFieldUpdater.newUpdater(e3.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(e3.class, e3.class, "b"), AtomicReferenceFieldUpdater.newUpdater(f3.class, e3.class, "Z"), AtomicReferenceFieldUpdater.newUpdater(f3.class, b3.class, "Y"), AtomicReferenceFieldUpdater.newUpdater(f3.class, Object.class, "X"));
            th = null;
        } catch (Throwable th) {
            th = th;
            d3Var = new d3();
        }
        j0 = d3Var;
        if (th != null) {
            i0.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        k0 = new Object();
    }

    public static void c(f3 f3Var) {
        e3 e3Var;
        b3 b3Var;
        b3 b3Var2;
        b3 b3Var3;
        do {
            e3Var = f3Var.Z;
        } while (!j0.A(f3Var, e3Var, e3.c));
        while (true) {
            b3Var = null;
            if (e3Var == null) {
                break;
            }
            Thread thread = e3Var.a;
            if (thread != null) {
                e3Var.a = null;
                LockSupport.unpark(thread);
            }
            e3Var = e3Var.b;
        }
        do {
            b3Var2 = f3Var.Y;
        } while (!j0.y(f3Var, b3Var2, b3.d));
        while (true) {
            b3Var3 = b3Var;
            b3Var = b3Var2;
            if (b3Var == null) {
                break;
            }
            b3Var2 = b3Var.c;
            b3Var.c = b3Var3;
        }
        while (b3Var3 != null) {
            b3 b3Var4 = b3Var3.c;
            d(b3Var3.a, b3Var3.b);
            b3Var3 = b3Var4;
        }
    }

    public static void d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            i0.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object e(Object obj) throws ExecutionException {
        if (obj instanceof z2) {
            Throwable th = ((z2) obj).a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof a3) {
            throw new ExecutionException(((a3) obj).a);
        }
        if (obj == k0) {
            return null;
        }
        return obj;
    }

    public static Object f(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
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
        return obj;
    }

    @Override // defpackage.tk4
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        b3 b3Var = this.Y;
        b3 b3Var2 = b3.d;
        if (b3Var != b3Var2) {
            b3 b3Var3 = new b3(runnable, executor);
            do {
                b3Var3.c = b3Var;
                if (j0.y(this, b3Var, b3Var3)) {
                    return;
                } else {
                    b3Var = this.Y;
                }
            } while (b3Var != b3Var2);
        }
        d(runnable, executor);
    }

    public final void b(StringBuilder sb) {
        try {
            Object objF = f(this);
            sb.append("SUCCESS, result=[");
            sb.append(objF == this ? "this future" : String.valueOf(objF));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.X;
        if (obj != null) {
            return false;
        }
        if (!j0.z(this, obj, h0 ? new z2(new CancellationException("Future.cancel() was called."), z) : z ? z2.b : z2.c)) {
            return false;
        }
        c(this);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String g() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        e3 e3Var = e3.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.X;
        if (obj != null) {
            return e(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            e3 e3Var2 = this.Z;
            if (e3Var2 != e3Var) {
                e3 e3Var3 = new e3();
                do {
                    rw rwVar = j0;
                    rwVar.W(e3Var3, e3Var2);
                    if (rwVar.A(this, e3Var2, e3Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                h(e3Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.X;
                            if (obj2 != null) {
                                return e(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        h(e3Var3);
                    } else {
                        e3Var2 = this.Z;
                    }
                } while (e3Var2 != e3Var);
            }
            return e(this.X);
        }
        while (nanos > 0) {
            Object obj3 = this.X;
            if (obj3 != null) {
                return e(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbM = um2.m(j, "Waited ", " ");
        sbM.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbM.toString();
        if (nanos + 1000 < 0) {
            String strConcat = string3.concat(" (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strConcat2 = strConcat + jConvert + " " + lowerCase;
                if (z) {
                    strConcat2 = strConcat2.concat(",");
                }
                strConcat = strConcat2.concat(" ");
            }
            if (z) {
                strConcat = fo0.p(nanos2, strConcat, " nanoseconds ");
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(u06.n(string3, " for ", string));
    }

    public final void h(e3 e3Var) {
        e3Var.a = null;
        while (true) {
            e3 e3Var2 = this.Z;
            if (e3Var2 == e3.c) {
                return;
            }
            e3 e3Var3 = null;
            while (e3Var2 != null) {
                e3 e3Var4 = e3Var2.b;
                if (e3Var2.a != null) {
                    e3Var3 = e3Var2;
                } else if (e3Var3 != null) {
                    e3Var3.b = e3Var4;
                    if (e3Var3.a == null) {
                        break;
                    }
                } else if (!j0.A(this, e3Var2, e3Var4)) {
                    break;
                }
                e3Var2 = e3Var4;
            }
            return;
        }
    }

    public boolean i(Throwable th) {
        th.getClass();
        if (!j0.z(this, null, new a3(th))) {
            return false;
        }
        c(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.X instanceof z2;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.X != null;
    }

    public final String toString() {
        String strG;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.X instanceof z2) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            b(sb);
        } else {
            try {
                strG = g();
            } catch (RuntimeException e) {
                strG = "Exception thrown from implementation: " + e.getClass();
            }
            if (strG != null && !strG.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strG);
                sb.append("]");
            } else if (isDone()) {
                b(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        e3 e3Var = e3.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.X;
            if (obj2 != null) {
                return e(obj2);
            }
            e3 e3Var2 = this.Z;
            if (e3Var2 != e3Var) {
                e3 e3Var3 = new e3();
                do {
                    rw rwVar = j0;
                    rwVar.W(e3Var3, e3Var2);
                    if (rwVar.A(this, e3Var2, e3Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.X;
                            } else {
                                h(e3Var3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return e(obj);
                    }
                    e3Var2 = this.Z;
                } while (e3Var2 != e3Var);
            }
            return e(this.X);
        }
        throw new InterruptedException();
    }
}
