package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class su5 {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public su5(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof su5)) {
            return false;
        }
        su5 su5Var = (su5) obj;
        return this.a == su5Var.a && this.b == su5Var.b && this.c == su5Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + u06.d(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NetState(online=");
        sb.append(this.a);
        sb.append(", validated=");
        sb.append(this.b);
        sb.append(", metered=");
        return u06.t(sb, this.c, ")");
    }
}
