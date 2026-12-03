package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class o99 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ca9 Y;

    public /* synthetic */ o99(ca9 ca9Var, byte b) {
        this.X = b;
        this.Y = ca9Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        ca9 ca9Var = this.Y;
        switch (b) {
            case 0:
                if (ca9Var instanceof xe) {
                    ((xe) ca9Var).q(true);
                    break;
                }
                break;
            case 1:
                if (aa9.s(ca9Var) && aa9.t(ca9Var, ca9Var.m())) {
                    ca9Var.c(ca9Var.l() - 12);
                    break;
                }
                break;
            default:
                if (!aa9.s(ca9Var) && aa9.t(ca9Var, ca9Var.m())) {
                    ca9Var.c(ca9Var.l() + 12);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
