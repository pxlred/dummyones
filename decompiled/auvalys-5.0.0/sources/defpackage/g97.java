package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class g97 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ long h0;
    public final /* synthetic */ int i0;

    public /* synthetic */ g97(String str, long j, f13 f13Var, int i) {
        this.X = (byte) 2;
        this.Y = str;
        this.h0 = j;
        this.Z = f13Var;
        this.i0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.i0;
        Object obj3 = this.Z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                s38.f0(this.Y, (String) obj3, this.h0, (lf1) obj, iT0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                s38.f0(this.Y, (String) obj3, this.h0, (lf1) obj, iT02);
                break;
            default:
                ((Integer) obj2).intValue();
                int iT03 = o42.t0(i | 1);
                j18.l(this.Y, this.h0, (f13) obj3, (lf1) obj, iT03);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ g97(String str, String str2, long j, int i, byte b) {
        this.X = b;
        this.Y = str;
        this.Z = str2;
        this.h0 = j;
        this.i0 = i;
    }
}
