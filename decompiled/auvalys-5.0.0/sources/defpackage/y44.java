package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y44 {
    public final int a;
    public final boolean b;

    public y44(int i, boolean z) {
        this.a = i;
        this.b = z;
        if (i < 0 || i >= 12) {
            qi0.n("Failed requirement.");
            throw null;
        }
    }

    public final y44 a(int i) {
        char[] cArr = np5.a;
        return new y44(np5.d(this.a + i), this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y44)) {
            return false;
        }
        y44 y44Var = (y44) obj;
        return this.a == y44Var.a && this.b == y44Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Key(tonic=" + this.a + ", minor=" + this.b + ")";
    }
}
