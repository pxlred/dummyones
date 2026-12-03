package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j45 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ k35 k0;
    public final /* synthetic */ fc5 l0;
    public final /* synthetic */ k67 m0;
    public final /* synthetic */ f13 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j45(k35 k35Var, fc5 fc5Var, k67 k67Var, f13 f13Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = k35Var;
        this.l0 = fc5Var;
        this.m0 = k67Var;
        this.n0 = f13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((j45) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new j45(this.k0, this.l0, this.m0, this.n0, ek1Var, (byte) 0);
            default:
                return new j45(this.k0, this.l0, this.m0, this.n0, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        f13 f13Var = this.n0;
        k67 k67Var = this.m0;
        fc5 fc5Var = this.l0;
        k35 k35Var = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    String str = fc5Var.a;
                    str.getClass();
                    k67Var.getClass();
                    this.j0 = true;
                    if (k35Var.a(str, k67Var, this) == jm1Var) {
                        break;
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                f13Var.a();
                break;
            default:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    String str2 = fc5Var.a;
                    str2.getClass();
                    k67Var.getClass();
                    this.j0 = true;
                    if (k35Var.a(str2, k67Var, this) == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                f13Var.a();
                break;
        }
        return dj9Var;
    }
}
