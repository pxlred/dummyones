package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q0 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ s0 k0;
    public final /* synthetic */ gv6 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q0(s0 s0Var, gv6 gv6Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = s0Var;
        this.l0 = gv6Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((q0) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        gv6 gv6Var = this.l0;
        s0 s0Var = this.k0;
        switch (b) {
            case 0:
                return new q0(s0Var, gv6Var, ek1Var, (byte) 0);
            case 1:
                return new q0(s0Var, gv6Var, ek1Var, (byte) 1);
            case 2:
                return new q0(s0Var, gv6Var, ek1Var, (byte) 2);
            default:
                return new q0(s0Var, gv6Var, ek1Var, (byte) 3);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        gv6 gv6Var = this.l0;
        s0 s0Var = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    aq5 aq5Var = s0Var.u0;
                    if (aq5Var != null) {
                        fv6 fv6Var = new fv6(gv6Var);
                        this.j0 = true;
                        if (aq5Var.a(fv6Var, this) == jm1Var) {
                            break;
                        }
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
                    aq5 aq5Var2 = s0Var.u0;
                    if (aq5Var2 != null) {
                        fv6 fv6Var2 = new fv6(gv6Var);
                        this.j0 = true;
                        if (aq5Var2.a(fv6Var2, this) == jm1Var) {
                            break;
                        }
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
                    aq5 aq5Var3 = s0Var.u0;
                    if (aq5Var3 != null) {
                        this.j0 = true;
                        if (aq5Var3.a(gv6Var, this) == jm1Var) {
                            break;
                        }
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
                    aq5 aq5Var4 = s0Var.u0;
                    if (aq5Var4 != null) {
                        hv6 hv6Var = new hv6(gv6Var);
                        this.j0 = true;
                        if (aq5Var4.a(hv6Var, this) == jm1Var) {
                            break;
                        }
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
