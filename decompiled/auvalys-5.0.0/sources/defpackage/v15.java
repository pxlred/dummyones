package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class v15 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ u15 Y;

    public /* synthetic */ v15(u15 u15Var, byte b) {
        this.X = b;
        this.Y = u15Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        int iG;
        byte b = this.X;
        he2 he2Var = he2.X;
        u15 u15Var = this.Y;
        e85 e85Var = (e85) obj;
        x75 x75Var = (x75) obj2;
        qi1 qi1Var = (qi1) obj3;
        switch (b) {
            case 0:
                e85Var.getClass();
                x75Var.getClass();
                long j = qi1Var.a;
                int iG2 = qi1.g(j) + (u15Var.a() ? 0 : Math.round(u15Var.c));
                if (iG2 < 0) {
                    iG2 = 0;
                }
                int iH = qi1.h(j);
                if (!((iH >= 0) & (iG2 >= 0))) {
                    iq3.a("width and height must be >= 0");
                }
                return e85Var.c0(qi1.h(j), qi1.g(j), he2Var, new z0(x75Var.S(ri1.h(iH, iH, iG2, iG2)), (byte) 14));
            default:
                e85Var.getClass();
                x75Var.getClass();
                if (!u15Var.a() || (iG = u15Var.n) <= 0) {
                    iG = qi1.g(qi1Var.a) - (u15Var.a() ? Math.round(u15Var.c) : 0);
                    if (iG < 0) {
                        iG = 0;
                    }
                    if (!u15Var.a()) {
                        u15Var.n = iG;
                    }
                }
                long j2 = qi1Var.a;
                int iH2 = qi1.h(j2);
                if (!((iH2 >= 0) & (iG >= 0))) {
                    iq3.a("width and height must be >= 0");
                }
                return e85Var.c0(qi1.h(j2), qi1.g(j2), he2Var, new z0(x75Var.S(ri1.h(iH2, iH2, iG, iG)), (byte) 15));
        }
    }
}
