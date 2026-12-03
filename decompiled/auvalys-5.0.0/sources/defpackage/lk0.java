package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lk0 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ nk0 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lk0(nk0 nk0Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = nk0Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Throwable {
        byte b = this.i0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((lk0) o(ek1Var, im1Var)).q(dj9Var);
                return jm1Var;
            case 1:
                ((lk0) o(ek1Var, im1Var)).q(dj9Var);
                return jm1Var;
            default:
                return ((lk0) o(ek1Var, im1Var)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        nk0 nk0Var = this.k0;
        switch (b) {
            case 0:
                return new lk0(nk0Var, ek1Var, (byte) 0);
            case 1:
                return new lk0(nk0Var, ek1Var, (byte) 1);
            default:
                return new lk0(nk0Var, ek1Var, (byte) 2);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws Throwable {
        uv9 uv9Var;
        nu0 nu0Var;
        Object objA;
        byte b = 1;
        switch (this.i0) {
            case 0:
                jm1 jm1Var = jm1.X;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    nk0 nk0Var = this.k0;
                    y67 y67Var = nk0Var.j.k0;
                    kk0 kk0Var = new kk0(nk0Var, (byte) 0);
                    this.j0 = true;
                    if (y67Var.X.a(kk0Var, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                ju1.j();
                return null;
            case 1:
                jm1 jm1Var2 = jm1.X;
                boolean z2 = this.j0;
                if (z2) {
                    if (z2) {
                        throw wl1.d(obj);
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                nk0 nk0Var2 = this.k0;
                w67 w67Var = nk0Var2.j.m0;
                kk0 kk0Var2 = new kk0(nk0Var2, b);
                this.j0 = true;
                w67Var.X.a(kk0Var2, this);
                return jm1Var2;
            default:
                jm1 jm1Var3 = jm1.X;
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    nk0 nk0Var3 = this.k0;
                    this.j0 = true;
                    int i = nk0.H;
                    ad7 ad7Var = new ad7();
                    synchronized (nk0Var3.r) {
                        uv9Var = nk0Var3.z;
                        nu0Var = nk0Var3.A;
                        ad7Var.X = nu0Var;
                    }
                    if (uv9Var == null || nu0Var == null || (objA = uv9Var.i.a(new dk0(ad7Var, nk0Var3, b), this)) != jm1Var3) {
                        objA = dj9.a;
                    }
                    if (objA == jm1Var3) {
                        return jm1Var3;
                    }
                } else {
                    if (!z3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
        }
    }
}
