package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h07 {
    public final py6 a;
    public final gy6 b;

    public h07(py6 py6Var, gy6 gy6Var) {
        this.a = py6Var;
        this.b = gy6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h07)) {
            return false;
        }
        h07 h07Var = (h07) obj;
        return this.a.equals(h07Var.a) && tt3.o0(this.b, h07Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        gy6 gy6Var = this.b;
        return iHashCode + (gy6Var == null ? 0 : gy6Var.hashCode());
    }

    public final String toString() {
        return "PublicProfile(user=" + this.a + ", stats=" + this.b + ")";
    }
}
