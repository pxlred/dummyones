package defpackage;

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ed0 extends a1 {
    public final Thread i0;
    public final yi2 j0;

    public ed0(zl1 zl1Var, Thread thread, yi2 yi2Var) {
        super(zl1Var, true);
        this.i0 = thread;
        this.j0 = yi2Var;
    }

    @Override // defpackage.g24
    public final void c(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.i0;
        if (tt3.o0(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
