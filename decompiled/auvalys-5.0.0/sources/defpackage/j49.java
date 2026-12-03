package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
final class j49 extends pl5 {
    public final ka4 b;
    public final h13 c;
    public final h13 d;
    public final h13 e;

    public j49(ka4 ka4Var, h13 h13Var, h13 h13Var2, h13 h13Var3) {
        this.b = ka4Var;
        this.c = h13Var;
        this.d = h13Var2;
        this.e = h13Var3;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new k49(this.b, this.c, this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j49)) {
            return false;
        }
        j49 j49Var = (j49) obj;
        return this.b == j49Var.b && this.c == j49Var.c && this.d == j49Var.d && this.e == j49Var.e;
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        k49 k49Var = (k49) kl5Var;
        k49Var.u0.Y = null;
        ka4 ka4Var = this.b;
        k49Var.u0 = ka4Var;
        ka4Var.Y = k49Var;
        ka4Var.Z = k49Var.r0 ? dc9.Z : dc9.Y;
        k49Var.v0 = this.c;
        k49Var.w0 = this.d;
        k49Var.x0 = this.e;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + (this.b.hashCode() * 31)) * 31;
        h13 h13Var = this.d;
        return this.e.hashCode() + ((iHashCode + (h13Var != null ? h13Var.hashCode() : 0)) * 31);
    }
}
