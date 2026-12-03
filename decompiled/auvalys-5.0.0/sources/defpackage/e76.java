package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class e76 extends pl5 {
    public final d76 b;
    public final qd c;
    public final lj1 d;
    public final float e;
    public final s81 f;

    public e76(d76 d76Var, qd qdVar, lj1 lj1Var, float f, s81 s81Var) {
        this.b = d76Var;
        this.c = qdVar;
        this.d = lj1Var;
        this.e = f;
        this.f = s81Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        f76 f76Var = new f76();
        f76Var.s0 = this.b;
        f76Var.t0 = true;
        f76Var.u0 = this.c;
        f76Var.v0 = this.d;
        f76Var.w0 = this.e;
        f76Var.x0 = this.f;
        return f76Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e76)) {
            return false;
        }
        e76 e76Var = (e76) obj;
        return tt3.o0(this.b, e76Var.b) && tt3.o0(this.c, e76Var.c) && tt3.o0(this.d, e76Var.d) && Float.compare(this.e, e76Var.e) == 0 && tt3.o0(this.f, e76Var.f);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        f76 f76Var = (f76) kl5Var;
        boolean z = f76Var.t0;
        d76 d76Var = this.b;
        boolean z2 = (z && f68.a(f76Var.s0.g(), d76Var.g())) ? false : true;
        f76Var.s0 = d76Var;
        f76Var.t0 = true;
        f76Var.u0 = this.c;
        f76Var.v0 = this.d;
        f76Var.w0 = this.e;
        f76Var.x0 = this.f;
        if (z2) {
            d6.O(f76Var);
        }
        y12.i0(f76Var);
    }

    public final int hashCode() {
        int iB = yf9.b(this.e, (this.d.hashCode() + ((this.c.hashCode() + u06.d(this.b.hashCode() * 31, 31, true)) * 31)) * 31, 31);
        s81 s81Var = this.f;
        return iB + (s81Var == null ? 0 : s81Var.hashCode());
    }

    public final String toString() {
        return "PainterElement(painter=" + this.b + ", sizeToIntrinsics=true, alignment=" + this.c + ", contentScale=" + this.d + ", alpha=" + this.e + ", colorFilter=" + this.f + ")";
    }
}
