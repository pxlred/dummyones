package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class km4 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ f13 h0;
    public final /* synthetic */ int i0;

    public /* synthetic */ km4(String str, boolean z, f13 f13Var, int i, byte b) {
        this.X = b;
        this.Y = str;
        this.Z = z;
        this.h0 = f13Var;
        this.i0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.i0;
        f13 f13Var = this.h0;
        boolean z = this.Z;
        String str = this.Y;
        lf1 lf1Var = (lf1) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.intValue();
                ym4.g(str, z, f13Var, lf1Var, o42.t0(i | 1));
                break;
            default:
                num.getClass();
                eh9.L(str, z, f13Var, lf1Var, o42.t0(i | 1));
                break;
        }
        return dj9Var;
    }
}
