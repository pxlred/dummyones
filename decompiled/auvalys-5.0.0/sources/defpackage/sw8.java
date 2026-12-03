package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sw8 implements g84, Serializable {
    public f13 X;
    public volatile Object Y = n69.j0;
    public final Object Z = this;

    public sw8(f13 f13Var) {
        this.X = f13Var;
    }

    public final boolean a() {
        return this.Y != n69.j0;
    }

    @Override // defpackage.g84
    public final Object getValue() {
        Object objA;
        Object obj = this.Y;
        n69 n69Var = n69.j0;
        if (obj != n69Var) {
            return obj;
        }
        synchronized (this.Z) {
            objA = this.Y;
            if (objA == n69Var) {
                f13 f13Var = this.X;
                f13Var.getClass();
                objA = f13Var.a();
                this.Y = objA;
                this.X = null;
            }
        }
        return objA;
    }

    public final String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
