package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ly6 {
    public final my6 a;
    public final List b;
    public final boolean c;
    public final boolean d;
    public final jy6 e;

    public ly6(my6 my6Var, List list, boolean z, boolean z2, jy6 jy6Var) {
        list.getClass();
        this.a = my6Var;
        this.b = list;
        this.c = z;
        this.d = z2;
        this.e = jy6Var;
    }

    public final boolean a() {
        return (this.a == my6.Z && this.b.isEmpty()) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ly6)) {
            return false;
        }
        ly6 ly6Var = (ly6) obj;
        return ly6Var.a == this.a && tt3.o0(ly6Var.b, this.b) && ly6Var.c == this.c && ly6Var.d == this.d && ly6Var.e == this.e;
    }

    public final int hashCode() {
        return this.e.hashCode() + u06.d(u06.d(fo0.f(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Plan(");
        sb.append(this.a);
        sb.append(" ");
        sb.append(this.b);
        sb.append(" songs=");
        u06.C(sb, this.c, " artists=", this.d, " ");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
