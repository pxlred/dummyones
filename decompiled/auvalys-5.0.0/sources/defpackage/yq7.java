package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yq7 extends pl5 {
    public final lq7 b;
    public final boolean c;

    public yq7(lq7 lq7Var, boolean z) {
        this.b = lq7Var;
        this.c = z;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        iq7 iq7Var = new iq7();
        iq7Var.s0 = this.b;
        iq7Var.t0 = this.c;
        return iq7Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yq7)) {
            return false;
        }
        yq7 yq7Var = (yq7) obj;
        return tt3.o0(this.b, yq7Var.b) && this.c == yq7Var.c;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        iq7 iq7Var = (iq7) kl5Var;
        iq7Var.s0 = this.b;
        iq7Var.t0 = this.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + u06.d(this.b.hashCode() * 31, 31, false);
    }
}
