package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m57 implements n57 {
    public final double X;

    public m57(double d) {
        this.X = d;
    }

    @Override // defpackage.n57
    public final float c(float f) {
        return (float) o42.r0(f, this.X);
    }

    @Override // defpackage.n57
    public final float d(float f) {
        return (float) o42.r0(f, 1.0d / this.X);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m57) && Double.compare(this.X, ((m57) obj).X) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.X);
    }

    public final String toString() {
        return "GammaTransferFunctions(gamma=" + this.X + ')';
    }
}
