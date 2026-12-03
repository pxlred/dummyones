package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ma1 implements la1 {
    public static final ma1 b = new ma1(0);
    public static final ma1 c = new ma1(1);
    public static final ma1 d = new ma1(2);
    public final /* synthetic */ byte a;

    public /* synthetic */ ma1(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.la1
    public final ll5 a(ll5 ll5Var, float f, boolean z) {
        switch (this.a) {
            case 0:
                if (f <= 0.0d) {
                    eq3.a("invalid weight; must be greater than zero");
                }
                if (f > Float.MAX_VALUE) {
                    f = Float.MAX_VALUE;
                }
                break;
            case 1:
                ll5Var.getClass();
                break;
            default:
                ll5Var.getClass();
                break;
        }
        return ll5Var;
    }
}
