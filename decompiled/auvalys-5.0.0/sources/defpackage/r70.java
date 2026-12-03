package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r70 extends pl5 {
    public q70 b;
    public ed1 c;

    @Override // defpackage.pl5
    public final kl5 e() {
        return new q70(this);
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
    }

    public final Object h(fk1 fk1Var) {
        ed1 ed1Var = this.c;
        if (ed1Var == null) {
            ed1Var = new ed1();
            this.c = ed1Var;
            q70 q70Var = this.b;
            if (q70Var != null && q70Var.r0) {
                q70Var.s0 = d6.W(q70Var, new p70((Object) q70Var, (Object) q70Var.t0, (byte) 0));
            }
        }
        Object objG = ed1Var.g(fk1Var);
        return objG == jm1.X ? objG : dj9.a;
    }

    public final int hashCode() {
        return 234;
    }
}
