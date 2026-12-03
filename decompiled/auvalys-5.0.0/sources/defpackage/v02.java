package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v02 implements r02 {
    public final float X;
    public final float Y;

    public v02(float f, float f2) {
        this.X = f;
        this.Y = f2;
    }

    @Override // defpackage.r02
    public final float a() {
        return this.X;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v02)) {
            return false;
        }
        v02 v02Var = (v02) obj;
        return Float.compare(this.X, v02Var.X) == 0 && Float.compare(this.Y, v02Var.Y) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.Y) + (Float.hashCode(this.X) * 31);
    }

    public final String toString() {
        return "DensityImpl(density=" + this.X + ", fontScale=" + this.Y + ")";
    }

    @Override // defpackage.r02
    public final float w0() {
        return this.Y;
    }
}
