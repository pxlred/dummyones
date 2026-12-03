package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bu6 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ gu6 Y;

    public /* synthetic */ bu6(gu6 gu6Var, byte b) {
        this.X = b;
        this.Y = gu6Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        gu6 gu6Var = this.Y;
        qq5 qq5Var = (qq5) obj;
        switch (b) {
            case 0:
                Enum r4 = (Enum) obj2;
                qq5Var.getClass();
                r4.getClass();
                qq5Var.d(gu6Var, r4.name());
                break;
            case 1:
                String str = (String) obj2;
                qq5Var.getClass();
                if (str != null) {
                    qq5Var.d(gu6Var, str);
                    break;
                } else {
                    qq5Var.b();
                    qq5Var.a.remove(gu6Var);
                    break;
                }
            default:
                qq5Var.getClass();
                obj2.getClass();
                qq5Var.d(gu6Var, obj2);
                break;
        }
        return dj9Var;
    }
}
