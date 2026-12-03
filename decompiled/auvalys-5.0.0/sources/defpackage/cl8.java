package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class cl8 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ zq5 Y;
    public final /* synthetic */ zq5 Z;
    public final /* synthetic */ zq5 h0;

    public /* synthetic */ cl8(zq5 zq5Var, zq5 zq5Var2, zq5 zq5Var3, byte b) {
        this.X = b;
        this.Y = zq5Var;
        this.Z = zq5Var2;
        this.h0 = zq5Var3;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.h0;
        zq5 zq5Var2 = this.Z;
        zq5 zq5Var3 = this.Y;
        switch (b) {
            case 0:
                xb8 xb8Var = (xb8) obj;
                xb8Var.getClass();
                if (((Number) zq5Var3.getValue()).intValue() == 1) {
                    zq5Var2.setValue(xb8Var);
                } else {
                    zq5Var.setValue(xb8Var);
                }
                zq5Var3.setValue(0);
                break;
            case 1:
                fu8 fu8Var = (fu8) obj;
                fu8Var.getClass();
                zq5Var3.setValue(Boolean.FALSE);
                zq5Var2.setValue(null);
                zq5Var.setValue(new dl5(fu8Var, false));
                break;
            default:
                x64 x64Var = (x64) obj;
                x64 x64VarX = x64Var.x();
                zq5Var3.setValue(new ms3(x64VarX != null ? y32.C(x64VarX.D()) : 0L));
                zq5Var2.setValue(w02.u(x64Var));
                zq5Var.setValue(new dy5(((qc7) zq5Var2.getValue()).c()));
                break;
        }
        return dj9Var;
    }
}
