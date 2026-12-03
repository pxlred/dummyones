package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f7 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ Boolean j0;
    public final /* synthetic */ zq5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f7(Boolean bool, zq5 zq5Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = bool;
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
                ((f7) o(ek1Var, im1Var)).q(dj9Var);
                break;
            default:
                ((f7) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new f7(this.j0, this.k0, ek1Var, (byte) 0);
            default:
                return new f7(this.j0, this.k0, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Boolean bool = this.j0;
        zq5 zq5Var = this.k0;
        switch (b) {
            case 0:
                x32.R(obj);
                Boolean bool2 = Boolean.FALSE;
                if (tt3.o0(bool, bool2) && tt3.o0((Boolean) zq5Var.getValue(), Boolean.TRUE)) {
                    zq5Var.setValue(bool2);
                    break;
                }
                break;
            default:
                x32.R(obj);
                if (tt3.o0(bool, Boolean.FALSE) && ((zo4) zq5Var.getValue()) != zo4.X) {
                    zo4 zo4Var = (zo4) zq5Var.getValue();
                    zo4 zo4Var2 = zo4.Y;
                    if (zo4Var != zo4Var2) {
                        zq5Var.setValue(zo4Var2);
                        break;
                    }
                }
                break;
        }
        return dj9Var;
    }
}
