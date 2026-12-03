package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t15 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ boolean k0;
    public final /* synthetic */ Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t15(Object obj, boolean z, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.k0 = z;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        boolean z = this.k0;
        Object obj2 = this.l0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new t15((u15) obj2, z, ek1Var, (byte) 0).q(dj9Var);
            default:
                return new t15((bq) obj2, z, ek1Var, (byte) 1).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        boolean z = this.k0;
        Object obj2 = this.l0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z2 = this.j0;
                if (z2) {
                    if (z2) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                um umVar = ((u15) obj2).b;
                Float f = new Float(z ? 1.0f : 0.0f);
                this.j0 = true;
                Object objB = um.b(umVar, f, u15.p, null, null, this, 12);
                return objB == jm1Var ? jm1Var : objB;
            default:
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    this.j0 = true;
                    if (rw8.a.h((bq) obj2, true, z, this) == jm1Var) {
                        return jm1Var;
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
