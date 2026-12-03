package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class lz2 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ai6 Y;

    public /* synthetic */ lz2(ai6 ai6Var, byte b) {
        this.X = b;
        this.Y = ai6Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        hl3 hl3VarF;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        il5 il5Var = il5.b;
        ai6 ai6Var = this.Y;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    e86 e86Var = di3.a;
                    hl3 hl3VarF2 = wl1.f(null, "more_horiz");
                    String strI = un9.i(R.string.lyrics_menu, b33Var);
                    long j = ai6Var.a;
                    e86 e86Var2 = w05.a;
                    fi3.a(hl3VarF2, strI, l68.m(il5Var, 24.0f), p81.c(j, ((Boolean) w05.c.getValue()).booleanValue() ? 1.0f : 0.38f), b33Var, 384, 0);
                    break;
                }
            case 1:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    hl3 hl3Var = tq1.f;
                    e86 e86Var3 = di3.a;
                    fi3.a(wl1.f(hl3Var, "more"), un9.i(R.string.look_player_menu, b33Var2), l68.m(il5Var, 22.0f), ai6Var.a, b33Var2, 384, 0);
                    break;
                }
            case 2:
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    b33Var3.V();
                    break;
                } else {
                    hl3 hl3Var2 = tq1.f;
                    e86 e86Var4 = di3.a;
                    fi3.a(wl1.f(hl3Var2, "more"), un9.i(R.string.look_player_menu, b33Var3), l68.m(il5Var, 24.0f), ai6Var.a, b33Var3, 384, 0);
                    break;
                }
            case 3:
                lf1 lf1Var4 = (lf1) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                b33 b33Var4 = (b33) lf1Var4;
                if (!b33Var4.S(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    b33Var4.V();
                    break;
                } else {
                    e86 e86Var5 = w05.a;
                    if (w05.a()) {
                        e86 e86Var6 = di3.a;
                        hl3VarF = wl1.g("fullscreen_exit", "fullscreen_exit");
                    } else {
                        e86 e86Var7 = di3.a;
                        hl3VarF = wl1.f(null, "fullscreen");
                    }
                    fi3.a(hl3VarF, un9.i(R.string.lyrics_fullscreen, b33Var4), l68.m(il5Var, 24.0f), ai6Var.a, b33Var4, 384, 0);
                    break;
                }
            default:
                lf1 lf1Var5 = (lf1) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                b33 b33Var5 = (b33) lf1Var5;
                if (!b33Var5.S(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    b33Var5.V();
                    break;
                } else {
                    e86 e86Var8 = di3.a;
                    fi3.a(wl1.f(null, "bluetooth"), un9.i(R.string.look_output_device, b33Var5), l68.m(il5Var, 24.0f), ai6Var.a, b33Var5, 384, 0);
                    break;
                }
        }
        return dj9Var;
    }
}
