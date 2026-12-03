package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o10 implements t10 {
    public final kj5 a;

    public o10(kj5 kj5Var) {
        kj5Var.getClass();
        this.a = kj5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o10) && tt3.o0(this.a, ((o10) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Done(result=" + this.a + ")";
    }
}
