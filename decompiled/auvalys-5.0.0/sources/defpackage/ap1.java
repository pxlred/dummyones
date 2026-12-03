package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ap1 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;

    public /* synthetic */ ap1(byte b, boolean z) {
        this.X = b;
        this.Y = z;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        long j;
        long j2;
        String str;
        long j3;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        boolean z = this.Y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                sg0.j(o42.t0(1), (lf1) obj, z);
                break;
            case 1:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    hl3 hl3Var = cd4.a;
                    hl3 hl3VarG = z ? cd4.g() : cd4.f();
                    if (z) {
                        b33Var.b0(-1155549343);
                        j = ((k76) b33Var.k(i89.a)).h;
                    } else {
                        b33Var.b0(-1155548641);
                        j = ((k76) b33Var.k(i89.a)).e;
                    }
                    b33Var.q(false);
                    fi3.a(hl3VarG, null, null, j, b33Var, 48, 4);
                    break;
                }
            case 2:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    hl3 hl3Var2 = cd4.a;
                    hl3 hl3VarG2 = z ? cd4.g() : cd4.f();
                    if (z) {
                        b33Var2.b0(880313282);
                        j2 = ((k76) b33Var2.k(i89.a)).h;
                    } else {
                        b33Var2.b0(880313984);
                        j2 = ((k76) b33Var2.k(i89.a)).e;
                    }
                    b33Var2.q(false);
                    fi3.a(hl3VarG2, null, null, j2, b33Var2, 48, 4);
                    break;
                }
            case 3:
                ((Integer) obj2).intValue();
                ((e94) obj).getClass();
                break;
            case 4:
                ((Integer) obj2).getClass();
                ym4.f(o42.t0(1), (lf1) obj, z);
                break;
            case 5:
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var3 = (b33) lf1Var3;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    b33Var3.V();
                    break;
                } else {
                    if (z) {
                        e86 e86Var = di3.a;
                        str = "heart_filled";
                    } else {
                        e86 e86Var2 = di3.a;
                        str = "heart";
                    }
                    hl3 hl3VarF = wl1.f(null, str);
                    String strI = un9.i(R.string.menus_like, b33Var3);
                    if (z) {
                        b33Var3.b0(381104636);
                        j3 = ((k76) b33Var3.k(i89.a)).n ? -205359566290944L : -216397632241664L;
                    } else {
                        b33Var3.b0(381105741);
                        j3 = ((k76) b33Var3.k(i89.a)).e;
                    }
                    b33Var3.q(false);
                    fi3.a(hl3VarF, strI, l68.m(il5.b, 24.0f), j3, b33Var3, 384, 0);
                    break;
                }
            case 6:
                ((Integer) obj2).getClass();
                eh9.q(o42.t0(1), (lf1) obj, z);
                break;
            default:
                ((Integer) obj2).getClass();
                tt3.G(o42.t0(7), (lf1) obj, z);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ ap1(boolean z, int i, byte b) {
        this.X = b;
        this.Y = z;
    }
}
