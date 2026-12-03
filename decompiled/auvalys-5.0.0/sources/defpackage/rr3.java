package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class rr3 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ ud6 Z;
    public final /* synthetic */ int h0;

    public /* synthetic */ rr3(int i, ud6 ud6Var, int i2) {
        this.X = (byte) 1;
        this.Y = i;
        this.Z = ud6Var;
        this.h0 = i2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.h0;
        int i2 = this.Y;
        ud6 ud6Var = this.Z;
        td6 td6Var = (td6) obj;
        switch (b) {
            case 0:
                td6Var.x(ud6Var, i2, i, 0.0f);
                break;
            case 1:
                td6Var.x(ud6Var, k75.m0((i2 - ud6Var.X) / 2.0f), k75.m0((i - ud6Var.Y) / 2.0f), 0.0f);
                break;
            default:
                td6Var.x(ud6Var, i2, i, 0.0f);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ rr3(ud6 ud6Var, int i, int i2, byte b) {
        this.X = b;
        this.Z = ud6Var;
        this.Y = i;
        this.h0 = i2;
    }
}
