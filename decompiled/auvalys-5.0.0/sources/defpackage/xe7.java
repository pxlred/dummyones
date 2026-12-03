package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xe7 implements hq2 {
    public final int a;
    public final zg9 b;
    public final ve7 c;
    public final long d;

    public xe7(int i, zg9 zg9Var, ve7 ve7Var, long j) {
        this.a = i;
        this.b = zg9Var;
        this.c = ve7Var;
        this.d = j;
    }

    @Override // defpackage.qo
    public final uo9 a(bh9 bh9Var) {
        return new bp9(this.a, this.b.a(bh9Var), this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xe7) {
            xe7 xe7Var = (xe7) obj;
            if (xe7Var.a == this.a && xe7Var.b.equals(this.b) && xe7Var.c == this.c && xe7Var.d == this.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + (this.a * 31)) * 31)) * 31);
    }
}
