package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f88 {
    public final g88 a;
    public final dt0 b;

    public f88(g88 g88Var, dt0 dt0Var) {
        this.a = g88Var;
        this.b = dt0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f88.class == obj.getClass()) {
            f88 f88Var = (f88) obj;
            return tt3.o0(this.a, f88Var.a) && this.b == f88Var.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
