package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j04 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ bq k0;
    public final /* synthetic */ String l0;
    public final /* synthetic */ zq5 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j04(bq bqVar, String str, zq5 zq5Var, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = bqVar;
        this.l0 = str;
        this.m0 = zq5Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new j04(this.k0, this.l0, this.m0, ek1Var, (byte) 0).q(dj9Var);
            case 1:
                return new j04(this.k0, this.l0, this.m0, ek1Var, (byte) 1).q(dj9Var);
            case 2:
                return new j04(this.k0, this.l0, this.m0, ek1Var, (byte) 2).q(dj9Var);
            case 3:
                return new j04(this.k0, this.l0, this.m0, ek1Var, (byte) 3).q(dj9Var);
            default:
                return new j04(this.k0, this.l0, this.m0, ek1Var, (byte) 4).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        zq5 zq5Var = this.m0;
        String str = this.l0;
        bq bqVar = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    this.j0 = true;
                    Object objT = kz7.t(bqVar, str, zq5Var, this);
                    if (objT == jm1Var) {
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
                    this.j0 = true;
                    Object objT2 = kz7.t(bqVar, str, zq5Var, this);
                    if (objT2 == jm1Var) {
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
                    this.j0 = true;
                    Object objT3 = kz7.t(bqVar, str, zq5Var, this);
                    if (objT3 == jm1Var) {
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
                    this.j0 = true;
                    Object objT4 = kz7.t(bqVar, str, zq5Var, this);
                    if (objT4 == jm1Var) {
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
                    this.j0 = true;
                    Object objS = kz7.s(bqVar, str, zq5Var, this);
                    if (objS == jm1Var) {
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
