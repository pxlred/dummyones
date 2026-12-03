package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qq8 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ qq8(ky9 ky9Var, g76 g76Var, int i, int i2) {
        this.X = (byte) 6;
        this.Z = ky9Var;
        this.h0 = g76Var;
        this.Y = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.Y;
        Object obj3 = this.h0;
        Object obj4 = this.Z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                mj7.g0((ll5) obj4, (v13) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ((l89) obj4).b((yz7) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                ((l89) obj4).c((la1) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                ((l89) obj4).e((ce1) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 4:
                ((Integer) obj2).intValue();
                ((ne9) obj4).a(obj3, (lf1) obj, o42.t0(i | 1));
                break;
            case 5:
                ((Integer) obj2).intValue();
                oz.B((String) obj4, (f13) obj3, (lf1) obj, o42.t0(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                l80.j((ky9) obj4, (g76) obj3, i, (lf1) obj, o42.t0(1));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ qq8(Object obj, Object obj2, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.Y = i;
    }
}
