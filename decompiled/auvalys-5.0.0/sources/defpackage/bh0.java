package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bh0 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ aq5 k0;
    public final /* synthetic */ r98 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bh0(aq5 aq5Var, r98 r98Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = aq5Var;
        this.l0 = r98Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((bh0) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new bh0(this.k0, this.l0, ek1Var, (byte) 0);
            default:
                return new bh0(this.k0, this.l0, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws Throwable {
        byte b = this.i0;
        r98 r98Var = this.l0;
        aq5 aq5Var = this.k0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    f28 f28Var = aq5Var.a;
                    ah0 ah0Var = new ah0(r98Var, (byte) 0);
                    this.j0 = true;
                    f28Var.a(ah0Var, this);
                    break;
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
            default:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    f28 f28Var2 = aq5Var.a;
                    ah0 ah0Var2 = new ah0(r98Var, (byte) 1);
                    this.j0 = true;
                    f28Var2.a(ah0Var2, this);
                    break;
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
        }
        return jm1Var;
    }
}
