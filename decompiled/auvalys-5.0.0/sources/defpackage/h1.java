package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h1 extends s38 {
    public final AtomicReferenceFieldUpdater A;
    public final AtomicReferenceFieldUpdater B;
    public final AtomicReferenceFieldUpdater x;
    public final AtomicReferenceFieldUpdater y;
    public final AtomicReferenceFieldUpdater z;

    public h1(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.x = atomicReferenceFieldUpdater;
        this.y = atomicReferenceFieldUpdater2;
        this.z = atomicReferenceFieldUpdater3;
        this.A = atomicReferenceFieldUpdater4;
        this.B = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.s38
    public final g1 E0(p1 p1Var) {
        return (g1) this.A.getAndSet(p1Var, g1.d);
    }

    @Override // defpackage.s38
    public final o1 F0(p1 p1Var) {
        return (o1) this.z.getAndSet(p1Var, o1.c);
    }

    @Override // defpackage.s38
    public final void R0(o1 o1Var, o1 o1Var2) {
        this.y.lazySet(o1Var, o1Var2);
    }

    @Override // defpackage.s38
    public final void S0(o1 o1Var, Thread thread) {
        this.x.lazySet(o1Var, thread);
    }

    @Override // defpackage.s38
    public final boolean s0(p1 p1Var, g1 g1Var, g1 g1Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.A;
            if (atomicReferenceFieldUpdater.compareAndSet(p1Var, g1Var, g1Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(p1Var) == g1Var);
        return false;
    }

    @Override // defpackage.s38
    public final boolean t0(p1 p1Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.B;
            if (atomicReferenceFieldUpdater.compareAndSet(p1Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(p1Var) == obj);
        return false;
    }

    @Override // defpackage.s38
    public final boolean u0(p1 p1Var, o1 o1Var, o1 o1Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.z;
            if (atomicReferenceFieldUpdater.compareAndSet(p1Var, o1Var, o1Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(p1Var) == o1Var);
        return false;
    }
}
