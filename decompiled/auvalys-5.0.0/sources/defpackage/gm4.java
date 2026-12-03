package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gm4 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ byte Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gm4(Object obj, Object obj2, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.Y = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        byte b2 = this.Y;
        Object obj3 = this.h0;
        Object obj4 = this.Z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ym4.k((ix0) obj4, (ll5) obj3, (lf1) obj, o42.t0(b2 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                y06.q((zt5) obj4, (f13) obj3, (lf1) obj, o42.t0(b2 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                j18.h((n18) obj4, (h13) obj3, (lf1) obj, o42.t0(b2 | 1));
                break;
        }
        return dj9Var;
    }
}
