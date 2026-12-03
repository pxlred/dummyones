package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class tb3 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ ll5 Z;
    public final /* synthetic */ byte h0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tb3(String str, ll5 ll5Var, int i, int i2) {
        this.X = (byte) 2;
        this.Y = str;
        this.Z = ll5Var;
        this.h0 = i2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        byte b2 = this.h0;
        ll5 ll5Var = this.Z;
        String str = this.Y;
        lf1 lf1Var = (lf1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                s38.e(str, ll5Var, lf1Var, o42.t0(b2 | 1));
                break;
            case 1:
                s38.e(str, ll5Var, lf1Var, o42.t0(b2 | 1));
                break;
            default:
                o47.n(str, ll5Var, lf1Var, o42.t0(1), b2);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tb3(String str, ll5 ll5Var, int i, byte b) {
        this.X = b;
        this.Y = str;
        this.Z = ll5Var;
        this.h0 = i;
    }
}
