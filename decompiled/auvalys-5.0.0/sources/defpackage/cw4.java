package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cw4 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ wp7 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cw4(wp7 wp7Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = wp7Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((cw4) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 1:
                ((cw4) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 2:
                ((cw4) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 3:
                ((cw4) o(ek1Var, im1Var)).q(dj9Var);
                break;
            default:
                ((cw4) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        wp7 wp7Var = this.j0;
        switch (b) {
            case 0:
                return new cw4(wp7Var, ek1Var, (byte) 0);
            case 1:
                return new cw4(wp7Var, ek1Var, (byte) 1);
            case 2:
                return new cw4(wp7Var, ek1Var, (byte) 2);
            case 3:
                return new cw4(wp7Var, ek1Var, (byte) 3);
            default:
                return new cw4(wp7Var, ek1Var, (byte) 4);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        wp7 wp7Var = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                wp7Var.f.a();
                break;
            case 1:
                x32.R(obj);
                wp7Var.f.a();
                break;
            case 2:
                x32.R(obj);
                cn8 cn8Var = cn8.a;
                cn8.d(wp7Var.a);
                break;
            case 3:
                x32.R(obj);
                cn8 cn8Var2 = cn8.a;
                cn8.d(wp7Var.a);
                break;
            default:
                x32.R(obj);
                wp7Var.f.a();
                break;
        }
        return dj9Var;
    }
}
