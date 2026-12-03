package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zi5 extends vt8 implements x13 {
    public /* synthetic */ int i0;
    public /* synthetic */ boolean j0;
    public final /* synthetic */ int k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zi5(int i, ek1 ek1Var) {
        super(3, ek1Var);
        this.k0 = i;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        zi5 zi5Var = new zi5(this.k0, (ek1) obj3);
        zi5Var.i0 = iIntValue;
        zi5Var.j0 = zBooleanValue;
        return zi5Var.q(dj9.a);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        int i = this.i0;
        boolean z = this.j0;
        x32.R(obj);
        return Boolean.valueOf(i >= this.k0 || z);
    }
}
