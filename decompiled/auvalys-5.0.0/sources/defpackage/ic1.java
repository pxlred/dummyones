package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ic1 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ll5 Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ short h0;
    public final /* synthetic */ byte i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ic1(Object obj, Object obj2, ll5 ll5Var, boolean z, int i, int i2, byte b) {
        this.X = b;
        this.j0 = obj;
        this.k0 = obj2;
        this.Y = ll5Var;
        this.Z = z;
        this.h0 = i;
        this.i0 = i2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Throwable {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        short s = this.h0;
        Object obj3 = this.k0;
        Object obj4 = this.j0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(s | 1);
                nc1.d((sp5) obj4, (ny3) obj3, this.Y, this.Z, (lf1) obj, iT0, this.i0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(s | 1);
                v62.i((v05) obj4, (m05) obj3, this.Y, this.Z, (lf1) obj, iT02, this.i0);
                break;
        }
        return dj9Var;
    }
}
