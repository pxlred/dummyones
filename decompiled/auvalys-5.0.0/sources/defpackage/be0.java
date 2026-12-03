package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class be0 extends pl5 {
    public final nb0 b;
    public final boolean c;

    public be0(nb0 nb0Var, boolean z) {
        this.b = nb0Var;
        this.c = z;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        ce0 ce0Var = new ce0();
        ce0Var.s0 = this.b;
        ce0Var.t0 = this.c;
        return ce0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        be0 be0Var = obj instanceof be0 ? (be0) obj : null;
        return be0Var != null && this.b.equals(be0Var.b) && this.c == be0Var.c;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        ce0 ce0Var = (ce0) kl5Var;
        ce0Var.s0 = this.b;
        ce0Var.t0 = this.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (this.b.hashCode() * 31);
    }
}
