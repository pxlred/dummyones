package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ua1 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ va1 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ua1(va1 va1Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = va1Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((ua1) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        va1 va1Var = this.k0;
        switch (b) {
            case 0:
                return new ua1(va1Var, ek1Var, (byte) 0);
            case 1:
                return new ua1(va1Var, ek1Var, (byte) 1);
            default:
                return new ua1(va1Var, ek1Var, (byte) 2);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        va1 va1Var = this.k0;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    long jC = ((cu9) dt1.M(va1Var, jg1.v)).c();
                    this.j0 = true;
                    if (s38.z0(jC, this) == jm1Var) {
                        break;
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                f13 f13Var = va1Var.O0;
                if (f13Var != null) {
                    f13Var.a();
                }
                if (va1Var.P0) {
                    ((de6) ((z83) dt1.M(va1Var, jg1.m))).a(0);
                }
                va1Var.W0 = true;
                yi8 yi8Var = va1Var.U0;
                if (yi8Var != null) {
                    yi8Var.j(null);
                }
                va1Var.U0 = null;
                va1Var.T0 = null;
                break;
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    long jC2 = ((cu9) dt1.M(va1Var, jg1.v)).c();
                    this.j0 = true;
                    if (s38.z0(jC2, this) == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                f13 f13Var2 = va1Var.O0;
                if (f13Var2 != null) {
                    f13Var2.a();
                }
                if (va1Var.P0) {
                    ((de6) ((z83) dt1.M(va1Var, jg1.m))).a(0);
                }
                va1Var.d1 = true;
                yi8 yi8Var2 = va1Var.b1;
                if (yi8Var2 != null) {
                    yi8Var2.j(null);
                }
                va1Var.b1 = null;
                va1Var.a1 = null;
                break;
            default:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    long jC3 = ((cu9) dt1.M(va1Var, jg1.v)).c();
                    this.j0 = true;
                    if (s38.z0(jC3, this) == jm1Var) {
                        break;
                    }
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                f13 f13Var3 = va1Var.O0;
                if (f13Var3 != null) {
                    f13Var3.a();
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
