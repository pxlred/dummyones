package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class rz7 implements v13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ String Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ byte h0;
    public final /* synthetic */ Object i0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ rz7(String str, int i, f13 f13Var, int i2) {
        this.Y = str;
        this.Z = i;
        this.i0 = f13Var;
        this.h0 = i2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        byte b2 = this.h0;
        int i = this.Z;
        Object obj3 = this.i0;
        String str = this.Y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                mj7.V(str, i, (f13) obj3, (lf1) obj, o42.t0(b2 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                gf8.e(str, (ll5) obj3, (lf1) obj, o42.t0(i | 1), b2);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ rz7(String str, ll5 ll5Var, int i, int i2) {
        this.Y = str;
        this.i0 = ll5Var;
        this.Z = i;
        this.h0 = i2;
    }
}
