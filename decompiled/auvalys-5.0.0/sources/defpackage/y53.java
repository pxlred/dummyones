package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y53 {
    public final jo0 a;
    public final Map b;

    public y53(jo0 jo0Var, Map map) {
        this.a = jo0Var;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y53)) {
            return false;
        }
        y53 y53Var = (y53) obj;
        return this.a.equals(y53Var.a) && this.b.equals(y53Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "GraphConfigBundle(graphConfig=" + this.a + ", streamToSurfaceMap=" + this.b + ")";
    }
}
