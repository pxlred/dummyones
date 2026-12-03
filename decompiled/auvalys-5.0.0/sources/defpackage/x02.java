package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x02 implements r02 {
    public final float X;
    public final float Y;
    public final tw2 Z;

    public x02(float f, float f2, tw2 tw2Var) {
        this.X = f;
        this.Y = f2;
        this.Z = tw2Var;
    }

    @Override // defpackage.r02
    public final long H(float f) {
        return hk8.m(4294967296L, this.Z.a(f));
    }

    @Override // defpackage.r02
    public final float Q(long j) {
        if (f89.a(e89.b(j), 4294967296L)) {
            return this.Z.b(e89.c(j));
        }
        qi0.p("Only Sp can convert to Px");
        return 0.0f;
    }

    @Override // defpackage.r02
    public final float a() {
        return this.X;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x02)) {
            return false;
        }
        x02 x02Var = (x02) obj;
        return Float.compare(this.X, x02Var.X) == 0 && Float.compare(this.Y, x02Var.Y) == 0 && this.Z.equals(x02Var.Z);
    }

    public final int hashCode() {
        return this.Z.hashCode() + yf9.b(this.Y, Float.hashCode(this.X) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbP = wl1.p("DensityWithConverter(density=", this.X, ", fontScale=", this.Y, ", converter=");
        sbP.append(this.Z);
        sbP.append(")");
        return sbP.toString();
    }

    @Override // defpackage.r02
    public final float w0() {
        return this.Y;
    }
}
