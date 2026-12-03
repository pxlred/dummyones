package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ar9 {
    public static final long h;
    public final boolean a;
    public final ExecutorService b;
    public final Future c;
    public final yq9 d;
    public final Object e = new Object();
    public final ArrayDeque f = new ArrayDeque();
    public boolean g;

    static {
        h = ao9.G() ? 5000L : 500L;
    }

    public ar9(ExecutorService executorService, boolean z, yq9 yq9Var) {
        this.b = executorService;
        this.c = executorService.submit(new xq9());
        this.a = z;
        this.d = yq9Var;
    }

    public final void a() throws InterruptedException {
        synchronized (this.e) {
            this.g = true;
            this.f.clear();
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.b.submit(new ho5(this, false, (zq9) new lv0(this, countDownLatch, (byte) 6)));
        countDownLatch.await();
    }

    public final void b(Exception exc) {
        synchronized (this.e) {
            try {
                if (this.g) {
                    return;
                }
                this.g = true;
                this.d.a(vq9.a(-9223372036854775807L, exc));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(zq9 zq9Var) throws ExecutionException, InterruptedException, TimeoutException {
        if (d()) {
            try {
                zq9Var.run();
                return;
            } catch (Exception e) {
                b(e);
                return;
            }
        }
        try {
            this.b.submit(new vl5((Object) this, (Object) zq9Var, (byte) 21)).get(h, TimeUnit.MILLISECONDS);
        } catch (RuntimeException | ExecutionException | TimeoutException e2) {
            b(e2);
        }
    }

    public final boolean d() throws InterruptedException {
        try {
            return Thread.currentThread() == ((Thread) this.c.get(h, TimeUnit.MILLISECONDS));
        } catch (InterruptedException e) {
            throw e;
        } catch (Exception e2) {
            b(e2);
            return false;
        }
    }

    public final void e(zq9 zq9Var) {
        w02.L(!d());
        synchronized (this.e) {
            this.g = true;
            this.f.clear();
        }
        this.b.submit(new ho5(this, false, zq9Var));
        if (this.a) {
            this.b.shutdown();
            if (this.b.awaitTermination(h, TimeUnit.MILLISECONDS)) {
                return;
            }
            this.d.a(new vq9("Release timed out. OpenGL resources may not be cleaned up properly."));
        }
    }

    public final void f(zq9 zq9Var, boolean z) {
        synchronized (this.e) {
            if (this.g && z) {
                return;
            }
            try {
                this.b.submit(new ho5(this, z, zq9Var));
                e = null;
            } catch (RejectedExecutionException e) {
                e = e;
            }
            if (e != null) {
                b(e);
            }
        }
    }

    public final void g(zq9 zq9Var) {
        synchronized (this.e) {
            try {
                if (this.g) {
                    return;
                }
                this.f.add(zq9Var);
                f(new wq9(), true);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h() {
        try {
            w02.L(d());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            b(e);
        }
    }
}
