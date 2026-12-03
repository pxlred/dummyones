package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h99 implements in7 {
    public final in7 X;
    public final long Y;

    public h99(in7 in7Var, long j) {
        this.X = in7Var;
        this.Y = j;
    }

    @Override // defpackage.in7
    public final int I(yq3 yq3Var, ut1 ut1Var, int i) {
        int I = this.X.I(yq3Var, ut1Var, i);
        if (I == -4) {
            ut1Var.k0 += this.Y;
        }
        return I;
    }

    @Override // defpackage.in7
    public final boolean h() {
        return this.X.h();
    }

    @Override // defpackage.in7
    public final void i() {
        this.X.i();
    }

    @Override // defpackage.in7
    public final int m(long j) {
        return this.X.m(j - this.Y);
    }
}
