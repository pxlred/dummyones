package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class rb9 extends pl5 {
    public final boolean b;
    public final aq5 c;
    public final ep3 d;
    public final boolean e;
    public final zi7 f;
    public final h13 g;

    public rb9(boolean z, aq5 aq5Var, ep3 ep3Var, boolean z2, zi7 zi7Var, h13 h13Var) {
        this.b = z;
        this.c = aq5Var;
        this.d = ep3Var;
        this.e = z2;
        this.f = zi7Var;
        this.g = h13Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new sb9(this.b, this.c, this.d, this.e, this.f, this.g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rb9.class != obj.getClass()) {
            return false;
        }
        rb9 rb9Var = (rb9) obj;
        return this.b == rb9Var.b && tt3.o0(this.c, rb9Var.c) && tt3.o0(this.d, rb9Var.d) && this.e == rb9Var.e && tt3.o0(this.f, rb9Var.f) && this.g == rb9Var.g;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        sb9 sb9Var = (sb9) kl5Var;
        boolean z = sb9Var.Q0;
        boolean z2 = this.b;
        if (z != z2) {
            sb9Var.Q0 = z2;
            y32.L(sb9Var);
        }
        sb9Var.R0 = this.g;
        sb9Var.H1(this.c, this.d, false, this.e, null, this.f, sb9Var.S0);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.b) * 31;
        aq5 aq5Var = this.c;
        int iHashCode2 = (iHashCode + (aq5Var != null ? aq5Var.hashCode() : 0)) * 31;
        ep3 ep3Var = this.d;
        int iD = u06.d(u06.d((iHashCode2 + (ep3Var != null ? ep3Var.hashCode() : 0)) * 31, 31, false), 31, this.e);
        zi7 zi7Var = this.f;
        return this.g.hashCode() + ((iD + (zi7Var != null ? Integer.hashCode(zi7Var.a) : 0)) * 31);
    }
}
