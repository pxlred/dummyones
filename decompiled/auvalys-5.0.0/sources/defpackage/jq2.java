package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jq2 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;

    public jq2(boolean z, int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jq2)) {
            return false;
        }
        jq2 jq2Var = (jq2) obj;
        return this.a == jq2Var.a && this.b == jq2Var.b && this.c == jq2Var.c && this.d == jq2Var.d && this.e == jq2Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + fo0.d(this.d, fo0.d(this.c, fo0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbU = u06.u("Five(a=", this.a, ", b=", this.b, ", c=");
        u06.v(this.c, this.d, ", d=", ", e=", sbU);
        return u06.t(sbU, this.e, ")");
    }
}
