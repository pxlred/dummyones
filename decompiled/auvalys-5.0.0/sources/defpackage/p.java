package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class p implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ zq5 Y;

    public /* synthetic */ p(zq5 zq5Var, byte b) {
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
                zq5Var.setValue(Boolean.TRUE);
                return dj9Var;
            case 1:
                zq5Var.setValue(Boolean.FALSE);
                return dj9Var;
            case 2:
                zq5Var.setValue(Boolean.FALSE);
                return dj9Var;
            case 3:
                zq5Var.setValue(Boolean.TRUE);
                return dj9Var;
            case 4:
                zq5Var.setValue(null);
                return dj9Var;
            case 5:
                String string = UUID.randomUUID().toString();
                string.getClass();
                zq5Var.setValue(new qp5(string, 7, 0, true, null, null, false, le2.X));
                return dj9Var;
            case 6:
                zq5Var.setValue(Boolean.TRUE);
                return dj9Var;
            case 7:
                zq5Var.setValue(qp5.a((qp5) zq5Var.getValue(), 0, 0, false, null, null, !((qp5) zq5Var.getValue()).g, 191));
                return dj9Var;
            case 8:
                zq5Var.setValue(Boolean.FALSE);
                return dj9Var;
            case 9:
                zq5Var.setValue(Boolean.FALSE);
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                zq5Var.setValue(qp5.a((qp5) zq5Var.getValue(), 0, 0, !((qp5) zq5Var.getValue()).d, null, null, false, 247));
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                zq5Var.setValue(Boolean.TRUE);
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                zq5Var.setValue(Boolean.FALSE);
                return dj9Var;
            case 13:
                x64 x64Var = (x64) zq5Var.getValue();
                if (x64Var != null) {
                    return x64Var;
                }
                jq3.d("Required value was null.");
                ju1.j();
                return null;
            case 14:
                zq5Var.setValue(Boolean.valueOf(!((Boolean) zq5Var.getValue()).booleanValue()));
                return dj9Var;
            case 15:
                zq5Var.setValue(Boolean.TRUE);
                return dj9Var;
            case 16:
                zq5Var.setValue(Boolean.FALSE);
                return dj9Var;
            case 17:
                zq5Var.setValue(Boolean.FALSE);
                return dj9Var;
            case 18:
                zq5Var.setValue(Boolean.TRUE);
                return dj9Var;
            case 19:
                zq5Var.setValue(Boolean.TRUE);
                return dj9Var;
            case 20:
                zq5Var.setValue(Boolean.FALSE);
                return dj9Var;
            case 21:
                zq5Var.setValue(Boolean.TRUE);
                return dj9Var;
            case 22:
                zq5Var.setValue(Boolean.TRUE);
                return dj9Var;
            case 23:
                zq5Var.setValue(Boolean.TRUE);
                return dj9Var;
            case 24:
                zq5Var.setValue(Boolean.FALSE);
                return dj9Var;
            case 25:
                zq5Var.setValue(Boolean.FALSE);
                return dj9Var;
            case 26:
                zq5Var.setValue(Boolean.FALSE);
                return dj9Var;
            case 27:
                zq5Var.setValue(Boolean.FALSE);
                return dj9Var;
            case 28:
                zq5Var.setValue(null);
                return dj9Var;
            default:
                x64 x64Var2 = (x64) zq5Var.getValue();
                if (x64Var2 != null) {
                    return x64Var2;
                }
                jq3.d("Required value was null.");
                ju1.j();
                return null;
        }
    }
}
