package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mn6 extends pl5 {
    public final ak b;

    public mn6(ak akVar) {
        this.b = akVar;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new nn6(this.b, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mn6) && this.b.equals(((mn6) obj).b);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        nn6 nn6Var = (nn6) kl5Var;
        ak akVar = nn6Var.t0;
        ak akVar2 = this.b;
        if (tt3.o0(akVar, akVar2)) {
            return;
        }
        nn6Var.t0 = akVar2;
        if (nn6Var.u0) {
            nn6Var.t1();
        }
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "PointerHoverIconModifierElement(icon=" + this.b + ", overrideDescendants=false)";
    }
}
