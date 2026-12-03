package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u04 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 1;
    public s57 j0;
    public bq k0;
    public byte l0;
    public final /* synthetic */ bq m0;
    public final /* synthetic */ oc9 n0;
    public final /* synthetic */ boolean o0;
    public final /* synthetic */ zq5 p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u04(bq bqVar, oc9 oc9Var, boolean z, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = bqVar;
        this.n0 = oc9Var;
        this.o0 = z;
        this.p0 = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((u04) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new u04(this.m0, this.o0, this.n0, this.p0, ek1Var);
            default:
                return new u04(this.m0, this.n0, this.o0, this.p0, ek1Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
    
        if (r12 == r6) goto L19;
     */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        s57 s57Var;
        s57 s57Var2;
        xb8 xb8Var;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        boolean z = this.o0;
        oc9 oc9Var = this.n0;
        zq5 zq5Var = this.p0;
        jm1 jm1Var = jm1.X;
        bq bqVar = this.m0;
        switch (b) {
            case 0:
                byte b2 = this.l0;
                if (b2 == 0) {
                    x32.R(obj);
                    s57Var = s57.C0;
                    this.j0 = s57Var;
                    this.k0 = bqVar;
                    this.l0 = (byte) 1;
                    obj = kz7.C(bqVar, oc9Var, zq5Var, this);
                    if (obj != jm1Var) {
                    }
                    break;
                } else if (b2 == 1) {
                    bqVar = this.k0;
                    s57Var = this.j0;
                    x32.R(obj);
                } else if (b2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                this.j0 = null;
                this.k0 = null;
                this.l0 = (byte) 2;
                if (s57Var.M(bqVar, r55.Y(obj), !z, this) != jm1Var) {
                }
                break;
            default:
                byte b3 = this.l0;
                if (b3 == 0) {
                    x32.R(obj);
                    s57Var2 = s57.C0;
                    xb8Var = (xb8) zq5Var.getValue();
                    if (xb8Var == null) {
                        this.j0 = s57Var2;
                        this.k0 = bqVar;
                        this.l0 = (byte) 1;
                        obj = s57Var2.R(bqVar, oc9Var, this);
                        break;
                    } else {
                        this.j0 = null;
                        this.k0 = null;
                        this.l0 = (byte) 2;
                        if (s57Var2.N(bqVar, r55.Y(xb8Var), !z, this) != jm1Var) {
                        }
                    }
                    break;
                } else if (b3 == 1) {
                    bqVar = this.k0;
                    s57Var2 = this.j0;
                    x32.R(obj);
                } else if (b3 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                xb8Var = (xb8) obj;
                this.j0 = null;
                this.k0 = null;
                this.l0 = (byte) 2;
                if (s57Var2.N(bqVar, r55.Y(xb8Var), !z, this) != jm1Var) {
                }
                break;
        }
        return jm1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u04(bq bqVar, boolean z, oc9 oc9Var, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = bqVar;
        this.o0 = z;
        this.n0 = oc9Var;
        this.p0 = zq5Var;
    }
}
