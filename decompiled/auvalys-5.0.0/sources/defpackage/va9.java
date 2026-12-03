package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class va9 {
    public final ya9 a;
    public final boolean b;

    public va9(ya9 ya9Var, boolean z) {
        this.a = ya9Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof va9)) {
            return false;
        }
        va9 va9Var = (va9) obj;
        return this.a == va9Var.a && this.b == va9Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Comparison(verdict=" + this.a + ", songHasUnmatchedGuest=" + this.b + ")";
    }
}
