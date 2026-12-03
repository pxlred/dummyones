package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class cc3 implements h13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ float Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ cc3(m52 m52Var, sj sjVar, qq3 qq3Var, float f, float f2) {
        this.h0 = m52Var;
        this.i0 = sjVar;
        this.j0 = qq3Var;
        this.Y = f;
        this.Z = f2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.j0;
        Object obj3 = this.i0;
        Object obj4 = this.h0;
        switch (b) {
            case 0:
                List list = (List) obj4;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                ne1 ne1Var = new ne1((byte) 25);
                lb4Var.c0(list.size(), new z8(ne1Var, list, (byte) 23), new b9(list, (byte) 16), new ce1(2039820996, true, new hc3(list, this.Y, (ny3) obj2, (List) obj3, this.Z)));
                break;
            default:
                m52 m52Var = (m52) obj4;
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                it0 it0VarZ = n92Var.H0().z();
                it0VarZ.i();
                n62.t(it0VarZ, m52Var, (sj) obj3);
                v62.K(it0VarZ, m52Var, ((qq3) obj2).v0);
                float f = this.Y;
                float f2 = this.Z;
                it0VarZ.p(f, f2);
                v62.K(it0VarZ, m52Var, pq3.a);
                it0VarZ.p(-f, -f2);
                it0VarZ.q();
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ cc3(List list, float f, ny3 ny3Var, List list2, float f2) {
        this.h0 = list;
        this.Y = f;
        this.j0 = ny3Var;
        this.i0 = list2;
        this.Z = f2;
    }
}
