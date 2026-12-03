package defpackage;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v89 extends x14 {
    public static final /* synthetic */ long k0 = vt.a.objectFieldOffset(v89.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ int _state$volatile;
    public final Thread i0 = Thread.currentThread();
    public m42 j0;

    public static void p(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // defpackage.x14
    public final boolean m() {
        return true;
    }

    @Override // defpackage.x14
    public final void n(Throwable th) {
        while (true) {
            Unsafe unsafe = vt.a;
            long j = k0;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1 || intVolatile == 2 || intVolatile == 3) {
                    return;
                }
                p(intVolatile);
                throw null;
            }
            v89 v89Var = this;
            if (unsafe.compareAndSwapInt(v89Var, k0, intVolatile, 2)) {
                v89Var.i0.interrupt();
                unsafe.putIntVolatile(v89Var, j, 3);
                return;
            }
            this = v89Var;
        }
    }

    public final void o() {
        v89 v89Var;
        while (true) {
            Unsafe unsafe = vt.a;
            long j = k0;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == 0) {
                v89Var = this;
                if (unsafe.compareAndSwapInt(v89Var, j, intVolatile, 1)) {
                    m42 m42Var = v89Var.j0;
                    if (m42Var != null) {
                        m42Var.a();
                        return;
                    }
                    return;
                }
            } else {
                if (intVolatile != 2) {
                    if (intVolatile == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        p(intVolatile);
                        throw null;
                    }
                }
                v89Var = this;
            }
            this = v89Var;
        }
    }
}
