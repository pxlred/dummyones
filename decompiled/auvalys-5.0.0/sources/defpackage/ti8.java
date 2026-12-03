package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ti8 implements wi8 {
    public final hn3 a;

    public ti8(hn3 hn3Var) {
        hn3Var.getClass();
        this.a = hn3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ti8) && tt3.o0(this.a, ((ti8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Busy(progress=" + this.a + ")";
    }
}
