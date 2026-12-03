package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class k80 extends pl5 {
    public final long b;
    public final nf0 c;
    public final p08 d;

    public k80(long j, ej4 ej4Var, p08 p08Var, int i) {
        j = (i & 1) != 0 ? k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u) : j;
        ej4Var = (i & 2) != 0 ? null : ej4Var;
        this.b = j;
        this.c = ej4Var;
        this.d = p08Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        m80 m80Var = new m80();
        m80Var.s0 = this.b;
        m80Var.t0 = this.c;
        m80Var.u0 = 1.0f;
        m80Var.v0 = this.d;
        m80Var.w0 = 9205357640488583168L;
        return m80Var;
    }

    public final boolean equals(Object obj) {
        k80 k80Var = obj instanceof k80 ? (k80) obj : null;
        return k80Var != null && di9.a(this.b, k80Var.b) && tt3.o0(this.c, k80Var.c) && tt3.o0(this.d, k80Var.d);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        m80 m80Var = (m80) kl5Var;
        m80Var.s0 = this.b;
        m80Var.t0 = this.c;
        m80Var.u0 = 1.0f;
        p08 p08Var = m80Var.v0;
        p08 p08Var2 = this.d;
        if (!tt3.o0(p08Var, p08Var2)) {
            m80Var.v0 = p08Var2;
            y32.L(m80Var);
        }
        y12.i0(m80Var);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.b) * 31;
        nf0 nf0Var = this.c;
        return this.d.hashCode() + yf9.b(1.0f, (iHashCode + (nf0Var != null ? nf0Var.hashCode() : 0)) * 31, 31);
    }
}
