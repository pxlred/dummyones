package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wm4 extends vt8 implements v13 {
    public boolean i0;
    public /* synthetic */ Object j0;
    public final /* synthetic */ vn6 k0;
    public final /* synthetic */ eu8 l0;
    public final /* synthetic */ zq5 m0;
    public final /* synthetic */ float n0;
    public final /* synthetic */ float o0;
    public final /* synthetic */ z83 p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wm4(vn6 vn6Var, eu8 eu8Var, zq5 zq5Var, float f, float f2, z83 z83Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = vn6Var;
        this.l0 = eu8Var;
        this.m0 = zq5Var;
        this.n0 = f;
        this.o0 = f2;
        this.p0 = z83Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((wm4) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        wm4 wm4Var = new wm4(this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, ek1Var);
        wm4Var.j0 = obj;
        return wm4Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        im1 im1Var = (im1) this.j0;
        boolean z = this.i0;
        if (!z) {
            ad7 ad7VarE = yf9.e(obj);
            final eu8 eu8Var = this.l0;
            ac4 ac4Var = new ac4(ad7VarE, eu8Var, (byte) 5);
            y40 y40Var = new y40((Object) eu8Var, (Object) ad7VarE, (Object) im1Var, (Object) this.m0, (byte) 22);
            wz3 wz3Var = new wz3(eu8Var, ad7VarE, im1Var, (byte) 11);
            final float f = this.n0;
            final float f2 = this.o0;
            final z83 z83Var = this.p0;
            v13 v13Var = new v13() { // from class: vm4
                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj3) {
                    rn6 rn6Var = (rn6) obj2;
                    float fFloatValue = ((Float) obj3).floatValue();
                    eu8 eu8Var2 = eu8Var;
                    float f3 = eu8Var2.b + fFloatValue;
                    if (f3 < 0.0f) {
                        f3 = 0.0f;
                    }
                    eu8Var2.b = f3;
                    float fExp = (1.0f - ((float) Math.exp((-f3) / r2))) * f;
                    if (fExp > 0.0f) {
                        rn6Var.a();
                    }
                    boolean z2 = fExp >= f2;
                    if (z2 && !eu8Var2.c) {
                        ((de6) z83Var).a(9);
                    }
                    eu8Var2.c = z2;
                    eu8Var2.a.i(fExp);
                    return dj9.a;
                }
            };
            this.j0 = null;
            this.i0 = true;
            Object objU = kz7.U(this.k0, ac4Var, y40Var, wz3Var, v13Var, this);
            jm1 jm1Var = jm1.X;
            if (objU == jm1Var) {
                return jm1Var;
            }
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }
}
