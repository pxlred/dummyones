package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sb3 {
    public final String a;
    public final long b;
    public final int c;
    public final int d;
    public final String e;

    public sb3(int i, int i2, long j, String str, String str2) {
        this.a = str;
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sb3)) {
            return false;
        }
        sb3 sb3Var = (sb3) obj;
        return this.a.equals(sb3Var.a) && this.b == sb3Var.b && this.c == sb3Var.c && this.d == sb3Var.d && this.e.equals(sb3Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fo0.d(this.d, fo0.d(this.c, wl1.c(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbQ = wl1.q("Variant(uri=", this.a, ", bandwidth=", this.b);
        wl1.s(this.c, this.d, ", width=", ", height=", sbQ);
        sbQ.append(", codecs=");
        sbQ.append(this.e);
        sbQ.append(")");
        return sbQ.toString();
    }
}
