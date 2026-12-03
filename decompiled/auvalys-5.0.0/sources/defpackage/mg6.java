package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mg6 extends vt8 implements z13 {
    public /* synthetic */ xn8 i0;
    public /* synthetic */ xn8 j0;
    public /* synthetic */ boolean k0;
    public /* synthetic */ boolean l0;

    @Override // defpackage.z13
    public final Object m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
        mg6 mg6Var = new mg6(5, (ek1) obj5);
        mg6Var.i0 = (xn8) obj;
        mg6Var.j0 = (xn8) obj2;
        mg6Var.k0 = zBooleanValue;
        mg6Var.l0 = zBooleanValue2;
        return mg6Var.q(dj9.a);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        xn8 xn8Var = this.i0;
        xn8 xn8Var2 = this.j0;
        boolean z = this.k0;
        boolean z2 = this.l0;
        x32.R(obj);
        return r55.Z(xn8Var, xn8Var2, Boolean.valueOf(z), Boolean.valueOf(z2));
    }
}
