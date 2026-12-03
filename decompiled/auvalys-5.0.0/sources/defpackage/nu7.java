package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nu7 {
    public final fu7 a;
    public final fu7 b;
    public final boolean c;

    public nu7(fu7 fu7Var, fu7 fu7Var2, boolean z) {
        this.a = fu7Var;
        this.b = fu7Var2;
        this.c = z;
    }

    public static nu7 a(nu7 nu7Var, fu7 fu7Var, fu7 fu7Var2, boolean z, int i) {
        if ((i & 1) != 0) {
            fu7Var = nu7Var.a;
        }
        if ((i & 2) != 0) {
            fu7Var2 = nu7Var.b;
        }
        if ((i & 4) != 0) {
            z = nu7Var.c;
        }
        nu7Var.getClass();
        return new nu7(fu7Var, fu7Var2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nu7)) {
            return false;
        }
        nu7 nu7Var = (nu7) obj;
        return tt3.o0(this.a, nu7Var.a) && tt3.o0(this.b, nu7Var.b) && this.c == nu7Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Selection(start=");
        sb.append(this.a);
        sb.append(", end=");
        sb.append(this.b);
        sb.append(", handlesCrossed=");
        return u06.t(sb, this.c, ")");
    }
}
