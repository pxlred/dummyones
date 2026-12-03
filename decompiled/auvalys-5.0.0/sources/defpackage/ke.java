package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ke implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ b86 Y;
    public final /* synthetic */ zq5 Z;

    public /* synthetic */ ke(zq5 zq5Var, b86 b86Var) {
        this.X = (byte) 0;
        this.Z = zq5Var;
        this.Y = b86Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        f39 f39Var = f39.a;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Z;
        b86 b86Var = this.Y;
        switch (b) {
            case 0:
                zq5Var.setValue(Boolean.valueOf(!((Boolean) zq5Var.getValue()).booleanValue()));
                b86Var.i(b86Var.h() + 1);
                break;
            case 1:
                b86Var.i(b86Var.h() + 1);
                zq5Var.setValue(f39Var);
                break;
            default:
                b86Var.i(b86Var.h() + 1);
                zq5Var.setValue(f39Var);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ ke(b86 b86Var, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = b86Var;
        this.Z = zq5Var;
    }
}
