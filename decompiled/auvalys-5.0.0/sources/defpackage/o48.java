package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o48 {
    public final long a;
    public final ed1 b;

    public o48(long j, ed1 ed1Var) {
        this.a = j;
        this.b = ed1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o48) {
            o48 o48Var = (o48) obj;
            return this.a == o48Var.a && this.b == o48Var.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "SignalWithId(id=" + this.a + ", signal=" + this.b + ")";
    }
}
