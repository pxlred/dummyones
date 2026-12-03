package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e47 extends vt8 implements x13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ float j0;
    public final /* synthetic */ im1 k0;
    public final /* synthetic */ s47 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e47(im1 im1Var, s47 s47Var, ek1 ek1Var, byte b) {
        super(3, ek1Var);
        this.i0 = b;
        this.k0 = im1Var;
        this.l0 = s47Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        s47 s47Var = this.l0;
        im1 im1Var = this.k0;
        float fFloatValue = ((Number) obj2).floatValue();
        ek1 ek1Var = (ek1) obj3;
        switch (b) {
            case 0:
                e47 e47Var = new e47(im1Var, s47Var, ek1Var, (byte) 0);
                e47Var.j0 = fFloatValue;
                e47Var.q(dj9Var);
                break;
            default:
                e47 e47Var2 = new e47(im1Var, s47Var, ek1Var, (byte) 1);
                e47Var2.j0 = fFloatValue;
                e47Var2.q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        s47 s47Var = this.l0;
        im1 im1Var = this.k0;
        float f = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                rr5.Y(im1Var, null, null, new u37(s47Var, f, null, (byte) 2), 3);
                break;
            default:
                x32.R(obj);
                rr5.Y(im1Var, null, null, new u37(s47Var, f, null, (byte) 4), 3);
                break;
        }
        return dj9Var;
    }
}
