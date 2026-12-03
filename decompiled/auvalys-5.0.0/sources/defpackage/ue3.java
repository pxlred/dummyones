package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ue3 extends pl5 {
    public final lb0 b;

    public ue3(lb0 lb0Var) {
        this.b = lb0Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        ve3 ve3Var = new ve3();
        ve3Var.s0 = this.b;
        return ve3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        ue3 ue3Var = obj instanceof ue3 ? (ue3) obj : null;
        if (ue3Var == null) {
            return false;
        }
        return this.b.equals(ue3Var.b);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        ((ve3) kl5Var).s0 = this.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b.a);
    }
}
