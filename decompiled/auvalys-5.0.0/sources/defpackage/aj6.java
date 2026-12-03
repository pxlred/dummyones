package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class aj6 extends vt8 implements h13 {
    public boolean i0;
    public final /* synthetic */ ej6 j0;
    public final /* synthetic */ float k0;
    public final /* synthetic */ qo l0;
    public final /* synthetic */ float m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj6(ej6 ej6Var, float f, qo qoVar, float f2, ek1 ek1Var) {
        super(1, ek1Var);
        this.j0 = ej6Var;
        this.k0 = f;
        this.l0 = qoVar;
        this.m0 = f2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        qo qoVar = this.l0;
        float f = this.m0;
        return new aj6(this.j0, this.k0, qoVar, f, (ek1) obj).q(dj9.a);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        boolean z = this.i0;
        if (z) {
            if (z) {
                x32.R(obj);
                return obj;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        um umVar = this.j0.b;
        Float f = new Float(this.k0);
        Float f2 = new Float(this.m0);
        this.i0 = true;
        Object objB = um.b(umVar, f, this.l0, f2, null, this, 8);
        jm1 jm1Var = jm1.X;
        return objB == jm1Var ? jm1Var : objB;
    }
}
