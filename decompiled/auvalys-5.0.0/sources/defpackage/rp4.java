package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class rp4 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ h13 Y;
    public final /* synthetic */ np4 Z;

    public /* synthetic */ rp4(h13 h13Var, np4 np4Var, byte b) {
        this.X = b;
        this.Y = h13Var;
        this.Z = np4Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        np4 np4Var = this.Z;
        h13 h13Var = this.Y;
        switch (b) {
            case 0:
                h13Var.b(np4Var);
                break;
            case 1:
                if (h13Var != null) {
                    h13Var.b(np4Var);
                    break;
                }
                break;
            default:
                h13Var.b(np4Var);
                break;
        }
        return dj9Var;
    }
}
