package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dh8 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ wp7 j0;
    public final /* synthetic */ zq5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dh8(wp7 wp7Var, zq5 zq5Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = wp7Var;
        this.k0 = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((dh8) o(ek1Var, im1Var)).q(dj9Var);
                break;
            default:
                ((dh8) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        zq5 zq5Var = this.k0;
        wp7 wp7Var = this.j0;
        switch (b) {
            case 0:
                return new dh8(wp7Var, zq5Var, ek1Var, (byte) 0);
            default:
                return new dh8(wp7Var, zq5Var, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        wp7 wp7Var = this.j0;
        zq5 zq5Var = this.k0;
        switch (b) {
            case 0:
                x32.R(obj);
                if (!((Boolean) zq5Var.getValue()).booleanValue()) {
                    wp7Var.f.a();
                    break;
                }
                break;
            default:
                x32.R(obj);
                if (!((Boolean) zq5Var.getValue()).booleanValue()) {
                    wp7Var.f.a();
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
