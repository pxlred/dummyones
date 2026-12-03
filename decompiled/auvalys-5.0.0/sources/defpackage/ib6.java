package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ib6 {
    public final bb6 a;
    public final bb6 b;
    public final za6 c;

    public ib6(bb6 bb6Var, bb6 bb6Var2, za6 za6Var) {
        za6Var.getClass();
        this.a = bb6Var;
        this.b = bb6Var2;
        this.c = za6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ib6)) {
            return false;
        }
        ib6 ib6Var = (ib6) obj;
        return this.a == ib6Var.a && this.b == ib6Var.b && tt3.o0(this.c, ib6Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PerfNow(picked=" + this.a + ", shown=" + this.b + ", choices=" + this.c + ")";
    }
}
