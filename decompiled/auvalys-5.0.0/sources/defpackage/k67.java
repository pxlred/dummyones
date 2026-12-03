package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k67 {
    public final ht0 a;
    public final c67 b;
    public final sd7 c;

    public k67(ht0 ht0Var, c67 c67Var, sd7 sd7Var) {
        ht0Var.getClass();
        this.a = ht0Var;
        this.b = c67Var;
        this.c = sd7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k67)) {
            return false;
        }
        k67 k67Var = (k67) obj;
        return tt3.o0(this.a, k67Var.a) && this.b == k67Var.b && this.c == k67Var.c;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        sd7 sd7Var = this.c;
        return iHashCode + (sd7Var == null ? 0 : sd7Var.hashCode());
    }

    public final String toString() {
        return "Rated(candidate=" + this.a + ", rank=" + this.b + ", reason=" + this.c + ")";
    }
}
