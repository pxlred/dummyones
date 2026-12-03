package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xq0 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ Object j0;
    public final /* synthetic */ ad7 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xq0(ad7 ad7Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = ad7Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        w06 w06Var = (w06) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((xq0) o(ek1Var, w06Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        ad7 ad7Var = this.k0;
        switch (b) {
            case 0:
                xq0 xq0Var = new xq0(ad7Var, ek1Var, (byte) 0);
                xq0Var.j0 = obj;
                return xq0Var;
            default:
                xq0 xq0Var2 = new xq0(ad7Var, ek1Var, (byte) 1);
                xq0Var2.j0 = obj;
                return xq0Var2;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        ad7 ad7Var = this.k0;
        w06 w06Var = (w06) this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                ad7Var.X = null;
                break;
            default:
                x32.R(obj);
                ad7Var.X = null;
                break;
        }
        return w06Var;
    }
}
