package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fm1 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater m0 = AtomicIntegerFieldUpdater.newUpdater(fm1.class, "workerCtl$volatile");
    public static final /* synthetic */ long n0 = vt.a.objectFieldOffset(fm1.class.getDeclaredField("workerCtl$volatile"));
    public final j1a X;
    public final ad7 Y;
    public gm1 Z;
    public long h0;
    public long i0;
    private volatile int indexInArray;
    public int j0;
    public boolean k0;
    public final /* synthetic */ hm1 l0;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public fm1(hm1 hm1Var, int i) {
        this.l0 = hm1Var;
        setDaemon(true);
        setContextClassLoader(hm1.class.getClassLoader());
        this.X = new j1a();
        this.Y = new ad7();
        this.Z = gm1.h0;
        this.nextParkedWorker = hm1.o0;
        int iNanoTime = (int) System.nanoTime();
        this.j0 = iNanoTime == 0 ? 42 : iNanoTime;
        f(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004b, code lost:
    
        r1 = r4.getIntVolatile(r11, defpackage.j1a.e);
        r2 = r4.getIntVolatile(r11, defpackage.j1a.g);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        if (r1 == r2) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        if (defpackage.vt.a.getIntVolatile(r11, defpackage.j1a.d) != 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
    
        r2 = r2 - 1;
        r4 = r11.d(r2, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006a, code lost:
    
        if (r4 == null) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006c, code lost:
    
        r8 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vy8 a(boolean z) {
        vy8 vy8VarE;
        vy8 vy8VarE2;
        long j;
        Unsafe unsafe;
        gm1 gm1Var = this.Z;
        hm1 hm1Var = this.l0;
        vy8 vy8Var = null;
        j1a j1aVar = this.X;
        gm1 gm1Var2 = gm1.X;
        if (gm1Var != gm1Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = hm1.m0;
            do {
                j = atomicLongFieldUpdater.get(hm1Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    j1aVar.getClass();
                    long j2 = j1a.f;
                    loop1: while (true) {
                        Unsafe unsafe2 = vt.a;
                        vy8 vy8Var2 = (vy8) unsafe2.getObjectVolatile(j1aVar, j2);
                        if (vy8Var2 == null || !vy8Var2.Y) {
                            break;
                        }
                        do {
                            unsafe = vt.a;
                            if (unsafe.compareAndSwapObject(j1aVar, j1a.f, vy8Var2, (Object) null)) {
                                vy8Var = vy8Var2;
                                break loop1;
                            }
                        } while (unsafe.getObjectVolatile(j1aVar, j2) == vy8Var2);
                    }
                    if (vy8Var != null) {
                        return vy8Var;
                    }
                    vy8 vy8Var3 = (vy8) hm1Var.j0.d();
                    return vy8Var3 == null ? i(1) : vy8Var3;
                }
            } while (!hm1.m0.compareAndSet(hm1Var, j, j - 4398046511104L));
            this.Z = gm1Var2;
        }
        if (z) {
            boolean z2 = d(hm1Var.X * 2) == 0;
            if (z2 && (vy8VarE2 = e()) != null) {
                return vy8VarE2;
            }
            j1aVar.getClass();
            vy8 vy8VarC = (vy8) vt.a.getAndSetObject(j1aVar, j1a.f, (Object) null);
            if (vy8VarC == null) {
                vy8VarC = j1aVar.c();
            }
            if (vy8VarC != null) {
                return vy8VarC;
            }
            if (!z2 && (vy8VarE = e()) != null) {
                return vy8VarE;
            }
        } else {
            vy8 vy8VarE3 = e();
            if (vy8VarE3 != null) {
                return vy8VarE3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.j0;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.j0 = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i6 & i5 : (Integer.MAX_VALUE & i5) % i;
    }

    public final vy8 e() {
        int iD = d(2);
        hm1 hm1Var = this.l0;
        e53 e53Var = hm1Var.j0;
        e53 e53Var2 = hm1Var.i0;
        if (iD == 0) {
            vy8 vy8Var = (vy8) e53Var2.d();
            return vy8Var != null ? vy8Var : (vy8) e53Var.d();
        }
        vy8 vy8Var2 = (vy8) e53Var.d();
        return vy8Var2 != null ? vy8Var2 : (vy8) e53Var2.d();
    }

    public final void f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.l0.h0);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(gm1 gm1Var) {
        gm1 gm1Var2 = this.Z;
        boolean z = gm1Var2 == gm1.X;
        if (z) {
            hm1.m0.addAndGet(this.l0, 4398046511104L);
        }
        if (gm1Var2 != gm1Var) {
            this.Z = gm1Var;
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0072, code lost:
    
        r7 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ab, code lost:
    
        r1 = -2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vy8 i(int i) {
        int i2;
        long j;
        vy8 vy8VarC;
        long j2;
        long j3;
        Unsafe unsafe;
        int i3 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = hm1.m0;
        hm1 hm1Var = this.l0;
        int i4 = (int) (atomicLongFieldUpdater.get(hm1Var) & 2097151);
        vy8 vy8Var = null;
        if (i4 < 2) {
            return null;
        }
        int iD = d(i4);
        int i5 = 0;
        long jMin = Long.MAX_VALUE;
        while (i5 < i4) {
            iD++;
            if (iD > i4) {
                iD = 1;
            }
            fm1 fm1Var = (fm1) hm1Var.k0.b(iD);
            if (fm1Var == null || fm1Var == this) {
                i2 = i4;
            } else {
                j1a j1aVar = fm1Var.X;
                j1aVar.getClass();
                if (i3 != 3) {
                    boolean z = i3 == 1;
                    Unsafe unsafe2 = vt.a;
                    j = 0;
                    int intVolatile = unsafe2.getIntVolatile(j1aVar, j1a.e);
                    int intVolatile2 = unsafe2.getIntVolatile(j1aVar, j1a.g);
                    while (true) {
                        if (intVolatile == intVolatile2) {
                            i2 = i4;
                            break;
                        }
                        if (z) {
                            i2 = i4;
                            if (vt.a.getIntVolatile(j1aVar, j1a.d) == 0) {
                                break;
                            }
                        } else {
                            i2 = i4;
                        }
                        int i6 = intVolatile + 1;
                        vy8 vy8VarD = j1aVar.d(intVolatile, z);
                        if (vy8VarD != null) {
                            vy8VarC = vy8VarD;
                            break;
                        }
                        intVolatile = i6;
                        i4 = i2;
                    }
                } else {
                    vy8VarC = j1aVar.c();
                    i2 = i4;
                    j = 0;
                }
                ad7 ad7Var = this.Y;
                if (vy8VarC == null) {
                    j2 = -1;
                    long j4 = j1a.f;
                    while (true) {
                        vy8 vy8Var2 = (vy8) vt.a.getObjectVolatile(j1aVar, j4);
                        if (vy8Var2 == null) {
                            break;
                        }
                        if (((vy8Var2.Y ? 1 : 2) & i) == 0) {
                            break;
                        }
                        zy8.f.getClass();
                        j1a j1aVar2 = j1aVar;
                        long jNanoTime = System.nanoTime() - vy8Var2.X;
                        long j5 = zy8.b;
                        if (jNanoTime < j5) {
                            j3 = j5 - jNanoTime;
                            break;
                        }
                        do {
                            unsafe = vt.a;
                            if (unsafe.compareAndSwapObject(j1aVar2, j1a.f, vy8Var2, (Object) null)) {
                                ad7Var.X = vy8Var2;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(j1aVar2, j4) == vy8Var2);
                        j1aVar = j1aVar2;
                    }
                } else {
                    ad7Var.X = vy8VarC;
                    j3 = -1;
                    j2 = -1;
                }
                if (j3 == j2) {
                    vy8 vy8Var3 = (vy8) ad7Var.X;
                    ad7Var.X = null;
                    return vy8Var3;
                }
                if (j3 > j) {
                    jMin = Math.min(jMin, j3);
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
            vy8Var = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.i0 = jMin;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        gm1 gm1Var;
        loop0: while (true) {
            boolean z = false;
            while (hm1.n0.get(this.l0) != 1) {
                gm1 gm1Var2 = this.Z;
                gm1 gm1Var3 = gm1.i0;
                if (gm1Var2 == gm1Var3) {
                    break loop0;
                }
                vy8 vy8VarA = a(this.k0);
                if (vy8VarA != null) {
                    this.i0 = 0L;
                    hm1 hm1Var = this.l0;
                    this.h0 = 0L;
                    if (this.Z == gm1.Z) {
                        this.Z = gm1.Y;
                    }
                    if (vy8VarA.Y) {
                        if (h(gm1.Y) && !hm1Var.w() && !hm1Var.s(hm1.m0.get(hm1Var))) {
                            hm1Var.w();
                        }
                        try {
                            vy8VarA.run();
                        } catch (Throwable th) {
                            Thread threadCurrentThread = Thread.currentThread();
                            threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                        }
                        hm1.m0.addAndGet(hm1Var, -2097152L);
                        if (this.Z != gm1Var3) {
                            this.Z = gm1.h0;
                        }
                    } else {
                        try {
                            vy8VarA.run();
                        } catch (Throwable th2) {
                            Thread threadCurrentThread2 = Thread.currentThread();
                            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                        }
                    }
                } else {
                    this.k0 = false;
                    if (this.i0 == 0) {
                        Object obj = this.nextParkedWorker;
                        ln0 ln0Var = hm1.o0;
                        if (obj != ln0Var) {
                            int i = -1;
                            vt.a.putIntVolatile(this, n0, -1);
                            while (this.nextParkedWorker != hm1.o0) {
                                Unsafe unsafe = vt.a;
                                long j = n0;
                                if (unsafe.getIntVolatile(this, j) == i) {
                                    hm1 hm1Var2 = this.l0;
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = hm1.n0;
                                    if (atomicIntegerFieldUpdater.get(hm1Var2) == 1) {
                                        break;
                                    }
                                    gm1 gm1Var4 = this.Z;
                                    gm1 gm1Var5 = gm1.i0;
                                    if (gm1Var4 == gm1Var5) {
                                        break;
                                    }
                                    h(gm1.Z);
                                    Thread.interrupted();
                                    if (this.h0 == 0) {
                                        gm1Var = gm1Var5;
                                        this.h0 = System.nanoTime() + this.l0.Z;
                                    } else {
                                        gm1Var = gm1Var5;
                                    }
                                    LockSupport.parkNanos(this.l0.Z);
                                    if (System.nanoTime() - this.h0 >= 0) {
                                        this.h0 = 0L;
                                        hm1 hm1Var3 = this.l0;
                                        synchronized (hm1Var3.k0) {
                                            try {
                                                if (!(atomicIntegerFieldUpdater.get(hm1Var3) == 1)) {
                                                    AtomicLongFieldUpdater atomicLongFieldUpdater = hm1.m0;
                                                    if (((int) (atomicLongFieldUpdater.get(hm1Var3) & 2097151)) > hm1Var3.X && unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                                        int i2 = this.indexInArray;
                                                        f(0);
                                                        hm1Var3.p(this, i2, 0);
                                                        int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(hm1Var3) & 2097151);
                                                        if (andDecrement != i2) {
                                                            Object objB = hm1Var3.k0.b(andDecrement);
                                                            objB.getClass();
                                                            fm1 fm1Var = (fm1) objB;
                                                            hm1Var3.k0.c(i2, fm1Var);
                                                            fm1Var.f(i2);
                                                            hm1Var3.p(fm1Var, andDecrement, i2);
                                                        }
                                                        hm1Var3.k0.c(andDecrement, null);
                                                        this.Z = gm1Var;
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                throw th3;
                                            }
                                        }
                                    }
                                    i = -1;
                                }
                            }
                        } else {
                            hm1 hm1Var4 = this.l0;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = hm1.l0;
                            if (this.nextParkedWorker == ln0Var) {
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(hm1Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = hm1Var4.k0.b((int) (j2 & 2097151));
                                    hm1 hm1Var5 = hm1Var4;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                    if (atomicLongFieldUpdater3.compareAndSet(hm1Var5, j2, ((j2 + 2097152) & (-2097152)) | i3)) {
                                        break;
                                    }
                                    atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                    hm1Var4 = hm1Var5;
                                }
                            }
                        }
                    } else if (z) {
                        h(gm1.Z);
                        Thread.interrupted();
                        LockSupport.parkNanos(this.i0);
                        this.i0 = 0L;
                    } else {
                        z = true;
                    }
                }
            }
            break loop0;
        }
        h(gm1.i0);
    }
}
