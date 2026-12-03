package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class u18 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ a28 Y;

    public /* synthetic */ u18(a28 a28Var, byte b) {
        this.X = b;
        this.Y = a28Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        a28 a28Var = this.Y;
        switch (b) {
            case 0:
                y08 y08Var = (y08) obj;
                y08Var.getClass();
                a28Var.l.setValue(y08Var);
                break;
            case 1:
                pt9 pt9Var = (pt9) obj;
                pt9Var.getClass();
                a28Var.getClass();
                a28Var.k.setValue(pt9Var);
                break;
            case 2:
                n18 n18Var = (n18) obj;
                n18Var.getClass();
                a28Var.l.setValue(y08.a(a28Var.g(), null, n18Var, null, null, null, 0, 0, 125));
                break;
            case 3:
                a28Var.q.i(((Long) obj).longValue());
                break;
            default:
                ((Exception) obj).getClass();
                a28Var.k(iq8.X);
                b86 b86Var = a28Var.x;
                b86Var.i(b86Var.h() + 1);
                break;
        }
        return dj9Var;
    }
}
