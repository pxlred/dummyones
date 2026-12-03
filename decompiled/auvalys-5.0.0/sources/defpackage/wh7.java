package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wh7 extends p26 implements Serializable {
    public final p26 X;

    public wh7(p26 p26Var) {
        this.X = p26Var;
    }

    @Override // defpackage.p26
    public final p26 a() {
        return this.X;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.X.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof wh7) {
            return this.X.equals(((wh7) obj).X);
        }
        return false;
    }

    public final int hashCode() {
        return -this.X.hashCode();
    }

    public final String toString() {
        return this.X + ".reverse()";
    }
}
