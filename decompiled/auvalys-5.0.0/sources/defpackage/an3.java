package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class an3 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ h13 Y;
    public final /* synthetic */ int Z;

    public /* synthetic */ an3(h13 h13Var, int i, byte b) {
        this.X = b;
        this.Y = h13Var;
        this.Z = i;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.Z;
        h13 h13Var = this.Y;
        switch (b) {
            case 0:
                h13Var.b(Integer.valueOf(i));
                break;
            case 1:
                h13Var.b(Integer.valueOf((-16777216) | i));
                break;
            case 2:
                h13Var.b(Integer.valueOf(i));
                break;
            case 3:
                h13Var.b(Integer.valueOf(i));
                break;
            case 4:
                h13Var.b(Integer.valueOf(i));
                break;
            default:
                h13Var.b(Integer.valueOf(i));
                break;
        }
        return dj9Var;
    }
}
