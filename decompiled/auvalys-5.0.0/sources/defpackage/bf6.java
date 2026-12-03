package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bf6 {
    public final we6 a;
    public final ne6 b;

    public bf6(we6 we6Var, ne6 ne6Var) {
        this.a = we6Var;
        this.b = ne6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bf6)) {
            return false;
        }
        bf6 bf6Var = (bf6) obj;
        return tt3.o0(this.b, bf6Var.b) && tt3.o0(this.a, bf6Var.a);
    }

    public final int hashCode() {
        we6 we6Var = this.a;
        int iHashCode = (we6Var != null ? we6Var.hashCode() : 0) * 31;
        ne6 ne6Var = this.b;
        return iHashCode + (ne6Var != null ? ne6Var.hashCode() : 0);
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + this.a + ", paragraphSyle=" + this.b + ")";
    }
}
