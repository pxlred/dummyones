package defpackage;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class x14 extends zw4 implements m42, lo3 {
    public g24 h0;

    @Override // defpackage.m42
    public final void a() {
        x14 x14Var;
        Unsafe unsafe;
        long j;
        g24 g24VarL = l();
        while (true) {
            Object objQ = g24VarL.Q();
            if (objQ instanceof x14) {
                if (objQ != this) {
                    return;
                }
                ae2 ae2Var = dt1.p;
                do {
                    unsafe = vt.a;
                    j = g24.Y;
                    if (unsafe.compareAndSwapObject(g24VarL, j, objQ, ae2Var)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(g24VarL, j) == objQ);
            } else {
                if (!(objQ instanceof lo3) || ((lo3) objQ).c() == null) {
                    return;
                }
                while (true) {
                    Object objH = this.h();
                    if (objH instanceof ke7) {
                        return;
                    }
                    if (objH == this) {
                        return;
                    }
                    objH.getClass();
                    zw4 zw4Var = (zw4) objH;
                    Unsafe unsafe2 = vt.a;
                    long j2 = zw4.Z;
                    ke7 ke7Var = (ke7) unsafe2.getObjectVolatile(zw4Var, j2);
                    if (ke7Var == null) {
                        ke7Var = new ke7(zw4Var);
                        unsafe2.putObjectVolatile(zw4Var, j2, ke7Var);
                    }
                    ke7 ke7Var2 = ke7Var;
                    while (true) {
                        Unsafe unsafe3 = vt.a;
                        long j3 = zw4.X;
                        x14Var = this;
                        if (unsafe3.compareAndSwapObject(x14Var, j3, objH, ke7Var2)) {
                            zw4Var.f();
                            return;
                        } else if (unsafe3.getObjectVolatile(x14Var, j3) != objH) {
                            break;
                        } else {
                            this = x14Var;
                        }
                    }
                    this = x14Var;
                }
            }
        }
    }

    @Override // defpackage.lo3
    public final aw5 c() {
        return null;
    }

    @Override // defpackage.lo3
    public final boolean d() {
        return true;
    }

    public final g24 l() {
        g24 g24Var = this.h0;
        if (g24Var != null) {
            return g24Var;
        }
        tt3.N0("job");
        throw null;
    }

    public boolean m() {
        return false;
    }

    public abstract void n(Throwable th);

    @Override // defpackage.zw4
    public final String toString() {
        return getClass().getSimpleName() + '@' + dt1.a0(this) + "[job@" + dt1.a0(l()) + ']';
    }
}
