package defpackage;

import ai.onnxruntime.R;
import android.webkit.WebView;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class q71 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ zq5 Y;
    public final /* synthetic */ zq5 Z;

    public /* synthetic */ q71(zq5 zq5Var, zq5 zq5Var2, byte b) {
        this.X = b;
        this.Y = zq5Var;
        this.Z = zq5Var2;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        le2 le2Var = le2.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Z;
        zq5 zq5Var2 = this.Y;
        switch (b) {
            case 0:
                t14 t14Var = (t14) zq5Var2.getValue();
                if (t14Var != null) {
                    t14Var.j(null);
                }
                zq5Var2.setValue(null);
                zq5Var.setValue(null);
                break;
            case 1:
                break;
            case 2:
                if (!((Boolean) zq5Var2.getValue()).booleanValue()) {
                    zq5Var.setValue(Boolean.TRUE);
                    break;
                }
                break;
            case 3:
                if (!((Boolean) zq5Var2.getValue()).booleanValue()) {
                    zq5Var.setValue(Boolean.TRUE);
                    break;
                }
                break;
            case 4:
                zq5Var2.setValue(Boolean.FALSE);
                zq5Var.setValue("");
                break;
            case 5:
                zq5Var2.setValue(Boolean.FALSE);
                zq5Var.setValue(le2Var);
                break;
            case 6:
                Boolean bool = Boolean.TRUE;
                zq5Var2.setValue(bool);
                sj8 sj8Var = zp4.f;
                sj8Var.getClass();
                sj8Var.n(null, bool);
                ((h13) zq5Var.getValue()).b(new kk7("live.room"));
                break;
            case 7:
                zq5Var2.setValue(Boolean.FALSE);
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 8:
                ws4.c(zq5Var2, false);
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 9:
                ws4.c(zq5Var2, false);
                zq5Var.setValue(Boolean.TRUE);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ws4.c(zq5Var2, false);
                zq5Var.setValue(Boolean.TRUE);
                break;
            case DictionaryEntry.READING /* 11 */:
                ws4.c(zq5Var2, false);
                zq5Var.setValue(Boolean.TRUE);
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                zq5Var2.setValue(Boolean.FALSE);
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 13:
                zq5Var2.setValue(Boolean.FALSE);
                zq5Var.setValue(null);
                break;
            case 14:
                zq5Var2.setValue(Boolean.FALSE);
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 15:
                zq5Var2.setValue(Boolean.FALSE);
                zq5Var.setValue("");
                break;
            case 16:
                zq5Var2.setValue(Boolean.FALSE);
                zq5Var.setValue("");
                break;
            case 17:
                zq5Var2.setValue(Boolean.FALSE);
                zq5Var.setValue("");
                break;
            case 18:
                zq5Var2.setValue(null);
                zq5Var.setValue("");
                break;
            case 19:
                zq5Var2.setValue(le2Var);
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 20:
                zq5Var2.setValue(k48.a);
                WebView webView = (WebView) zq5Var.getValue();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            case 21:
                zq5Var2.setValue(Boolean.FALSE);
                zq5Var.setValue("");
                break;
            case 22:
                zq5Var2.setValue(Boolean.FALSE);
                zq5Var.setValue("");
                break;
            case 23:
                zq5Var2.setValue(Boolean.FALSE);
                zq5Var.setValue("");
                break;
            case 24:
                zq5Var2.setValue(el5.a);
                zq5Var.setValue(Integer.valueOf(R.string.sync_camera_failed));
                break;
            case 25:
                rw.n(zq5Var2, false);
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 26:
                rw.n(zq5Var2, false);
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 27:
                rw.n(zq5Var2, false);
                zq5Var.setValue(Boolean.TRUE);
                break;
            default:
                zq5Var2.setValue(Boolean.FALSE);
                zq5Var.setValue(Boolean.TRUE);
                break;
        }
        return dj9Var;
    }
}
