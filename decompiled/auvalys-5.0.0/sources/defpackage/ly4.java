package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ly4 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ o49 Y;

    public /* synthetic */ ly4(o49 o49Var, byte b) {
        this.X = b;
        this.Y = o49Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        o49 o49Var = this.Y;
        switch (b) {
            case 0:
                o49Var.a(((dy5) obj).a, s57.u0);
                break;
            case 1:
                rn6 rn6Var = (rn6) obj;
                o49Var.e(s22.Y(rn6Var, false));
                rn6Var.a();
                break;
            default:
                rn6 rn6Var2 = (rn6) obj;
                o49Var.e(s22.Y(rn6Var2, false));
                rn6Var2.a();
                break;
        }
        return dj9Var;
    }
}
