package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class w68 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ aj0 Y;
    public final /* synthetic */ zq5 Z;

    public /* synthetic */ w68(aj0 aj0Var, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = aj0Var;
        this.Z = zq5Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Z;
        aj0 aj0Var = this.Y;
        switch (b) {
            case 0:
                u68 u68VarA = (((u68) zq5Var.getValue()).a != a78.Z || ((u68) zq5Var.getValue()).g || ((u68) zq5Var.getValue()).h) ? (u68) zq5Var.getValue() : u68.a((u68) zq5Var.getValue(), a78.Y, null, null, null, null, null, false, false, 254);
                du6 du6Var = dg6.k;
                u68VarA.getClass();
                aj0Var.c1(du6Var, u68.j.c(u68.Companion.serializer(), u68VarA));
                break;
            default:
                aj0Var.c1(ff9.e, "");
                zq5Var.setValue(null);
                break;
        }
        return dj9Var;
    }
}
