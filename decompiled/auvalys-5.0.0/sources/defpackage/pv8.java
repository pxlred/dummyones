package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pv8 implements qv8 {
    public final rv8 a;
    public final String b;

    public pv8(rv8 rv8Var, String str) {
        str.getClass();
        this.a = rv8Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pv8)) {
            return false;
        }
        pv8 pv8Var = (pv8) obj;
        return this.a == pv8Var.a && tt3.o0(this.b, pv8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Running(step=" + this.a + ", pcName=" + this.b + ")";
    }
}
