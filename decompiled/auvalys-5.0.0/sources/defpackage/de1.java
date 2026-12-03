package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class de1 implements y13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ de1(byte b) {
        this.X = b;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                ll5 ll5Var = (ll5) obj2;
                int iIntValue = ((Integer) obj4).intValue();
                ll5Var.getClass();
                y06.c((fc5) obj, ll5Var, null, null, (lf1) obj3, iIntValue & 126, 12);
                return dj9Var;
            case 1:
                th6 th6Var = (th6) obj;
                ll5 ll5Var2 = (ll5) obj2;
                lf1 lf1Var = (lf1) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                th6Var.getClass();
                ll5Var2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    i = ((iIntValue2 & 8) == 0 ? ((b33) lf1Var).g(th6Var) : ((b33) lf1Var).i(th6Var) ? 4 : 2) | iIntValue2;
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= ((b33) lf1Var).g(ll5Var2) ? 32 : 16;
                }
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(i & 1, (i & 147) != 146)) {
                    rr5.f(th6Var, ll5Var2, b33Var, (i & 14) | 8 | (i & 112));
                } else {
                    b33Var.V();
                }
                return dj9Var;
            case 2:
                lf1 lf1Var2 = (lf1) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((oe0) obj).getClass();
                ((wb4) obj2).getClass();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue3 & 1, (iIntValue3 & 129) != 128)) {
                    b33Var2.V();
                }
                return dj9Var;
            default:
                return new ue6((zl1) obj, (Context) obj2, (eu7) obj3, (vw4) obj4);
        }
    }
}
