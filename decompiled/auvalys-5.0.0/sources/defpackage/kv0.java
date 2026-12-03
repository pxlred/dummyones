package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kv0 {
    public static final kv0 c = new kv0(i81.x1(new ArrayList()), null);
    public final Set a;
    public final k75 b;

    public kv0(Set set, k75 k75Var) {
        this.a = set;
        this.b = k75Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kv0)) {
            return false;
        }
        kv0 kv0Var = (kv0) obj;
        return kv0Var.a.equals(this.a) && tt3.o0(kv0Var.b, this.b);
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() + 1517) * 41;
        k75 k75Var = this.b;
        return iHashCode + (k75Var != null ? k75Var.hashCode() : 0);
    }
}
