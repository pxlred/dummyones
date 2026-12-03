package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ch0 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public final /* synthetic */ um k0;
    public final /* synthetic */ float l0;
    public final /* synthetic */ boolean m0;
    public final /* synthetic */ ws3 n0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ch0(um umVar, float f, boolean z, Object obj, ws3 ws3Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = umVar;
        this.l0 = f;
        this.m0 = z;
        this.o0 = obj;
        this.n0 = ws3Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((ch0) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.o0;
        switch (b) {
            case 0:
                return new ch0(this.k0, this.l0, this.m0, (dh0) obj2, this.n0, ek1Var, (byte) 0);
            default:
                return new ch0(this.k0, this.l0, this.m0, (mb9) obj2, this.n0, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        ws3 ws3Var = this.n0;
        boolean z = this.m0;
        jm1 jm1Var = jm1.X;
        um umVar = this.k0;
        float f = this.l0;
        ws3 nu2Var = null;
        switch (b) {
            case 0:
                byte b2 = this.j0;
                if (b2 == 0) {
                    x32.R(obj);
                    if (!d72.b(((d72) umVar.f.getValue()).X, f)) {
                        if (z) {
                            float f2 = ((d72) umVar.f.getValue()).X;
                            if (d72.b(f2, 0.0f)) {
                                nu2Var = new gv6(0L);
                            } else if (d72.b(f2, 1.0f)) {
                                nu2Var = new ff3();
                            } else if (d72.b(f2, 0.0f)) {
                                nu2Var = new nu2();
                            }
                            this.j0 = (byte) 2;
                            if (kd2.a(umVar, f, nu2Var, ws3Var, this) != jm1Var) {
                            }
                        } else {
                            d72 d72Var = new d72(f);
                            this.j0 = (byte) 1;
                            if (umVar.g(this, d72Var) != jm1Var) {
                            }
                        }
                        break;
                    }
                } else if (b2 != 1 && b2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            default:
                byte b3 = this.j0;
                if (b3 == 0) {
                    x32.R(obj);
                    if (!d72.b(((d72) umVar.f.getValue()).X, f)) {
                        if (z) {
                            float f3 = ((d72) umVar.f.getValue()).X;
                            if (d72.b(f3, 0.0f)) {
                                nu2Var = new gv6(0L);
                            } else if (d72.b(f3, 1.0f)) {
                                nu2Var = new ff3();
                            } else if (d72.b(f3, 0.0f)) {
                                nu2Var = new nu2();
                            }
                            this.j0 = (byte) 2;
                            if (kd2.a(umVar, f, nu2Var, ws3Var, this) != jm1Var) {
                            }
                        } else {
                            d72 d72Var2 = new d72(f);
                            this.j0 = (byte) 1;
                            if (umVar.g(this, d72Var2) != jm1Var) {
                            }
                        }
                        break;
                    }
                } else if (b3 != 1 && b3 != 2) {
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
