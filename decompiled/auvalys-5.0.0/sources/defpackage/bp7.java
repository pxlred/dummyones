package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bp7 {
    public final float a;
    public final long b;
    public final hq2 c;

    public bp7(float f, long j, hq2 hq2Var) {
        this.a = f;
        this.b = j;
        this.c = hq2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bp7)) {
            return false;
        }
        bp7 bp7Var = (bp7) obj;
        return this.a == bp7Var.a && qd9.a(this.b, bp7Var.b) && tt3.o0(this.c, bp7Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + wl1.c(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "ScaleConfig(scale=" + this.a + ", transformOrigin=" + qd9.b(this.b) + ", animationSpec=" + this.c + ")";
    }
}
