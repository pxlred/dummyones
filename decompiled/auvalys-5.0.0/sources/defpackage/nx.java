package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nx implements px {
    public final d76 a;

    public nx(d76 d76Var) {
        this.a = d76Var;
    }

    @Override // defpackage.px
    public final d76 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nx) && tt3.o0(this.a, ((nx) obj).a);
    }

    public final int hashCode() {
        d76 d76Var = this.a;
        if (d76Var == null) {
            return 0;
        }
        return d76Var.hashCode();
    }

    public final String toString() {
        return "Loading(painter=" + this.a + ")";
    }
}
