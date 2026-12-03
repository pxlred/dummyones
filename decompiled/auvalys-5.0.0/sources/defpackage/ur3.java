package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ur3 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public ur3(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ur3)) {
            return false;
        }
        ur3 ur3Var = (ur3) obj;
        return this.a == ur3Var.a && this.b == ur3Var.b && this.c == ur3Var.c && this.d == ur3Var.d;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sbU = u06.u("InsetsValues(left=", this.a, ", top=", this.b, ", right=");
        sbU.append(this.c);
        sbU.append(", bottom=");
        sbU.append(this.d);
        sbU.append(")");
        return sbU.toString();
    }
}
