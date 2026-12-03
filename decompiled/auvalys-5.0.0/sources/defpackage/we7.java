package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class we7 implements zh4 {
    public final /* synthetic */ nh4 X;
    public final /* synthetic */ ad7 Y;
    public final /* synthetic */ im1 Z;
    public final /* synthetic */ nh4 h0;
    public final /* synthetic */ dt0 i0;
    public final /* synthetic */ or5 j0;
    public final /* synthetic */ v13 k0;

    public we7(nh4 nh4Var, ad7 ad7Var, im1 im1Var, nh4 nh4Var2, dt0 dt0Var, or5 or5Var, v13 v13Var) {
        this.X = nh4Var;
        this.Y = ad7Var;
        this.Z = im1Var;
        this.h0 = nh4Var2;
        this.i0 = dt0Var;
        this.j0 = or5Var;
        this.k0 = v13Var;
    }

    @Override // defpackage.zh4
    public final void j(bi4 bi4Var, nh4 nh4Var) {
        nh4 nh4Var2 = this.X;
        ad7 ad7Var = this.Y;
        if (nh4Var == nh4Var2) {
            ad7Var.X = rr5.Y(this.Z, null, null, new re(this.j0, this.k0, (ek1) null, (byte) 15), 3);
            return;
        }
        if (nh4Var == this.h0) {
            t14 t14Var = (t14) ad7Var.X;
            if (t14Var != null) {
                t14Var.j(null);
            }
            ad7Var.X = null;
        }
        if (nh4Var == nh4.ON_DESTROY) {
            this.i0.u(dj9.a);
        }
    }
}
