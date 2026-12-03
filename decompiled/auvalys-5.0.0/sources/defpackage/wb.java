package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class wb implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ f13 Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;

    public /* synthetic */ wb(f13 f13Var, ll5 ll5Var, boolean z, p08 p08Var, yg0 yg0Var, rd0 rd0Var, x46 x46Var, int i) {
        this.Y = f13Var;
        this.h0 = ll5Var;
        this.Z = z;
        this.i0 = p08Var;
        this.j0 = yg0Var;
        this.k0 = rd0Var;
        this.l0 = x46Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.l0;
        Object obj4 = this.k0;
        Object obj5 = this.j0;
        Object obj6 = this.i0;
        Object obj7 = this.h0;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(229385);
                y06.a((qp5) obj7, this.Z, (ArrayList) obj6, (List) obj5, (bq) obj4, this.Y, (h13) obj3, (lf1) obj, iT0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT02 = o42.t0(817889281);
                eh9.u(this.Y, (ll5) obj7, this.Z, (p08) obj6, (yg0) obj5, (rd0) obj4, (x46) obj3, (lf1) obj, iT02);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ wb(qp5 qp5Var, boolean z, ArrayList arrayList, List list, bq bqVar, f13 f13Var, h13 h13Var, int i) {
        this.h0 = qp5Var;
        this.Z = z;
        this.i0 = arrayList;
        this.j0 = list;
        this.k0 = bqVar;
        this.Y = f13Var;
        this.l0 = h13Var;
    }
}
