package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g25 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ k35 k0;
    public final /* synthetic */ fc5 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g25(k35 k35Var, fc5 fc5Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = k35Var;
        this.l0 = fc5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((g25) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        fc5 fc5Var = this.l0;
        k35 k35Var = this.k0;
        switch (b) {
            case 0:
                return new g25(k35Var, fc5Var, ek1Var, (byte) 0);
            default:
                return new g25(k35Var, fc5Var, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        fc5 fc5Var = this.l0;
        k35 k35Var = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    this.j0 = true;
                    if (k35Var.c(fc5Var, this) == jm1Var) {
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
                    this.j0 = true;
                    if (k35Var.c(fc5Var, this) == jm1Var) {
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
