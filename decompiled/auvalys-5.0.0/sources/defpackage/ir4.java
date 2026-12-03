package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ir4 {
    public final int a;
    public final int b;
    public final String c;
    public final String d;

    public ir4(int i, int i2, String str, String str2) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ir4)) {
            return false;
        }
        ir4 ir4Var = (ir4) obj;
        return this.a == ir4Var.a && this.b == ir4Var.b && this.c.equals(ir4Var.c) && this.d.equals(ir4Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + u06.c(fo0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c);
    }

    public final String toString() {
        return um2.l(u06.u("Row(index=", this.a, ", position=", this.b, ", id="), this.c, ", key=", this.d, ")");
    }
}
