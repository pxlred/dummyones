package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class p29 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ o09 Y;

    public /* synthetic */ p29(o09 o09Var, byte b) {
        this.X = b;
        this.Y = o09Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        o09 o09Var = this.Y;
        switch (b) {
            case 0:
                o09Var.e(null);
                break;
            case 1:
                if (!o09Var.a()) {
                    u6 u6Var = u6.a;
                    u6.c(o09Var.a, new w78(o09Var, d09.a, (byte) 10), false);
                    break;
                }
                break;
            default:
                if (!o09Var.a()) {
                    o09Var.f(g09.a);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
