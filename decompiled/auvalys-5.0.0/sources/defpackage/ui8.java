package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ui8 implements wi8 {
    public final on3 a;

    public ui8(on3 on3Var) {
        on3Var.getClass();
        this.a = on3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ui8) && tt3.o0(this.a, ((ui8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Done(result=" + this.a + ")";
    }
}
