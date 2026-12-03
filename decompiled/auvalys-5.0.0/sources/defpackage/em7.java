package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class em7 extends vt8 implements v13 {
    public /* synthetic */ Object i0;
    public final /* synthetic */ float j0;
    public final /* synthetic */ float k0;
    public final /* synthetic */ km7 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public em7(float f, float f2, km7 km7Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = f;
        this.k0 = f2;
        this.l0 = km7Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        em7 em7Var = (em7) o((ek1) obj2, (im1) obj);
        dj9 dj9Var = dj9.a;
        em7Var.q(dj9Var);
        return dj9Var;
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        em7 em7Var = new em7(this.j0, this.k0, this.l0, ek1Var);
        em7Var.i0 = obj;
        return em7Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        im1 im1Var = (im1) this.i0;
        x32.R(obj);
        float f = this.j0;
        ek1 ek1Var = null;
        km7 km7Var = this.l0;
        if (f != 0.0f) {
            rr5.Y(im1Var, null, null, new dm7(km7Var, f, ek1Var, (byte) 0), 3);
        }
        float f2 = this.k0;
        if (f2 != 0.0f) {
            rr5.Y(im1Var, null, null, new dm7(km7Var, f2, ek1Var, (byte) 1), 3);
        }
        return dj9.a;
    }
}
