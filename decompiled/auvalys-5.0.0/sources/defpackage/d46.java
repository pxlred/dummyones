package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d46 extends vt8 implements x13 {
    public /* synthetic */ float i0;
    public final /* synthetic */ b86 j0;
    public final /* synthetic */ um k0;
    public final /* synthetic */ im1 l0;
    public final /* synthetic */ zq5 m0;
    public final /* synthetic */ um n0;
    public final /* synthetic */ um o0;
    public final /* synthetic */ zq5 p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d46(b86 b86Var, um umVar, im1 im1Var, zq5 zq5Var, um umVar2, um umVar3, zq5 zq5Var2, ek1 ek1Var) {
        super(3, ek1Var);
        this.j0 = b86Var;
        this.k0 = umVar;
        this.l0 = im1Var;
        this.m0 = zq5Var;
        this.n0 = umVar2;
        this.o0 = umVar3;
        this.p0 = zq5Var2;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj2).floatValue();
        um umVar = this.o0;
        zq5 zq5Var = this.p0;
        d46 d46Var = new d46(this.j0, this.k0, this.l0, this.m0, this.n0, umVar, zq5Var, (ek1) obj3);
        d46Var.i0 = fFloatValue;
        dj9 dj9Var = dj9.a;
        d46Var.q(dj9Var);
        return dj9Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        float f = this.i0;
        x32.R(obj);
        w02.f(this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, f);
        return dj9.a;
    }
}
