package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class v18 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ a28 Y;

    public /* synthetic */ v18(a28 a28Var, byte b) {
        this.X = b;
        this.Y = a28Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        a28 a28Var = this.Y;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                long jH = a28Var.p.h() - 500;
                if (jH < -10000) {
                    jH = -10000;
                }
                a28Var.p.i(jH);
                break;
            default:
                long jH2 = a28Var.p.h() + 500;
                if (jH2 > 10000) {
                    jH2 = 10000;
                }
                a28Var.p.i(jH2);
                break;
        }
        return dj9Var;
    }
}
