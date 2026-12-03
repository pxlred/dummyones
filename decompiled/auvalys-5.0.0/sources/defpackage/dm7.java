package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dm7 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ km7 k0;
    public final /* synthetic */ float l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dm7(km7 km7Var, float f, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = km7Var;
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
        return ((dm7) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        float f = this.l0;
        km7 km7Var = this.k0;
        switch (b) {
            case 0:
                return new dm7(km7Var, f, ek1Var, (byte) 0);
            case 1:
                return new dm7(km7Var, f, ek1Var, (byte) 1);
            case 2:
                return new dm7(km7Var, f, ek1Var, (byte) 2);
            default:
                return new dm7(km7Var, f, ek1Var, (byte) 3);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        float f = this.l0;
        jm1 jm1Var = jm1.X;
        km7 km7Var = this.k0;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    cm7 cm7Var = new cm7(km7Var, (byte) 0);
                    this.j0 = true;
                    if (km7Var.e(f, cm7Var, this) == jm1Var) {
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
                    cm7 cm7Var2 = new cm7(km7Var, (byte) 1);
                    this.j0 = true;
                    if (km7Var.e(f, cm7Var2, this) == jm1Var) {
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
                    float fH = km7Var.b.h();
                    cm7 cm7Var3 = new cm7(km7Var, (byte) 3);
                    this.j0 = true;
                    if (km7Var.g(fH, f, cm7Var3, this) == jm1Var) {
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
                    float fH2 = km7Var.a.h();
                    cm7 cm7Var4 = new cm7(km7Var, (byte) 4);
                    this.j0 = true;
                    if (km7Var.g(fH2, f, cm7Var4, this) == jm1Var) {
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
