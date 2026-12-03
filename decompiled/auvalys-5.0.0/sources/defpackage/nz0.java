package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class nz0 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ ll5 h0;
    public final /* synthetic */ short i0;
    public final /* synthetic */ Object j0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ nz0(Object obj, long j, long j2, ll5 ll5Var, int i, byte b) {
        this.X = b;
        this.j0 = obj;
        this.Y = j;
        this.Z = j2;
        this.h0 = ll5Var;
        this.i0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        short s = this.i0;
        Object obj3 = this.j0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(s | 1);
                dt1.g((py0) obj3, this.Y, this.Z, this.h0, (lf1) obj, iT0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(s | 1);
                dt1.h((y73) obj3, this.Y, this.Z, this.h0, (lf1) obj, iT02);
                break;
        }
        return dj9Var;
    }
}
