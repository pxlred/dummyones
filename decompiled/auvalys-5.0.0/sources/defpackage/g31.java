package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g31 implements in7 {
    public final in7 X;
    public boolean Y;
    public final /* synthetic */ h31 Z;

    public g31(h31 h31Var, in7 in7Var) {
        this.Z = h31Var;
        this.X = in7Var;
    }

    @Override // defpackage.in7
    public final int I(yq3 yq3Var, ut1 ut1Var, int i) {
        h31 h31Var = this.Z;
        if (h31Var.i()) {
            return -3;
        }
        if (this.Y) {
            ut1Var.Y = 4;
            return -4;
        }
        long jN = h31Var.n();
        int I = this.X.I(yq3Var, ut1Var, i);
        if (h31Var.i0 != -9223372036854775807L && I != -3) {
            h31Var.i0 = -9223372036854775807L;
        }
        if (I != -5) {
            long j = h31Var.k0;
            if (j == Long.MIN_VALUE || ((I != -4 || ut1Var.k0 < j) && !(I == -3 && jN == Long.MIN_VALUE && !ut1Var.j0))) {
                return I;
            }
            ut1Var.d();
            ut1Var.Y = 4;
            this.Y = true;
            return -4;
        }
        long j2 = h31Var.j0;
        long j3 = h31Var.k0;
        jx2 jx2Var = (jx2) yq3Var.Z;
        jx2Var.getClass();
        int i2 = jx2Var.K;
        int i3 = jx2Var.J;
        if (i3 != 0 || i2 != 0) {
            if (j2 != 0) {
                i3 = 0;
            }
            if (j3 != Long.MIN_VALUE) {
                i2 = 0;
            }
            ix2 ix2VarA = jx2Var.a();
            ix2VarA.I = i3;
            ix2VarA.J = i2;
            yq3Var.Z = new jx2(ix2VarA);
        }
        return -5;
    }

    @Override // defpackage.in7
    public final boolean h() {
        return !this.Z.i() && this.X.h();
    }

    @Override // defpackage.in7
    public final void i() {
        this.X.i();
    }

    @Override // defpackage.in7
    public final int m(long j) {
        if (this.Z.i()) {
            return -3;
        }
        return this.X.m(j);
    }
}
