package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z94 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ ca4 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z94(ca4 ca4Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = ca4Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((z94) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        ca4 ca4Var = this.k0;
        switch (b) {
            case 0:
                return new z94(ca4Var, ek1Var, (byte) 0);
            case 1:
                return new z94(ca4Var, ek1Var, (byte) 1);
            case 2:
                return new z94(ca4Var, ek1Var, (byte) 2);
            case 3:
                return new z94(ca4Var, ek1Var, (byte) 3);
            default:
                return new z94(ca4Var, ek1Var, (byte) 4);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        ca4 ca4Var = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    um umVar = ca4Var.q;
                    Float f = new Float(1.0f);
                    this.j0 = true;
                    if (umVar.g(this, f) == jm1Var) {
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
                    um umVar2 = ca4Var.p;
                    ms3 ms3Var = new ms3(0L);
                    this.j0 = true;
                    if (umVar2.g(this, ms3Var) == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                ca4Var.d(0L);
                ca4Var.h.setValue(Boolean.FALSE);
                break;
            case 2:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    um umVar3 = ca4Var.p;
                    this.j0 = true;
                    if (umVar3.h(this) == jm1Var) {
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
                    um umVar4 = ca4Var.q;
                    this.j0 = true;
                    if (umVar4.h(this) == jm1Var) {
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
            default:
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    um umVar5 = ca4Var.q;
                    this.j0 = true;
                    if (umVar5.h(this) == jm1Var) {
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
        }
        return jm1Var;
    }
}
