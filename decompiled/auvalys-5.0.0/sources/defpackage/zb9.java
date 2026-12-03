package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zb9 {
    public final ib2 a;
    public final ib2 b;
    public final double c;
    public final bc9 d;
    public final boolean e;
    public final yb9 f;

    public zb9(ib2 ib2Var, ib2 ib2Var2, double d, bc9 bc9Var, boolean z, yb9 yb9Var, int i) {
        z = (i & 16) != 0 ? true : z;
        yb9Var = (i & 32) != 0 ? yb9.X : yb9Var;
        ib2Var.getClass();
        ib2Var2.getClass();
        this.a = ib2Var;
        this.b = ib2Var2;
        this.c = d;
        this.d = bc9Var;
        this.e = z;
        this.f = yb9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zb9)) {
            return false;
        }
        zb9 zb9Var = (zb9) obj;
        return tt3.o0(this.a, zb9Var.a) && tt3.o0(this.b, zb9Var.b) && Double.compare(this.c, zb9Var.c) == 0 && this.d == zb9Var.d && this.e == zb9Var.e && this.f == zb9Var.f;
    }

    public final int hashCode() {
        return this.f.hashCode() + u06.d((this.d.hashCode() + u06.a(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31)) * 31, 31, this.e);
    }

    public final String toString() {
        return "ToneDeltaPair(roleA=" + this.a + ", roleB=" + this.b + ", delta=" + this.c + ", polarity=" + this.d + ", stayTogether=" + this.e + ", deltaConstraint=" + this.f + ")";
    }
}
