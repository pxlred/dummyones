package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class v35 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ fc5 Y;
    public final /* synthetic */ List Z;
    public final /* synthetic */ f13 h0;

    public /* synthetic */ v35(fc5 fc5Var, List list, f13 f13Var, int i, byte b) {
        this.X = b;
        this.Y = fc5Var;
        this.Z = list;
        this.h0 = f13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        f13 f13Var = this.h0;
        List list = this.Z;
        fc5 fc5Var = this.Y;
        lf1 lf1Var = (lf1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                d6.g(fc5Var, list, f13Var, lf1Var, o42.t0(385));
                break;
            case 1:
                d6.g(fc5Var, list, f13Var, lf1Var, o42.t0(385));
                break;
            default:
                d6.h(fc5Var, list, f13Var, lf1Var, o42.t0(385));
                break;
        }
        return dj9Var;
    }
}
