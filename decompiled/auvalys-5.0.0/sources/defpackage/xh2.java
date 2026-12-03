package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xh2 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ce1 Y;

    public /* synthetic */ xh2(ce1 ce1Var, byte b) {
        this.X = b;
        this.Y = ce1Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        ce1 ce1Var = this.Y;
        lf1 lf1Var = (lf1) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                mi2.c(ce1Var, lf1Var, o42.t0(7));
                break;
            case 1:
                int iIntValue = num.intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    ce1Var.d(ut2.a, b33Var, 6);
                    break;
                }
            case 2:
                num.getClass();
                w22.b(ce1Var, lf1Var, o42.t0(7));
                break;
            case 3:
                num.getClass();
                kz7.m(ce1Var, lf1Var, o42.t0(7));
                break;
            case 4:
                num.getClass();
                a66.f(ce1Var, lf1Var, o42.t0(7));
                break;
            case 5:
                num.getClass();
                tt3.g(ce1Var, lf1Var, o42.t0(7));
                break;
            case 6:
                num.getClass();
                f72.k(ce1Var, lf1Var, o42.t0(7));
                break;
            case 7:
                num.getClass();
                pt6.a(ce1Var, lf1Var, o42.t0(7));
                break;
            case 8:
                int iIntValue2 = num.intValue();
                b33 b33Var2 = (b33) lf1Var;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    ce1Var.l(b33Var2, 0);
                    break;
                }
            case 9:
                num.getClass();
                j18.f(ce1Var, lf1Var, o42.t0(7));
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                num.getClass();
                oz.k(ce1Var, lf1Var, o42.t0(7));
                break;
            case DictionaryEntry.READING /* 11 */:
                num.getClass();
                eh9.h(ce1Var, lf1Var, o42.t0(7));
                break;
            default:
                num.getClass();
                i89.a(ce1Var, lf1Var, o42.t0(7));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ xh2(ce1 ce1Var, int i, byte b) {
        this.X = b;
        this.Y = ce1Var;
    }
}
