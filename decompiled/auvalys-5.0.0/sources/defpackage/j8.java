package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class j8 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ v13 Y;
    public final /* synthetic */ short Z;
    public final /* synthetic */ byte h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ j8(Object obj, Object obj2, v13 v13Var, int i, int i2, byte b) {
        this.X = b;
        this.i0 = obj;
        this.j0 = obj2;
        this.Y = v13Var;
        this.Z = i;
        this.h0 = i2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        short s = this.Z;
        Object obj3 = this.j0;
        Object obj4 = this.i0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(s | 1);
                dt1.a((wp7) obj4, (ll5) obj3, this.Y, (lf1) obj, iT0, this.h0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(s | 1);
                tt3.e0((String) obj4, (f13) obj3, this.Y, (lf1) obj, iT02, this.h0);
                break;
        }
        return dj9Var;
    }
}
