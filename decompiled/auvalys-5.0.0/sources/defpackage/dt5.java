package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dt5 extends vt8 implements v13 {
    public boolean i0;
    public final /* synthetic */ zt5 j0;
    public final /* synthetic */ um k0;
    public final /* synthetic */ zq5 l0;
    public final /* synthetic */ zq5 m0;
    public final /* synthetic */ zq5 n0;
    public final /* synthetic */ im1 o0;
    public final /* synthetic */ um p0;
    public final /* synthetic */ um q0;
    public final /* synthetic */ um r0;
    public final /* synthetic */ um s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt5(zt5 zt5Var, um umVar, zq5 zq5Var, zq5 zq5Var2, zq5 zq5Var3, im1 im1Var, um umVar2, um umVar3, um umVar4, um umVar5, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = zt5Var;
        this.k0 = umVar;
        this.l0 = zq5Var;
        this.m0 = zq5Var2;
        this.n0 = zq5Var3;
        this.o0 = im1Var;
        this.p0 = umVar2;
        this.q0 = umVar3;
        this.r0 = umVar4;
        this.s0 = umVar5;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((dt5) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new dt5(this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, ek1Var);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        t14 t14Var;
        b86 b86Var = this.j0.c;
        boolean z = this.i0;
        if (!z) {
            x32.R(obj);
            if (!ot5.f(this.l0)) {
                Integer num = (Integer) this.m0.getValue();
                int iH = b86Var.h();
                if ((num == null || num.intValue() != iH) && (((t14Var = (t14) this.n0.getValue()) == null || !t14Var.d()) && ((Number) this.k0.e()).floatValue() != b86Var.h())) {
                    int iH2 = b86Var.h();
                    this.i0 = true;
                    Object objD = ot5.d(this.m0, this.k0, this.l0, this.o0, this.p0, this.q0, this.r0, this.s0, iH2, this);
                    jm1 jm1Var = jm1.X;
                    if (objD == jm1Var) {
                        return jm1Var;
                    }
                }
            }
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }
}
