package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r0 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ s0 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r0(s0 s0Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = s0Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((r0) o(ek1Var, im1Var)).q(dj9Var);
                break;
            default:
                ((r0) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        s0 s0Var = this.j0;
        switch (b) {
            case 0:
                return new r0(s0Var, ek1Var, (byte) 0);
            default:
                return new r0(s0Var, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        s0 s0Var = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                if (s0Var.H0 == null) {
                    ff3 ff3Var = new ff3();
                    aq5 aq5Var = s0Var.u0;
                    if (aq5Var != null) {
                        rr5.Y(s0Var.f1(), null, null, new k0(aq5Var, ff3Var, ek1Var, (byte) 0), 3);
                    }
                    s0Var.H0 = ff3Var;
                    break;
                }
                break;
            default:
                x32.R(obj);
                ff3 ff3Var2 = s0Var.H0;
                if (ff3Var2 != null) {
                    gf3 gf3Var = new gf3(ff3Var2);
                    aq5 aq5Var2 = s0Var.u0;
                    if (aq5Var2 != null) {
                        rr5.Y(s0Var.f1(), null, null, new k0(aq5Var2, gf3Var, ek1Var, (byte) 1), 3);
                    }
                    s0Var.H0 = null;
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
