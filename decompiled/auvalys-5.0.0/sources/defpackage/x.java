package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class x implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ f13 Y;

    public /* synthetic */ x(f13 f13Var, byte b) {
        this.X = b;
        this.Y = f13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        f13 f13Var = this.Y;
        lf1 lf1Var = (lf1) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                oz.F(f13Var, lf1Var, o42.t0(7));
                break;
            case 1:
                int iIntValue = num.intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    gf8.s(0, b33Var, f13Var, false);
                    break;
                }
            case 2:
                num.getClass();
                s38.F(f13Var, lf1Var, o42.t0(1));
                break;
            case 3:
                int iIntValue2 = num.intValue();
                b33 b33Var2 = (b33) lf1Var;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    gf8.s(0, b33Var2, f13Var, false);
                    break;
                }
            case 4:
                num.getClass();
                uq4.b(f13Var, lf1Var, o42.t0(7));
                break;
            case 5:
                num.getClass();
                k75.h(f13Var, lf1Var, o42.t0(7));
                break;
            case 6:
                num.getClass();
                k75.i(f13Var, lf1Var, o42.t0(7));
                break;
            case 7:
                num.getClass();
                k75.m(f13Var, lf1Var, o42.t0(7));
                break;
            case 8:
                num.getClass();
                n72.c(f13Var, lf1Var, o42.t0(1));
                break;
            case 9:
                num.getClass();
                v62.g(f13Var, lf1Var, o42.t0(1));
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                num.getClass();
                ps7.w(f13Var, lf1Var, o42.t0(1));
                break;
            case DictionaryEntry.READING /* 11 */:
                num.getClass();
                y12.u(f13Var, lf1Var, o42.t0(7));
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                num.getClass();
                tt3.X(f13Var, il5.b, lf1Var, o42.t0(1));
                break;
            case 13:
                int iIntValue3 = num.intValue();
                b33 b33Var3 = (b33) lf1Var;
                if (!b33Var3.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    b33Var3.V();
                    break;
                } else {
                    gf8.s(0, b33Var3, f13Var, false);
                    break;
                }
            case 14:
                num.getClass();
                hl8.d(f13Var, lf1Var, o42.t0(1));
                break;
            case 15:
                num.getClass();
                yd5.d(f13Var, lf1Var, o42.t0(1));
                break;
            case 16:
                num.getClass();
                yd5.i(f13Var, lf1Var, o42.t0(7));
                break;
            case 17:
                num.getClass();
                yd5.f(f13Var, lf1Var, o42.t0(7));
                break;
            default:
                num.getClass();
                yd5.e(f13Var, lf1Var, o42.t0(7));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ x(f13 f13Var, int i, byte b) {
        this.X = b;
        this.Y = f13Var;
    }
}
