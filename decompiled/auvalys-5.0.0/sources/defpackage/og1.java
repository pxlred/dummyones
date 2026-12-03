package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class og1 implements jo9 {
    public final h13 a;

    public og1(h13 h13Var) {
        this.a = h13Var;
    }

    @Override // defpackage.jo9
    public final Object a(sb6 sb6Var) {
        return this.a.b(sb6Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof og1) && tt3.o0(this.a, ((og1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + this.a + ")";
    }
}
