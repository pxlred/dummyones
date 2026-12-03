package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rs1 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public final /* synthetic */ xs1 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rs1(xs1 xs1Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = xs1Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((rs1) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        xs1 xs1Var = this.k0;
        switch (b) {
            case 0:
                return new rs1(xs1Var, ek1Var, (byte) 0);
            default:
                return new rs1(xs1Var, ek1Var, (byte) 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        if (r10 == r4) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0098, code lost:
    
        if (r10.a(r0, r9) == r4) goto L42;
     */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        byte b = this.i0;
        jm1 jm1Var = jm1.X;
        xs1 xs1Var = this.k0;
        switch (b) {
            case 0:
                byte b2 = this.j0;
                dj9 dj9Var = dj9.a;
                if (b2 == 0) {
                    x32.R(obj);
                    aj0 aj0Var = xs1Var.l0;
                    this.j0 = (byte) 1;
                    Object objG = ((ed1) aj0Var.Y).g(this);
                    if (objG != jm1Var) {
                        objG = dj9Var;
                    }
                    if (objG != jm1Var) {
                    }
                    return jm1Var;
                }
                if (b2 != 1) {
                    if (b2 == 2) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                js2 js2VarW = w02.w(xs1Var.b().c, -1);
                bj bjVar = new bj(xs1Var, (byte) 5);
                this.j0 = (byte) 2;
                break;
            default:
                ys1 ys1Var = xs1Var.k0;
                byte b3 = this.j0;
                try {
                    if (b3 == 0) {
                        x32.R(obj);
                        if (ys1Var.b() instanceof up2) {
                            return ys1Var.b();
                        }
                        this.j0 = (byte) 1;
                        if (xs1Var.e(this) != jm1Var) {
                        }
                        return jm1Var;
                    }
                    if (b3 != 1) {
                        if (b3 == 2) {
                            x32.R(obj);
                            return (lj8) obj;
                        }
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    this.j0 = (byte) 2;
                    obj = xs1Var.f(false, this);
                    break;
                } catch (Throwable th) {
                    return new r67(th, -1);
                }
        }
    }
}
