package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class n99 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ll5 Y;
    public final /* synthetic */ ca9 Z;
    public final /* synthetic */ g99 h0;
    public final /* synthetic */ int i0;

    public /* synthetic */ n99(ll5 ll5Var, ca9 ca9Var, g99 g99Var, int i, byte b) {
        this.X = b;
        this.Y = ll5Var;
        this.Z = ca9Var;
        this.h0 = g99Var;
        this.i0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.i0;
        g99 g99Var = this.h0;
        ca9 ca9Var = this.Z;
        ll5 ll5Var = this.Y;
        lf1 lf1Var = (lf1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                aa9.o(ll5Var, ca9Var, g99Var, lf1Var, o42.t0(i | 1));
                break;
            default:
                aa9.g(ll5Var, ca9Var, g99Var, lf1Var, o42.t0(i | 1));
                break;
        }
        return dj9Var;
    }
}
