package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class si0 {
    public final bv5 a;

    public si0(bv5 bv5Var) {
        this.a = bv5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof si0) && tt3.o0(this.a, ((si0) obj).a);
    }

    public final int hashCode() {
        bv5 bv5Var = this.a;
        if (bv5Var != null) {
            return bv5Var.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "ReadResult(request=null, response=" + this.a + ")";
    }
}
