package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k24 implements l24 {
    public final String a;
    public final v09 b;

    public k24(String str, v09 v09Var) {
        str.getClass();
        this.a = str;
        this.b = v09Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k24)) {
            return false;
        }
        k24 k24Var = (k24) obj;
        return tt3.o0(this.a, k24Var.a) && tt3.o0(this.b, k24Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        v09 v09Var = this.b;
        return iHashCode + (v09Var == null ? 0 : v09Var.hashCode());
    }

    public final String toString() {
        return "Temu(code=" + this.a + ", invite=" + this.b + ")";
    }
}
