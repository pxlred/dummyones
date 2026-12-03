package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yv0 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 1;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ bw0 l0;
    public final /* synthetic */ ks2 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yv0(bw0 bw0Var, ks2 ks2Var, Object obj, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = bw0Var;
        this.m0 = ks2Var;
        this.k0 = obj;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((yv0) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        ks2 ks2Var = this.m0;
        bw0 bw0Var = this.l0;
        switch (b) {
            case 0:
                return new yv0(bw0Var, ks2Var, this.k0, ek1Var);
            default:
                yv0 yv0Var = new yv0(bw0Var, ks2Var, ek1Var);
                yv0Var.k0 = obj;
                return yv0Var;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    x13 x13Var = this.l0.i0;
                    Object obj2 = this.k0;
                    this.j0 = true;
                    if (x13Var.d(this.m0, obj2, this) == jm1Var) {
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
            default:
                im1 im1Var = (im1) this.k0;
                boolean z2 = this.j0;
                if (!z2) {
                    ad7 ad7VarE = yf9.e(obj);
                    bw0 bw0Var = this.l0;
                    js2 js2Var = bw0Var.h0;
                    aw0 aw0Var = new aw0(ad7VarE, im1Var, bw0Var, this.m0, (byte) 0);
                    this.k0 = null;
                    this.j0 = true;
                    if (js2Var.a(aw0Var, this) == jm1Var) {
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
        }
        return jm1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yv0(bw0 bw0Var, ks2 ks2Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = bw0Var;
        this.m0 = ks2Var;
    }
}
