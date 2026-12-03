package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y20 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ String j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y20(String str, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = str;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((y20) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        String str = this.j0;
        switch (b) {
            case 0:
                return new y20(str, ek1Var, (byte) 0);
            case 1:
                return new y20(str, ek1Var, (byte) 1);
            case 2:
                return new y20(str, ek1Var, (byte) 2);
            default:
                return new y20(str, ek1Var, (byte) 3);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        String str = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                break;
            case 1:
                x32.R(obj);
                break;
            case 2:
                x32.R(obj);
                p34 p34Var = z09.a;
                break;
            default:
                x32.R(obj);
                p34 p34Var2 = z09.a;
                break;
        }
        return z09.b(str);
    }
}
