package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a74 {
    public final int a;
    public final int b;
    public final boolean c;

    public a74(int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a74)) {
            return false;
        }
        a74 a74Var = (a74) obj;
        return this.a == a74Var.a && this.b == a74Var.b && this.c == a74Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + fo0.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return u06.t(u06.u("BidiRun(start=", this.a, ", end=", this.b, ", isRtl="), this.c, ")");
    }
}
