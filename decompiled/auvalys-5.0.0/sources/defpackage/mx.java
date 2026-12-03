package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mx implements px {
    public final d76 a;
    public final pi2 b;

    public mx(d76 d76Var, pi2 pi2Var) {
        this.a = d76Var;
        this.b = pi2Var;
    }

    @Override // defpackage.px
    public final d76 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mx)) {
            return false;
        }
        mx mxVar = (mx) obj;
        return tt3.o0(this.a, mxVar.a) && this.b.equals(mxVar.b);
    }

    public final int hashCode() {
        d76 d76Var = this.a;
        return this.b.hashCode() + ((d76Var == null ? 0 : d76Var.hashCode()) * 31);
    }

    public final String toString() {
        return "Error(painter=" + this.a + ", result=" + this.b + ")";
    }
}
