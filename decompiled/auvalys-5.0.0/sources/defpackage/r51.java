package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r51 implements t51 {
    public final t80 a;
    public final i51 b;
    public final boolean c;
    public final boolean d;

    public r51(t80 t80Var, i51 i51Var, boolean z, boolean z2) {
        t80Var.getClass();
        i51Var.getClass();
        this.a = t80Var;
        this.b = i51Var;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r51)) {
            return false;
        }
        r51 r51Var = (r51) obj;
        return tt3.o0(this.a, r51Var.a) && tt3.o0(this.b, r51Var.b) && this.c == r51Var.c && this.d == r51Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + u06.d((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        return "Offer(info=" + this.a + ", head=" + this.b + ", fresh=" + this.c + ", manual=" + this.d + ")";
    }
}
