package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class aw3 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ aq5 l0;
    public final /* synthetic */ um m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aw3(aq5 aq5Var, um umVar, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = aq5Var;
        this.m0 = umVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((aw3) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        um umVar = this.m0;
        aq5 aq5Var = this.l0;
        switch (b) {
            case 0:
                aw3 aw3Var = new aw3(aq5Var, umVar, ek1Var, (byte) 0);
                aw3Var.k0 = obj;
                return aw3Var;
            default:
                aw3 aw3Var2 = new aw3(aq5Var, umVar, ek1Var, (byte) 1);
                aw3Var2.k0 = obj;
                return aw3Var2;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws Throwable {
        byte b = this.i0;
        um umVar = this.m0;
        aq5 aq5Var = this.l0;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        byte b2 = 1;
        switch (b) {
            case 0:
                im1 im1Var = (im1) this.k0;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    f28 f28Var = aq5Var.a;
                    zv3 zv3Var = new zv3(im1Var, umVar, (byte) 0);
                    this.k0 = null;
                    this.j0 = true;
                    f28Var.a(zv3Var, this);
                    break;
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
            default:
                im1 im1Var2 = (im1) this.k0;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    f28 f28Var2 = aq5Var.a;
                    zv3 zv3Var2 = new zv3(im1Var2, umVar, b2);
                    this.k0 = null;
                    this.j0 = true;
                    f28Var2.a(zv3Var2, this);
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
