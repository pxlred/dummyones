package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class rq implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ pt5 Y;

    public /* synthetic */ rq(pt5 pt5Var, byte b) {
        this.X = b;
        this.Y = pt5Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        boolean z = false;
        pt5 pt5Var = this.Y;
        switch (b) {
            case 0:
                pt5Var.b(false);
                pt5Var.e = 0.0f;
                pt5Var.f = 0.0f;
                return dj9Var;
            case 1:
                pt5Var.b(false);
                pt5Var.e = 0.0f;
                pt5Var.f = 0.0f;
                return dj9Var;
            default:
                if (pt5Var.a() && ((Boolean) pt5Var.d.getValue()).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
