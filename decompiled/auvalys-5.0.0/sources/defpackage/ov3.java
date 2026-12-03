package defpackage;

import ai.onnxruntime.R;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ov3 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ ov3(int i, qb4 qb4Var) {
        this.X = (byte) 28;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = 9;
        byte b2 = 5;
        switch (this.X) {
            case 0:
                ((td6) obj).getClass();
                break;
            case 1:
                ((k42) obj).getClass();
                q42.i0++;
                break;
            case 2:
                sw3.c.post(new zm2((nh6) obj, b2));
                break;
            case 3:
                nz7 nz7Var = (nz7) obj;
                nz7Var.getClass();
                nz7Var.a(Integer.valueOf(R.string.island_title), new ov3((byte) 4));
                nz7Var.a(Integer.valueOf(R.string.island_group_look), new ov3(b2));
                nz7Var.a(Integer.valueOf(R.string.island_group_pill), new ov3((byte) 6));
                nz7Var.a(Integer.valueOf(R.string.island_group_card), new ov3((byte) 7));
                nz7Var.a(Integer.valueOf(R.string.island_group_position), new ov3((byte) 8));
                nz7Var.a(null, new ov3(b));
                nz7Var.a(Integer.valueOf(R.string.settings_sec_widget), new ov3((byte) 10));
                break;
            case 4:
                nz7 nz7Var2 = (nz7) obj;
                nz7Var2.getClass();
                nz7Var2.b(R.string.island_show, Integer.valueOf(R.string.island_show_sub));
                nz7Var2.b(R.string.island_permission, null);
                break;
            case 5:
                nz7 nz7Var3 = (nz7) obj;
                nz7Var3.getClass();
                nz7Var3.b(R.string.island_style, null);
                nz7Var3.b(R.string.island_glow, Integer.valueOf(R.string.island_glow_sub));
                break;
            case 6:
                nz7 nz7Var4 = (nz7) obj;
                nz7Var4.getClass();
                nz7Var4.b(R.string.island_content, null);
                break;
            case 7:
                nz7 nz7Var5 = (nz7) obj;
                nz7Var5.getClass();
                nz7Var5.b(R.string.island_layout, null);
                break;
            case 8:
                nz7 nz7Var6 = (nz7) obj;
                nz7Var6.getClass();
                nz7Var6.b(R.string.island_place, Integer.valueOf(R.string.island_place_sub));
                nz7Var6.b(R.string.island_fit_front_camera, Integer.valueOf(R.string.island_fit_front_camera_sub));
                break;
            case 9:
                nz7 nz7Var7 = (nz7) obj;
                nz7Var7.getClass();
                nz7Var7.b(R.string.island_reset_all, Integer.valueOf(R.string.island_reset_all_sub));
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                nz7 nz7Var8 = (nz7) obj;
                nz7Var8.getClass();
                nz7Var8.b(R.string.settings_widget_add, null);
                break;
            case DictionaryEntry.READING /* 11 */:
                fv fvVar = (fv) obj;
                fvVar.getClass();
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                fv fvVar2 = (fv) obj;
                fvVar2.getClass();
                break;
            case 13:
                break;
            case 14:
                String str = ((fv) obj).b;
                if (str != null) {
                    break;
                }
                break;
            case 15:
                x34 x34Var = (x34) obj;
                x34Var.getClass();
                String strX = ym8.x(ym8.f(x34Var, "text"));
                if (strX != null) {
                    break;
                }
                break;
            case 16:
                l21 l21Var = (l21) obj;
                l21Var.getClass();
                l21.a(l21Var, "JsonPrimitive", new l34(new do3((byte) 12)));
                l21.a(l21Var, "JsonNull", new l34(new do3((byte) 13)));
                l21.a(l21Var, "JsonLiteral", new l34(new do3((byte) 14)));
                l21.a(l21Var, "JsonObject", new l34(new do3((byte) 15)));
                l21.a(l21Var, "JsonArray", new l34(new do3((byte) 16)));
                break;
            case 17:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                String str2 = (String) entry.getKey();
                h34 h34Var = (h34) entry.getValue();
                StringBuilder sb = new StringBuilder();
                mp8.a(sb, str2);
                sb.append(':');
                sb.append(h34Var);
                break;
            case 18:
                String str3 = (String) obj;
                str3.getClass();
                break;
            case 19:
                g76 g76Var = (g76) obj;
                g76Var.getClass();
                Object obj2 = g76Var.X;
                Object obj3 = g76Var.Y;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(obj2);
                sb2.append(obj3);
                break;
            case 20:
                r74 r74Var = (r74) obj;
                r74Var.getClass();
                r74Var.d();
                break;
            case 21:
                ((Integer) obj).getClass();
                break;
            case 22:
                break;
            case 23:
                List list = (List) obj;
                break;
            case 24:
                ((Integer) obj).getClass();
                break;
            case 25:
                ((Integer) obj).getClass();
                break;
            case 26:
                break;
            case 27:
                List list2 = (List) obj;
                break;
            case 28:
                break;
            default:
                break;
        }
        return dj9.a;
    }

    public /* synthetic */ ov3(byte b) {
        this.X = b;
    }
}
