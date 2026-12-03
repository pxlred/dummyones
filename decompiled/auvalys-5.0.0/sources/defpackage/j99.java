package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class j99 implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ j99(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        hl3 hl3VarG;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        il5 il5Var = il5.b;
        Object obj4 = this.Y;
        switch (b) {
            case 0:
                ca9 ca9Var = (ca9) obj4;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b33Var.V();
                    break;
                } else {
                    ll5 ll5VarF = l68.f(il5Var, 1.0f);
                    b85 b85VarC = de0.c(t.n0, false);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarF);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(p74.W0);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, b85VarC);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB);
                    aa9.j(ca9Var, null, null, 0, b33Var, 0);
                    b33Var.q(true);
                    break;
                }
            default:
                ai6 ai6Var = (ai6) obj4;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((b33) lf1Var2).h(zBooleanValue) ? 4 : 2;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(1 & iIntValue2, (iIntValue2 & 19) != 18)) {
                    b33Var2.V();
                    break;
                } else {
                    if (zBooleanValue) {
                        e86 e86Var = di3.a;
                        hl3VarG = wl1.f(null, "volume_off");
                    } else {
                        e86 e86Var2 = di3.a;
                        hl3VarG = wl1.g("volume_down", "volume_down");
                    }
                    hl3 hl3Var = hl3VarG;
                    String strI = un9.i(R.string.look_mute, b33Var2);
                    long jC = ai6Var.a;
                    if (!zBooleanValue) {
                        jC = p81.c(jC, 0.72f);
                    }
                    fi3.a(hl3Var, strI, l68.m(il5Var, 24.0f), jC, b33Var2, 384, 0);
                    break;
                }
        }
        return dj9Var;
    }
}
