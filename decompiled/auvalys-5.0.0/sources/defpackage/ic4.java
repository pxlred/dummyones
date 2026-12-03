package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class ic4 extends pl5 {
    public final dj b;
    public final rc4 c;
    public final b69 d;

    public ic4(dj djVar, rc4 rc4Var, b69 b69Var) {
        this.b = djVar;
        this.c = rc4Var;
        this.d = b69Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new jc4(this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ic4) {
            ic4 ic4Var = (ic4) obj;
            return tt3.o0(this.b, ic4Var.b) && this.c == ic4Var.c && this.d == ic4Var.d;
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) throws Throwable {
        jc4 jc4Var = (jc4) kl5Var;
        if (jc4Var.r0) {
            jc4Var.s0.d();
            jc4Var.s0.k(jc4Var);
        }
        dj djVar = this.b;
        jc4Var.s0 = djVar;
        if (jc4Var.r0) {
            if (djVar.a != null) {
                jq3.c("Expected textInputModifierNode to be null");
            }
            djVar.a = jc4Var;
        }
        jc4Var.t0 = this.c;
        jc4Var.u0 = this.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "LegacyAdaptingPlatformTextInputModifier(serviceAdapter=" + this.b + ", legacyTextFieldState=" + this.c + ", textFieldSelectionManager=" + this.d + ")";
    }
}
