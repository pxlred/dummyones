package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class q99 implements v13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ q99(f13 f13Var, ce1 ce1Var, ce1 ce1Var2, int i) {
        this.Z = f13Var;
        this.h0 = ce1Var;
        this.i0 = ce1Var2;
        this.Y = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.i0;
        Object obj4 = this.h0;
        Object obj5 = this.Z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(1);
                aa9.j((ca9) obj5, (ll5) obj4, (k99) obj3, this.Y, (lf1) obj, iT0);
                break;
            default:
                ((Integer) obj2).getClass();
                oz.E((f13) obj5, (ce1) obj4, (ce1) obj3, (lf1) obj, o42.t0(this.Y | 1));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ q99(ca9 ca9Var, ll5 ll5Var, k99 k99Var, int i, int i2) {
        this.Z = ca9Var;
        this.h0 = ll5Var;
        this.i0 = k99Var;
        this.Y = i;
    }
}
