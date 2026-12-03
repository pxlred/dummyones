package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class g2a implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ g2a(aj0 aj0Var, zq5 zq5Var) {
        this.Y = aj0Var;
        this.Z = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.Z;
        Object obj4 = this.Y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ((gn6) obj4).a((wp7) obj3, (lf1) obj, o42.t0(9));
                break;
            default:
                aj0 aj0Var = (aj0) obj4;
                zq5 zq5Var = (zq5) obj3;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    du6 du6Var = i2a.b;
                    e86 e86Var = di3.a;
                    am7.m(aj0Var, du6Var, R.string.you_pause_search, null, wl1.f(null, "search_off"), false, false, null, false, null, b33Var, 0, 8168);
                    hl3 hl3VarG = wl1.g("clear_all", "clear_all");
                    Object objP = b33Var.P();
                    if (objP == kf1.a) {
                        objP = new gf9(zq5Var, (byte) 4);
                        b33Var.k0(objP);
                    }
                    am7.a(R.string.you_clear_search, null, hl3VarG, false, null, null, (f13) objP, b33Var, 100663296, 250);
                    break;
                }
        }
        return dj9Var;
    }

    public /* synthetic */ g2a(gn6 gn6Var, wp7 wp7Var, int i) {
        this.Y = gn6Var;
        this.Z = wp7Var;
    }
}
