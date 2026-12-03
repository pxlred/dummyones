package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cj6 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ ej6 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cj6(ej6 ej6Var, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = ej6Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        ej6 ej6Var = this.k0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new cj6(ej6Var, ek1Var, (byte) 0).q(dj9Var);
            default:
                return new cj6(ej6Var, ek1Var, (byte) 1).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        jm1 jm1Var = jm1.X;
        ej6 ej6Var = this.k0;
        switch (b) {
            case 0:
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
                um umVar = ej6Var.b;
                Float f = new Float(ej6Var.d());
                li8 li8Var = ej6Var.v;
                this.j0 = true;
                Object objB = um.b(umVar, f, li8Var, null, null, this, 12);
                return objB == jm1Var ? jm1Var : objB;
            default:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    um umVar2 = ej6Var.b;
                    Float f2 = new Float(0.0f);
                    li8 li8Var2 = ej6Var.u;
                    this.j0 = true;
                    if (um.b(umVar2, f2, li8Var2, null, null, this, 12) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
        }
    }
}
