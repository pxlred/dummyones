package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jo1 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ um k0;
    public final /* synthetic */ f13 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jo1(um umVar, f13 f13Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = umVar;
        this.l0 = f13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((jo1) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        f13 f13Var = this.l0;
        um umVar = this.k0;
        switch (b) {
            case 0:
                return new jo1(umVar, f13Var, ek1Var, (byte) 0);
            case 1:
                return new jo1(umVar, f13Var, ek1Var, (byte) 1);
            default:
                return new jo1(umVar, f13Var, ek1Var, (byte) 2);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        f13 f13Var = this.l0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    Float f = new Float(0.0f);
                    zg9 zg9VarH0 = rw.h0(130, 0, null, 6);
                    this.j0 = true;
                    if (um.b(this.k0, f, zg9VarH0, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                f13Var.a();
                break;
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    Float f2 = new Float(0.0f);
                    zg9 zg9VarH02 = rw.h0(200, 0, null, 6);
                    this.j0 = true;
                    if (um.b(this.k0, f2, zg9VarH02, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                f13Var.a();
                break;
            default:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    Float f3 = new Float(0.0f);
                    zg9 zg9VarH03 = rw.h0(350, 0, null, 6);
                    this.j0 = true;
                    if (um.b(this.k0, f3, zg9VarH03, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                f13Var.a();
                break;
        }
        return dj9Var;
    }
}
