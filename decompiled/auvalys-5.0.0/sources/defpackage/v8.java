package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class v8 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ j5a Y;

    public /* synthetic */ v8(j5a j5aVar, byte b) {
        this.X = b;
        this.Y = j5aVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        il5 il5Var = il5.b;
        j5a j5aVar = this.Y;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(1 & iIntValue, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else if (j5aVar != null) {
                    b33Var.b0(235175139);
                    String str = j5aVar.h;
                    String str2 = j5aVar.e;
                    if (str2 == null) {
                        str2 = j5aVar.f;
                    }
                    dt1.f(str, str2, l80.f, b33Var, 384);
                    b33Var.q(false);
                    break;
                } else {
                    b33Var.b0(235172029);
                    dt1.E(l68.m(il5Var, 44.0f), b33Var, 6);
                    b33Var.q(false);
                    break;
                }
            default:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    ll5 ll5VarB = rr5.B(l68.m(il5Var, 44.0f), hk7.a);
                    rb2 rb2Var = i89.a;
                    ll5 ll5VarH = bi1.h(ll5VarB, ((k76) b33Var2.k(rb2Var)).c, oz.z);
                    b85 b85VarC = de0.c(t.n0, false);
                    int iHashCode = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM = b33Var2.m();
                    ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarH);
                    ff1.l.getClass();
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(p74.W0);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, t.O0, b85VarC);
                    nl8.B(b33Var2, t.N0, sb6VarM);
                    nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var2);
                    nl8.B(b33Var2, t.M0, ll5VarB2);
                    String str3 = j5aVar != null ? j5aVar.h : null;
                    if (str3 != null) {
                        b33Var2.b0(2047215137);
                        s38.e(str3, pe0.a.b(), b33Var2, 0);
                    } else {
                        b33Var2.b0(-960785600);
                        e86 e86Var = di3.a;
                        fi3.a(wl1.f(null, "user"), null, l68.m(il5Var, 26.0f), ((k76) b33Var2.k(rb2Var)).f, b33Var2, 432, 0);
                    }
                    b33Var2.q(false);
                    b33Var2.q(true);
                    break;
                }
        }
        return dj9Var;
    }
}
