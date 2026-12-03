package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v59 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ b69 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v59(b69 b69Var, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.j0 = b69Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        b69 b69Var = this.j0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                new v59(b69Var, ek1Var, (byte) 0).q(dj9Var);
                break;
            case 1:
                new v59(b69Var, ek1Var, (byte) 1).q(dj9Var);
                break;
            case 2:
                new v59(b69Var, ek1Var, (byte) 2).q(dj9Var);
                break;
            default:
                new v59(b69Var, ek1Var, (byte) 3).q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        b69 b69Var = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                b69Var.A = false;
                break;
            case 1:
                x32.R(obj);
                b69Var.c();
                break;
            case 2:
                x32.R(obj);
                b69Var.a(b69Var.A);
                break;
            default:
                x32.R(obj);
                b69Var.o();
                break;
        }
        return dj9Var;
    }
}
