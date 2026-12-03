package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class nn5 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ er7 Y;

    public /* synthetic */ nn5(er7 er7Var) {
        this.X = (byte) 1;
        this.Y = er7Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        boolean zD = false;
        er7 er7Var = this.Y;
        switch (b) {
            case 0:
                float fE = er7Var.e(vj1.c(((mq7) obj).a));
                if (fE < 0.0f) {
                    zD = er7Var.a.b();
                } else if (fE > 0.0f) {
                    zD = er7Var.a.d();
                }
                return Boolean.valueOf(zD);
            case 1:
                return new dy5(er7Var.d(er7Var.k, ((dy5) obj).a, er7Var.j));
            default:
                float fE2 = er7Var.e(vj1.c(((mq7) obj).a));
                if (fE2 < 0.0f) {
                    zD = er7Var.a.b();
                } else if (fE2 > 0.0f) {
                    zD = er7Var.a.d();
                }
                return Boolean.valueOf(zD);
        }
    }

    public /* synthetic */ nn5(er7 er7Var, vj1 vj1Var, byte b) {
        this.X = b;
        this.Y = er7Var;
    }
}
