package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nd3 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ int j0;
    public final /* synthetic */ List k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nd3(int i, ek1 ek1Var, List list, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = i;
        this.k0 = list;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((nd3) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 1:
                ((nd3) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 2:
                ((nd3) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 3:
                ((nd3) o(ek1Var, im1Var)).q(dj9Var);
                break;
            default:
                ((nd3) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        List list = this.k0;
        int i = this.j0;
        switch (b) {
            case 0:
                return new nd3(i, ek1Var, list, (byte) 0);
            case 1:
                return new nd3(i, ek1Var, list, (byte) 1);
            case 2:
                return new nd3(i, ek1Var, list, (byte) 2);
            case 3:
                return new nd3(i, ek1Var, list, (byte) 3);
            default:
                return new nd3(i, ek1Var, list, (byte) 4);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        int i = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                if (i == be3.m) {
                    be3.i(cd3.a(be3.d(), null, null, null, null, null, this.k0, null, null, null, null, 991));
                    break;
                }
                break;
            case 1:
                x32.R(obj);
                if (i == be3.m) {
                    be3.i(cd3.a(be3.d(), null, null, null, null, null, null, null, null, this.k0, null, 767));
                    break;
                }
                break;
            case 2:
                x32.R(obj);
                if (i == be3.m) {
                    be3.i(cd3.a(be3.d(), null, null, null, this.k0, null, null, null, null, null, null, 1015));
                    break;
                }
                break;
            case 3:
                x32.R(obj);
                if (i == be3.m) {
                    be3.i(cd3.a(be3.d(), null, null, null, null, this.k0, null, null, null, null, null, 1007));
                    break;
                }
                break;
            default:
                x32.R(obj);
                if (i == be3.m) {
                    be3.i(cd3.a(be3.d(), null, null, null, null, null, null, this.k0, null, null, null, 959));
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
