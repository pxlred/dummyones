package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j66 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ v66 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j66(v66 v66Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = v66Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((j66) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new j66(this.k0, ek1Var, (byte) 0);
            case 1:
                return new j66(this.k0, ek1Var, (byte) 1);
            default:
                return new j66(this.k0, ek1Var, (byte) 2);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object objF;
        Object objF2;
        byte b = this.i0;
        v66 v66Var = this.k0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    this.j0 = true;
                    j3 j3Var = w66.a;
                    if (v66Var.k() - 1 < 0 || (objF = v66Var.f(v66Var.k() - 1, rw.f0(0.0f, 0.0f, null, 7), this)) != jm1Var) {
                        objF = dj9Var;
                    }
                    if (objF == jm1Var) {
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    this.j0 = true;
                    j3 j3Var2 = w66.a;
                    if (v66Var.k() + 1 >= v66Var.n() || (objF2 = v66Var.f(v66Var.k() + 1, rw.f0(0.0f, 0.0f, null, 7), this)) != jm1Var) {
                        objF2 = dj9Var;
                    }
                    if (objF2 == jm1Var) {
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
            default:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    this.j0 = true;
                    vl vlVar = new vl(2, ek1Var, (byte) 9);
                    v66Var.getClass();
                    Object objS = v66.s(v66Var, fr5.X, vlVar, this);
                    if (objS != jm1Var) {
                        objS = dj9Var;
                    }
                    if (objS == jm1Var) {
                    }
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
        }
        return dj9Var;
    }
}
