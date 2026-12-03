package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wd4 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ float k0;
    public final /* synthetic */ Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wd4(Object obj, float f, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.k0 = f;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((wd4) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new wd4((v13) this.l0, this.k0, ek1Var, (byte) 0);
            default:
                return new wd4((ej6) this.l0, this.k0, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        float f = this.k0;
        jm1 jm1Var = jm1.X;
        Object obj2 = this.l0;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    Float f2 = new Float(f);
                    this.j0 = true;
                    if (((v13) obj2).l(f2, this) == jm1Var) {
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
                ej6 ej6Var = (ej6) obj2;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    ej6Var.getClass();
                    float fD = ej6Var.d();
                    um umVar = ej6Var.b;
                    float fFloatValue = ((Number) umVar.e()).floatValue();
                    float f3 = ej6Var.g;
                    if (f3 < 1.0f) {
                        f3 = 1.0f;
                    }
                    Float f4 = new Float(v62.A((f / f3) + fFloatValue, fD, 1.0f));
                    this.j0 = true;
                    if (umVar.g(this, f4) == jm1Var) {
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
