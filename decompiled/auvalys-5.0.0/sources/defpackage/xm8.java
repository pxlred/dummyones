package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xm8 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ zq5 Y;

    public /* synthetic */ xm8(zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = zq5Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        el5 el5Var = el5.a;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Y;
        switch (b) {
            case 0:
                zq5Var.setValue(null);
                break;
            case 1:
                zq5Var.setValue(null);
                break;
            case 2:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 3:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 4:
                zq5Var.setValue(el5Var);
                break;
            case 5:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 6:
                zq5Var.setValue(el5Var);
                break;
            case 7:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 8:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 9:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case DictionaryEntry.READING /* 11 */:
                rw.n(zq5Var, true);
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                rw.n(zq5Var, false);
                break;
            case 13:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 14:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 15:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 16:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 17:
                zq5Var.setValue(null);
                break;
            case 18:
                zq5Var.setValue(null);
                break;
            case 19:
                if (tt3.o0((String) zq5Var.getValue(), "model")) {
                    zq5Var.setValue(null);
                    break;
                }
                break;
            case 20:
                zq5Var.setValue("provider");
                break;
            case 21:
                zq5Var.setValue("url");
                break;
            case 22:
                zq5Var.setValue("mode");
                break;
            case 23:
                zq5Var.setValue("prompt");
                break;
            case 24:
                zq5Var.setValue("language");
                break;
            case 25:
                zq5Var.setValue("key");
                break;
            case 26:
                zq5Var.setValue("formality");
                break;
            case 27:
                zq5Var.setValue("key");
                break;
            case 28:
                zq5Var.setValue("model");
                break;
            default:
                zq5Var.setValue("mode_info");
                break;
        }
        return dj9Var;
    }
}
