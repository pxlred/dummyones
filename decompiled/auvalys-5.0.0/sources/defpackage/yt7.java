package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class yt7 extends pl5 {
    public final boolean b;
    public final aq5 c;
    public final ep3 d;
    public final boolean e;
    public final zi7 f;
    public final f13 g;

    public yt7(boolean z, aq5 aq5Var, ep3 ep3Var, boolean z2, zi7 zi7Var, f13 f13Var) {
        this.b = z;
        this.c = aq5Var;
        this.d = ep3Var;
        this.e = z2;
        this.f = zi7Var;
        this.g = f13Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        bu7 bu7Var = new bu7(this.c, this.d, false, this.e, null, this.f, this.g);
        bu7Var.Q0 = this.b;
        return bu7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yt7.class != obj.getClass()) {
            return false;
        }
        yt7 yt7Var = (yt7) obj;
        return this.b == yt7Var.b && tt3.o0(this.c, yt7Var.c) && tt3.o0(this.d, yt7Var.d) && this.e == yt7Var.e && tt3.o0(this.f, yt7Var.f) && this.g == yt7Var.g;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        bu7 bu7Var = (bu7) kl5Var;
        boolean z = bu7Var.Q0;
        boolean z2 = this.b;
        if (z != z2) {
            bu7Var.Q0 = z2;
            y32.L(bu7Var);
        }
        bu7Var.H1(this.c, this.d, false, this.e, null, this.f, this.g);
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
