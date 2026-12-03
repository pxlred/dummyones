package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class m8 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ll5 Y;
    public final /* synthetic */ int Z;

    public /* synthetic */ m8(int i, int i2, ll5 ll5Var) {
        this.X = (byte) 2;
        this.Z = i;
        this.Y = ll5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        ll5 ll5Var = this.Y;
        int i = this.Z;
        lf1 lf1Var = (lf1) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                dt1.E(ll5Var, lf1Var, o42.t0(i | 1));
                break;
            case 1:
                num.intValue();
                de0.a(ll5Var, lf1Var, o42.t0(i | 1));
                break;
            default:
                num.getClass();
                n62.l(i, o42.t0(1), lf1Var, ll5Var);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ m8(ll5 ll5Var, int i, byte b) {
        this.X = b;
        this.Y = ll5Var;
        this.Z = i;
    }
}
