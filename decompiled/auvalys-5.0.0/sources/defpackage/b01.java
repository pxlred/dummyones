package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b01 extends vt8 implements v13 {
    public final /* synthetic */ v05 i0;
    public final /* synthetic */ ty0 j0;
    public final /* synthetic */ long k0;
    public final /* synthetic */ long l0;
    public final /* synthetic */ r02 m0;
    public final /* synthetic */ String[] n0;
    public final /* synthetic */ zq5 o0;
    public final /* synthetic */ zq5 p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b01(v05 v05Var, ty0 ty0Var, long j, long j2, r02 r02Var, String[] strArr, zq5 zq5Var, zq5 zq5Var2, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = v05Var;
        this.j0 = ty0Var;
        this.k0 = j;
        this.l0 = j2;
        this.m0 = r02Var;
        this.n0 = strArr;
        this.o0 = zq5Var;
        this.p0 = zq5Var2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((b01) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new b01(this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, ek1Var);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        x32.R(obj);
        c21 c21Var = new c21(this.j0, (z11) this.o0.getValue());
        q8 q8Var = new q8(this.p0, (byte) 11);
        v05 v05Var = this.i0;
        return new g76(v05Var, new f01(v05Var, c21Var, this.k0, this.l0, this.m0, this.n0, q8Var));
    }
}
