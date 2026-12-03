package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gv3 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ ll5 Z;
    public final /* synthetic */ int h0;

    public /* synthetic */ gv3(List list, ll5 ll5Var, int i, byte b) {
        this.X = b;
        this.Y = list;
        this.Z = ll5Var;
        this.h0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.h0;
        ll5 ll5Var = this.Z;
        List list = this.Y;
        lf1 lf1Var = (lf1) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                qv3.f(list, ll5Var, lf1Var, o42.t0(i | 1));
                break;
            default:
                num.intValue();
                k07.e(list, ll5Var, lf1Var, o42.t0(i | 1));
                break;
        }
        return dj9Var;
    }
}
