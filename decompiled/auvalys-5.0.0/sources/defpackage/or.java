package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class or extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ aj0 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ or(aj0 aj0Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = aj0Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                return ((or) o(ek1Var, im1Var)).q(dj9Var);
            case 1:
                return ((or) o(ek1Var, im1Var)).q(dj9Var);
            case 2:
                ((or) o(ek1Var, im1Var)).q(dj9Var);
                return jm1.X;
            default:
                return ((or) o(ek1Var, im1Var)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        aj0 aj0Var = this.k0;
        switch (b) {
            case 0:
                return new or(aj0Var, ek1Var, (byte) 0);
            case 1:
                return new or(aj0Var, ek1Var, (byte) 1);
            case 2:
                return new or(aj0Var, ek1Var, (byte) 2);
            default:
                return new or(aj0Var, ek1Var, (byte) 3);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        aj0 aj0Var = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (z) {
                    if (z) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                js2 js2VarQ0 = aj0Var.q0(cz4.b);
                a7 a7Var = a7.h0;
                this.j0 = true;
                return js2VarQ0.a(a7Var, this) == jm1Var ? jm1Var : dj9Var;
            case 1:
                boolean z2 = this.j0;
                if (z2) {
                    if (z2) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                js2 js2VarQ02 = aj0Var.q0(dg6.e);
                js2 js2VarQ03 = aj0Var.q0(dg6.f);
                lg4 lg4Var = new lg4(3, null, (byte) 2);
                a7 a7Var2 = a7.q0;
                this.j0 = true;
                Object objS = y76.s(this, a7Var2, i40.i0, new ct2(lg4Var, (ek1) null, (byte) 4), new js2[]{js2VarQ02, js2VarQ03});
                if (objS != jm1Var) {
                    objS = dj9Var;
                }
                return objS == jm1Var ? jm1Var : dj9Var;
            case 2:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    y67 y67Var = (y67) aj0Var.Z;
                    bj bjVar = new bj(aj0Var, (byte) 12);
                    this.j0 = true;
                    if (y67Var.X.a(bjVar, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                ju1.j();
                return null;
            default:
                boolean z4 = this.j0;
                if (z4) {
                    if (z4) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                js2 js2VarJ = ((is1) ((cj4) aj0Var.X).X).j();
                this.j0 = true;
                Object objU = y12.U(js2VarJ, this);
                return objU == jm1Var ? jm1Var : objU;
        }
    }
}
