package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class s93 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ int Z;

    public /* synthetic */ s93(String str, int i, int i2) {
        this.X = (byte) 0;
        this.Y = str;
        this.Z = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.Z;
        String str = this.Y;
        lf1 lf1Var = (lf1) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                y76.i(str, i, lf1Var, o42.t0(49));
                break;
            case 1:
                num.intValue();
                am7.d(str, lf1Var, o42.t0(i | 1));
                break;
            default:
                num.intValue();
                j18.g(str, lf1Var, o42.t0(i | 1));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ s93(byte b, int i, String str) {
        this.X = b;
        this.Y = str;
        this.Z = i;
    }
}
