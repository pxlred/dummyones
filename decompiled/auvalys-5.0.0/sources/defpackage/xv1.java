package defpackage;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xv1 extends dj2 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final xv1 o0;
    public static final long p0;

    static {
        Long l;
        xv1 xv1Var = new xv1();
        o0 = xv1Var;
        xv1Var.I0(false);
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        p0 = TimeUnit.MILLISECONDS.toNanos(l.longValue());
    }

    @Override // defpackage.zz1
    public final m42 H(long j, Runnable runnable, zl1 zl1Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 >= 4611686018427387903L) {
            return gw5.X;
        }
        long jNanoTime = System.nanoTime();
        aj2 aj2Var = new aj2(j2 + jNanoTime, runnable);
        R0(jNanoTime, aj2Var);
        return aj2Var;
    }

    @Override // defpackage.dj2
    public final void L0(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.L0(runnable);
    }

    @Override // defpackage.dj2
    public final Thread O0() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(o0.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // defpackage.dj2
    public final void Q0(long j, bj2 bj2Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    public final synchronized void S0() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            Unsafe unsafe = vt.a;
            unsafe.putObjectVolatile(this, dj2.m0, (Object) null);
            unsafe.putObjectVolatile(this, dj2.k0, (Object) null);
            notifyAll();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zP0;
        q89.a.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    if (zP0) {
                        return;
                    } else {
                        return;
                    }
                }
                debugStatus = 1;
                notifyAll();
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jJ0 = J0();
                    if (jJ0 == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = p0 + jNanoTime;
                        }
                        long j2 = j - jNanoTime;
                        if (j2 <= 0) {
                            _thread = null;
                            S0();
                            if (P0()) {
                                return;
                            }
                            O0();
                            return;
                        }
                        if (jJ0 > j2) {
                            jJ0 = j2;
                        }
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    if (jJ0 > 0) {
                        int i2 = debugStatus;
                        if (i2 == 2 || i2 == 3) {
                            _thread = null;
                            S0();
                            if (P0()) {
                                return;
                            }
                            O0();
                            return;
                        }
                        LockSupport.parkNanos(this, jJ0);
                    }
                }
            }
        } finally {
            _thread = null;
            S0();
            if (!P0()) {
                O0();
            }
        }
    }

    @Override // defpackage.dj2, defpackage.yi2
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // defpackage.bm1
    public final String toString() {
        return "DefaultExecutor";
    }
}
