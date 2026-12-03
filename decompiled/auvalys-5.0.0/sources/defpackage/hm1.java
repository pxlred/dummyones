package defpackage;

import java.io.Closeable;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hm1 implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater l0 = AtomicLongFieldUpdater.newUpdater(hm1.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater m0 = AtomicLongFieldUpdater.newUpdater(hm1.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater n0 = AtomicIntegerFieldUpdater.newUpdater(hm1.class, "_isTerminated$volatile");
    public static final ln0 o0 = new ln0(6, "NOT_IN_STACK", false);
    public final int X;
    public final int Y;
    public final long Z;
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;
    public final String h0;
    public final e53 i0;
    public final e53 j0;
    public final vf7 k0;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public hm1(int i, int i2, long j, String str) {
        this.X = i;
        this.Y = i2;
        this.Z = j;
        this.h0 = str;
        if (i < 1) {
            qi0.m(u06.l("Core pool size ", i, " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            qi0.m(u06.j(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            qi0.m(u06.l("Max pool size ", i2, " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            qi0.m(fo0.p(j, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.i0 = new e53();
        this.j0 = new e53();
        this.k0 = new vf7((i + 1) * 2);
        this.controlState$volatile = i << 42;
    }

    public static /* synthetic */ void l(hm1 hm1Var, Runnable runnable, int i) {
        hm1Var.j(runnable, false, (i & 4) == 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0087  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() throws InterruptedException {
        int i;
        vy8 vy8VarA;
        if (n0.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            fm1 fm1Var = threadCurrentThread instanceof fm1 ? (fm1) threadCurrentThread : null;
            if (fm1Var == null || fm1Var.l0 != this) {
                fm1Var = null;
            }
            synchronized (this.k0) {
                i = (int) (m0.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object objB = this.k0.b(i2);
                    objB.getClass();
                    fm1 fm1Var2 = (fm1) objB;
                    if (fm1Var2 != fm1Var) {
                        while (fm1Var2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(fm1Var2);
                            fm1Var2.join(10000L);
                        }
                        j1a j1aVar = fm1Var2.X;
                        e53 e53Var = this.j0;
                        j1aVar.getClass();
                        vy8 vy8Var = (vy8) vt.a.getAndSetObject(j1aVar, j1a.f, (Object) null);
                        if (vy8Var != null) {
                            e53Var.a(vy8Var);
                        }
                        while (true) {
                            vy8 vy8VarC = j1aVar.c();
                            if (vy8VarC == null) {
                                break;
                            } else {
                                e53Var.a(vy8VarC);
                            }
                        }
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.j0.b();
            this.i0.b();
            while (true) {
                if (fm1Var == null) {
                    vy8VarA = (vy8) this.i0.d();
                    if (vy8VarA == null && (vy8VarA = (vy8) this.j0.d()) == null) {
                        break;
                    }
                } else {
                    vy8VarA = fm1Var.a(true);
                    if (vy8VarA == null) {
                    }
                }
                try {
                    vy8VarA.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (fm1Var != null) {
                fm1Var.h(gm1.i0);
            }
            l0.set(this, 0L);
            m0.set(this, 0L);
        }
    }

    public final int d() {
        synchronized (this.k0) {
            try {
                if (n0.get(this) == 1) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = m0;
                long j = atomicLongFieldUpdater.get(this);
                int i = (int) (j & 2097151);
                int i2 = i - ((int) ((j & 4398044413952L) >> 21));
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i2 >= this.X) {
                    return 0;
                }
                if (i >= this.Y) {
                    return 0;
                }
                int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i3 <= 0 || this.k0.b(i3) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                fm1 fm1Var = new fm1(this, i3);
                this.k0.c(i3, fm1Var);
                if (i3 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i4 = i2 + 1;
                fm1Var.start();
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        l(this, runnable, 6);
    }

    public final void j(Runnable runnable, boolean z, boolean z2) {
        vy8 wy8Var;
        gm1 gm1Var;
        zy8.f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof vy8) {
            wy8Var = (vy8) runnable;
            wy8Var.X = jNanoTime;
            wy8Var.Y = z;
        } else {
            wy8Var = new wy8(runnable, jNanoTime, z);
        }
        boolean z3 = wy8Var.Y;
        AtomicLongFieldUpdater atomicLongFieldUpdater = m0;
        long jAddAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        fm1 fm1Var = threadCurrentThread instanceof fm1 ? (fm1) threadCurrentThread : null;
        if (fm1Var == null || fm1Var.l0 != this) {
            fm1Var = null;
        }
        if (fm1Var != null && (gm1Var = fm1Var.Z) != gm1.i0 && (wy8Var.Y || gm1Var != gm1.Y)) {
            fm1Var.k0 = true;
            j1a j1aVar = fm1Var.X;
            if (z2) {
                wy8Var = j1aVar.a(wy8Var);
            } else {
                j1aVar.getClass();
                vy8 vy8Var = (vy8) vt.a.getAndSetObject(j1aVar, j1a.f, wy8Var);
                wy8Var = vy8Var == null ? null : j1aVar.a(vy8Var);
            }
        }
        if (wy8Var != null) {
            if (!(wy8Var.Y ? this.j0.a(wy8Var) : this.i0.a(wy8Var))) {
                throw new RejectedExecutionException(u06.s(new StringBuilder(), this.h0, " was terminated"));
            }
        }
        if (z3) {
            if (w() || s(jAddAndGet)) {
                return;
            }
            w();
            return;
        }
        if (w() || s(atomicLongFieldUpdater.get(this))) {
            return;
        }
        w();
    }

    public final void p(fm1 fm1Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = l0;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object objC = fm1Var.c();
                    while (true) {
                        if (objC == o0) {
                            i3 = -1;
                            break;
                        }
                        if (objC == null) {
                            i3 = 0;
                            break;
                        }
                        fm1 fm1Var2 = (fm1) objC;
                        int iB = fm1Var2.b();
                        if (iB != 0) {
                            i3 = iB;
                            break;
                        }
                        objC = fm1Var2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                long j3 = j2 | i3;
                hm1 hm1Var = this;
                if (atomicLongFieldUpdater.compareAndSet(hm1Var, j, j3)) {
                    return;
                } else {
                    this = hm1Var;
                }
            }
        }
    }

    public final boolean s(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.X;
        if (i < i2) {
            int iD = d();
            if (iD == 1 && i2 > 1) {
                d();
            }
            if (iD > 0) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        vf7 vf7Var = this.k0;
        int iA = vf7Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < iA; i6++) {
            fm1 fm1Var = (fm1) vf7Var.b(i6);
            if (fm1Var != null) {
                j1a j1aVar = fm1Var.X;
                j1aVar.getClass();
                Object objectVolatile = vt.a.getObjectVolatile(j1aVar, j1a.f);
                int iB = j1aVar.b();
                if (objectVolatile != null) {
                    iB++;
                }
                int iOrdinal = fm1Var.Z.ordinal();
                if (iOrdinal == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iB);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iOrdinal == 1) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iB);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iOrdinal == 2) {
                    i3++;
                } else if (iOrdinal == 3) {
                    i4++;
                    if (iB > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(iB);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (iOrdinal != 4) {
                        k91.d();
                        return null;
                    }
                    i5++;
                }
            }
        }
        long j = m0.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.h0);
        sb4.append('@');
        sb4.append(dt1.a0(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.X;
        sb4.append(i7);
        sb4.append(", max = ");
        u06.v(this.Y, i, "}, Worker States {CPU = ", ", blocking = ", sb4);
        u06.v(i2, i3, ", parked = ", ", dormant = ", sb4);
        u06.v(i4, i5, ", terminated = ", "}, running workers queues = ", sb4);
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.i0.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.j0.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i7 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }

    public final boolean w() {
        hm1 hm1Var;
        ln0 ln0Var;
        int iB;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = l0;
            long j = atomicLongFieldUpdater.get(this);
            fm1 fm1Var = (fm1) this.k0.b((int) (2097151 & j));
            if (fm1Var == null) {
                fm1Var = null;
                hm1Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object objC = fm1Var.c();
                while (true) {
                    ln0Var = o0;
                    if (objC == ln0Var) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    fm1 fm1Var2 = (fm1) objC;
                    iB = fm1Var2.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = fm1Var2.c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (iB >= 0) {
                    hm1 hm1Var2 = this;
                    boolean zCompareAndSet = atomicLongFieldUpdater.compareAndSet(hm1Var2, j, j2 | iB);
                    hm1Var = hm1Var2;
                    if (zCompareAndSet) {
                        fm1Var.g(ln0Var);
                    }
                    this = hm1Var;
                } else {
                    continue;
                }
            }
            if (fm1Var == null) {
                return false;
            }
            if (fm1.m0.compareAndSet(fm1Var, -1, 0)) {
                LockSupport.unpark(fm1Var);
                return true;
            }
            this = hm1Var;
        }
    }
}
