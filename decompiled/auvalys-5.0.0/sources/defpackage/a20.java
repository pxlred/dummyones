package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class a20 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ h13 h0;

    public /* synthetic */ a20(String str, boolean z, h13 h13Var, int i, byte b) {
        this.X = b;
        this.Y = str;
        this.Z = z;
        this.h0 = h13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        h13 h13Var = this.h0;
        boolean z = this.Z;
        String str = this.Y;
        lf1 lf1Var = (lf1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                dt1.l(str, z, h13Var, lf1Var, o42.t0(1));
                break;
            case 1:
                k02.j(str, z, h13Var, lf1Var, o42.t0(385));
                break;
            default:
                y32.a(str, z, h13Var, lf1Var, o42.t0(1));
                break;
        }
        return dj9Var;
    }
}
