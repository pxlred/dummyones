package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ue4 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ float Y;
    public final /* synthetic */ ll5 Z;
    public final /* synthetic */ int h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ ue4(wp7 wp7Var, fk6 fk6Var, ll5 ll5Var, float f, int i) {
        this.i0 = wp7Var;
        this.j0 = fk6Var;
        this.Z = ll5Var;
        this.Y = f;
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
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                oz.v((wp7) obj4, (fk6) obj3, this.Z, this.Y, (lf1) obj, iT0);
                break;
            default:
                ((Integer) obj2).intValue();
                int iT02 = o42.t0(i | 1);
                tt3.M((String) obj4, this.Y, (f13) obj3, this.Z, (lf1) obj, iT02);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ ue4(String str, float f, f13 f13Var, ll5 ll5Var, int i) {
        this.i0 = str;
        this.Y = f;
        this.j0 = f13Var;
        this.Z = ll5Var;
        this.h0 = i;
    }
}
