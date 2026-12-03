package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class kr2 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ int h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ kr2(Object obj, boolean z, boolean z2, Object obj2, int i, byte b) {
        this.X = b;
        this.i0 = obj;
        this.Y = z;
        this.Z = z2;
        this.j0 = obj2;
        this.h0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.h0;
        Object obj3 = this.j0;
        Object obj4 = this.i0;
        switch (b) {
            case 0:
                ((Integer) obj2).intValue();
                int iT0 = o42.t0(i | 1);
                lr2.b((fr2) obj4, this.Y, this.Z, (ll5) obj3, (lf1) obj, iT0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                tt3.S((wc5) obj4, this.Y, this.Z, (ai6) obj3, (lf1) obj, iT02);
                break;
        }
        return dj9Var;
    }
}
