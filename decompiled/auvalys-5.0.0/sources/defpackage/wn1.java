package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class wn1 implements v13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ String Y;
    public final /* synthetic */ String Z;

    public /* synthetic */ wn1(String str, int i, String str2) {
        this.Y = str;
        this.Z = str2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        lf1 lf1Var = (lf1) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                sd0.l(this.Y, this.Z, lf1Var, o42.t0(1));
                break;
            default:
                int iIntValue = num.intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    y32.g(this.Y, this.Z, null, 0L, b33Var, 0, 12);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ wn1(String str, String str2) {
        this.Y = str;
        this.Z = str2;
    }
}
