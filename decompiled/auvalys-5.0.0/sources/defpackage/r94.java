package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r94 {
    public final int a;
    public final int b;

    public r94(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (!(i >= 0)) {
            jq3.a("negative start index");
        }
        if (i2 >= i) {
            return;
        }
        jq3.a("end index greater than start");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r94)) {
            return false;
        }
        r94 r94Var = (r94) obj;
        return this.a == r94Var.a && this.b == r94Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return wl1.l("Interval(start=", this.a, ", end=", this.b, ")");
    }
}
