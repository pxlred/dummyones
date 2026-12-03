package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ub3 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ boolean Z;

    public /* synthetic */ ub3(String str, boolean z, int i, byte b) {
        this.X = b;
        this.Y = str;
        this.Z = z;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        boolean z = this.Z;
        String str = this.Y;
        lf1 lf1Var = (lf1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                s38.C(str, z, lf1Var, o42.t0(1));
                break;
            default:
                k07.j(str, z, lf1Var, o42.t0(1));
                break;
        }
        return dj9Var;
    }
}
