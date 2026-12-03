package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p94 extends pl5 {
    public final li8 b;
    public final li8 c;
    public final li8 d;

    public p94(li8 li8Var, li8 li8Var2, li8 li8Var3) {
        this.b = li8Var;
        this.c = li8Var2;
        this.d = li8Var3;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        q94 q94Var = new q94();
        q94Var.s0 = this.b;
        q94Var.t0 = this.c;
        q94Var.u0 = this.d;
        return q94Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p94)) {
            return false;
        }
        p94 p94Var = (p94) obj;
        return this.b.equals(p94Var.b) && this.c.equals(p94Var.c) && this.d.equals(p94Var.d);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        q94 q94Var = (q94) kl5Var;
        q94Var.s0 = this.b;
        q94Var.t0 = this.c;
        q94Var.u0 = this.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "LazyLayoutAnimateItemElement(fadeInSpec=" + this.b + ", placementSpec=" + this.c + ", fadeOutSpec=" + this.d + ")";
    }
}
