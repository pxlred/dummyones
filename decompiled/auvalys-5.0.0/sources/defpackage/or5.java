package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class or5 extends ax7 implements mr5 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater m0 = AtomicReferenceFieldUpdater.newUpdater(or5.class, Object.class, "owner$volatile");
    public static final /* synthetic */ long n0 = vt.a.objectFieldOffset(or5.class.getDeclaredField("owner$volatile"));
    private volatile /* synthetic */ Object owner$volatile;

    public or5() {
        super(1);
        this.owner$volatile = ah.k;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        r0.C(r1, r4.Y);
     */
    @Override // defpackage.mr5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ek1 ek1Var) {
        boolean zF = f();
        dj9 dj9Var = dj9.a;
        if (!zF) {
            dt0 dt0VarH = rw.H(a52.N(ek1Var));
            try {
                nr5 nr5Var = new nr5(this, dt0VarH);
                while (true) {
                    int andDecrement = ax7.i0.getAndDecrement(this);
                    if (andDecrement <= this.X) {
                        if (andDecrement > 0) {
                            break;
                        }
                        if (b(nr5Var)) {
                            break;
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

    public final boolean e() {
        return Math.max(vt.a.getIntVolatile(this, ax7.j0), 0) == 0;
    }

    public final boolean f() {
        or5 or5Var;
        while (true) {
            Unsafe unsafe = vt.a;
            long j = ax7.j0;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > this.X) {
                while (true) {
                    Unsafe unsafe2 = vt.a;
                    long j2 = ax7.j0;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    int i = this.X;
                    if (intVolatile2 <= i) {
                        or5Var = this;
                        break;
                    }
                    or5 or5Var2 = this;
                    or5Var = or5Var2;
                    if (unsafe2.compareAndSwapInt(or5Var2, j2, intVolatile2, i)) {
                        break;
                    }
                    this = or5Var;
                }
            } else {
                or5Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(or5Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(or5Var, n0, (Object) null);
                    return true;
                }
            }
            this = or5Var;
        }
    }

    @Override // defpackage.mr5
    public final void j(Object obj) {
        while (this.e()) {
            Unsafe unsafe = vt.a;
            long j = n0;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            ln0 ln0Var = ah.k;
            if (objectVolatile != ln0Var) {
                if (objectVolatile != obj && obj != null) {
                    df5.o("This mutex is locked by ", objectVolatile, ", but ", obj, " is expected");
                    return;
                }
                while (true) {
                    or5 or5Var = this;
                    if (vt.a.compareAndSwapObject(or5Var, n0, objectVolatile, ln0Var)) {
                        or5Var.c();
                        return;
                    } else {
                        if (vt.a.getObjectVolatile(or5Var, j) != objectVolatile) {
                            this = or5Var;
                            break;
                        }
                        this = or5Var;
                    }
                }
            }
        }
        qi0.p("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + dt1.a0(this) + "[isLocked=" + e() + ",owner=" + vt.a.getObjectVolatile(this, n0) + ']';
    }
}
