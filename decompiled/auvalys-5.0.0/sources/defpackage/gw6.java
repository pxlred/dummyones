package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gw6 extends a1 implements rv0, ex7 {
    public final hg0 i0;

    public gw6(zl1 zl1Var, hg0 hg0Var) {
        super(zl1Var, true);
        this.i0 = hg0Var;
    }

    @Override // defpackage.ex7
    public final Object a(ek1 ek1Var, Object obj) {
        return this.i0.a(ek1Var, obj);
    }

    @Override // defpackage.ex7
    public final Object b(Object obj) {
        return this.i0.b(obj);
    }

    @Override // defpackage.g24
    public final void i(Throwable th) {
        CancellationException cancellationException = (CancellationException) th;
        this.i0.e(cancellationException, true);
        h(cancellationException);
    }

    @Override // defpackage.rv0
    public final zf0 iterator() {
        hg0 hg0Var = this.i0;
        hg0Var.getClass();
        return new zf0(hg0Var);
    }

    @Override // defpackage.g24, defpackage.t14
    public final void j(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new u14(r(), null, this);
        }
        i(cancellationException);
    }

    @Override // defpackage.rv0
    public final aj0 k() {
        return this.i0.k();
    }

    @Override // defpackage.rv0
    public final Object m() {
        return this.i0.m();
    }

    @Override // defpackage.rv0
    public final Object n(ek1 ek1Var) {
        return this.i0.n(ek1Var);
    }

    @Override // defpackage.rv0
    public final Object o(qa1 qa1Var) {
        hg0 hg0Var = this.i0;
        hg0Var.getClass();
        return hg0.G(hg0Var, qa1Var);
    }

    @Override // defpackage.a1
    public final void q0(Throwable th, boolean z) {
        if (this.i0.e(th, false) || z) {
            return;
        }
        tt3.C0(this.h0, th);
    }

    @Override // defpackage.a1
    public final void r0(Object obj) {
        this.i0.d(null);
    }

    public final void t0(kk kkVar) {
        Unsafe unsafe;
        Unsafe unsafe2;
        hg0 hg0Var = this.i0;
        hg0Var.getClass();
        long j = hg0.q0;
        do {
            unsafe = vt.a;
            if (unsafe.compareAndSwapObject(hg0Var, hg0.q0, (Object) null, kkVar)) {
                return;
            }
        } while (unsafe.getObjectVolatile(hg0Var, j) == null);
        while (true) {
            Object objectVolatile = vt.a.getObjectVolatile(hg0Var, j);
            ln0 ln0Var = jg0.q;
            if (objectVolatile != ln0Var) {
                if (objectVolatile == jg0.r) {
                    qi0.p("Another handler was already registered and successfully invoked");
                    return;
                } else {
                    ju1.n("Another handler is already registered: ", objectVolatile);
                    return;
                }
            }
            ln0 ln0Var2 = jg0.r;
            do {
                unsafe2 = vt.a;
                if (unsafe2.compareAndSwapObject(hg0Var, hg0.q0, ln0Var, ln0Var2)) {
                    kkVar.b(hg0Var.q());
                    return;
                }
            } while (unsafe2.getObjectVolatile(hg0Var, j) == ln0Var);
        }
    }
}
