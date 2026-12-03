package defpackage;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class p1 implements tk4 {
    public static final boolean h0;
    public static final zb4 i0;
    public static final s38 j0;
    public static final Object k0;
    public volatile Object X;
    public volatile g1 Y;
    public volatile o1 Z;

    static {
        boolean z;
        Throwable th;
        s38 j1Var;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        h0 = z;
        i0 = new zb4(p1.class);
        Throwable th2 = null;
        try {
            j1Var = new n1();
            th = null;
        } catch (Error | Exception e) {
            th = e;
            try {
                j1Var = new h1(AtomicReferenceFieldUpdater.newUpdater(o1.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(o1.class, o1.class, "b"), AtomicReferenceFieldUpdater.newUpdater(p1.class, o1.class, "Z"), AtomicReferenceFieldUpdater.newUpdater(p1.class, g1.class, "Y"), AtomicReferenceFieldUpdater.newUpdater(p1.class, Object.class, "X"));
            } catch (Error | Exception e2) {
                th2 = e2;
                j1Var = new j1();
            }
        }
        j0 = j1Var;
        if (th2 != null) {
            zb4 zb4Var = i0;
            Logger loggerA = zb4Var.a();
            Level level = Level.SEVERE;
            loggerA.log(level, "UnsafeAtomicHelper is broken!", th);
            zb4Var.a().log(level, "SafeAtomicHelper is broken!", th2);
        }
        k0 = new Object();
    }

    public static void e(p1 p1Var, boolean z) {
        g1 g1Var = null;
        while (true) {
            for (o1 o1VarF0 = j0.F0(p1Var); o1VarF0 != null; o1VarF0 = o1VarF0.b) {
                Thread thread = o1VarF0.a;
                if (thread != null) {
                    o1VarF0.a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z) {
                z = false;
            }
            p1Var.c();
            g1 g1Var2 = g1Var;
            g1 g1VarE0 = j0.E0(p1Var);
            g1 g1Var3 = g1Var2;
            while (g1VarE0 != null) {
                g1 g1Var4 = g1VarE0.c;
                g1VarE0.c = g1Var3;
                g1Var3 = g1VarE0;
                g1VarE0 = g1Var4;
            }
            while (g1Var3 != null) {
                g1Var = g1Var3.c;
                Runnable runnable = g1Var3.a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof i1) {
                    i1 i1Var = (i1) runnable;
                    p1Var = i1Var.X;
                    if (p1Var.X == i1Var) {
                        if (j0.t0(p1Var, i1Var, h(i1Var.Y))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = g1Var3.b;
                    Objects.requireNonNull(executor);
                    f(runnable, executor);
                }
                g1Var3 = g1Var;
            }
            return;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            i0.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object g(Object obj) throws ExecutionException {
        if (obj instanceof d1) {
            Throwable th = ((d1) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof f1) {
            throw new ExecutionException(((f1) obj).a);
        }
        if (obj == k0) {
            return null;
        }
        return obj;
    }

    public static Object h(tk4 tk4Var) {
        Object obj;
        Throwable thN;
        if (tk4Var instanceof k1) {
            Object d1Var = ((p1) tk4Var).X;
            if (d1Var instanceof d1) {
                d1 d1Var2 = (d1) d1Var;
                if (d1Var2.a) {
                    d1Var = d1Var2.b != null ? new d1(d1Var2.b, false) : d1.d;
                }
            }
            Objects.requireNonNull(d1Var);
            return d1Var;
        }
        if ((tk4Var instanceof p1) && (thN = ((p1) tk4Var).n()) != null) {
            return new f1(thN);
        }
        boolean zIsCancelled = tk4Var.isCancelled();
        boolean z = true;
        if ((!h0) && zIsCancelled) {
            d1 d1Var3 = d1.d;
            Objects.requireNonNull(d1Var3);
            return d1Var3;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    try {
                        obj = tk4Var.get();
                        break;
                    } catch (Error e) {
                        e = e;
                        return new f1(e);
                    }
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (Error | Exception e2) {
                e = e2;
                return new f1(e);
            } catch (CancellationException e3) {
                if (zIsCancelled) {
                    return new d1(e3, false);
                }
                return new f1(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + tk4Var, e3));
            } catch (ExecutionException e4) {
                if (!zIsCancelled) {
                    return new f1(e4.getCause());
                }
                return new d1(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + tk4Var, e4), false);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        if (!zIsCancelled) {
            return obj == null ? k0 : obj;
        }
        return new d1(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + tk4Var), false);
    }

    @Override // defpackage.tk4
    public void a(Runnable runnable, Executor executor) {
        g1 g1Var;
        g1 g1Var2 = g1.d;
        w02.F("Executor was null.", executor);
        if (!isDone() && (g1Var = this.Y) != g1Var2) {
            g1 g1Var3 = new g1(runnable, executor);
            do {
                g1Var3.c = g1Var;
                if (j0.s0(this, g1Var, g1Var3)) {
                    return;
                } else {
                    g1Var = this.Y;
                }
            } while (g1Var != g1Var2);
        }
        f(runnable, executor);
    }

    public final void b(StringBuilder sb) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (ExecutionException e) {
                sb.append("FAILURE, cause=[");
                sb.append(e.getCause());
                sb.append("]");
                return;
            } catch (Exception e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        d(sb, obj);
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        d1 d1Var;
        Object obj = this.X;
        if (!(obj == null) && !(obj instanceof i1)) {
            return false;
        }
        if (h0) {
            d1Var = new d1(new CancellationException("Future.cancel() was called."), z);
        } else {
            d1Var = z ? d1.c : d1.d;
            Objects.requireNonNull(d1Var);
        }
        boolean z2 = false;
        while (true) {
            if (j0.t0(this, obj, d1Var)) {
                e(this, z);
                if (!(obj instanceof i1)) {
                    break;
                }
                tk4 tk4Var = ((i1) obj).Y;
                if (!(tk4Var instanceof k1)) {
                    tk4Var.cancel(z);
                    break;
                }
                this = (p1) tk4Var;
                obj = this.X;
                if (!(obj == null) && !(obj instanceof i1)) {
                    break;
                }
                z2 = true;
            } else {
                obj = this.X;
                if (!(obj instanceof i1)) {
                    return z2;
                }
            }
        }
        return true;
    }

    public final void d(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        boolean z;
        long j2;
        o1 o1Var = o1.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.X;
        if ((obj != null) && (!(obj instanceof i1))) {
            return g(obj);
        }
        long j3 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            o1 o1Var2 = this.Z;
            if (o1Var2 != o1Var) {
                o1 o1Var3 = new o1();
                z = true;
                while (true) {
                    s38 s38Var = j0;
                    s38Var.R0(o1Var3, o1Var2);
                    if (s38Var.u0(this, o1Var2, o1Var3)) {
                        j2 = j3;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                j(o1Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.X;
                            if ((obj2 != null) && (!(obj2 instanceof i1))) {
                                return g(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        j(o1Var3);
                    } else {
                        long j4 = j3;
                        o1Var2 = this.Z;
                        if (o1Var2 == o1Var) {
                            break;
                        }
                        j3 = j4;
                    }
                }
            }
            Object obj3 = this.X;
            Objects.requireNonNull(obj3);
            return g(obj3);
        }
        z = true;
        j2 = 0;
        while (nanos > j2) {
            Object obj4 = this.X;
            if ((obj4 != null ? z : false) && (!(obj4 instanceof i1))) {
                return g(obj4);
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
        if (nanos + 1000 < j2) {
            String strConcat = string3.concat(" (plus ");
            long j5 = -nanos;
            long jConvert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
            long nanos2 = j5 - timeUnit.toNanos(jConvert);
            boolean z2 = (jConvert == j2 || nanos2 > 1000) ? z : false;
            if (jConvert > j2) {
                String strConcat2 = strConcat + jConvert + " " + lowerCase;
                if (z2) {
                    strConcat2 = strConcat2.concat(",");
                }
                strConcat = strConcat2.concat(" ");
            }
            if (z2) {
                strConcat = fo0.p(nanos2, strConcat, " nanoseconds ");
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(u06.n(string3, " for ", string));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String i() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.X instanceof d1;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return (!(r2 instanceof i1)) & (this.X != null);
    }

    public final void j(o1 o1Var) {
        o1Var.a = null;
        while (true) {
            o1 o1Var2 = this.Z;
            if (o1Var2 == o1.c) {
                return;
            }
            o1 o1Var3 = null;
            while (o1Var2 != null) {
                o1 o1Var4 = o1Var2.b;
                if (o1Var2.a != null) {
                    o1Var3 = o1Var2;
                } else if (o1Var3 != null) {
                    o1Var3.b = o1Var4;
                    if (o1Var3.a == null) {
                        break;
                    }
                } else if (!j0.u0(this, o1Var2, o1Var4)) {
                    break;
                }
                o1Var2 = o1Var4;
            }
            return;
        }
    }

    public boolean k(Object obj) {
        if (obj == null) {
            obj = k0;
        }
        if (!j0.t0(this, null, obj)) {
            return false;
        }
        e(this, false);
        return true;
    }

    public boolean l(Throwable th) {
        th.getClass();
        if (!j0.t0(this, null, new f1(th))) {
            return false;
        }
        e(this, false);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m(tk4 tk4Var) {
        f1 f1Var;
        tk4Var.getClass();
        Object obj = this.X;
        if (obj != null) {
            if (obj instanceof d1) {
                tk4Var.cancel(((d1) obj).a);
            }
        } else if (tk4Var.isDone()) {
            if (j0.t0(this, null, h(tk4Var))) {
                e(this, false);
                return true;
            }
        } else {
            i1 i1Var = new i1(this, tk4Var);
            if (j0.t0(this, null, i1Var)) {
                try {
                    tk4Var.a(i1Var, z22.X);
                    return true;
                } catch (Throwable th) {
                    try {
                        f1Var = new f1(th);
                    } catch (Error | Exception unused) {
                        f1Var = f1.b;
                    }
                    j0.t0(this, i1Var, f1Var);
                    return true;
                }
            }
            obj = this.X;
            if (obj instanceof d1) {
            }
        }
        return false;
    }

    public final Throwable n() {
        if (!(this instanceof k1)) {
            return null;
        }
        Object obj = this.X;
        if (obj instanceof f1) {
            return ((f1) obj).a;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String strI;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            b(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.X;
            if (obj instanceof i1) {
                sb.append(", setFuture=[");
                tk4 tk4Var = ((i1) obj).Y;
                try {
                    if (tk4Var == this) {
                        sb.append("this future");
                    } else {
                        sb.append(tk4Var);
                    }
                } catch (Exception e) {
                    e = e;
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                    sb.append("]");
                    if (isDone()) {
                    }
                    sb.append("]");
                    return sb.toString();
                } catch (StackOverflowError e2) {
                    e = e2;
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                    sb.append("]");
                    if (isDone()) {
                    }
                    sb.append("]");
                    return sb.toString();
                }
                sb.append("]");
            } else {
                try {
                    strI = i();
                } catch (Exception | StackOverflowError e3) {
                    strI = "Exception thrown from implementation: " + e3.getClass();
                }
                if (strI != null) {
                    if (strI.isEmpty()) {
                        strI = null;
                    }
                    if (strI != null) {
                        sb.append(", info=[");
                        sb.append(strI);
                        sb.append("]");
                    }
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                b(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void c() {
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        Object obj;
        o1 o1Var = o1.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.X;
            if ((obj2 != null) & (!(obj2 instanceof i1))) {
                return g(obj2);
            }
            o1 o1Var2 = this.Z;
            if (o1Var2 != o1Var) {
                o1 o1Var3 = new o1();
                do {
                    s38 s38Var = j0;
                    s38Var.R0(o1Var3, o1Var2);
                    if (s38Var.u0(this, o1Var2, o1Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.X;
                            } else {
                                j(o1Var3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof i1))));
                        return g(obj);
                    }
                    o1Var2 = this.Z;
                } while (o1Var2 != o1Var);
            }
            Object obj3 = this.X;
            Objects.requireNonNull(obj3);
            return g(obj3);
        }
        throw new InterruptedException();
    }
}
