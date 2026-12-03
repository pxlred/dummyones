package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fr1 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public boolean j0;
    public final /* synthetic */ boolean k0;
    public final /* synthetic */ boolean l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fr1(ek1 ek1Var, h13 h13Var, lj7 lj7Var, boolean z, boolean z2) {
        super(2, ek1Var);
        this.m0 = lj7Var;
        this.k0 = z;
        this.l0 = z2;
        this.n0 = h13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((fr1) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.n0;
        Object obj3 = this.m0;
        switch (b) {
            case 0:
                return new fr1(ek1Var, (h13) obj2, (lj7) obj3, this.k0, this.l0);
            default:
                return new fr1(ek1Var, (uz4) obj3, (ed1) obj2, this.k0, this.l0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        boolean zBooleanValue;
        switch (this.i0) {
            case 0:
                jm1 jm1Var = jm1.X;
                boolean z = this.j0;
                if (z) {
                    if (z) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                lj7 lj7Var = (lj7) this.m0;
                boolean z2 = this.k0;
                hr1 hr1Var = new hr1(null, (h13) this.n0, lj7Var, this.l0, z2);
                this.j0 = true;
                Object objL = lj7Var.l(z2, hr1Var, this);
                return objL == jm1Var ? jm1Var : objL;
            default:
                jm1 jm1Var2 = jm1.X;
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    pz1 pz1Var = ((uz4) this.m0).o0;
                    if (pz1Var == null) {
                        zBooleanValue = false;
                        uz4 uz4Var = (uz4) this.m0;
                        if (zBooleanValue) {
                            uz4Var.i0 = this.k0;
                            if (!this.k0) {
                                ((uz4) this.m0).k0.set(0);
                                ((uz4) this.m0).j0 = false;
                                uz4 uz4Var2 = (uz4) this.m0;
                                uz4Var2.c(uz4Var2.l0, -1);
                            }
                            uz4 uz4Var3 = (uz4) this.m0;
                            if (uz4Var3.Z != null) {
                                if (this.k0) {
                                    uz4Var3.c(uz4Var3.l0, 0);
                                }
                                boolean z4 = this.l0;
                                uz4 uz4Var4 = (uz4) this.m0;
                                ed1 ed1Var = uz4Var4.n0;
                                if (z4) {
                                    if (ed1Var != null) {
                                        wl1.u(ed1Var, "There is a new enableLowLightBoost being set");
                                    }
                                    uz4Var4.n0 = null;
                                } else if (ed1Var != null) {
                                    sg0.h0((ed1) this.n0, ed1Var);
                                }
                                uz4 uz4Var5 = (uz4) this.m0;
                                uz4Var5.n0 = (ed1) this.n0;
                                oj8 oj8Var = uz4Var5.X;
                                Integer num = this.k0 ? new Integer(6) : null;
                                synchronized (oj8Var.h0) {
                                    oj8Var.p0 = num;
                                }
                                oj8Var.f().n0(new kk((ed1) this.n0, (byte) 5));
                                ed1 ed1Var2 = (ed1) this.n0;
                                ed1Var2.n0(new yf4(ed1Var2, (uz4) this.m0, (byte) 15));
                            } else {
                                wl1.u((ed1) this.n0, "Camera is not active.");
                            }
                        } else {
                            uz4Var.c(uz4Var.l0, -1);
                            ((ed1) this.n0).q0(new IllegalStateException("Low Light Boost is disabled when expected frame rate range exceeds 30."));
                        }
                        return dj9.a;
                    }
                    this.j0 = true;
                    obj = pz1Var.h0(this);
                    if (obj == jm1Var2) {
                        return jm1Var2;
                    }
                } else {
                    if (!z3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                zBooleanValue = ((Boolean) obj).booleanValue();
                uz4 uz4Var6 = (uz4) this.m0;
                if (zBooleanValue) {
                }
                return dj9.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fr1(ek1 ek1Var, uz4 uz4Var, ed1 ed1Var, boolean z, boolean z2) {
        super(2, ek1Var);
        this.m0 = uz4Var;
        this.n0 = ed1Var;
        this.k0 = z;
        this.l0 = z2;
    }
}
