package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qj9 implements g84, Serializable {
    public f13 X;
    public Object Y;

    @Override // defpackage.g84
    public final Object getValue() {
        Object obj = this.Y;
        if (obj != n69.j0) {
            return obj;
        }
        f13 f13Var = this.X;
        f13Var.getClass();
        Object objA = f13Var.a();
        this.Y = objA;
        this.X = null;
        return objA;
    }

    public final String toString() {
        return this.Y != n69.j0 ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
