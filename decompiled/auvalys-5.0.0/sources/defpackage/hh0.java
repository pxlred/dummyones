package defpackage;

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hh0 extends p26 implements Serializable {
    public final r13 X;
    public final p26 Y;

    public hh0(r13 r13Var, p26 p26Var) {
        this.X = r13Var;
        this.Y = p26Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        r13 r13Var = this.X;
        return this.Y.compare(r13Var.apply(obj), r13Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hh0)) {
            return false;
        }
        hh0 hh0Var = (hh0) obj;
        return this.X.equals(hh0Var.X) && this.Y.equals(hh0Var.Y);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.X, this.Y});
    }

    public final String toString() {
        return this.Y + ".onResultOf(" + this.X + ")";
    }
}
