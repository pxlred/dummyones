package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hs9 {
    public final oc9 a;
    public final int b;
    public final long c;
    public final boolean d;

    public hs9(oc9 oc9Var, int i, long j, boolean z) {
        this.a = oc9Var;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hs9)) {
            return false;
        }
        hs9 hs9Var = (hs9) obj;
        return this.a.equals(hs9Var.a) && this.b == hs9Var.b && this.c == hs9Var.c && this.d == hs9Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + wl1.c(this.c, fo0.d(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "Pick(track=" + this.a + ", score=" + this.b + ", offsetMs=" + this.c + ", titleOnly=" + this.d + ")";
    }
}
