package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class cp3 extends pl5 {
    public final aq5 b;
    public final ep3 c;

    public cp3(aq5 aq5Var, ep3 ep3Var) {
        this.b = aq5Var;
        this.c = ep3Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        b02 b02VarA = this.c.a(this.b);
        dp3 dp3Var = new dp3();
        dp3Var.u0 = b02VarA;
        dp3Var.r1(b02VarA);
        return dp3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cp3)) {
            return false;
        }
        cp3 cp3Var = (cp3) obj;
        return tt3.o0(this.b, cp3Var.b) && tt3.o0(this.c, cp3Var.c);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        dp3 dp3Var = (dp3) kl5Var;
        b02 b02VarA = this.c.a(this.b);
        dp3Var.s1(dp3Var.u0);
        dp3Var.u0 = b02VarA;
        dp3Var.r1(b02VarA);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
