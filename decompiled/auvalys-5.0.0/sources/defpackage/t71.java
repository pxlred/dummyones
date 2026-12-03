package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class t71 implements v13 {
    public final /* synthetic */ byte X = 3;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ f13 h0;
    public final /* synthetic */ boolean i0;
    public final /* synthetic */ int j0;
    public final /* synthetic */ byte k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ t71(bq bqVar, String str, boolean z, String str2, List list, h13 h13Var, f13 f13Var, int i, int i2) {
        this.l0 = bqVar;
        this.Y = str;
        this.i0 = z;
        this.Z = str2;
        this.m0 = list;
        this.n0 = h13Var;
        this.h0 = f13Var;
        this.j0 = i;
        this.k0 = i2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.j0;
        Object obj3 = this.n0;
        Object obj4 = this.m0;
        Object obj5 = this.Z;
        Object obj6 = this.Y;
        Object obj7 = this.l0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(i | 1);
                tt3.j((wp7) obj7, (String) obj6, (ArrayList) obj3, (String) obj5, (String) obj4, this.h0, this.i0, (lf1) obj, iT0, this.k0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(i | 1);
                s22.a((String) obj6, (String) obj5, (List) obj7, this.h0, (hl3) obj4, this.i0, (x13) obj3, (lf1) obj, iT02, this.k0);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iT03 = o42.t0(i | 1);
                ah.f(this.h0, (ll5) obj7, this.i0, (bi3) obj6, (aq5) obj5, (p08) obj4, (v13) obj3, (lf1) obj, iT03, this.k0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT04 = o42.t0(i | 1);
                v62.c((bq) obj7, (String) obj6, this.i0, (String) obj5, (List) obj4, (h13) obj3, this.h0, (lf1) obj, iT04, this.k0);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ t71(f13 f13Var, ll5 ll5Var, boolean z, bi3 bi3Var, aq5 aq5Var, p08 p08Var, v13 v13Var, int i, int i2) {
        this.h0 = f13Var;
        this.l0 = ll5Var;
        this.i0 = z;
        this.Y = bi3Var;
        this.Z = aq5Var;
        this.m0 = p08Var;
        this.n0 = v13Var;
        this.j0 = i;
        this.k0 = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ t71(wp7 wp7Var, String str, ArrayList arrayList, String str2, String str3, f13 f13Var, boolean z, int i, int i2) {
        this.l0 = wp7Var;
        this.Y = str;
        this.n0 = arrayList;
        this.Z = str2;
        this.m0 = str3;
        this.h0 = f13Var;
        this.i0 = z;
        this.j0 = i;
        this.k0 = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ t71(String str, String str2, List list, f13 f13Var, hl3 hl3Var, boolean z, x13 x13Var, int i, int i2) {
        this.Y = str;
        this.Z = str2;
        this.l0 = list;
        this.h0 = f13Var;
        this.m0 = hl3Var;
        this.i0 = z;
        this.n0 = x13Var;
        this.j0 = i;
        this.k0 = i2;
    }
}
