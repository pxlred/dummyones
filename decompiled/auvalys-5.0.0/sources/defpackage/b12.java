package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b12 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ c12 k0;
    public final /* synthetic */ z02 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b12(c12 c12Var, z02 z02Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = c12Var;
        this.l0 = z02Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((b12) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        z02 z02Var = this.l0;
        c12 c12Var = this.k0;
        switch (b) {
            case 0:
                return new b12(c12Var, z02Var, ek1Var, (byte) 0);
            case 1:
                return new b12(c12Var, z02Var, ek1Var, (byte) 1);
            default:
                return new b12(c12Var, z02Var, ek1Var, (byte) 2);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        z02 z02Var = this.l0;
        c12 c12Var = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    um umVar = c12Var.a;
                    Float f = new Float(z02Var.a);
                    zg9 zg9VarH0 = rw.h0(320, 0, null, 6);
                    this.j0 = true;
                    if (um.b(umVar, f, zg9VarH0, null, null, this, 12) == jm1Var) {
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
                    um umVar2 = c12Var.b;
                    Float f2 = new Float(z02Var.b);
                    li8 li8VarF0 = rw.f0(1.0f, 300.0f, null, 4);
                    this.j0 = true;
                    if (um.b(umVar2, f2, li8VarF0, null, null, this, 12) == jm1Var) {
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
            default:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    um umVar3 = c12Var.c;
                    Float f3 = new Float(z02Var.c);
                    zg9 zg9VarH02 = rw.h0(420, 0, null, 6);
                    this.j0 = true;
                    if (um.b(umVar3, f3, zg9VarH02, null, null, this, 12) == jm1Var) {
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
        }
        return jm1Var;
    }
}
