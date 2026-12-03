package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.view.TextureView;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class q8 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ zq5 Y;

    public /* synthetic */ q8(zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = zq5Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        byte b2 = 0;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Y;
        switch (b) {
            case 0:
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                List listZ = r55.Z(Integer.valueOf(R.string.account_chip_playlists), Integer.valueOf(R.string.account_chip_albums), Integer.valueOf(R.string.account_chip_artists), Integer.valueOf(R.string.account_chip_podcasts));
                a6 a6Var = new a6((byte) 14);
                dg2 dg2Var = u5.h0;
                lb4Var.c0(dg2Var.a(), new z8(a6Var, dg2Var, b2), new a9(dg2Var, b2), new ce1(802480018, true, new lr6(dg2Var, listZ, zq5Var)));
                break;
            case 1:
                zq5Var.setValue(qp5.a((qp5) zq5Var.getValue(), 0, 0, false, null, null, ((Boolean) obj).booleanValue(), 191));
                break;
            case 2:
                zq5Var.setValue(qp5.a((qp5) zq5Var.getValue(), 0, 0, ((Boolean) obj).booleanValue(), null, null, false, 247));
                break;
            case 3:
                zq5Var.setValue((x64) obj);
                break;
            case 4:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                zq5Var.setValue(bool);
                break;
            case 5:
                Context context = (Context) obj;
                context.getClass();
                TextureView textureView = new TextureView(context);
                zq5Var.setValue(textureView);
                break;
            case 6:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                zq5Var.setValue(bool2);
                break;
            case 7:
                ((k42) obj).getClass();
                break;
            case 8:
                zq5Var.setValue((x64) obj);
                break;
            case 9:
                p39 p39Var = (p39) obj;
                zq5Var.setValue(p39Var.c ? p39Var.b : p39Var.a);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                List list = (List) obj;
                if (zq5Var != null) {
                    zq5Var.setValue(list);
                    break;
                }
                break;
            case DictionaryEntry.READING /* 11 */:
                zq5Var.setValue((z01) obj);
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                z01 z01Var = (z01) obj;
                z01Var.getClass();
                zq5Var.setValue(z01Var);
                break;
            case 13:
                hc9 hc9Var = (hc9) obj;
                hc9Var.getClass();
                zq5Var.setValue(hc9Var);
                break;
            case 14:
                Float f = (Float) obj;
                f.floatValue();
                zq5Var.setValue(f);
                break;
            case 15:
                String str = (String) obj;
                str.getClass();
                zq5Var.setValue(str);
                break;
            case 16:
                Float f2 = (Float) obj;
                f2.getClass();
                ((h13) zq5Var.getValue()).b(f2);
                break;
            case 17:
                String str2 = (String) obj;
                str2.getClass();
                if (str2.length() <= 24) {
                    zq5Var.setValue(str2);
                    break;
                }
                break;
            case 18:
                ((h13) zq5Var.getValue()).b(Double.valueOf(Math.round(v62.z(((Float) obj).floatValue(), -12.0d, 12.0d) * 2.0d) / 2.0d));
                break;
            case 19:
                String str3 = (String) obj;
                str3.getClass();
                zq5Var.setValue(str3);
                break;
            case 20:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                zq5Var.setValue(bool3);
                break;
            case 21:
                Integer num = (Integer) obj;
                zq5Var.setValue(Integer.valueOf(num != null ? num.intValue() : i52.c(zq5Var)));
                break;
            case 22:
                Integer num2 = (Integer) obj;
                zq5Var.setValue(Integer.valueOf(num2 != null ? num2.intValue() : ((Number) zq5Var.getValue()).intValue()));
                break;
            case 23:
                zq5Var.setValue((Integer) obj);
                break;
            case 24:
                ArrayList arrayList = ky3.a;
                zq5Var.setValue(Boolean.valueOf(!((Boolean) zq5Var.getValue()).booleanValue()));
                break;
            case 25:
                jh5 jh5Var = (jh5) obj;
                jh5Var.getClass();
                zq5Var.setValue(jh5Var);
                break;
            case 26:
                zq5Var.setValue(Boolean.TRUE);
                break;
            case 27:
                jh5 jh5Var2 = (jh5) obj;
                jh5Var2.getClass();
                zq5Var.setValue(jh5Var2);
                break;
            case 28:
                String str4 = (String) obj;
                str4.getClass();
                zq5Var.setValue(str4);
                break;
            default:
                np4 np4Var = (np4) obj;
                np4Var.getClass();
                zq5Var.setValue(np4Var.a);
                break;
        }
        return dj9Var;
    }
}
