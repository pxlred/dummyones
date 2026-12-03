package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mt5 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ um k0;
    public final /* synthetic */ boolean l0;
    public final /* synthetic */ boolean m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mt5(um umVar, boolean z, boolean z2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = umVar;
        this.l0 = z;
        this.m0 = z2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((mt5) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new mt5(this.k0, this.l0, this.m0, ek1Var, (byte) 0);
            default:
                return new mt5(this.k0, this.l0, this.m0, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        boolean z = this.m0;
        boolean z2 = this.l0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    Float f = new Float((z2 && z) ? 1.0f : 0.0f);
                    li8 li8Var = new li8(0.5f, 300.0f, new Float(0.001f));
                    this.j0 = true;
                    if (um.b(this.k0, f, li8Var, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            default:
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    Float f2 = new Float(z2 ? 1.0f : 0.68f);
                    li8 li8VarF0 = rw.f0(z ? 0.46f : 0.62f, 380.0f, null, 4);
                    this.j0 = true;
                    if (um.b(this.k0, f2, li8VarF0, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
        }
        return jm1Var;
    }
}
