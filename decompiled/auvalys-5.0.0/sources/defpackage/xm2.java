package defpackage;

import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xm2 implements zq9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an2 b;

    public /* synthetic */ xm2(an2 an2Var, byte b) {
        this.a = b;
        this.b = an2Var;
    }

    @Override // defpackage.zq9
    public final void run() {
        byte b = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        byte b2 = 0;
        an2 an2Var = this.b;
        switch (b) {
            case 0:
                if (an2Var.v0) {
                    an2Var.y0 = true;
                }
                if (!an2Var.n0.isEmpty() || an2Var.t0 != null) {
                    an2Var.s0 = true;
                    ScheduledFuture scheduledFuture = an2Var.w0;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    an2Var.w0 = null;
                    an2Var.w0 = an2Var.o0.schedule(new zm2(an2Var, b2), an2.C0, timeUnit);
                    break;
                } else {
                    tx1 tx1Var = an2Var.i0;
                    tx1Var.getClass();
                    tx1Var.b();
                    et1.a();
                    ScheduledFuture scheduledFuture2 = an2Var.w0;
                    if (scheduledFuture2 != null) {
                        scheduledFuture2.cancel(false);
                    }
                    an2Var.w0 = null;
                    break;
                }
                break;
            case 1:
                an2Var.y0 = false;
                break;
            case 2:
                try {
                    an2Var.r();
                    break;
                } catch (RuntimeException e) {
                    an2Var.z0 = e;
                    r55.N("ExtTexMgr", "Failed to remove texture frames", e);
                    CountDownLatch countDownLatch = an2Var.x0;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                        return;
                    }
                    return;
                }
            case 3:
                et1.a();
                if (an2Var.v0) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = an2Var.n0;
                    my2 my2Var = an2Var.u0;
                    my2Var.getClass();
                    concurrentLinkedQueue.add(my2Var);
                }
                if (!an2Var.y0) {
                    if (an2Var.s0) {
                        ScheduledFuture scheduledFuture3 = an2Var.w0;
                        if (scheduledFuture3 != null) {
                            scheduledFuture3.cancel(false);
                        }
                        an2Var.w0 = null;
                        an2Var.w0 = an2Var.o0.schedule(new zm2(an2Var, b2), an2.C0, timeUnit);
                    }
                    an2Var.r0++;
                    an2Var.q();
                    break;
                } else {
                    an2Var.l0.updateTexImage();
                    an2Var.n0.poll();
                    if (an2Var.x0 != null && an2Var.n0.isEmpty()) {
                        an2Var.x0.countDown();
                        break;
                    }
                }
                break;
            case 4:
                an2Var.t0 = null;
                if (!an2Var.s0 || !an2Var.n0.isEmpty()) {
                    an2Var.q();
                    break;
                } else {
                    an2Var.s0 = false;
                    tx1 tx1Var2 = an2Var.i0;
                    tx1Var2.getClass();
                    tx1Var2.b();
                    et1.a();
                    ScheduledFuture scheduledFuture4 = an2Var.w0;
                    if (scheduledFuture4 != null) {
                        scheduledFuture4.cancel(false);
                    }
                    an2Var.w0 = null;
                    break;
                }
            default:
                if (an2Var.r0 != an2Var.n0.size()) {
                    int size = an2Var.n0.size();
                    long j = an2.C0;
                    int i = an2Var.r0;
                    Locale locale = Locale.US;
                    r55.p0("ExtTexMgr", "Forcing EOS after missing " + size + " frames for " + j + " ms, with available frame count: " + i);
                    an2Var.s0 = false;
                    an2Var.t0 = null;
                    an2Var.y0 = true;
                    an2Var.r();
                    an2Var.n0.clear();
                    an2Var.o();
                    break;
                }
                break;
        }
    }
}
