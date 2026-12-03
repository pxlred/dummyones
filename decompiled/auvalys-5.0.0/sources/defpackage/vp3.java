package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vp3 extends vt8 implements v13 {
    public /* synthetic */ float i0;

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((vp3) o((ek1) obj2, Float.valueOf(((Number) obj).floatValue()))).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        vp3 vp3Var = new vp3(2, ek1Var);
        vp3Var.i0 = ((Number) obj).floatValue();
        return vp3Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        x32.R(obj);
        return Boolean.valueOf(this.i0 > 0.0f);
    }
}
