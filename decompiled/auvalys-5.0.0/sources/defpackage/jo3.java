package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jo3 {
    public final int a;
    public final oz1 b;
    public final qo0 c;

    public jo3(int i, oz1 oz1Var, qo0 qo0Var) {
        oz1Var.getClass();
        this.a = i;
        this.b = oz1Var;
        this.c = qo0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jo3) {
            jo3 jo3Var = (jo3) obj;
            return this.a == jo3Var.a && tt3.o0(this.b, jo3Var.b) && this.c == jo3Var.c;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "ConfiguredOutput(streamId=" + tn8.a(this.a) + ", deferrableSurface=" + this.b + ", graph=" + this.c + ")";
    }
}
