package defpackage;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class dj2 extends yi2 implements zz1 {
    public static final /* synthetic */ long k0;
    public static final /* synthetic */ long l0;
    public static final /* synthetic */ long m0;
    public static final /* synthetic */ int n0 = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = vt.a;
        m0 = unsafe.objectFieldOffset(dj2.class.getDeclaredField("_queue$volatile"));
        k0 = unsafe.objectFieldOffset(dj2.class.getDeclaredField("_delayed$volatile"));
        l0 = unsafe.objectFieldOffset(dj2.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override // defpackage.bm1
    public final void C0(zl1 zl1Var, Runnable runnable) {
        L0(runnable);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r6 = r3;
        r13 = null;
     */
    @Override // defpackage.yi2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long J0() {
        Unsafe unsafe;
        dj2 dj2Var;
        Unsafe unsafe2;
        Runnable runnable;
        bj2 bj2Var;
        ln0 ln0Var = l6a.q;
        long j = m0;
        if (!K0()) {
            M0();
            loop0: while (true) {
                unsafe = vt.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile == null) {
                    dj2Var = this;
                    break;
                }
                if (objectVolatile instanceof cx4) {
                    cx4 cx4Var = (cx4) objectVolatile;
                    Object objD = cx4Var.d();
                    if (objD != cx4.e) {
                        Runnable runnable2 = (Runnable) objD;
                        dj2Var = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    cx4 cx4VarC = cx4Var.c();
                    while (true) {
                        Unsafe unsafe3 = vt.a;
                        dj2Var = this;
                        if (!unsafe3.compareAndSwapObject(dj2Var, m0, objectVolatile, cx4VarC) && unsafe3.getObjectVolatile(dj2Var, j) == objectVolatile) {
                            this = dj2Var;
                        }
                    }
                    this = dj2Var;
                } else {
                    dj2Var = this;
                    if (objectVolatile == ln0Var) {
                        break;
                    }
                    do {
                        unsafe2 = vt.a;
                        if (unsafe2.compareAndSwapObject(dj2Var, m0, objectVolatile, (Object) null)) {
                            runnable = (Runnable) objectVolatile;
                            unsafe = unsafe2;
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(dj2Var, j) == objectVolatile);
                    this = dj2Var;
                }
            }
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            et etVar = dj2Var.i0;
            if (((etVar == null || etVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(dj2Var, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof cx4) {
                        long longVolatile = unsafe2.getLongVolatile((cx4) objectVolatile2, cx4.g);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == ln0Var) {
                        return Long.MAX_VALUE;
                    }
                }
                cj2 cj2Var = (cj2) unsafe.getObjectVolatile(dj2Var, k0);
                if (cj2Var != null) {
                    synchronized (cj2Var) {
                        bj2[] bj2VarArr = cj2Var.a;
                        bj2Var = bj2VarArr != null ? bj2VarArr[0] : null;
                    }
                    if (bj2Var != null) {
                        long jNanoTime = bj2Var.X - System.nanoTime();
                        if (jNanoTime >= 0) {
                            return jNanoTime;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    public void L0(Runnable runnable) {
        M0();
        if (!N0(runnable)) {
            xv1.o0.L0(runnable);
            return;
        }
        Thread threadO0 = O0();
        if (Thread.currentThread() != threadO0) {
            LockSupport.unpark(threadO0);
        }
    }

    public final void M0() {
        bj2 bj2VarC;
        cj2 cj2Var = (cj2) vt.a.getObjectVolatile(this, k0);
        if (cj2Var == null || cj2Var.b() == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (cj2Var) {
                try {
                    bj2[] bj2VarArr = cj2Var.a;
                    bj2VarC = null;
                    bj2 bj2Var = bj2VarArr != null ? bj2VarArr[0] : null;
                    if (bj2Var != null) {
                        if (jNanoTime - bj2Var.X >= 0 ? N0(bj2Var) : false) {
                            bj2VarC = cj2Var.c(0);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (bj2VarC != null);
    }

    public final boolean N0(Runnable runnable) {
        Unsafe unsafe;
        Unsafe unsafe2;
        Unsafe unsafe3;
        loop0: while (true) {
            Unsafe unsafe4 = vt.a;
            long j = m0;
            Object objectVolatile = unsafe4.getObjectVolatile(this, j);
            if (unsafe4.getIntVolatile(this, l0) == 1) {
                return false;
            }
            if (objectVolatile == null) {
                do {
                    unsafe = vt.a;
                    if (unsafe.compareAndSwapObject(this, m0, (Object) null, runnable)) {
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(this, j) == null);
            } else if (objectVolatile instanceof cx4) {
                cx4 cx4Var = (cx4) objectVolatile;
                int iA = cx4Var.a(runnable);
                if (iA == 0) {
                    break;
                }
                if (iA == 1) {
                    cx4 cx4VarC = cx4Var.c();
                    do {
                        unsafe2 = vt.a;
                        if (unsafe2.compareAndSwapObject(this, m0, objectVolatile, cx4VarC)) {
                            break;
                        }
                    } while (unsafe2.getObjectVolatile(this, j) == objectVolatile);
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (objectVolatile == l6a.q) {
                    return false;
                }
                cx4 cx4Var2 = new cx4(8, true);
                cx4Var2.a((Runnable) objectVolatile);
                cx4Var2.a(runnable);
                do {
                    unsafe3 = vt.a;
                    if (unsafe3.compareAndSwapObject(this, m0, objectVolatile, cx4Var2)) {
                        break loop0;
                    }
                } while (unsafe3.getObjectVolatile(this, j) == objectVolatile);
            }
        }
        return true;
    }

    public abstract Thread O0();

    public final boolean P0() {
        et etVar = this.i0;
        if (etVar != null ? etVar.isEmpty() : true) {
            Unsafe unsafe = vt.a;
            cj2 cj2Var = (cj2) unsafe.getObjectVolatile(this, k0);
            if (cj2Var != null && cj2Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, m0);
            if (objectVolatile != null) {
                if (objectVolatile instanceof cx4) {
                    long longVolatile = unsafe.getLongVolatile((cx4) objectVolatile, cx4.g);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == l6a.q) {
                }
            }
            return true;
        }
        return false;
    }

    public void Q0(long j, bj2 bj2Var) {
        xv1.o0.R0(j, bj2Var);
    }

    public final void R0(long j, bj2 bj2Var) {
        dj2 dj2Var;
        int iC;
        Unsafe unsafe;
        Thread threadO0;
        long j2 = k0;
        Unsafe unsafe2 = vt.a;
        if (unsafe2.getIntVolatile(this, l0) == 1) {
            dj2Var = this;
            iC = 1;
        } else {
            cj2 cj2Var = (cj2) unsafe2.getObjectVolatile(this, j2);
            if (cj2Var == null) {
                cj2 cj2Var2 = new cj2();
                cj2Var2.c = j;
                while (true) {
                    unsafe = vt.a;
                    dj2Var = this;
                    if (unsafe.compareAndSwapObject(dj2Var, k0, (Object) null, cj2Var2) || unsafe.getObjectVolatile(dj2Var, j2) != null) {
                        break;
                    } else {
                        this = dj2Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(dj2Var, j2);
                objectVolatile.getClass();
                cj2Var = (cj2) objectVolatile;
                unsafe2 = unsafe;
            } else {
                dj2Var = this;
            }
            iC = bj2Var.c(j, cj2Var, dj2Var);
        }
        if (iC != 0) {
            if (iC == 1) {
                dj2Var.Q0(j, bj2Var);
                return;
            } else {
                if (iC == 2) {
                    return;
                }
                qi0.p("unexpected result");
                return;
            }
        }
        cj2 cj2Var3 = (cj2) unsafe2.getObjectVolatile(dj2Var, j2);
        if (cj2Var3 != null) {
            synchronized (cj2Var3) {
                bj2[] bj2VarArr = cj2Var3.a;
                bj2Var = bj2VarArr != null ? bj2VarArr[0] : null;
            }
        }
        if (bj2Var != bj2Var || Thread.currentThread() == (threadO0 = dj2Var.O0())) {
            return;
        }
        LockSupport.unpark(threadO0);
    }

    @Override // defpackage.zz1
    public final void b0(long j, dt0 dt0Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            zi2 zi2Var = new zi2(this, j2 + jNanoTime, dt0Var);
            R0(jNanoTime, zi2Var);
            dt0Var.t(new ys0(zi2Var, (byte) 2));
        }
    }

    @Override // defpackage.yi2
    public void shutdown() {
        ln0 ln0Var;
        Unsafe unsafe;
        bj2 bj2VarC;
        q89.a.set(null);
        vt.a.putIntVolatile(this, l0, 1);
        ln0 ln0Var2 = l6a.q;
        long j = m0;
        loop0: while (true) {
            Object objectVolatile = vt.a.getObjectVolatile(this, j);
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe2 = vt.a;
                    ln0Var = ln0Var2;
                    if (unsafe2.compareAndSwapObject(this, m0, (Object) null, ln0Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) != null) {
                        break;
                    } else {
                        ln0Var2 = ln0Var;
                    }
                }
                ln0Var2 = ln0Var;
            } else {
                ln0Var = ln0Var2;
                if (objectVolatile instanceof cx4) {
                    ((cx4) objectVolatile).b();
                    break;
                }
                if (objectVolatile == ln0Var) {
                    break;
                }
                cx4 cx4Var = new cx4(8, true);
                cx4Var.a((Runnable) objectVolatile);
                do {
                    unsafe = vt.a;
                    if (unsafe.compareAndSwapObject(this, m0, objectVolatile, cx4Var)) {
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                ln0Var2 = ln0Var;
            }
        }
        while (J0() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            cj2 cj2Var = (cj2) vt.a.getObjectVolatile(this, k0);
            if (cj2Var == null) {
                return;
            }
            synchronized (cj2Var) {
                bj2VarC = cj2Var.b() > 0 ? cj2Var.c(0) : null;
            }
            if (bj2VarC == null) {
                return;
            } else {
                Q0(jNanoTime, bj2VarC);
            }
        }
    }
}
