package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cn7 implements g84, Serializable {
    public static final AtomicReferenceFieldUpdater Z = AtomicReferenceFieldUpdater.newUpdater(cn7.class, Object.class, "Y");
    public volatile f13 X;
    public volatile Object Y;

    @Override // defpackage.g84
    public final Object getValue() {
        Object obj = this.Y;
        n69 n69Var = n69.j0;
        if (obj != n69Var) {
            return obj;
        }
        f13 f13Var = this.X;
        if (f13Var != null) {
            Object objA = f13Var.a();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Z;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, n69Var, objA)) {
                if (atomicReferenceFieldUpdater.get(this) != n69Var) {
                }
            }
            this.X = null;
            return objA;
        }
        return this.Y;
    }

    public final String toString() {
        return this.Y != n69.j0 ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
