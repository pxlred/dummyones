package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class uj9 extends pl5 {
    public final float b;
    public final float c;

    public uj9(float f, float f2) {
        this.b = f;
        this.c = f2;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        vj9 vj9Var = new vj9();
        vj9Var.s0 = this.b;
        vj9Var.t0 = this.c;
        return vj9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof uj9)) {
            return false;
        }
        uj9 uj9Var = (uj9) obj;
        return d72.b(this.b, uj9Var.b) && d72.b(this.c, uj9Var.c);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        vj9 vj9Var = (vj9) kl5Var;
        vj9Var.s0 = this.b;
        vj9Var.t0 = this.c;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + (Float.hashCode(this.b) * 31);
    }
}
