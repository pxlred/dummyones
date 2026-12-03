package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f63 {
    public final Map a = he2.X;
    public final List b = ge2.X;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f63)) {
            return false;
        }
        f63 f63Var = (f63) obj;
        return tt3.o0(this.a, f63Var.a) && tt3.o0(this.b, f63Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "GraphParameters(parameters=" + this.a + ", listeners=" + this.b + ")";
    }
}
