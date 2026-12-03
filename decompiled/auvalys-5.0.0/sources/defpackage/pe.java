package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pe extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ th6 k0;
    public final /* synthetic */ fc5 l0;
    public final /* synthetic */ f13 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pe(th6 th6Var, fc5 fc5Var, f13 f13Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = th6Var;
        this.l0 = fc5Var;
        this.m0 = f13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((pe) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new pe(this.k0, this.l0, this.m0, ek1Var, (byte) 0);
            default:
                return new pe(this.k0, this.l0, this.m0, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        f13 f13Var = this.m0;
        fc5 fc5Var = this.l0;
        jm1 jm1Var = jm1.X;
        th6 th6Var = this.k0;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    if (th6Var.b() != null && fc5Var == null) {
                        f13Var.a();
                    }
                    if (th6Var.b() == null) {
                        this.j0 = true;
                        if (s38.z0(3000L, this) == jm1Var) {
                            break;
                        }
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                if (th6Var.b() == null || th6Var.c() == null) {
                    f13Var.a();
                    break;
                }
                break;
            default:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    if (th6Var.b() != null && fc5Var == null) {
                        this.j0 = true;
                        if (s38.z0(1500L, this) == jm1Var) {
                            break;
                        }
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                if (th6Var.c() == null) {
                    f13Var.a();
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
