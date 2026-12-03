package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ya1 implements ll5 {
    public final ll5 b;
    public final ll5 c;

    public ya1(ll5 ll5Var, ll5 ll5Var2) {
        this.b = ll5Var;
        this.c = ll5Var2;
    }

    @Override // defpackage.ll5
    public final boolean a(h13 h13Var) {
        return this.b.a(h13Var) && this.c.a(h13Var);
    }

    @Override // defpackage.ll5
    public final Object b(v13 v13Var, Object obj) {
        return this.c.b(v13Var, this.b.b(v13Var, obj));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ya1)) {
            return false;
        }
        ya1 ya1Var = (ya1) obj;
        return this.b.equals(ya1Var.b) && tt3.o0(this.c, ya1Var.c);
    }

    public final int hashCode() {
        return (this.c.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = (StringBuilder) b(new wa1((byte) 1), new StringBuilder("["));
        sb.append("]");
        return sb.toString();
    }
}
