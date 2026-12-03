package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ey8 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ ev6 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ey8(ev6 ev6Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = ev6Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((ey8) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 1:
                ((ey8) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 2:
                ((ey8) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 3:
                ((ey8) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 4:
                ((ey8) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 5:
                ((ey8) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 6:
                ((ey8) o(ek1Var, im1Var)).q(dj9Var);
                break;
            default:
                ((ey8) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        ev6 ev6Var = this.j0;
        switch (b) {
            case 0:
                return new ey8(ev6Var, ek1Var, (byte) 0);
            case 1:
                return new ey8(ev6Var, ek1Var, (byte) 1);
            case 2:
                return new ey8(ev6Var, ek1Var, (byte) 2);
            case 3:
                return new ey8(ev6Var, ek1Var, (byte) 3);
            case 4:
                return new ey8(ev6Var, ek1Var, (byte) 4);
            case 5:
                return new ey8(ev6Var, ek1Var, (byte) 5);
            case 6:
                return new ey8(ev6Var, ek1Var, (byte) 6);
            default:
                return new ey8(ev6Var, ek1Var, (byte) 7);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        ev6 ev6Var = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                ev6Var.d();
                break;
            case 1:
                x32.R(obj);
                ev6Var.j();
                break;
            case 2:
                x32.R(obj);
                ev6Var.j();
                break;
            case 3:
                x32.R(obj);
                ev6Var.d();
                break;
            case 4:
                x32.R(obj);
                ev6Var.j();
                break;
            case 5:
                x32.R(obj);
                ev6Var.j();
                break;
            case 6:
                x32.R(obj);
                ev6Var.d();
                break;
            default:
                x32.R(obj);
                ev6Var.j();
                break;
        }
        return dj9Var;
    }
}
