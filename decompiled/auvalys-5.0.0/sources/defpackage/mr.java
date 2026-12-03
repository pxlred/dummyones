package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mr implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ aj0 Y;

    public /* synthetic */ mr(aj0 aj0Var, byte b) {
        this.X = b;
        this.Y = aj0Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        Object tg7Var;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        aj0 aj0Var = this.Y;
        switch (b) {
            case 0:
                try {
                    tg7Var = Boolean.valueOf(aj0Var.T0(cz4.a) == e42.Y);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                Object obj = Boolean.TRUE;
                if (tg7Var instanceof tg7) {
                    tg7Var = obj;
                }
                break;
            case 1:
                du6 du6Var = cz4.m;
                n69 n69Var = aq.j0;
                aj0Var.c1(du6Var, "default");
                aj0Var.c1(cz4.n, 0);
                break;
            default:
                aj0Var.c1(cz4.g, x81.Y);
                break;
        }
        return dj9Var;
    }
}
