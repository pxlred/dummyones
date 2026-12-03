package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p98 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ v13 l0;
    public final /* synthetic */ zq5 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p98(v13 v13Var, zq5 zq5Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = v13Var;
        this.m0 = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((p98) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                p98 p98Var = new p98(this.l0, this.m0, ek1Var, (byte) 0);
                p98Var.k0 = obj;
                return p98Var;
            case 1:
                p98 p98Var2 = new p98(this.l0, this.m0, ek1Var, (byte) 1);
                p98Var2.k0 = obj;
                return p98Var2;
            case 2:
                p98 p98Var3 = new p98(this.l0, this.m0, ek1Var, (byte) 2);
                p98Var3.k0 = obj;
                return p98Var3;
            case 3:
                p98 p98Var4 = new p98(this.l0, this.m0, ek1Var, (byte) 3);
                p98Var4.k0 = obj;
                return p98Var4;
            default:
                p98 p98Var5 = new p98(this.l0, this.m0, ek1Var, (byte) 4);
                p98Var5.k0 = obj;
                return p98Var5;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.m0;
        v13 v13Var = this.l0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    fw6 fw6Var = new fw6(zq5Var, ((im1) this.k0).H());
                    this.j0 = true;
                    if (v13Var.l(fw6Var, this) == jm1Var) {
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
                    fw6 fw6Var2 = new fw6(zq5Var, ((im1) this.k0).H());
                    this.j0 = true;
                    if (v13Var.l(fw6Var2, this) == jm1Var) {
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
                    fw6 fw6Var3 = new fw6(zq5Var, ((im1) this.k0).H());
                    this.j0 = true;
                    if (v13Var.l(fw6Var3, this) == jm1Var) {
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
                    fw6 fw6Var4 = new fw6(zq5Var, ((im1) this.k0).H());
                    this.j0 = true;
                    if (v13Var.l(fw6Var4, this) == jm1Var) {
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
                    fw6 fw6Var5 = new fw6(zq5Var, ((im1) this.k0).H());
                    this.j0 = true;
                    if (v13Var.l(fw6Var5, this) == jm1Var) {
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
