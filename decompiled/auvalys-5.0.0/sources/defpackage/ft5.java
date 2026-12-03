package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ft5 extends vt8 implements h13 {
    public boolean i0;
    public final /* synthetic */ um j0;
    public final /* synthetic */ int k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ft5(um umVar, int i, ek1 ek1Var) {
        super(1, ek1Var);
        this.j0 = umVar;
        this.k0 = i;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        return new ft5(this.j0, this.k0, (ek1) obj).q(dj9.a);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        boolean z = this.i0;
        if (!z) {
            x32.R(obj);
            Float f = new Float(this.k0);
            li8 li8VarF0 = rw.f0(0.86f, 380.0f, null, 4);
            this.i0 = true;
            Object objB = um.b(this.j0, f, li8VarF0, null, null, this, 12);
            jm1 jm1Var = jm1.X;
            if (objB == jm1Var) {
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
