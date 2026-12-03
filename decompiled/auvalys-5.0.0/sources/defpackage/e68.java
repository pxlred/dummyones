package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e68 {
    public static final e68 c;
    public final v22 a;
    public final v22 b;

    static {
        u22 u22Var = u22.a;
        c = new e68(u22Var, u22Var);
    }

    public e68(v22 v22Var, v22 v22Var2) {
        this.a = v22Var;
        this.b = v22Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e68)) {
            return false;
        }
        e68 e68Var = (e68) obj;
        return tt3.o0(this.a, e68Var.a) && tt3.o0(this.b, e68Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Size(width=" + this.a + ", height=" + this.b + ")";
    }
}
