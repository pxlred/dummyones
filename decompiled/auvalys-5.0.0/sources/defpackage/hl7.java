package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hl7 implements ml7 {
    public final de8 a;
    public final k67 b;

    public hl7(de8 de8Var, k67 k67Var) {
        de8Var.getClass();
        this.a = de8Var;
        this.b = k67Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hl7)) {
            return false;
        }
        hl7 hl7Var = (hl7) obj;
        return tt3.o0(this.a, hl7Var.a) && tt3.o0(this.b, hl7Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        k67 k67Var = this.b;
        return iHashCode + (k67Var == null ? 0 : k67Var.hashCode());
    }

    public final String toString() {
        return "Answered(answer=" + this.a + ", best=" + this.b + ")";
    }
}
