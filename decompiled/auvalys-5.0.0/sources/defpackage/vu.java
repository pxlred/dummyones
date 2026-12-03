package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class vu implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ h13 Z;
    public final /* synthetic */ int h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;

    public /* synthetic */ vu(la1 la1Var, List list, String str, String str2, String str3, h13 h13Var, h13 h13Var2, int i) {
        this.X = (byte) 1;
        this.i0 = la1Var;
        this.j0 = list;
        this.Y = str;
        this.k0 = str2;
        this.l0 = str3;
        this.Z = h13Var;
        this.m0 = h13Var2;
        this.h0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.h0;
        Object obj3 = this.m0;
        Object obj4 = this.l0;
        Object obj5 = this.k0;
        Object obj6 = this.j0;
        Object obj7 = this.Y;
        Object obj8 = this.i0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                y76.d((zf2) obj8, (String) obj7, (ny3) obj6, this.Z, (f13) obj5, (z46) obj4, (wp7) obj3, (lf1) obj, iT0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                q42.d((la1) obj8, (List) obj6, (String) obj7, (String) obj5, (String) obj4, this.Z, (h13) obj3, (lf1) obj, iT02);
                break;
            case 2:
                ((Integer) obj2).intValue();
                int iT03 = o42.t0(i | 1);
                dt1.x((zf2) obj8, (String) obj7, (ny3) obj6, this.Z, (f13) obj5, (x46) obj4, (wp7) obj3, (lf1) obj, iT03);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT04 = o42.t0(i | 1);
                ah.u((lv9) obj8, (ll5) obj7, (sd9) obj6, (up5) obj5, (qd) obj4, (lj1) obj3, this.Z, (lf1) obj, iT04);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ vu(zf2 zf2Var, String str, ny3 ny3Var, h13 h13Var, f13 f13Var, x46 x46Var, wp7 wp7Var, int i, byte b) {
        this.X = b;
        this.i0 = zf2Var;
        this.Y = str;
        this.j0 = ny3Var;
        this.Z = h13Var;
        this.k0 = f13Var;
        this.l0 = x46Var;
        this.m0 = wp7Var;
        this.h0 = i;
    }

    public /* synthetic */ vu(lv9 lv9Var, ll5 ll5Var, sd9 sd9Var, up5 up5Var, qd qdVar, lj1 lj1Var, h13 h13Var, int i) {
        this.X = (byte) 3;
        this.i0 = lv9Var;
        this.Y = ll5Var;
        this.j0 = sd9Var;
        this.k0 = up5Var;
        this.l0 = qdVar;
        this.m0 = lj1Var;
        this.Z = h13Var;
        this.h0 = i;
    }
}
