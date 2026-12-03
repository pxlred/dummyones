package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ne2 extends fn7 implements z53 {
    public static final ByteBuffer o = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
    public final jx2 e;
    public final long f;
    public final AtomicLong g;
    public final ConcurrentLinkedQueue h;
    public final ConcurrentLinkedQueue i;
    public volatile boolean j;
    public long k;
    public boolean l;
    public long m;
    public ut1 n;

    public ne2(jx2 jx2Var, td9 td9Var, xr5 xr5Var, w30 w30Var, long j) {
        super(jx2Var, xr5Var);
        this.e = jx2Var;
        this.f = j;
        this.g = new AtomicLong();
        this.h = new ConcurrentLinkedQueue();
        this.i = new ConcurrentLinkedQueue();
        w30Var.l(td9Var);
    }

    @Override // defpackage.en7
    public final ut1 a() {
        if (this.n == null) {
            ut1 ut1Var = (ut1) this.h.poll();
            this.n = ut1Var;
            if (!this.l) {
                if (ut1Var == null) {
                    ut1 ut1Var2 = new ut1(2);
                    this.n = ut1Var2;
                    ut1Var2.i0 = o;
                } else {
                    long j = this.m;
                    ut1Var.i0.getClass();
                    this.m = j - r0.capacity();
                }
            }
        }
        return this.n;
    }

    @Override // defpackage.zz5
    public final void b(vc2 vc2Var, long j, jx2 jx2Var, boolean z) {
        AtomicLong atomicLong = this.g;
        this.k = atomicLong.get();
        atomicLong.addAndGet(j);
    }

    @Override // defpackage.en7
    public final boolean f() {
        ut1 ut1Var = this.n;
        ut1Var.getClass();
        this.n = null;
        if (ut1Var.c(4)) {
            this.j = true;
        } else {
            ut1Var.k0 = this.k + this.f + ut1Var.k0;
            this.i.add(ut1Var);
        }
        if (!this.l) {
            int size = this.i.size() + this.h.size();
            long j = this.m;
            ut1Var.i0.getClass();
            long jCapacity = j + r0.capacity();
            this.m = jCapacity;
            this.l = size >= 10 && (size >= 200 || jCapacity >= 2097152);
        }
        return true;
    }

    @Override // defpackage.fn7
    public final ut1 j() {
        return (ut1) this.i.peek();
    }

    @Override // defpackage.fn7
    public final jx2 k() {
        return this.e;
    }

    @Override // defpackage.fn7
    public final boolean l() {
        return this.j && this.i.isEmpty();
    }

    @Override // defpackage.fn7
    public final void o() {
        ut1 ut1Var = (ut1) this.i.remove();
        ut1Var.d();
        ut1Var.k0 = 0L;
        this.h.add(ut1Var);
    }

    @Override // defpackage.fn7
    public final z53 i(vc2 vc2Var, jx2 jx2Var, int i) {
        return this;
    }
}
