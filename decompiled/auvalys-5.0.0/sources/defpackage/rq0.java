package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rq0 {
    public final dp0 a;
    public final f30 b;

    public rq0(dp0 dp0Var, f30 f30Var) {
        dp0Var.getClass();
        this.a = dp0Var;
        this.b = f30Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rq0)) {
            return false;
        }
        rq0 rq0Var = (rq0) obj;
        return this.a == rq0Var.a && tt3.o0(this.b, rq0Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        f30 f30Var = this.b;
        return iHashCode + (f30Var == null ? 0 : f30Var.hashCode());
    }

    public final String toString() {
        return "CombinedCameraState(state=" + this.a + ", error=" + this.b + ")";
    }
}
