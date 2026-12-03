package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class it4 implements f13 {
    public final /* synthetic */ boolean X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ oc9 Z;
    public final /* synthetic */ im1 h0;
    public final /* synthetic */ zq5 i0;
    public final /* synthetic */ zq5 j0;
    public final /* synthetic */ v13 k0;
    public final /* synthetic */ t98 l0;

    public it4(boolean z, boolean z2, oc9 oc9Var, im1 im1Var, zq5 zq5Var, zq5 zq5Var2, v13 v13Var, t98 t98Var) {
        this.X = z;
        this.Y = z2;
        this.Z = oc9Var;
        this.h0 = im1Var;
        this.i0 = zq5Var;
        this.j0 = zq5Var2;
        this.k0 = v13Var;
        this.l0 = t98Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        zq5 zq5Var = this.i0;
        if (((String) zq5Var.getValue()) == null && !this.X && !this.Y) {
            oc9 oc9Var = this.Z;
            zq5Var.setValue(oc9Var.a);
            this.j0.setValue(null);
            rr5.Y(this.h0, null, null, new cj(this.k0, oc9Var, this.l0, this.j0, this.i0, (ek1) null, (byte) 11), 3);
        }
        return dj9.a;
    }
}
