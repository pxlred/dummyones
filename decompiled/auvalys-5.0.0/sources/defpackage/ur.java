package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ur extends pl5 implements mw7 {
    public final boolean b;
    public final h13 c;

    public ur(h13 h13Var, boolean z) {
        this.b = z;
        this.c = h13Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new cl1(this.b, false, this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ur)) {
            return false;
        }
        ur urVar = (ur) obj;
        return this.b == urVar.b && this.c == urVar.c;
    }

    @Override // defpackage.mw7
    public final lw7 f() {
        lw7 lw7Var = new lw7();
        lw7Var.Z = this.b;
        this.c.b(lw7Var);
        return lw7Var;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        cl1 cl1Var = (cl1) kl5Var;
        cl1Var.s0 = this.b;
        cl1Var.u0 = this.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + (Boolean.hashCode(this.b) * 31);
    }
}
