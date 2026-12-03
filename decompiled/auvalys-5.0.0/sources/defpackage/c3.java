package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c3 extends rw {
    public final AtomicReferenceFieldUpdater L;
    public final AtomicReferenceFieldUpdater M;
    public final AtomicReferenceFieldUpdater N;
    public final AtomicReferenceFieldUpdater O;
    public final AtomicReferenceFieldUpdater P;

    public c3(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.L = atomicReferenceFieldUpdater;
        this.M = atomicReferenceFieldUpdater2;
        this.N = atomicReferenceFieldUpdater3;
        this.O = atomicReferenceFieldUpdater4;
        this.P = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.rw
    public final boolean A(f3 f3Var, e3 e3Var, e3 e3Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.N;
            if (atomicReferenceFieldUpdater.compareAndSet(f3Var, e3Var, e3Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(f3Var) == e3Var);
        return false;
    }

    @Override // defpackage.rw
    public final void W(e3 e3Var, e3 e3Var2) {
        this.M.lazySet(e3Var, e3Var2);
    }

    @Override // defpackage.rw
    public final void X(e3 e3Var, Thread thread) {
        this.L.lazySet(e3Var, thread);
    }

    @Override // defpackage.rw
    public final boolean y(f3 f3Var, b3 b3Var, b3 b3Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.O;
            if (atomicReferenceFieldUpdater.compareAndSet(f3Var, b3Var, b3Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(f3Var) == b3Var);
        return false;
    }

    @Override // defpackage.rw
    public final boolean z(f3 f3Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.P;
            if (atomicReferenceFieldUpdater.compareAndSet(f3Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(f3Var) == obj);
        return false;
    }
}
