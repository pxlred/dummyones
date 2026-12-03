package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vh4 implements zh4, im1 {
    public final ei4 X;
    public final zl1 Y;

    public vh4(ei4 ei4Var, zl1 zl1Var) {
        zl1Var.getClass();
        this.X = ei4Var;
        this.Y = zl1Var;
        if (ei4Var.i == oh4.X) {
            y12.K(zl1Var, null);
        }
    }

    @Override // defpackage.im1
    public final zl1 H() {
        return this.Y;
    }

    @Override // defpackage.zh4
    public final void j(bi4 bi4Var, nh4 nh4Var) {
        ei4 ei4Var = this.X;
        if (ei4Var.i.compareTo(oh4.X) <= 0) {
            ei4Var.f(this);
            y12.K(this.Y, null);
        }
    }
}
