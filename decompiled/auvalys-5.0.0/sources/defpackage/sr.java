package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sr extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ aj0 k0;
    public final /* synthetic */ bq l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sr(aj0 aj0Var, bq bqVar, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = aj0Var;
        this.l0 = bqVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((sr) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        bq bqVar = this.l0;
        aj0 aj0Var = this.k0;
        switch (b) {
            case 0:
                return new sr(aj0Var, bqVar, ek1Var, (byte) 0);
            default:
                return new sr(aj0Var, bqVar, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        bq bqVar = this.l0;
        jm1 jm1Var = jm1.X;
        aj0 aj0Var = this.k0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    js2 js2VarQ0 = aj0Var.q0(jj1.a);
                    js2 js2VarQ02 = aj0Var.q0(jj1.b);
                    rr rrVar = new rr(3, null, (byte) 0);
                    h6 h6Var = new h6(bqVar, (byte) 2);
                    this.j0 = true;
                    Object objS = y76.s(this, h6Var, i40.i0, new ct2(rrVar, (ek1) null, (byte) 4), new js2[]{js2VarQ0, js2VarQ02});
                    if (objS != jm1Var) {
                        objS = dj9Var;
                    }
                    if (objS == jm1Var) {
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
                    js2 js2VarQ03 = aj0Var.q0(ij1.a);
                    js2 js2VarQ04 = aj0Var.q0(ij1.b);
                    rr rrVar2 = new rr(3, null, (byte) 1);
                    h6 h6Var2 = new h6(bqVar, (byte) 5);
                    this.j0 = true;
                    Object objS2 = y76.s(this, h6Var2, i40.i0, new ct2(rrVar2, (ek1) null, (byte) 4), new js2[]{js2VarQ03, js2VarQ04});
                    if (objS2 != jm1Var) {
                        objS2 = dj9Var;
                    }
                    if (objS2 == jm1Var) {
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
