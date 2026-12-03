package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ck5 implements y13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ k76 Y;

    public /* synthetic */ ck5(k76 k76Var, byte b) {
        this.X = b;
        this.Y = k76Var;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        k76 k76Var = this.Y;
        switch (b) {
            case 0:
                hl3 hl3Var = (hl3) obj2;
                lf1 lf1Var = (lf1) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((in) obj).getClass();
                hl3Var.getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= ((b33) lf1Var).g(hl3Var) ? 32 : 16;
                }
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 145) != 144)) {
                    b33Var.V();
                    break;
                } else {
                    fi3.a(hl3Var, un9.i(R.string.look_play_pause, b33Var), l68.m(il5.b, 20.0f), k76Var.j, b33Var, ((iIntValue >> 3) & 14) | 384, 0);
                    break;
                }
            default:
                String str = (String) obj2;
                lf1 lf1Var2 = (lf1) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((in) obj).getClass();
                str.getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= ((b33) lf1Var2).g(str) ? 32 : 16;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    b33Var2.V();
                    break;
                } else if (str.length() != 0) {
                    b33Var2.b0(-656067618);
                    z69.b(str, null, k76Var.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var2.k(i89.b)).n, b33Var2, (iIntValue2 >> 3) & 14, 24960, 110586);
                    b33Var2.q(false);
                    break;
                } else {
                    b33Var2.b0(-656264840);
                    z69.b(un9.i(R.string.perf_test_running, b33Var2), null, k76Var.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var2.k(i89.b)).n, b33Var2, 0, 24960, 110586);
                    b33Var2.q(false);
                    break;
                }
        }
        return dj9Var;
    }
}
