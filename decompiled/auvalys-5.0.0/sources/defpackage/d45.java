package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class d45 implements v13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ long Y;
    public final /* synthetic */ f13 Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;

    public /* synthetic */ d45(fc5 fc5Var, rc8 rc8Var, long j, f13 f13Var, f13 f13Var2, f13 f13Var3, f13 f13Var4, f13 f13Var5, int i) {
        this.h0 = fc5Var;
        this.i0 = rc8Var;
        this.Y = j;
        this.Z = f13Var;
        this.j0 = f13Var2;
        this.k0 = f13Var3;
        this.l0 = f13Var4;
        this.m0 = f13Var5;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.m0;
        Object obj4 = this.l0;
        Object obj5 = this.k0;
        Object obj6 = this.j0;
        Object obj7 = this.i0;
        Object obj8 = this.h0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(1797185);
                y12.g((fc5) obj8, (rc8) obj7, this.Y, this.Z, (f13) obj6, (f13) obj5, (f13) obj4, (f13) obj3, (lf1) obj, iT0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(262657);
                eh9.z((String) obj8, (t87) obj7, (o97) obj6, this.Y, (List) obj5, (l87) obj4, this.Z, (ll5) obj3, (lf1) obj, iT02);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ d45(String str, t87 t87Var, o97 o97Var, long j, List list, l87 l87Var, f13 f13Var, ll5 ll5Var, int i) {
        this.h0 = str;
        this.i0 = t87Var;
        this.j0 = o97Var;
        this.Y = j;
        this.k0 = list;
        this.l0 = l87Var;
        this.Z = f13Var;
        this.m0 = ll5Var;
    }
}
