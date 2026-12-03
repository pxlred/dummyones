package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class fi2 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ h13 Z;
    public final /* synthetic */ String h0;

    public /* synthetic */ fi2(int i, h13 h13Var, String str, String str2) {
        this.X = (byte) 0;
        this.Y = str;
        this.h0 = str2;
        this.Z = h13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        String str = this.h0;
        h13 h13Var = this.Z;
        String str2 = this.Y;
        lf1 lf1Var = (lf1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                mi2.g(o42.t0(1), lf1Var, h13Var, str2, str);
                break;
            case 1:
                y12.d(o42.t0(49), lf1Var, h13Var, str2, str);
                break;
            default:
                w02.R(o42.t0(49), lf1Var, h13Var, str2, str);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ fi2(String str, h13 h13Var, String str2, int i, byte b) {
        this.X = b;
        this.Y = str;
        this.Z = h13Var;
        this.h0 = str2;
    }
}
