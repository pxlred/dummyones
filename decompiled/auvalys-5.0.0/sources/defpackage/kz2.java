package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kz2 {
    public final oc9 a;
    public final oc9 b;
    public final int c;
    public final int d;

    public kz2(oc9 oc9Var, oc9 oc9Var2, int i, int i2) {
        this.a = oc9Var;
        this.b = oc9Var2;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kz2)) {
            return false;
        }
        kz2 kz2Var = (kz2) obj;
        return this.a.equals(kz2Var.a) && this.b.equals(kz2Var.b) && this.c == kz2Var.c && this.d == kz2Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + fo0.d(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "FreshPick(track=" + this.a + ", seed=" + this.b + ", reason=" + this.c + ", plays=" + this.d + ")";
    }
}
