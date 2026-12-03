package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ve extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ xe k0;
    public final /* synthetic */ float l0;
    public final /* synthetic */ qo m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ve(xe xeVar, float f, qo qoVar, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.k0 = xeVar;
        this.l0 = f;
        this.m0 = qoVar;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new ve(this.k0, this.l0, this.m0, ek1Var, (byte) 0).q(dj9Var);
            default:
                return new ve(this.k0, this.l0, this.m0, ek1Var, (byte) 1).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        float f = this.l0;
        xe xeVar = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    um umVar = xeVar.o0;
                    Float f2 = new Float(f);
                    this.j0 = true;
                    Object objB = um.b(umVar, f2, this.m0, null, null, this, 12);
                    if (objB == jm1Var) {
                        break;
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            default:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    um umVar2 = xeVar.o0;
                    Float f3 = new Float(f);
                    this.j0 = true;
                    Object objB2 = um.b(umVar2, f3, this.m0, null, null, this, 12);
                    if (objB2 == jm1Var) {
                        break;
                    }
                } else if (!z2) {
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
}
