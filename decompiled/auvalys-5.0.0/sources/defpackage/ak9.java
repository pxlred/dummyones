package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ak9 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ aj0 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ak9(aj0 aj0Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = aj0Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((ak9) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new ak9(this.j0, ek1Var, (byte) 0);
            default:
                return new ak9(this.j0, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        aj0 aj0Var = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                du6 du6Var = pk9.a;
                return aj0Var.T0(pk9.a);
            default:
                x32.R(obj);
                du6 du6Var2 = pk9.a;
                return aj0Var.T0(pk9.b);
        }
    }
}
