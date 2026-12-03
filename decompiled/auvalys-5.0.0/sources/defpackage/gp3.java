package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gp3 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ hp3 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gp3(hp3 hp3Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = hp3Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((gp3) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        hp3 hp3Var = this.k0;
        switch (b) {
            case 0:
                return new gp3(hp3Var, ek1Var, (byte) 0);
            case 1:
                return new gp3(hp3Var, ek1Var, (byte) 1);
            case 2:
                return new gp3(hp3Var, ek1Var, (byte) 2);
            default:
                return new gp3(hp3Var, ek1Var, (byte) 3);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws Throwable {
        byte b = this.i0;
        hp3 hp3Var = this.k0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    um umVar = hp3Var.C0;
                    if (umVar != null) {
                        r49 r49VarV = hp3Var.B0;
                        if (r49VarV == null) {
                            r49VarV = s57.v(((h75) dt1.M(hp3Var, j75.b)).a, (t79) dt1.M(hp3Var, u79.a));
                        }
                        p81 p81Var = new p81(r49VarV.d(hp3Var.u0, hp3Var.v0, hp3Var.z0));
                        qo qoVarC = hp3Var.u0 ? d6.C(((h75) dt1.M(hp3Var, j75.b)).d, 4) : rw.e0();
                        this.j0 = true;
                        obj = um.b(umVar, p81Var, qoVarC, null, null, this, 12);
                        if (obj == jm1Var) {
                            break;
                        }
                    }
                    break;
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
            case 1:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    um umVar2 = hp3Var.E0;
                    d72 d72Var = new d72((hp3Var.z0 && hp3Var.u0) ? hp3Var.x0 : hp3Var.y0);
                    qo qoVarC2 = hp3Var.u0 ? d6.C(((h75) dt1.M(hp3Var, j75.b)).d, 1) : rw.e0();
                    this.j0 = true;
                    if (um.b(umVar2, d72Var, qoVarC2, null, null, this, 12) == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                break;
            case 2:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    this.j0 = true;
                    hp3Var.v1(this);
                    break;
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
            default:
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    this.j0 = true;
                    hp3Var.v1(this);
                    break;
                } else if (!z4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
        }
        return jm1Var;
    }
}
