package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class nq7 extends pl5 {
    public final wq7 b;
    public final q26 c;
    public final boolean d;
    public final boolean e;
    public final tr2 f;
    public final aq5 g;
    public final hf0 h;
    public final boolean i;
    public final i46 j;

    public nq7(hf0 hf0Var, tr2 tr2Var, aq5 aq5Var, q26 q26Var, i46 i46Var, wq7 wq7Var, boolean z, boolean z2, boolean z3) {
        this.b = wq7Var;
        this.c = q26Var;
        this.d = z;
        this.e = z2;
        this.f = tr2Var;
        this.g = aq5Var;
        this.h = hf0Var;
        this.i = z3;
        this.j = i46Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        oq7 oq7Var = new oq7();
        oq7Var.u0 = this.b;
        oq7Var.v0 = this.c;
        oq7Var.w0 = this.d;
        oq7Var.x0 = this.e;
        oq7Var.y0 = this.f;
        oq7Var.z0 = this.g;
        oq7Var.A0 = this.h;
        oq7Var.B0 = this.i;
        oq7Var.C0 = this.j;
        return oq7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nq7.class != obj.getClass()) {
            return false;
        }
        nq7 nq7Var = (nq7) obj;
        return this.b.equals(nq7Var.b) && this.c == nq7Var.c && this.d == nq7Var.d && this.e == nq7Var.e && tt3.o0(this.f, nq7Var.f) && tt3.o0(this.g, nq7Var.g) && tt3.o0(this.h, nq7Var.h) && this.i == nq7Var.i && tt3.o0(this.j, nq7Var.j);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        ((oq7) kl5Var).w1(this.h, this.f, this.g, this.c, this.j, this.b, this.i, this.d, this.e);
    }

    public final int hashCode() {
        int iD = u06.d(u06.d((this.c.hashCode() + (this.b.hashCode() * 31)) * 31, 31, this.d), 31, this.e);
        tr2 tr2Var = this.f;
        int iHashCode = (iD + (tr2Var != null ? tr2Var.hashCode() : 0)) * 31;
        aq5 aq5Var = this.g;
        int iHashCode2 = (iHashCode + (aq5Var != null ? aq5Var.hashCode() : 0)) * 31;
        hf0 hf0Var = this.h;
        int iD2 = u06.d((iHashCode2 + (hf0Var != null ? hf0Var.hashCode() : 0)) * 31, 31, this.i);
        i46 i46Var = this.j;
        return iD2 + (i46Var != null ? i46Var.hashCode() : 0);
    }
}
