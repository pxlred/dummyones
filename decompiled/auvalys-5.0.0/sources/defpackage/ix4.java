package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ix4 implements v13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ f13 h0;
    public final /* synthetic */ short i0;
    public final /* synthetic */ Object j0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ix4(hl3 hl3Var, float f, boolean z, f13 f13Var, int i) {
        this.j0 = hl3Var;
        this.Z = f;
        this.Y = z;
        this.h0 = f13Var;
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
                tt3.k((hl3) obj3, this.Z, this.Y, this.h0, (lf1) obj, iT0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(s | 1);
                ah.i(this.Y, this.Z, this.h0, (f13) obj3, (lf1) obj, iT02);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ix4(boolean z, float f, f13 f13Var, f13 f13Var2, int i) {
        this.Y = z;
        this.Z = f;
        this.h0 = f13Var;
        this.j0 = f13Var2;
        this.i0 = i;
    }
}
