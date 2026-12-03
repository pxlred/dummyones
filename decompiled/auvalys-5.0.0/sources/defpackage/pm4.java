package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class pm4 implements h13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ ud6 Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ ud6 h0;
    public final /* synthetic */ int i0;

    public /* synthetic */ pm4(ud6 ud6Var, int i, ud6 ud6Var2, int i2) {
        this.Y = ud6Var;
        this.Z = i;
        this.h0 = ud6Var2;
        this.i0 = i2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.i0;
        ud6 ud6Var = this.h0;
        int i2 = this.Z;
        ud6 ud6Var2 = this.Y;
        td6 td6Var = (td6) obj;
        switch (b) {
            case 0:
                td6Var.getClass();
                if (ud6Var2 != null) {
                    td6Var.x(ud6Var2, 0, 0, 0.0f);
                }
                td6Var.x(ud6Var, 0, i2 + i, 0.0f);
                break;
            default:
                td6Var.getClass();
                td6.C(td6Var, ud6Var2, 0, (i2 - ud6Var2.Y) / 2);
                if (ud6Var != null) {
                    td6.C(td6Var, ud6Var, ud6Var2.X + i, (i2 - ud6Var.Y) / 2);
                    break;
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ pm4(ud6 ud6Var, ud6 ud6Var2, int i, int i2) {
        this.Y = ud6Var;
        this.h0 = ud6Var2;
        this.Z = i;
        this.i0 = i2;
    }
}
