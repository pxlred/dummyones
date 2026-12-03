package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oz5 extends t32 {
    public final a80 d;
    public final bi4 e;

    public oz5(a80 a80Var, bi4 bi4Var) {
        a80Var.getClass();
        this.d = a80Var;
        this.e = bi4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oz5)) {
            return false;
        }
        oz5 oz5Var = (oz5) obj;
        return tt3.o0(this.d, oz5Var.d) && tt3.o0(this.e, oz5Var.e);
    }

    public final int hashCode() {
        int iHashCode = this.d.hashCode() * 31;
        bi4 bi4Var = this.e;
        return iHashCode + (bi4Var == null ? 0 : bi4Var.hashCode());
    }

    public final String toString() {
        return "OnBackPressedCallbackInfo(callback=" + this.d + ", owner=" + this.e + ')';
    }
}
