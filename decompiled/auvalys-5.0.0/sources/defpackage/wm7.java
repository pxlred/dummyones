package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wm7 implements ek1, km1 {
    public static final AtomicReferenceFieldUpdater Y = AtomicReferenceFieldUpdater.newUpdater(wm7.class, Object.class, "result");
    public final ek1 X;
    private volatile Object result;

    public wm7(ek1 ek1Var) {
        jm1 jm1Var = jm1.X;
        this.X = ek1Var;
        this.result = jm1Var;
    }

    @Override // defpackage.km1
    public final km1 e() {
        ek1 ek1Var = this.X;
        if (ek1Var instanceof km1) {
            return (km1) ek1Var;
        }
        return null;
    }

    public final String toString() {
        return "SafeContinuation for " + this.X;
    }

    @Override // defpackage.ek1
    public final void u(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Y;
        while (true) {
            Object obj2 = this.result;
            jm1 jm1Var = jm1.Y;
            if (obj2 == jm1Var) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, jm1Var, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != jm1Var) {
                        break;
                    }
                }
                return;
            }
            jm1 jm1Var2 = jm1.X;
            if (obj2 != jm1Var2) {
                qi0.p("Already resumed");
                return;
            }
            jm1 jm1Var3 = jm1.Z;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, jm1Var2, jm1Var3)) {
                if (atomicReferenceFieldUpdater.get(this) != jm1Var2) {
                    break;
                }
            }
            this.X.u(obj);
            return;
        }
    }

    @Override // defpackage.ek1
    public final zl1 z() {
        return this.X.z();
    }
}
