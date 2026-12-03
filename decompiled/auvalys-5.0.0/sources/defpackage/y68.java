package defpackage;

import ai.onnxruntime.OrtSession;
import ai.onnxruntime.R;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class y68 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ zq5 Y;

    public /* synthetic */ y68(zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = zq5Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        zq5 zq5Var = this.Y;
        switch (b) {
            case 0:
                zq5Var.setValue(new g76(y0a.a, Boolean.TRUE));
                break;
            case 1:
                zq5Var.setValue(new g76(y0a.a, Boolean.FALSE));
                break;
            case 2:
                zq5Var.setValue(null);
                break;
            case 3:
                zq5Var.setValue(new g76(w0a.a, Boolean.TRUE));
                break;
            case 4:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 5:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 6:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 7:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 8:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 9:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                zq5Var.setValue(Boolean.valueOf(!((Boolean) zq5Var.getValue()).booleanValue()));
                break;
            case DictionaryEntry.READING /* 11 */:
                zq5Var.setValue(Boolean.valueOf(!((Boolean) zq5Var.getValue()).booleanValue()));
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 13:
                Boolean bool = Boolean.TRUE;
                zq5Var.setValue(bool);
                rf8 rf8Var = rf8.a;
                rf8.c.setValue(bool);
                break;
            case 14:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 15:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 16:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 17:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 18:
                zq5Var.setValue(1);
                break;
            case 19:
                zq5Var.setValue(2);
                break;
            case 20:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 21:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 22:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 23:
                zq5Var.setValue(0);
                break;
            case 24:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 25:
                hc6 hc6Var = (hc6) zq5Var.getValue();
                if (hc6Var != null) {
                    hc6Var.a = true;
                    try {
                        OrtSession.RunOptions runOptions = hc6Var.b;
                        if (runOptions != null) {
                            runOptions.setTerminate(true);
                        }
                    } catch (Throwable unused) {
                    }
                }
                break;
            case 26:
                zq5Var.setValue(Integer.valueOf(R.string.downloads_cache_clear));
                break;
            case 27:
                zq5Var.setValue(Integer.valueOf(R.string.downloads_image_clear));
                break;
            case 28:
                zq5Var.setValue(Integer.valueOf(R.string.downloads_clear_all));
                break;
            default:
                zq5Var.setValue(null);
                break;
        }
        return dj9.a;
    }
}
