package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class s94 extends pl5 {
    public final w94 b;
    public final ye0 c;
    public final boolean d;
    public final q26 e;

    public s94(w94 w94Var, ye0 ye0Var, boolean z, q26 q26Var) {
        this.b = w94Var;
        this.c = ye0Var;
        this.d = z;
        this.e = q26Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        v94 v94Var = new v94();
        v94Var.s0 = this.b;
        v94Var.t0 = this.c;
        v94Var.u0 = this.d;
        v94Var.v0 = this.e;
        return v94Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s94)) {
            return false;
        }
        s94 s94Var = (s94) obj;
        return tt3.o0(this.b, s94Var.b) && tt3.o0(this.c, s94Var.c) && this.d == s94Var.d && this.e == s94Var.e;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        v94 v94Var = (v94) kl5Var;
        v94Var.s0 = this.b;
        v94Var.t0 = this.c;
        v94Var.u0 = this.d;
        v94Var.v0 = this.e;
    }

    public final int hashCode() {
        return this.e.hashCode() + u06.d((this.c.hashCode() + (this.b.hashCode() * 31)) * 31, 31, this.d);
    }
}
