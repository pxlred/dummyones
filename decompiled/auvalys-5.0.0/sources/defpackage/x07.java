package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x07 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ a17 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x07(a17 a17Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = a17Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((x07) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        a17 a17Var = this.k0;
        switch (b) {
            case 0:
                return new x07(a17Var, ek1Var, (byte) 0);
            default:
                return new x07(a17Var, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        jm1 jm1Var = jm1.X;
        a17 a17Var = this.k0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    b17 b17Var = a17Var.x0;
                    float f = a17Var.u0 ? 1.0f : 0.0f;
                    this.j0 = true;
                    Object objG = b17Var.a.g(this, new Float(f));
                    if (objG != jm1Var) {
                        objG = dj9Var;
                    }
                    if (objG == jm1Var) {
                        break;
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
            default:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    if (!a17Var.x0.a.f()) {
                        b17 b17Var2 = a17Var.x0;
                        float fH = a17Var.A0.h() / a17Var.x1();
                        this.j0 = true;
                        Object objG2 = b17Var2.a.g(this, new Float(fH));
                        if (objG2 != jm1Var) {
                            objG2 = dj9Var;
                        }
                        if (objG2 == jm1Var) {
                            break;
                        }
                    }
                } else if (!z2) {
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
