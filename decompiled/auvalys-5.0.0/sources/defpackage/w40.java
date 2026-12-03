package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class w40 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ f13 Y;
    public final /* synthetic */ zq5 Z;

    public /* synthetic */ w40(f13 f13Var, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = f13Var;
        this.Z = zq5Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Z;
        f13 f13Var = this.Y;
        switch (b) {
            case 0:
                if (!((Boolean) zq5Var.getValue()).booleanValue()) {
                    f13Var.a();
                    break;
                }
                break;
            case 1:
                zq5Var.setValue(Boolean.TRUE);
                f13Var.a();
                break;
            case 2:
                zq5Var.setValue(null);
                f13Var.a();
                break;
            case 3:
                zq5Var.setValue(null);
                f13Var.a();
                break;
            case 4:
                zq5Var.setValue(Boolean.FALSE);
                f13Var.a();
                break;
            case 5:
                if (!((Boolean) zq5Var.getValue()).booleanValue()) {
                    zq5Var.setValue(Boolean.TRUE);
                    f13Var.a();
                    break;
                }
                break;
            case 6:
                if (!((Boolean) zq5Var.getValue()).booleanValue()) {
                    f13Var.a();
                    break;
                }
                break;
            case 7:
                if (f13Var == null) {
                    a66.o(zq5Var, true);
                    break;
                } else {
                    f13Var.a();
                    break;
                }
            case 8:
                zq5Var.setValue(null);
                f13Var.a();
                break;
            case 9:
                zq5Var.setValue(Boolean.FALSE);
                f13Var.a();
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                zq5Var.setValue(Boolean.FALSE);
                f13Var.a();
                break;
            default:
                if (!((Boolean) zq5Var.getValue()).booleanValue()) {
                    f13Var.a();
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
