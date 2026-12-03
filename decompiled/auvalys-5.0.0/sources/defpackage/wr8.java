package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wr8 implements vr8, Serializable {
    public final transient Object X = new Object();
    public final vr8 Y;
    public volatile transient boolean Z;
    public transient Object h0;

    public wr8(vr8 vr8Var) {
        this.Y = vr8Var;
    }

    @Override // defpackage.vr8
    public final Object get() {
        if (!this.Z) {
            synchronized (this.X) {
                try {
                    if (!this.Z) {
                        Object obj = this.Y.get();
                        this.h0 = obj;
                        this.Z = true;
                        return obj;
                    }
                } finally {
                }
            }
        }
        return this.h0;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (this.Z) {
            obj = "<supplier that returned " + this.h0 + ">";
        } else {
            obj = this.Y;
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
