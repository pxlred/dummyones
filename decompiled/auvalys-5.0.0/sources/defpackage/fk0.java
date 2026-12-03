package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fk0 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fk0(int i, ek1 ek1Var, byte b) {
        super(i, ek1Var);
        this.i0 = b;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        byte b2 = 1;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                new fk0(b2, ek1Var, (byte) 0).q(dj9Var);
                break;
            default:
                new fk0(b2, ek1Var, b2).q(dj9Var);
                break;
        }
        return Boolean.FALSE;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        switch (this.i0) {
            case 0:
                x32.R(obj);
                break;
            default:
                x32.R(obj);
                break;
        }
        return Boolean.FALSE;
    }
}
