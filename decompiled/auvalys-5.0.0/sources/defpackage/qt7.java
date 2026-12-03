package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class qt7 extends sg1 implements mw5 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater i0 = AtomicIntegerFieldUpdater.newUpdater(qt7.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long j0 = vt.a.objectFieldOffset(qt7.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long h0;

    public qt7(long j, qt7 qt7Var, int i) {
        super(qt7Var);
        this.h0 = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // defpackage.sg1
    public final boolean d() {
        return vt.a.getIntVolatile(this, j0) == g() && c() != null;
    }

    public final boolean f() {
        return i0.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, zl1 zl1Var);

    public final void i() {
        if (i0.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        while (true) {
            Unsafe unsafe = vt.a;
            long j = j0;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.g() && this.c() != null) {
                return false;
            }
            qt7 qt7Var = this;
            if (unsafe.compareAndSwapInt(qt7Var, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = qt7Var;
        }
    }
}
