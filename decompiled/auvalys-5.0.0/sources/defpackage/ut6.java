package defpackage;

import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ut6 implements tt6, Serializable {
    public final List X;

    public ut6(List list) {
        this.X = list;
    }

    @Override // defpackage.tt6
    public final boolean apply(Object obj) {
        int i = 0;
        while (true) {
            List list = this.X;
            if (i >= list.size()) {
                return true;
            }
            if (!((tt6) list.get(i)).apply(obj)) {
                return false;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ut6) {
            return this.X.equals(((ut6) obj).X);
        }
        return false;
    }

    public final int hashCode() {
        return this.X.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Predicates.and(");
        boolean z = true;
        for (Object obj : this.X) {
            if (!z) {
                sb.append(',');
            }
            sb.append(obj);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }
}
