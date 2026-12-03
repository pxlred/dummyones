package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p21 extends pl5 implements mw7 {
    public final h13 b;

    public p21(h13 h13Var) {
        this.b = h13Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new cl1(false, true, this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p21) {
            return this.b == ((p21) obj).b;
        }
        return false;
    }

    @Override // defpackage.mw7
    public final lw7 f() {
        lw7 lw7Var = new lw7();
        lw7Var.Z = false;
        lw7Var.h0 = true;
        this.b.b(lw7Var);
        return lw7Var;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        ((cl1) kl5Var).u0 = this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
