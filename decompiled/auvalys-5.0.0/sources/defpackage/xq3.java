package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xq3 {
    public final int a;
    public final int b;
    public final int c;

    public xq3(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xq3)) {
            return false;
        }
        xq3 xq3Var = (xq3) obj;
        return this.a == xq3Var.a && this.b == xq3Var.b && this.c == xq3Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + fo0.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return u06.p(u06.u("InputConfigData(width=", this.a, ", height=", this.b, ", format="), this.c, ")");
    }
}
