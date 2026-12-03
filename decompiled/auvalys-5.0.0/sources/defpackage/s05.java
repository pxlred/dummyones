package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s05 extends vt8 implements x13 {
    public /* synthetic */ float i0;
    public final /* synthetic */ v05 j0;
    public final /* synthetic */ im1 k0;
    public final /* synthetic */ u45 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s05(v05 v05Var, im1 im1Var, u45 u45Var, ek1 ek1Var) {
        super(3, ek1Var);
        this.j0 = v05Var;
        this.k0 = im1Var;
        this.l0 = u45Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj2).floatValue();
        im1 im1Var = this.k0;
        u45 u45Var = this.l0;
        s05 s05Var = new s05(this.j0, im1Var, u45Var, (ek1) obj3);
        s05Var.i0 = fFloatValue;
        dj9 dj9Var = dj9.a;
        s05Var.q(dj9Var);
        return dj9Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        float f = this.i0;
        x32.R(obj);
        v05 v05Var = this.j0;
        v05Var.M = false;
        rr5.Y(this.k0, null, null, new vd4((Object) v05Var, (Object) this.l0, f, (ek1) null, (byte) 1), 3);
        return dj9.a;
    }
}
