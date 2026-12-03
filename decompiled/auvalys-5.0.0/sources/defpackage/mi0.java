package defpackage;

import android.net.Uri;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mi0 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ h13 Y;

    public /* synthetic */ mi0(h13 h13Var, byte b) {
        this.X = b;
        this.Y = h13Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        ib2 ib2Var;
        byte b = this.X;
        boolean z = false;
        h13 h13Var = this.Y;
        switch (b) {
            case 0:
                r74 r74Var = (r74) obj;
                h13Var.b(r74Var);
                r74Var.d();
                return dj9.a;
            case 1:
                zb2 zb2Var = (zb2) obj;
                double dA = 50.0d;
                if (zb2Var != null && (ib2Var = (ib2) h13Var.b(zb2Var)) != null) {
                    dA = ib2Var.a(zb2Var);
                }
                return Double.valueOf(dA);
            case 2:
                return new ms3(((Number) h13Var.b(Integer.valueOf((int) (((us3) obj).a >> 32)))).intValue() << 32);
            case 3:
                return new ms3(((Number) h13Var.b(Integer.valueOf((int) (((us3) obj).a & 4294967295L)))).intValue() & 4294967295L);
            case 4:
                return new ms3(((Number) h13Var.b(Integer.valueOf((int) (((us3) obj).a & 4294967295L)))).intValue() & 4294967295L);
            case 5:
                return new ms3(((Number) h13Var.b(Integer.valueOf((int) (((us3) obj).a >> 32)))).intValue() << 32);
            case 6:
                of9 of9Var = (of9) obj;
                if (of9Var instanceof w33) {
                    return Boolean.valueOf(((Boolean) h13Var.b(((w33) of9Var).s0)).booleanValue());
                }
                qi0.p("Node is not a GestureNode instance");
                return null;
            case 7:
                a94 a94Var = (a94) obj;
                int size = a94Var.a.size();
                int iK0 = Integer.MIN_VALUE;
                for (int i = 0; i < size; i++) {
                    iK0 = bd1.K0(((Number) a94Var.a.get(i)).intValue(), new int[0]);
                }
                if (iK0 != Integer.MIN_VALUE) {
                    h13Var.b(Integer.valueOf(iK0));
                }
                return dj9.a;
            case 8:
                xo4 xo4Var = (xo4) obj;
                xo4Var.getClass();
                if ((xo4Var instanceof to4) && ((Boolean) h13Var.b(((to4) xo4Var).a)).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 9:
                String str = (String) obj;
                str.getClass();
                h13Var.b(new mm6(str));
                return dj9.a;
            case DictionaryEntry.BASE_FORM /* 10 */:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    h13Var.b(uri);
                }
                return dj9.a;
            case DictionaryEntry.READING /* 11 */:
                Uri uri2 = (Uri) obj;
                if (uri2 != null) {
                    h13Var.b(uri2);
                }
                return dj9.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                um umVar = (um) obj;
                umVar.getClass();
                h13Var.b(umVar.e());
                return dj9.a;
            case 13:
                um umVar2 = (um) obj;
                umVar2.getClass();
                h13Var.b(umVar2.e());
                return dj9.a;
            case 14:
                ov2 ov2Var = (ov2) obj;
                ov2Var.getClass();
                h13Var.b(Boolean.valueOf(ov2Var.b()));
                return dj9.a;
            case 15:
                ov2 ov2Var2 = (ov2) obj;
                ov2Var2.getClass();
                h13Var.b(Boolean.valueOf(ov2Var2.b()));
                return dj9.a;
            case 16:
                z88 z88Var = (z88) h13Var.b((d98) obj);
                synchronized (g98.c) {
                    g98.d = g98.d.f(z88Var.g());
                }
                return z88Var;
            case 17:
                Long l = (Long) obj;
                l.getClass();
                return h13Var.b(l);
            default:
                String str2 = (String) obj;
                str2.getClass();
                Boolean bool = (Boolean) h13Var.b(str2);
                bool.booleanValue();
                return bool;
        }
    }
}
