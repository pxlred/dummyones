package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vg7 {
    public static final ed1 d;
    public final byte a;
    public final li b;
    public final pz1 c;

    static {
        ed1 ed1Var = new ed1();
        ed1Var.j(null);
        d = ed1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public vg7(int i, li liVar, pz1 pz1Var) {
        pz1Var.getClass();
        this.a = i;
        this.b = liVar;
        this.c = pz1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vg7)) {
            return false;
        }
        vg7 vg7Var = (vg7) obj;
        return this.a == vg7Var.a && tt3.o0(this.b, vg7Var.b) && tt3.o0(this.c, vg7Var.c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        li liVar = this.b;
        return this.c.hashCode() + ((iHashCode + (liVar == null ? 0 : liVar.hashCode())) * 31);
    }

    public final String toString() {
        return "Result3A(status=" + u06.l("Status(value=", this.a, ")") + ", frameMetadata=" + this.b + ", frameInfo=" + this.c + ")";
    }

    public /* synthetic */ vg7(int i, pz1 pz1Var, int i2) {
        this(i, (li) null, (i2 & 4) != 0 ? d : pz1Var);
    }
}
