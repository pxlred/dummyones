package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mh8 implements v13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ mh8(byte b) {
        this.X = b;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                num.intValue();
                ((di8) obj2).getClass();
                break;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                f67 f67Var = (f67) obj2;
                f67Var.getClass();
                break;
            case 2:
                int iIntValue2 = ((Integer) obj).intValue();
                d67 d67Var = (d67) obj2;
                d67Var.getClass();
                break;
            case 3:
                int iIntValue3 = ((Integer) obj).intValue();
                e67 e67Var = (e67) obj2;
                e67Var.getClass();
                break;
            case 4:
                ((Integer) obj).intValue();
                v29 v29Var = (v29) obj2;
                v29Var.getClass();
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                t59 t59Var = (t59) obj2;
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                xl1 xl1Var = (xl1) obj2;
                if (xl1Var instanceof p89) {
                    Integer num2 = obj instanceof Integer ? (Integer) obj : null;
                    int iIntValue4 = num2 != null ? num2.intValue() : 1;
                    if (iIntValue4 != 0) {
                        break;
                    } else {
                        break;
                    }
                }
                break;
            case DictionaryEntry.READING /* 11 */:
                p89 p89Var = (p89) obj;
                xl1 xl1Var2 = (xl1) obj2;
                if (p89Var == null) {
                    if (xl1Var2 instanceof p89) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                u89 u89Var = (u89) obj;
                xl1 xl1Var3 = (xl1) obj2;
                if (xl1Var3 instanceof p89) {
                    p89 p89Var2 = (p89) xl1Var3;
                    zl1 zl1Var = u89Var.a;
                    Object objB = p89Var2.b();
                    Object[] objArr = u89Var.b;
                    int i = u89Var.d;
                    objArr[i] = objB;
                    p89[] p89VarArr = u89Var.c;
                    u89Var.d = i + 1;
                    p89VarArr[i] = p89Var2;
                    break;
                }
                break;
            case 13:
                da9 da9Var = (da9) obj2;
                break;
            case 14:
                ((Integer) obj2).getClass();
                kl8.e(o42.t0(1), (lf1) obj);
                break;
            case 15:
                ((Integer) obj2).getClass();
                kl8.c(o42.t0(1), (lf1) obj);
                break;
            case 16:
                t.Q0.b(obj);
                break;
            case 17:
                ((rn6) obj).a();
                break;
            default:
                ((Integer) obj2).getClass();
                ny9.a(o42.t0(1), (lf1) obj);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ mh8(int i, byte b) {
        this.X = b;
    }
}
