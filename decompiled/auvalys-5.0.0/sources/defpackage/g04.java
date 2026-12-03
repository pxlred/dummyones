package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g04 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ f13 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g04(f13 f13Var, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.j0 = f13Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        f13 f13Var = this.j0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new g04(f13Var, ek1Var, (byte) 0).q(dj9Var);
            case 1:
                return new g04(f13Var, ek1Var, (byte) 1).q(dj9Var);
            case 2:
                return new g04(f13Var, ek1Var, (byte) 2).q(dj9Var);
            case 3:
                return new g04(f13Var, ek1Var, (byte) 3).q(dj9Var);
            case 4:
                return new g04(f13Var, ek1Var, (byte) 4).q(dj9Var);
            default:
                return new g04(f13Var, ek1Var, (byte) 5).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        f13 f13Var = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                break;
            case 1:
                x32.R(obj);
                break;
            case 2:
                x32.R(obj);
                break;
            case 3:
                x32.R(obj);
                break;
            case 4:
                x32.R(obj);
                break;
            default:
                x32.R(obj);
                break;
        }
        return f13Var.a();
    }
}
