package defpackage;

import android.content.Context;
import android.view.TextureView;
import android.webkit.WebView;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xq7 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ zq5 Y;

    public /* synthetic */ xq7(zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = zq5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Y;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                f.getClass();
                return Float.valueOf(((Number) ((h13) zq5Var.getValue()).b(f)).floatValue());
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                zq5Var.setValue(bool);
                return dj9Var;
            case 2:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                zq5Var.setValue(bool2);
                return dj9Var;
            case 3:
                Object obj2 = (String) obj;
                obj2.getClass();
                zq5Var.setValue(obj2);
                return dj9Var;
            case 4:
                Object obj3 = (Float) obj;
                obj3.getClass();
                zq5Var.setValue(obj3);
                return dj9Var;
            case 5:
                us3 us3Var = (us3) obj;
                long j = us3Var.a;
                zq5Var.setValue(us3Var);
                return dj9Var;
            case 6:
                Object obj4 = (String) obj;
                obj4.getClass();
                zq5Var.setValue(obj4);
                return dj9Var;
            case 7:
                Object obj5 = (String) obj;
                obj5.getClass();
                zq5Var.setValue(obj5);
                return dj9Var;
            case 8:
                Object obj6 = (String) obj;
                obj6.getClass();
                zq5Var.setValue(obj6);
                return dj9Var;
            case 9:
                String str = (String) obj;
                str.getClass();
                StringBuilder sb = new StringBuilder();
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = str.charAt(i);
                    if (Character.isDigit(cCharAt)) {
                        sb.append(cCharAt);
                    }
                }
                zq5Var.setValue(sb.toString());
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                Object obj7 = (String) obj;
                obj7.getClass();
                zq5Var.setValue(obj7);
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                Object obj8 = (String) obj;
                obj8.getClass();
                zq5Var.setValue(obj8);
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                Object obj9 = (String) obj;
                obj9.getClass();
                zq5Var.setValue(obj9);
                return dj9Var;
            case 13:
                ((k42) obj).getClass();
                return new p60(zq5Var, (byte) 2);
            case 14:
                zq5Var.setValue(u68.a((u68) zq5Var.getValue(), null, null, null, null, null, null, ((Boolean) obj).booleanValue(), false, 191));
                return dj9Var;
            case 15:
                zq5Var.setValue(u68.a((u68) zq5Var.getValue(), null, null, null, null, null, null, false, ((Boolean) obj).booleanValue(), 127));
                return dj9Var;
            case 16:
                a78 a78Var = (a78) a78.i0.get(((Integer) obj).intValue());
                zq5Var.setValue((a78Var != a78.Z || ((u68) zq5Var.getValue()).g || ((u68) zq5Var.getValue()).h) ? u68.a((u68) zq5Var.getValue(), a78Var, null, null, null, null, null, false, false, 254) : u68.a((u68) zq5Var.getValue(), a78Var, null, null, null, null, null, true, false, 190));
                return dj9Var;
            case 17:
                Object obj10 = (String) obj;
                obj10.getClass();
                zq5Var.setValue(obj10);
                return dj9Var;
            case 18:
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                z63Var.m(((Boolean) zq5Var.getValue()).booleanValue() ? 1.0f : 0.0f);
                return dj9Var;
            case 19:
                WebView webView = (WebView) obj;
                webView.getClass();
                if (zq5Var.getValue() == webView) {
                    zq5Var.setValue(null);
                }
                try {
                    webView.stopLoading();
                    webView.destroy();
                } catch (Throwable unused) {
                }
                return dj9Var;
            case 20:
                Object obj11 = (String) obj;
                obj11.getClass();
                zq5Var.setValue(obj11);
                return dj9Var;
            case 21:
                Object obj12 = (String) obj;
                obj12.getClass();
                zq5Var.setValue(obj12);
                return dj9Var;
            case 22:
                Integer num = (Integer) obj;
                num.intValue();
                zq5Var.setValue(num);
                return dj9Var;
            case 23:
                Object obj13 = (ar1) obj;
                obj13.getClass();
                zq5Var.setValue(obj13);
                return dj9Var;
            case 24:
                Float f2 = (Float) obj;
                f2.floatValue();
                zq5Var.setValue(f2);
                return dj9Var;
            case 25:
                ((h13) zq5Var.getValue()).b((dy5) obj);
                return dj9Var;
            case 26:
                Context context = (Context) obj;
                context.getClass();
                Object textureView = new TextureView(context);
                zq5Var.setValue(textureView);
                return textureView;
            case 27:
                ((jn) obj).getClass();
                int i2 = ((Boolean) zq5Var.getValue()).booleanValue() ? 1 : -1;
                li8 li8VarF0 = rw.f0(0.9f, 340.0f, null, 4);
                hg hgVar = new hg(i2, (byte) 17);
                o22 o22Var = qf2.a;
                return new pj1(new vf2(new lf2((kn2) null, new i78(new mi0(hgVar, (byte) 2), li8VarF0), (pv0) null, (bp7) null, (dp9) null, (LinkedHashMap) null, 125)).a(qf2.c(rw.h0(220, 60, null, 4), 0.0f, 2)), new zj2(new lf2((kn2) null, new i78(new mi0(new hg(i2, (byte) 18), (byte) 5), rw.f0(0.9f, 340.0f, null, 4)), (pv0) (0 == true ? 1 : 0), (bp7) null, (dp9) (0 == true ? 1 : 0), (LinkedHashMap) (0 == true ? 1 : 0), 125)).a(qf2.d(rw.h0(160, 0, null, 6), 0.0f, 2)));
            default:
                Object obj14 = (ky9) obj;
                obj14.getClass();
                zq5Var.setValue(obj14);
                return dj9Var;
        }
    }
}
