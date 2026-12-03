package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class tl7 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ h13 Y;
    public final /* synthetic */ aj0 Z;
    public final /* synthetic */ du6 h0;

    public /* synthetic */ tl7(h13 h13Var, aj0 aj0Var, du6 du6Var, byte b) {
        this.X = b;
        this.Y = h13Var;
        this.Z = aj0Var;
        this.h0 = du6Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        du6 du6Var = this.h0;
        aj0 aj0Var = this.Z;
        h13 h13Var = this.Y;
        switch (b) {
            case 0:
                if (h13Var == null) {
                    aj0Var.c1(du6Var, obj);
                    break;
                } else {
                    h13Var.b(obj);
                    break;
                }
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                if (h13Var == null) {
                    aj0Var.c1(du6Var, bool);
                    break;
                } else {
                    h13Var.b(bool);
                    break;
                }
        }
        return dj9Var;
    }
}
