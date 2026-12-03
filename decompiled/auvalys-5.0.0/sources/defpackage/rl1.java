package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class rl1 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ tl1 Y;

    public /* synthetic */ rl1(tl1 tl1Var, byte b) {
        this.X = b;
        this.Y = tl1Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        kb8 kb8Var;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        tl1 tl1Var = this.Y;
        switch (b) {
            case 0:
                eh9.w0(tl1Var);
                return dj9Var;
            case 1:
                tl1Var.A0.e(true);
                break;
            case 2:
                tl1Var.A0.a(true);
                break;
            case 3:
                tl1Var.A0.c();
                break;
            case 4:
                eh9.w0(tl1Var);
                return dj9Var;
            case 5:
                tl1Var.A0.o();
                break;
            case 6:
                tl1Var.w0.w.Y.r.b(tl1Var.B0.e);
                break;
            default:
                rc4 rc4Var = tl1Var.w0;
                kv2 kv2Var = tl1Var.C0;
                boolean z = tl1Var.x0;
                if (!rc4Var.b()) {
                    kv2.a(kv2Var);
                } else if (!z && (kb8Var = rc4Var.c) != null) {
                    ((e02) kb8Var).b();
                }
                return Boolean.TRUE;
        }
        return Boolean.TRUE;
    }
}
