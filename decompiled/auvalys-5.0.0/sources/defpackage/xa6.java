package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xa6 implements ul1 {
    public final float a;

    public xa6(float f) {
        this.a = f;
        if (f < 0.0f || f > 100.0f) {
            jq3.a("The percent should be in the range of [0, 100]");
        }
    }

    @Override // defpackage.ul1
    public final float a(long j, r02 r02Var) {
        return (this.a / 100.0f) * f68.b(j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xa6) && Float.compare(this.a, ((xa6) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.a + "%)";
    }
}
