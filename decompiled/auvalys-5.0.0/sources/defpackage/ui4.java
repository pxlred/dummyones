package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ui4 extends bm1 implements zz1 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater l0 = AtomicIntegerFieldUpdater.newUpdater(ui4.class, "runningWorkers$volatile");
    public static final /* synthetic */ long m0 = vt.a.objectFieldOffset(ui4.class.getDeclaredField("runningWorkers$volatile"));
    public final /* synthetic */ zz1 Z;
    public final bm1 h0;
    public final int i0;
    public final ax4 j0;
    public final Object k0;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public ui4(bm1 bm1Var, int i) {
        zz1 zz1Var = bm1Var instanceof zz1 ? (zz1) bm1Var : null;
        this.Z = zz1Var == null ? yv1.a : zz1Var;
        this.h0 = bm1Var;
        this.i0 = i;
        this.j0 = new ax4();
        this.k0 = new Object();
    }

    @Override // defpackage.bm1
    public final void C0(zl1 zl1Var, Runnable runnable) {
        Runnable runnableG0;
        this.j0.a(runnable);
        if (vt.a.getIntVolatile(this, m0) >= this.i0 || !H0() || (runnableG0 = G0()) == null) {
            return;
        }
        try {
            k75.o0(this.h0, this, new m23(this, runnableG0, false, (byte) 4));
        } catch (Throwable th) {
            l0.decrementAndGet(this);
            throw th;
        }
    }

    @Override // defpackage.bm1
    public final void D0(zl1 zl1Var, Runnable runnable) {
        Runnable runnableG0;
        this.j0.a(runnable);
        if (vt.a.getIntVolatile(this, m0) >= this.i0 || !H0() || (runnableG0 = G0()) == null) {
            return;
        }
        try {
            this.h0.D0(this, new m23(this, runnableG0, false, (byte) 4));
        } catch (Throwable th) {
            l0.decrementAndGet(this);
            throw th;
        }
    }

    @Override // defpackage.bm1
    public final bm1 F0(int i) {
        w02.G(i);
        return i >= this.i0 ? this : super.F0(i);
    }

    public final Runnable G0() {
        while (true) {
            Runnable runnable = (Runnable) this.j0.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.k0) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = l0;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.j0.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    @Override // defpackage.zz1
    public final m42 H(long j, Runnable runnable, zl1 zl1Var) {
        return this.Z.H(j, runnable, zl1Var);
    }

    public final boolean H0() {
        synchronized (this.k0) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = l0;
            if (vt.a.getIntVolatile(this, m0) >= this.i0) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // defpackage.zz1
    public final void b0(long j, dt0 dt0Var) {
        this.Z.b0(j, dt0Var);
    }

    @Override // defpackage.bm1
    public final String toString() {
        return this.h0 + ".limitedParallelism(" + this.i0 + ')';
    }
}
