package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yk9 implements zk9 {
    public final mk9 a;
    public final boolean b;
    public final boolean c;

    public yk9(mk9 mk9Var, boolean z, boolean z2) {
        mk9Var.getClass();
        this.a = mk9Var;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yk9)) {
            return false;
        }
        yk9 yk9Var = (yk9) obj;
        return tt3.o0(this.a, yk9Var.a) && this.b == yk9Var.b && this.c == yk9Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + u06.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Working(manifest=");
        sb.append(this.a);
        sb.append(", forced=");
        sb.append(this.b);
        sb.append(", installing=");
        return u06.t(sb, this.c, ")");
    }
}
