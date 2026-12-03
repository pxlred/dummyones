package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ak5 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ ak5(Object obj, boolean z, int i, byte b) {
        this.X = b;
        this.h0 = obj;
        this.Y = z;
        this.Z = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.Z;
        boolean z = this.Y;
        Object obj3 = this.h0;
        switch (b) {
            case 0:
                ((Integer) obj2).intValue();
                s38.Q((th6) obj3, z, (lf1) obj, o42.t0(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                s38.q((fc5) obj3, z, (lf1) obj, o42.t0(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                gf8.s(iT0, (lf1) obj, (f13) obj3, z);
                break;
            default:
                ((Integer) obj2).intValue();
                gf8.a((oe0) obj3, z, (lf1) obj, o42.t0(i | 1));
                break;
        }
        return dj9Var;
    }
}
