package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rm5 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ float n0;
    public final /* synthetic */ boolean o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rm5(xe xeVar, float f, boolean z, zq5 zq5Var, zq5 zq5Var2, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 2;
        this.k0 = xeVar;
        this.n0 = f;
        this.o0 = z;
        this.l0 = zq5Var;
        this.m0 = zq5Var2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((rm5) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.m0;
        Object obj3 = this.l0;
        switch (b) {
            case 0:
                rm5 rm5Var = new rm5((aq5) obj3, (um) obj2, this.n0, this.o0, ek1Var, (byte) 0);
                rm5Var.k0 = obj;
                return rm5Var;
            case 1:
                rm5 rm5Var2 = new rm5((aq5) obj3, (um) obj2, this.n0, this.o0, ek1Var, (byte) 1);
                rm5Var2.k0 = obj;
                return rm5Var2;
            default:
                return new rm5((xe) this.k0, this.n0, this.o0, (zq5) obj3, (zq5) obj2, ek1Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws Throwable {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.m0;
        jm1 jm1Var = jm1.X;
        Object obj3 = this.l0;
        switch (b) {
            case 0:
                im1 im1Var = (im1) this.k0;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    f28 f28Var = ((aq5) obj3).a;
                    qm5 qm5Var = new qm5(im1Var, (um) obj2, this.n0, this.o0, (byte) 0);
                    this.k0 = null;
                    this.j0 = true;
                    f28Var.a(qm5Var, this);
                    break;
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
            case 1:
                im1 im1Var2 = (im1) this.k0;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    f28 f28Var2 = ((aq5) obj3).a;
                    qm5 qm5Var2 = new qm5(im1Var2, (um) obj2, this.n0, this.o0, (byte) 1);
                    this.k0 = null;
                    this.j0 = true;
                    f28Var2.a(qm5Var2, this);
                    break;
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
            default:
                zq5 zq5Var = (zq5) obj3;
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    xe xeVar = (xe) this.k0;
                    xp5 xp5Var = aa9.a;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (((dy5) zq5Var.getValue()).a >> 32));
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (((dy5) zq5Var.getValue()).a & 4294967295L));
                    long j = ((ms3) ((zq5) obj2).getValue()).a;
                    y88 y88Var = new y88(0);
                    this.j0 = true;
                    if (aa9.w(xeVar, fIntBitsToFloat, fIntBitsToFloat2, this.n0, this.o0, j, y88Var, this) == jm1Var) {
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
        }
        return jm1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rm5(aq5 aq5Var, um umVar, float f, boolean z, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = aq5Var;
        this.m0 = umVar;
        this.n0 = f;
        this.o0 = z;
    }
}
