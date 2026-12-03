package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vn3 implements yn3 {
    public final hq1 a;
    public final gq1 b;

    public vn3(hq1 hq1Var, gq1 gq1Var) {
        this.a = hq1Var;
        this.b = gq1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vn3) {
            vn3 vn3Var = (vn3) obj;
            if (this.a == vn3Var.a && this.b.equals(vn3Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Mapping(table=" + this.a + ", mapping=" + this.b + ")";
    }
}
