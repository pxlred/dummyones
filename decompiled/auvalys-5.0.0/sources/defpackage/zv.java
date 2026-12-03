package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zv implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ k94 Y;

    public /* synthetic */ zv(k94 k94Var, byte b) {
        this.X = b;
        this.Y = k94Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        k94 k94Var = this.Y;
        switch (b) {
            case 0:
                y84 y84Var = (y84) i81.S0(k94Var.i().p);
                boolean z = false;
                if (y84Var != null && y84Var.a >= k94Var.i().s - 6) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                return Float.valueOf(sp8.u(k94Var));
            case 2:
                return Float.valueOf(sp8.u(k94Var));
            case 3:
                return Float.valueOf(sp8.u(k94Var));
            case 4:
                return Integer.valueOf(((x84) k94Var.d.getValue()).m);
            default:
                return new h94(k94Var);
        }
    }
}
