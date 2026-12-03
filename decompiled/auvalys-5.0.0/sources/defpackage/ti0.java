package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ti0 {
    public static final ti0 b = new ti0();
    public final bv5 a;

    public ti0() {
        this.a = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ti0) {
            return tt3.o0(this.a, ((ti0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        bv5 bv5Var = this.a;
        if (bv5Var != null) {
            return bv5Var.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "WriteResult(response=" + this.a + ")";
    }

    public ti0(bv5 bv5Var) {
        this.a = bv5Var;
    }
}
