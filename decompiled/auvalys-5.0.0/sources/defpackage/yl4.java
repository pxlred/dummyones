package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class yl4 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ qf1 Y;

    public /* synthetic */ yl4(qf1 qf1Var, byte b) {
        this.X = b;
        this.Y = qf1Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        qf1 qf1Var = this.Y;
        switch (b) {
            case 0:
                yp4 yp4Var = (yp4) obj;
                yp4Var.getClass();
                b86 b86Var = qf1Var.e;
                if (((yp4) qf1Var.c.getValue()) != null) {
                    qf1Var.a(false);
                }
                qf1Var.b.setValue(yp4Var);
                b86Var.i(b86Var.h() + 1);
                break;
            default:
                h69 h69Var = (h69) obj;
                h69Var.getClass();
                if (h69Var.a.Y.length() <= 320) {
                    qf1Var.getClass();
                    qf1Var.a.setValue(h69Var);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
