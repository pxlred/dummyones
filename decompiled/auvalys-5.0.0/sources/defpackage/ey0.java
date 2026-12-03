package defpackage;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ey0 extends x14 {
    public final dt0 i0;

    public ey0(dt0 dt0Var) {
        this.i0 = dt0Var;
    }

    @Override // defpackage.x14
    public final boolean m() {
        return true;
    }

    @Override // defpackage.x14
    public final void n(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        g24 g24VarL = l();
        dt0 dt0Var = this.i0;
        Throwable thN = dt0Var.n(g24VarL);
        if (dt0Var.v()) {
            q32 q32Var = (q32) dt0Var.h0;
            long j = q32.l0;
            loop0: while (true) {
                Object objectVolatile = vt.a.getObjectVolatile(q32Var, j);
                ln0 ln0Var = k75.s;
                if (tt3.o0(objectVolatile, ln0Var)) {
                    do {
                        unsafe = vt.a;
                        if (unsafe.compareAndSwapObject(q32Var, q32.l0, ln0Var, thN)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(q32Var, j) == ln0Var);
                } else {
                    if (objectVolatile instanceof Throwable) {
                        return;
                    }
                    do {
                        unsafe2 = vt.a;
                        if (unsafe2.compareAndSwapObject(q32Var, q32.l0, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(q32Var, j) == objectVolatile);
                }
            }
        }
        dt0Var.D(thN);
        if (dt0Var.v()) {
            return;
        }
        dt0Var.l();
    }
}
