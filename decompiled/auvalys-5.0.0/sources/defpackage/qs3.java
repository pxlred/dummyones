package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qs3 {
    public static final qs3 e = new qs3(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public qs3(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final long a() {
        return (this.a << 32) | (this.b & 4294967295L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qs3)) {
            return false;
        }
        qs3 qs3Var = (qs3) obj;
        return this.a == qs3Var.a && this.b == qs3Var.b && this.c == qs3Var.c && this.d == qs3Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + fo0.d(this.c, fo0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbU = u06.u("IntRect.fromLTRB(", this.a, ", ", this.b, ", ");
        sbU.append(this.c);
        sbU.append(", ");
        sbU.append(this.d);
        sbU.append(")");
        return sbU.toString();
    }
}
