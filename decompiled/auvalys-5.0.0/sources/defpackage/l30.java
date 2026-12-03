package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l30 {
    public final at8 a;
    public final at8 b;
    public final ArrayList c;

    public l30(at8 at8Var, at8 at8Var2, ArrayList arrayList) {
        if (at8Var == null) {
            w57.e("Null primarySurfaceEdge");
            throw null;
        }
        this.a = at8Var;
        if (at8Var2 == null) {
            w57.e("Null secondarySurfaceEdge");
            throw null;
        }
        this.b = at8Var2;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l30)) {
            return false;
        }
        l30 l30Var = (l30) obj;
        return this.a.equals(l30Var.a) && this.b.equals(l30Var.b) && this.c.equals(l30Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        return "In{primarySurfaceEdge=" + this.a + ", secondarySurfaceEdge=" + this.b + ", outConfigs=" + this.c + "}";
    }
}
