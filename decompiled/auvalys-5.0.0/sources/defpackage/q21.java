package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class q21 extends pl5 {
    public final aq5 b;
    public final ep3 c;
    public final boolean d;
    public final boolean e;
    public final String f;
    public final zi7 g;
    public final f13 h;

    public q21(aq5 aq5Var, ep3 ep3Var, boolean z, boolean z2, String str, zi7 zi7Var, f13 f13Var) {
        this.b = aq5Var;
        this.c = ep3Var;
        this.d = z;
        this.e = z2;
        this.f = str;
        this.g = zi7Var;
        this.h = f13Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new t21(this.b, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q21.class != obj.getClass()) {
            return false;
        }
        q21 q21Var = (q21) obj;
        return tt3.o0(this.b, q21Var.b) && tt3.o0(this.c, q21Var.c) && this.d == q21Var.d && this.e == q21Var.e && tt3.o0(this.f, q21Var.f) && tt3.o0(this.g, q21Var.g) && this.h == q21Var.h;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        ((t21) kl5Var).H1(this.b, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final int hashCode() {
        aq5 aq5Var = this.b;
        int iHashCode = (aq5Var != null ? aq5Var.hashCode() : 0) * 31;
        ep3 ep3Var = this.c;
        int iD = u06.d(u06.d((iHashCode + (ep3Var != null ? ep3Var.hashCode() : 0)) * 31, 31, this.d), 31, this.e);
        String str = this.f;
        int iHashCode2 = (iD + (str != null ? str.hashCode() : 0)) * 31;
        zi7 zi7Var = this.g;
        return this.h.hashCode() + ((iHashCode2 + (zi7Var != null ? Integer.hashCode(zi7Var.a) : 0)) * 31);
    }
}
