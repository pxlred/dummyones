package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rp1 {
    public final int a;
    public final int b;
    public final int c;

    public rp1(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rp1)) {
            return false;
        }
        rp1 rp1Var = (rp1) obj;
        return this.a == rp1Var.a && this.b == rp1Var.b && this.c == rp1Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + fo0.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return u06.p(u06.u("CropSquare(left=", this.a, ", top=", this.b, ", side="), this.c, ")");
    }
}
