package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ht2 extends vt8 implements v13 {
    public /* synthetic */ int i0;

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((ht2) o((ek1) obj2, Integer.valueOf(((Number) obj).intValue()))).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        ht2 ht2Var = new ht2(2, ek1Var);
        ht2Var.i0 = ((Number) obj).intValue();
        return ht2Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        int i = this.i0;
        x32.R(obj);
        return Boolean.valueOf(i > 0);
    }
}
