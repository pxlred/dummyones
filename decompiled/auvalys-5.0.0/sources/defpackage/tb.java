package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class tb implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ h13 Y;
    public final /* synthetic */ fk6 Z;

    public /* synthetic */ tb(h13 h13Var, fk6 fk6Var, byte b) {
        this.X = b;
        this.Y = h13Var;
        this.Z = fk6Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        fk6 fk6Var = this.Z;
        h13 h13Var = this.Y;
        switch (b) {
            case 0:
                h13Var.b(fk6Var);
                break;
            case 1:
                h13Var.b(new ih5(fk6Var));
                break;
            case 2:
                h13Var.b(new ih5(fk6Var));
                break;
            default:
                h13Var.b(new mm6(fk6Var.a));
                break;
        }
        return dj9Var;
    }
}
