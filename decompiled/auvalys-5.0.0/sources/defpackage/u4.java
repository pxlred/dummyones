package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class u4 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ud6 Y;
    public final /* synthetic */ int Z;

    public /* synthetic */ u4(ud6 ud6Var, int i, byte b) {
        this.X = b;
        this.Y = ud6Var;
        this.Z = i;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.Z;
        ud6 ud6Var = this.Y;
        td6 td6Var = (td6) obj;
        switch (b) {
            case 0:
                td6Var.x(ud6Var, -i, 0, 0.0f);
                break;
            case 1:
                td6Var.x(ud6Var, 0, -i, 0.0f);
                break;
            case 2:
                td6Var.getClass();
                td6Var.x(ud6Var, 0, -i, 0.0f);
                break;
            case 3:
                td6Var.getClass();
                td6Var.x(ud6Var, 0, -i, 0.0f);
                break;
            default:
                td6Var.getClass();
                td6Var.x(ud6Var, 0, i, 0.0f);
                break;
        }
        return dj9Var;
    }
}
