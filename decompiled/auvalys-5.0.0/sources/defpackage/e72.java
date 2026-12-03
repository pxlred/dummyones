package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e72 implements ul1 {
    public final float a;

    public e72(float f) {
        this.a = f;
    }

    @Override // defpackage.ul1
    public final float a(long j, r02 r02Var) {
        return r02Var.D0(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e72) && d72.b(this.a, ((e72) obj).a);
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.a + ".dp)";
    }
}
