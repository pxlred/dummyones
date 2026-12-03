package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class da0 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ um k0;
    public final /* synthetic */ float l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ da0(um umVar, float f, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = umVar;
        this.l0 = f;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((da0) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        float f = this.l0;
        um umVar = this.k0;
        switch (b) {
            case 0:
                return new da0(umVar, f, ek1Var, (byte) 0);
            case 1:
                return new da0(umVar, f, ek1Var, (byte) 1);
            case 2:
                return new da0(umVar, f, ek1Var, (byte) 2);
            case 3:
                return new da0(umVar, f, ek1Var, (byte) 3);
            case 4:
                return new da0(umVar, f, ek1Var, (byte) 4);
            case 5:
                return new da0(umVar, f, ek1Var, (byte) 5);
            case 6:
                return new da0(umVar, f, ek1Var, (byte) 6);
            case 7:
                return new da0(umVar, f, ek1Var, (byte) 7);
            case 8:
                return new da0(umVar, f, ek1Var, (byte) 8);
            default:
                return new da0(umVar, f, ek1Var, (byte) 9);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        um umVar = this.k0;
        dj9 dj9Var = dj9.a;
        float f = this.l0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    Float f2 = new Float(f);
                    um umVar2 = this.k0;
                    zg9 zg9Var = ((Number) umVar2.e()).floatValue() < f ? xw9.a : xw9.b;
                    this.j0 = true;
                    if (um.b(umVar2, f2, zg9Var, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    Float f3 = new Float(v62.A(((Number) umVar.e()).floatValue() + f, -300.0f, 300.0f));
                    this.j0 = true;
                    if (umVar.g(this, f3) == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 2:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    Float f4 = new Float(f);
                    this.j0 = true;
                    if (umVar.g(this, f4) == jm1Var) {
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
            case 3:
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    Float f5 = new Float(f);
                    li8 li8VarF0 = rw.f0(0.6f, 900.0f, null, 4);
                    this.j0 = true;
                    if (um.b(this.k0, f5, li8VarF0, null, null, this, 12) == jm1Var) {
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
            case 4:
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    Float f6 = new Float(f);
                    this.j0 = true;
                    if (umVar.g(this, f6) == jm1Var) {
                        break;
                    }
                } else if (!z5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 5:
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    Float f7 = new Float(((Number) umVar.e()).floatValue() + f);
                    this.j0 = true;
                    if (umVar.g(this, f7) == jm1Var) {
                        break;
                    }
                } else if (!z6) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 6:
                boolean z7 = this.j0;
                if (!z7) {
                    x32.R(obj);
                    float fFloatValue = ((Number) umVar.e()).floatValue() + f;
                    if (fFloatValue < 0.0f) {
                        fFloatValue = 0.0f;
                    }
                    Float f8 = new Float(fFloatValue);
                    this.j0 = true;
                    if (umVar.g(this, f8) == jm1Var) {
                        break;
                    }
                } else if (!z7) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 7:
                boolean z8 = this.j0;
                if (!z8) {
                    x32.R(obj);
                    Float f9 = new Float(f);
                    this.j0 = true;
                    if (umVar.g(this, f9) == jm1Var) {
                        break;
                    }
                } else if (!z8) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 8:
                boolean z9 = this.j0;
                if (!z9) {
                    x32.R(obj);
                    Float f10 = new Float(f);
                    li8 li8VarF02 = rw.f0(0.62f, 1100.0f, null, 4);
                    this.j0 = true;
                    if (um.b(this.k0, f10, li8VarF02, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z9) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            default:
                boolean z10 = this.j0;
                if (!z10) {
                    x32.R(obj);
                    Float f11 = new Float(f);
                    li8 li8VarF03 = rw.f0(0.6f, 900.0f, null, 4);
                    this.j0 = true;
                    if (um.b(this.k0, f11, li8VarF03, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z10) {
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
