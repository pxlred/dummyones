package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class yz6 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ b89 Z;
    public final /* synthetic */ v13 h0;
    public final /* synthetic */ short i0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yz6(long j, b89 b89Var, v13 v13Var, int i, byte b) {
        this.X = b;
        this.Y = j;
        this.Z = b89Var;
        this.h0 = v13Var;
        this.i0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        short s = this.i0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(s | 1);
                v62.p(this.Y, this.Z, this.h0, (lf1) obj, iT0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(s | 1);
                nl8.d(this.Y, this.Z, this.h0, (lf1) obj, iT02);
                break;
        }
        return dj9Var;
    }
}
