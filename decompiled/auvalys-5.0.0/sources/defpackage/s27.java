package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s27 {
    public final int a;
    public final fc5 b;

    public s27(int i, fc5 fc5Var) {
        fc5Var.getClass();
        this.a = i;
        this.b = fc5Var;
    }

    public final String a() {
        return this.a + ":" + this.b.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s27)) {
            return false;
        }
        s27 s27Var = (s27) obj;
        return this.a == s27Var.a && tt3.o0(this.b, s27Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "QueueRow(index=" + this.a + ", item=" + this.b + ")";
    }
}
