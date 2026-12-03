package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class he implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ b86 Y;

    public /* synthetic */ he(b86 b86Var, byte b) {
        this.X = b;
        this.Y = b86Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        b86 b86Var = this.Y;
        switch (b) {
            case 0:
                b86Var.i(b86Var.h() + 1);
                return dj9Var;
            case 1:
                b86Var.i(b86Var.h() + 1);
                return dj9Var;
            default:
                return Integer.valueOf(b86Var.h());
        }
    }
}
