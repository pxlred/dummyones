package defpackage;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r32 extends rp7 {
    public static final /* synthetic */ long j0 = vt.a.objectFieldOffset(r32.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // defpackage.rp7, defpackage.g24
    public final void c(Object obj) throws p32 {
        f(obj);
    }

    @Override // defpackage.rp7, defpackage.g24
    public final void f(Object obj) throws p32 {
        while (true) {
            Unsafe unsafe = vt.a;
            long j = j0;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    k75.k0(a52.N(this.i0), ah.L(obj));
                    return;
                } else {
                    qi0.p("Already resumed");
                    return;
                }
            }
            r32 r32Var = this;
            if (unsafe.compareAndSwapInt(r32Var, j, 0, 2)) {
                return;
            } else {
                this = r32Var;
            }
        }
    }
}
