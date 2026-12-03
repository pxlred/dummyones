package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hc1 implements f13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ sp5 Y;
    public final /* synthetic */ ny3 Z;

    public /* synthetic */ hc1(ny3 ny3Var, sp5 sp5Var) {
        this.Z = ny3Var;
        this.Y = sp5Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        ny3 ny3Var = this.Z;
        sp5 sp5Var = this.Y;
        switch (b) {
            case 0:
                ny3Var.b.b(sp5Var);
                break;
            default:
                if (!(sp5Var instanceof oc9)) {
                    ny3Var.b.b(sp5Var);
                    break;
                } else {
                    ny3Var.a.l(sp5Var, r55.Y(sp5Var));
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ hc1(sp5 sp5Var, ny3 ny3Var) {
        this.Y = sp5Var;
        this.Z = ny3Var;
    }
}
