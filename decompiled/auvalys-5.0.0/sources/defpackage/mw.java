package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mw extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ e14 j0;
    public final /* synthetic */ pj8 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mw(e14 e14Var, pj8 pj8Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = e14Var;
        this.k0 = pj8Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((mw) o(ek1Var, im1Var)).q(dj9Var);
                break;
            default:
                ((mw) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        pj8 pj8Var = this.k0;
        e14 e14Var = this.j0;
        switch (b) {
            case 0:
                return new mw(e14Var, pj8Var, ek1Var, (byte) 0);
            default:
                return new mw(e14Var, pj8Var, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        e14 e14Var = this.j0;
        pj8 pj8Var = this.k0;
        switch (b) {
            case 0:
                x32.R(obj);
                if (((Boolean) pj8Var.getValue()).booleanValue()) {
                    e14Var.a();
                    break;
                }
                break;
            default:
                x32.R(obj);
                if (((Boolean) pj8Var.getValue()).booleanValue()) {
                    e14Var.a();
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
