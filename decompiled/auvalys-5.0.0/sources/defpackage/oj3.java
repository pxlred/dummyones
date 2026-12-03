package defpackage;

import com.materialkolor.ktx.ImageBitmapKt;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oj3 extends vt8 implements v13 {
    public final /* synthetic */ lj3 i0;
    public final /* synthetic */ int j0;
    public final /* synthetic */ long k0;
    public final /* synthetic */ boolean l0;
    public final /* synthetic */ int m0;
    public final /* synthetic */ zq5 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj3(lj3 lj3Var, int i, long j, boolean z, int i2, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = lj3Var;
        this.j0 = i;
        this.k0 = j;
        this.l0 = z;
        this.m0 = i2;
        this.n0 = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        oj3 oj3Var = (oj3) o((ek1) obj2, (im1) obj);
        dj9 dj9Var = dj9.a;
        oj3Var.q(dj9Var);
        return dj9Var;
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new oj3(this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, ek1Var);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        x32.R(obj);
        this.n0.setValue(ImageBitmapKt.m54themeColorsXOJAsU(this.i0, this.j0, this.k0, this.l0, this.m0));
        return dj9.a;
    }
}
