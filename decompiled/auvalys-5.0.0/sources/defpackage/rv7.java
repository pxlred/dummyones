package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class rv7 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ f13 Y;
    public final /* synthetic */ f13 Z;

    public /* synthetic */ rv7(f13 f13Var, f13 f13Var2, byte b) {
        this.X = b;
        this.Y = f13Var;
        this.Z = f13Var2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        f13 f13Var = this.Z;
        f13 f13Var2 = this.Y;
        h49 h49Var = (h49) obj;
        switch (b) {
            case 0:
                f13Var2.a();
                if (f13Var != null ? ((Boolean) f13Var.a()).booleanValue() : true) {
                    h49Var.close();
                    break;
                }
                break;
            default:
                f13Var2.a();
                if (f13Var != null ? ((Boolean) f13Var.a()).booleanValue() : true) {
                    h49Var.close();
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
