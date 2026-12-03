package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class sa1 extends pl5 {
    public final aq5 b;
    public final ep3 c;
    public final boolean d;
    public final boolean e;
    public final String f;
    public final zi7 g;
    public final f13 h;
    public final f13 i;

    public sa1(f13 f13Var, f13 f13Var2, ep3 ep3Var, aq5 aq5Var, zi7 zi7Var, String str, boolean z, boolean z2) {
        this.b = aq5Var;
        this.c = ep3Var;
        this.d = z;
        this.e = z2;
        this.f = str;
        this.g = zi7Var;
        this.h = f13Var;
        this.i = f13Var2;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        String str = this.f;
        return new va1(this.h, this.i, this.c, this.b, this.g, str, this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sa1.class != obj.getClass()) {
            return false;
        }
        sa1 sa1Var = (sa1) obj;
        return tt3.o0(this.b, sa1Var.b) && tt3.o0(this.c, sa1Var.c) && this.d == sa1Var.d && this.e == sa1Var.e && tt3.o0(this.f, sa1Var.f) && tt3.o0(this.g, sa1Var.g) && this.h == sa1Var.h && this.i == sa1Var.i;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        boolean z;
        va1 va1Var = (va1) kl5Var;
        va1Var.P0 = true;
        boolean z2 = va1Var.O0 == null;
        f13 f13Var = this.i;
        if (z2 != (f13Var == null)) {
            va1Var.w1();
            y32.L(va1Var);
            z = true;
        } else {
            z = false;
        }
        va1Var.O0 = f13Var;
        boolean z3 = va1Var.z0;
        boolean z4 = this.e;
        boolean z5 = z3 != z4 ? true : z;
        va1Var.H1(this.b, this.c, this.d, z4, this.f, this.g, this.h);
        if (z5) {
            va1Var.I1(false);
            va1Var.I1(true);
        }
    }

    public final int hashCode() {
        aq5 aq5Var = this.b;
        int iHashCode = (aq5Var != null ? aq5Var.hashCode() : 0) * 31;
        ep3 ep3Var = this.c;
        int iD = u06.d(u06.d((iHashCode + (ep3Var != null ? ep3Var.hashCode() : 0)) * 31, 31, this.d), 31, this.e);
        String str = this.f;
        int iHashCode2 = (iD + (str != null ? str.hashCode() : 0)) * 31;
        zi7 zi7Var = this.g;
        int iHashCode3 = (this.h.hashCode() + ((iHashCode2 + (zi7Var != null ? Integer.hashCode(zi7Var.a) : 0)) * 31)) * 961;
        f13 f13Var = this.i;
        return Boolean.hashCode(true) + ((iHashCode3 + (f13Var != null ? f13Var.hashCode() : 0)) * 961);
    }
}
