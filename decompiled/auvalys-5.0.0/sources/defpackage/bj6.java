package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bj6 extends vt8 implements v13 {
    public boolean i0;
    public final /* synthetic */ ej6 j0;
    public final /* synthetic */ f13 k0;
    public final /* synthetic */ float l0;
    public final /* synthetic */ qo m0;
    public final /* synthetic */ float n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj6(ej6 ej6Var, f13 f13Var, float f, qo qoVar, float f2, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = ej6Var;
        this.k0 = f13Var;
        this.l0 = f;
        this.m0 = qoVar;
        this.n0 = f2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((bj6) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new bj6(this.j0, this.k0, this.l0, this.m0, this.n0, ek1Var);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        ej6 ej6Var = this.j0;
        um umVar = ej6Var.b;
        boolean z = this.i0;
        f13 f13Var = this.k0;
        try {
            if (!z) {
                x32.R(obj);
                aj6 aj6Var = new aj6(ej6Var, this.l0, this.m0, this.n0, null);
                this.i0 = true;
                obj = k02.u(this, aj6Var);
                jm1 jm1Var = jm1.X;
                if (obj == jm1Var) {
                    return jm1Var;
                }
            } else {
                if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
            }
            if (((Number) umVar.e()).floatValue() <= 0.001f) {
                ej6Var.h();
                ej6Var.f();
            }
            f13Var.a();
            return dj9.a;
        } catch (Throwable th) {
            if (((Number) umVar.e()).floatValue() <= 0.001f) {
                ej6Var.h();
                ej6Var.f();
            }
            f13Var.a();
            throw th;
        }
    }
}
