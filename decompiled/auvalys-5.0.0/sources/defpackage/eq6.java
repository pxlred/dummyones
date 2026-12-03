package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class eq6 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ it6 Y;
    public final /* synthetic */ h13 Z;
    public final /* synthetic */ byte h0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ eq6(it6 it6Var, h13 h13Var, int i, byte b) {
        this.X = b;
        this.Y = it6Var;
        this.Z = h13Var;
        this.h0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        byte b2 = this.h0;
        h13 h13Var = this.Z;
        it6 it6Var = this.Y;
        lf1 lf1Var = (lf1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                yq6.l(it6Var, h13Var, lf1Var, o42.t0(b2 | 1));
                break;
            default:
                yq6.o(it6Var, h13Var, lf1Var, o42.t0(b2 | 1));
                break;
        }
        return dj9Var;
    }
}
