package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class ax7 {
    public static final /* synthetic */ AtomicLongFieldUpdater Z;
    public static final /* synthetic */ AtomicLongFieldUpdater h0;
    public static final /* synthetic */ AtomicIntegerFieldUpdater i0;
    public static final /* synthetic */ long j0;
    public static final /* synthetic */ long k0;
    public static final /* synthetic */ long l0;
    public final int X;
    public final yf0 Y;
    private volatile /* synthetic */ int _availablePermits$volatile;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = vt.a;
        k0 = unsafe.objectFieldOffset(ax7.class.getDeclaredField("head$volatile"));
        Z = AtomicLongFieldUpdater.newUpdater(ax7.class, "deqIdx$volatile");
        l0 = unsafe.objectFieldOffset(ax7.class.getDeclaredField("tail$volatile"));
        h0 = AtomicLongFieldUpdater.newUpdater(ax7.class, "enqIdx$volatile");
        i0 = AtomicIntegerFieldUpdater.newUpdater(ax7.class, "_availablePermits$volatile");
        j0 = unsafe.objectFieldOffset(ax7.class.getDeclaredField("_availablePermits$volatile"));
    }

    public ax7(int i) {
        this.X = i;
        if (i <= 0) {
            qi0.m(u06.k(i, "Semaphore should have at least 1 permit, but had "));
            throw null;
        }
        if (i < 0) {
            qi0.m(u06.k(i, "The number of acquired permits should be in 0.."));
            throw null;
        }
        dx7 dx7Var = new dx7(0L, null, 2);
        this.head$volatile = dx7Var;
        this.tail$volatile = dx7Var;
        this._availablePermits$volatile = i;
        this.Y = new yf0((Object) this, (byte) 21);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r5.C(r3, r4.Y);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fk1 fk1Var) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int andDecrement;
        int i;
        do {
            atomicIntegerFieldUpdater = i0;
            andDecrement = atomicIntegerFieldUpdater.getAndDecrement(this);
            i = this.X;
        } while (andDecrement > i);
        dj9 dj9Var = dj9.a;
        if (andDecrement <= 0) {
            dt0 dt0VarH = rw.H(a52.N(fk1Var));
            try {
                if (!b(dt0VarH)) {
                    while (true) {
                        int andDecrement2 = atomicIntegerFieldUpdater.getAndDecrement(this);
                        if (andDecrement2 <= i) {
                            if (andDecrement2 > 0) {
                                break;
                            }
                            if (b(dt0VarH)) {
                                break;
                            }
                        }
                    }
                }
                Object objO = dt0VarH.o();
                jm1 jm1Var = jm1.X;
                if (objO != jm1Var) {
                    objO = dj9Var;
                }
                if (objO == jm1Var) {
                    return objO;
                }
            } catch (Throwable th) {
                dt0VarH.A();
                throw th;
            }
        }
        return dj9Var;
    }

    public final boolean b(jw9 jw9Var) {
        Object objJ0;
        Unsafe unsafe;
        ax7 ax7Var = this;
        Unsafe unsafe2 = vt.a;
        long j = l0;
        dx7 dx7Var = (dx7) unsafe2.getObjectVolatile(ax7Var, j);
        long andIncrement = h0.getAndIncrement(ax7Var);
        yw7 yw7Var = yw7.l0;
        long j2 = andIncrement / cx7.f;
        loop0: while (true) {
            objJ0 = oz.j0(dx7Var, j2, yw7Var);
            if (kz7.k0(objJ0)) {
                break;
            }
            qt7 qt7VarF0 = kz7.f0(objJ0);
            while (true) {
                qt7 qt7Var = (qt7) vt.a.getObjectVolatile(ax7Var, j);
                if (qt7Var.h0 >= qt7VarF0.h0) {
                    ax7Var = this;
                    break loop0;
                }
                if (!qt7VarF0.j()) {
                    break;
                }
                do {
                    unsafe = vt.a;
                    ax7Var = this;
                    if (unsafe.compareAndSwapObject(ax7Var, l0, qt7Var, qt7VarF0)) {
                        if (qt7Var.f()) {
                            qt7Var.e();
                        }
                    }
                } while (unsafe.getObjectVolatile(ax7Var, j) == qt7Var);
                if (qt7VarF0.f()) {
                    qt7VarF0.e();
                }
            }
            ax7Var = this;
        }
        dx7 dx7Var2 = (dx7) kz7.f0(objJ0);
        AtomicReferenceArray atomicReferenceArray = dx7Var2.k0;
        int i = (int) (andIncrement % cx7.f);
        while (!atomicReferenceArray.compareAndSet(i, null, jw9Var)) {
            if (atomicReferenceArray.get(i) != null) {
                ln0 ln0Var = cx7.b;
                ln0 ln0Var2 = cx7.c;
                while (!atomicReferenceArray.compareAndSet(i, ln0Var, ln0Var2)) {
                    if (atomicReferenceArray.get(i) != ln0Var) {
                        return false;
                    }
                }
                ((ct0) jw9Var).C(dj9.a, ax7Var.Y);
                return true;
            }
        }
        jw9Var.a(dx7Var2, i);
        return true;
    }

    public final void c() {
        Unsafe unsafe;
        long j;
        int intVolatile;
        int i;
        Object objJ0;
        boolean zJ;
        Unsafe unsafe2;
        do {
            int andIncrement = i0.getAndIncrement(this);
            int i2 = this.X;
            if (andIncrement >= i2) {
                do {
                    unsafe = vt.a;
                    j = j0;
                    intVolatile = unsafe.getIntVolatile(this, j);
                    i = this.X;
                    if (intVolatile <= i) {
                        break;
                    }
                } while (!unsafe.compareAndSwapInt(this, j, intVolatile, i));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i2).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe3 = vt.a;
            long j2 = k0;
            dx7 dx7Var = (dx7) unsafe3.getObjectVolatile(this, j2);
            long andIncrement2 = Z.getAndIncrement(this);
            long j3 = andIncrement2 / cx7.f;
            zw7 zw7Var = zw7.l0;
            while (true) {
                objJ0 = oz.j0(dx7Var, j3, zw7Var);
                if (kz7.k0(objJ0)) {
                    break;
                }
                qt7 qt7VarF0 = kz7.f0(objJ0);
                while (true) {
                    qt7 qt7Var = (qt7) vt.a.getObjectVolatile(this, j2);
                    if (qt7Var.h0 >= qt7VarF0.h0) {
                        break;
                    }
                    if (!qt7VarF0.j()) {
                        break;
                    }
                    do {
                        unsafe2 = vt.a;
                        if (unsafe2.compareAndSwapObject(this, k0, qt7Var, qt7VarF0)) {
                            if (qt7Var.f()) {
                                qt7Var.e();
                            }
                        }
                    } while (unsafe2.getObjectVolatile(this, j2) == qt7Var);
                    if (qt7VarF0.f()) {
                        qt7VarF0.e();
                    }
                }
            }
            dx7 dx7Var2 = (dx7) kz7.f0(objJ0);
            AtomicReferenceArray atomicReferenceArray = dx7Var2.k0;
            dx7Var2.a();
            zJ = false;
            if (dx7Var2.h0 <= j3) {
                int i3 = (int) (andIncrement2 % cx7.f);
                Object andSet = atomicReferenceArray.getAndSet(i3, cx7.b);
                if (andSet == null) {
                    int i4 = cx7.a;
                    for (int i5 = 0; i5 < i4; i5++) {
                        if (atomicReferenceArray.get(i3) == cx7.c) {
                            zJ = true;
                            break;
                        }
                    }
                    ln0 ln0Var = cx7.b;
                    ln0 ln0Var2 = cx7.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i3, ln0Var, ln0Var2)) {
                            if (atomicReferenceArray.get(i3) != ln0Var) {
                                break;
                            }
                        } else {
                            zJ = true;
                            break;
                        }
                    }
                    zJ = !zJ;
                } else if (andSet != cx7.e) {
                    boolean z = andSet instanceof ct0;
                    dj9 dj9Var = dj9.a;
                    if (z) {
                        ct0 ct0Var = (ct0) andSet;
                        ln0 ln0VarX = ct0Var.x(dj9Var, this.Y);
                        if (ln0VarX != null) {
                            ct0Var.G(ln0VarX);
                            zJ = true;
                            break;
                            break;
                        }
                    } else {
                        if (!(andSet instanceof xt7)) {
                            ju1.n("unexpected: ", andSet);
                            return;
                        }
                        zJ = ((xt7) andSet).j(this, dj9Var);
                    }
                }
            }
        } while (!zJ);
    }
}
