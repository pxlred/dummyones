package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class r03 implements f13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ h13 Y;
    public final /* synthetic */ String Z;

    public /* synthetic */ r03(h13 h13Var, String str) {
        this.Y = h13Var;
        this.Z = str;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        String str = this.Z;
        h13 h13Var = this.Y;
        switch (b) {
            case 0:
                if (str != null) {
                    h13Var.b(str);
                    break;
                }
                break;
            default:
                h13Var.b(str);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ r03(String str, h13 h13Var) {
        this.Z = str;
        this.Y = h13Var;
    }
}
