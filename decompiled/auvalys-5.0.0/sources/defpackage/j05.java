package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j05 {
    public final int a;
    public final int b;
    public final boolean c;
    public final int d;

    public j05(int i, int i2, int i3, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j05)) {
            return false;
        }
        j05 j05Var = (j05) obj;
        return this.a == j05Var.a && this.b == j05Var.b && this.c == j05Var.c && this.d == j05Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + u06.d(fo0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbU = u06.u("Mark(line=", this.a, ", char=", this.b, ", trailing=");
        sbU.append(this.c);
        sbU.append(", segment=");
        sbU.append(this.d);
        sbU.append(")");
        return sbU.toString();
    }
}
