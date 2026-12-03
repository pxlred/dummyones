package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class n implements v13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ n(byte b) {
        this.X = b;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        z = false;
        boolean z = false;
        int i = 0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    wz0.f.f(48, b33Var);
                    break;
                }
            case 1:
                ((Integer) obj2).getClass();
                oz.l(o42.t0(1), (lf1) obj);
                break;
            case 2:
                int iIntValue2 = ((Integer) obj).intValue();
                sp5 sp5Var = (sp5) obj2;
                sp5Var.getClass();
                break;
            case 3:
                ((Integer) obj2).getClass();
                dt1.B(o42.t0(1), (lf1) obj);
                break;
            case 4:
                int iIntValue3 = ((Integer) obj).intValue();
                bc bcVar = (bc) obj2;
                bcVar.getClass();
                break;
            case 5:
                break;
            case 6:
                yd5.J((p74) obj).setDensity((r02) obj2);
                break;
            case 7:
                yd5.J((p74) obj).setLifecycleOwner((bi4) obj2);
                break;
            case 8:
                yd5.J((p74) obj).setSavedStateRegistryOwner((qo7) obj2);
                break;
            case 9:
                du9 du9VarJ = yd5.J((p74) obj);
                int iOrdinal = ((y64) obj2).ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        k91.d();
                        break;
                    } else {
                        i = 1;
                    }
                }
                du9VarJ.setLayoutDirection(i);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                yd5.J((p74) obj).setResetBlock((h13) obj2);
                break;
            case DictionaryEntry.READING /* 11 */:
                yd5.J((p74) obj).setUpdateBlock((h13) obj2);
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                yd5.J((p74) obj).setReleaseBlock((h13) obj2);
                break;
            case 13:
                yd5.J((p74) obj).setUpdateBlock((h13) obj2);
                break;
            case 14:
                yd5.J((p74) obj).setReleaseBlock((h13) obj2);
                break;
            case 15:
                yd5.J((p74) obj).setModifier((ll5) obj2);
                break;
            case 16:
                Map map = vv9.a;
                break;
            case 17:
                kf2 kf2Var = (kf2) obj2;
                if (((kf2) obj) == kf2Var && kf2Var == kf2.Z) {
                    z = true;
                }
                break;
            case 18:
                ((Integer) obj2).getClass();
                y76.e(o42.t0(1), (lf1) obj);
                break;
            case 19:
                int iIntValue4 = ((Integer) obj).intValue();
                bc bcVar2 = (bc) obj2;
                bcVar2.getClass();
                break;
            case 20:
                int iIntValue5 = ((Integer) obj).intValue();
                oc9 oc9Var = (oc9) obj2;
                oc9Var.getClass();
                break;
            case 21:
                int iIntValue6 = ((Integer) obj).intValue();
                oc9 oc9Var2 = (oc9) obj2;
                oc9Var2.getClass();
                break;
            case 22:
                int iIntValue7 = ((Integer) obj).intValue();
                sp5 sp5Var2 = (sp5) obj2;
                sp5Var2.getClass();
                break;
            case 23:
                int iIntValue8 = ((Integer) obj).intValue();
                dc dcVar = (dc) obj2;
                dcVar.getClass();
                break;
            case 24:
                gj5 gj5Var = (gj5) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                gj5Var.getClass();
                t10 t10VarC = v10.c();
                r10 r10Var = t10VarC instanceof r10 ? (r10) t10VarC : null;
                if (r10Var != null) {
                    Set set = r10Var.b;
                    v10.e(new r10(r10Var.a, zBooleanValue ? kz7.t0(set, gj5Var) : kz7.n0(set, gj5Var), r10Var.c));
                    break;
                }
                break;
            case 25:
                ((Integer) obj2).getClass();
                y06.n(o42.t0(1), (lf1) obj);
                break;
            case 26:
                ((Integer) obj2).getClass();
                y06.o(o42.t0(55), (lf1) obj);
                break;
            case 27:
                ((Integer) obj2).getClass();
                sg0.p(o42.t0(1), (lf1) obj);
                break;
            case 28:
                ((Integer) obj2).getClass();
                r55.l(o42.t0(1), (lf1) obj);
                break;
            default:
                ((Integer) obj2).getClass();
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ n(int i, byte b) {
        this.X = b;
    }

    public /* synthetic */ n(Object obj, byte b) {
        this.X = b;
    }
}
