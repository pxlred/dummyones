package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class n43 implements zh4 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ n43(Object obj, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
    }

    @Override // defpackage.zh4
    public final void j(bi4 bi4Var, nh4 nh4Var) {
        byte b = this.X;
        Object obj = this.h0;
        Object obj2 = this.Z;
        Object obj3 = this.Y;
        switch (b) {
            case 0:
                b86 b86Var = (b86) obj;
                ((zq5) obj2).setValue(Boolean.valueOf(((ei4) obj3).i.compareTo(oh4.h0) >= 0));
                if (nh4Var == nh4.ON_START) {
                    b86Var.i(b86Var.h() + 1);
                    break;
                }
                break;
            case 1:
                ki4 ki4Var = (ki4) obj3;
                ad7 ad7Var = (ad7) obj2;
                h13 h13Var = (h13) obj;
                int i = yh4.a[nh4Var.ordinal()];
                if (i == 1) {
                    ad7Var.X = h13Var.b(ki4Var);
                    break;
                } else if (i == 2) {
                    e80 e80Var = (e80) ad7Var.X;
                    if (e80Var != null) {
                        e80Var.a();
                    }
                    ad7Var.X = null;
                    break;
                }
                break;
            default:
                gi4 gi4Var = (gi4) obj3;
                ad7 ad7Var2 = (ad7) obj2;
                h13 h13Var2 = (h13) obj;
                int i2 = yh4.a[nh4Var.ordinal()];
                if (i2 == 3) {
                    ad7Var2.X = h13Var2.b(gi4Var);
                    break;
                } else if (i2 == 4) {
                    ad7Var2.X = null;
                    break;
                }
                break;
        }
    }
}
