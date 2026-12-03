package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kn2 {
    public final float a;
    public final hq2 b;

    public kn2(float f, hq2 hq2Var) {
        this.a = f;
        this.b = hq2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kn2)) {
            return false;
        }
        kn2 kn2Var = (kn2) obj;
        return this.a == kn2Var.a && tt3.o0(this.b, kn2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "FadeConfig(alpha=" + this.a + ", animationSpec=" + this.b + ")";
    }
}
