package defpackage;

import android.webkit.WebView;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.feature.recognition.RecognitionActivity;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class f37 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ zq5 Y;

    public /* synthetic */ f37(zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = zq5Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        x0a x0aVar = x0a.a;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Y;
        switch (b) {
            case 0:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 1:
                zq5Var.setValue(null);
                break;
            case 2:
                zq5Var.setValue(null);
                break;
            case 3:
                o47.p(zq5Var, true);
                break;
            case 4:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 5:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 6:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 7:
                zq5Var.setValue("all");
                break;
            case 8:
                zq5Var.setValue(Boolean.valueOf(!((Boolean) zq5Var.getValue()).booleanValue()));
                break;
            case 9:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                int i = RecognitionActivity.D0;
                zq5Var.setValue(Boolean.FALSE);
                break;
            case DictionaryEntry.READING /* 11 */:
                int i2 = RecognitionActivity.D0;
                zq5Var.setValue(Boolean.TRUE);
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                int i3 = RecognitionActivity.D0;
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 13:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 14:
                zq5Var.setValue(null);
                break;
            case 15:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 16:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 17:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 18:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 19:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 20:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 21:
                zq5Var.setValue("");
                break;
            case 22:
                zq5Var.setValue(Boolean.FALSE);
                break;
            case 23:
                zq5Var.setValue(null);
                break;
            case 24:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 25:
                WebView webView = (WebView) zq5Var.getValue();
                if (webView != null) {
                    webView.goBack();
                    break;
                }
                break;
            case 26:
                zq5Var.setValue(l48.a);
                break;
            case 27:
                zq5Var.setValue(new g76(w0a.a, Boolean.FALSE));
                break;
            case 28:
                zq5Var.setValue(new g76(x0aVar, Boolean.TRUE));
                break;
            default:
                zq5Var.setValue(new g76(x0aVar, Boolean.FALSE));
                break;
        }
        return dj9Var;
    }
}
