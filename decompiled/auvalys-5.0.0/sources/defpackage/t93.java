package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class t93 implements v13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ int Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ w13 h0;

    public /* synthetic */ t93(float f, ce1 ce1Var, int i) {
        this.Z = f;
        this.h0 = ce1Var;
        this.Y = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        w13 w13Var = this.h0;
        float f = this.Z;
        int i = this.Y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                y76.f(f, (ce1) w13Var, (lf1) obj, o42.t0(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                q42.h(i, f, (f13) w13Var, (lf1) obj, o42.t0(385));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ t93(int i, float f, f13 f13Var, int i2) {
        this.Y = i;
        this.Z = f;
        this.h0 = f13Var;
    }
}
