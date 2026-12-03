package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class d92 extends pl5 {
    public final f80 b;
    public final s08 c;
    public final h13 d;
    public final h13 e;
    public final v13 f;
    public final h13 g;

    public d92(f80 f80Var, s08 s08Var, h13 h13Var, h13 h13Var2, v13 v13Var, h13 h13Var3) {
        f80Var.getClass();
        h13Var.getClass();
        this.b = f80Var;
        this.c = s08Var;
        this.d = h13Var;
        this.e = h13Var2;
        this.f = v13Var;
        this.g = h13Var3;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new g92(this.b, this.c, this.d, this.e, this.f, this.g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d92) {
            d92 d92Var = (d92) obj;
            if (tt3.o0(this.b, d92Var.b) && this.c == d92Var.c && tt3.o0(this.d, d92Var.d) && tt3.o0(this.e, d92Var.e) && this.f.equals(d92Var.f) && tt3.o0(this.g, d92Var.g)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        g92 g92Var = (g92) kl5Var;
        g92Var.getClass();
        f80 f80Var = this.b;
        f80Var.getClass();
        g92Var.s0 = f80Var;
        g92Var.t0 = this.c;
        h13 h13Var = this.d;
        h13Var.getClass();
        g92Var.u0 = h13Var;
        g92Var.v0 = this.e;
        g92Var.w0 = this.f;
        g92Var.x0 = this.g;
        f72.P(g92Var, new il1(g92Var, (byte) 3));
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31;
        h13 h13Var = this.e;
        int iHashCode2 = (this.f.hashCode() + ((iHashCode + (h13Var != null ? h13Var.hashCode() : 0)) * 29791)) * 31;
        h13 h13Var2 = this.g;
        return (iHashCode2 + (h13Var2 != null ? h13Var2.hashCode() : 0)) * 31;
    }
}
