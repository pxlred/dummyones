package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p51 implements t51 {
    public final y51 a;

    public p51(y51 y51Var) {
        y51Var.getClass();
        this.a = y51Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p51) && tt3.o0(this.a, ((p51) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Done(result=" + this.a + ")";
    }
}
