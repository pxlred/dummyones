package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class za0 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ zq5 Y;

    public /* synthetic */ za0(zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = zq5Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Y;
        switch (b) {
            case 0:
                if (zq5Var != null) {
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                zq5Var.setValue(null);
                break;
            case 4:
                zq5Var.setValue(null);
                break;
            case 5:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 6:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 7:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 8:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 9:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case DictionaryEntry.READING /* 11 */:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 13:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 14:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 15:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 16:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 17:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 18:
                Boolean bool = (Boolean) zq5Var.getValue();
                bool.booleanValue();
                break;
            case 19:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 20:
                t14 t14Var = (t14) zq5Var.getValue();
                if (t14Var != null) {
                    t14Var.j(null);
                    break;
                }
                break;
            case 21:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 22:
                ((f13) zq5Var.getValue()).a();
                break;
            case 23:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 24:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 25:
                zq5Var.setValue(Boolean.valueOf(!((Boolean) zq5Var.getValue()).booleanValue()));
                break;
            case 26:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 27:
                zq5Var.setValue(null);
                break;
            case 28:
                zq5Var.setValue(null);
                break;
            default:
                zq5Var.setValue(Boolean.valueOf(!((Boolean) zq5Var.getValue()).booleanValue()));
                break;
        }
        return dj9Var;
    }
}
