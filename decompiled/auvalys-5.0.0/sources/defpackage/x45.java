package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class x45 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ lu1 Y;

    public /* synthetic */ x45(lu1 lu1Var, byte b) {
        this.X = b;
        this.Y = lu1Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        lu1 lu1Var = this.Y;
        y34 y34Var = (y34) obj;
        switch (b) {
            case 0:
                y34Var.getClass();
                s22.b0(y34Var, "type", "json_schema");
                s22.d0(y34Var, "json_schema", new x45(lu1Var, (byte) 1));
                break;
            default:
                y34Var.getClass();
                s22.b0(y34Var, "name", "lyrics_translation");
                s22.Z(y34Var, "strict", Boolean.TRUE);
                y34Var.b((x34) lu1Var.l0, "schema");
                break;
        }
        return dj9Var;
    }
}
