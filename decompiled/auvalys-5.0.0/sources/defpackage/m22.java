package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class m22 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ a86 Y;

    public /* synthetic */ m22(a86 a86Var, byte b) {
        this.X = b;
        this.Y = a86Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        a86 a86Var = this.Y;
        switch (b) {
            case 0:
                a86Var.i(((Float) obj).floatValue());
                break;
            case 1:
                a86Var.i(((Float) obj).floatValue());
                break;
            case 2:
                a86Var.i(((Float) obj).floatValue());
                break;
            case 3:
                a86Var.i(((Float) obj).floatValue());
                break;
            case 4:
                float f = (int) (((us3) obj).a & 4294967295L);
                a86Var.i(f >= 1.0f ? f : 1.0f);
                break;
            case 5:
                a86Var.i(((Float) obj).floatValue());
                break;
            case 6:
                float f2 = (int) (((us3) obj).a >> 32);
                a86Var.i(f2 >= 1.0f ? f2 : 1.0f);
                break;
            case 7:
                ((r02) obj).getClass();
                break;
            case 8:
                a86Var.i(((Float) obj).floatValue());
                break;
            case 9:
                a86Var.i(v62.A(k75.m0(((Float) obj).floatValue() / 0.05f) * 0.05f, 0.25f, 2.0f));
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                float f3 = (int) (((us3) obj).a >> 32);
                a86Var.i(f3 >= 1.0f ? f3 : 1.0f);
                break;
            case DictionaryEntry.READING /* 11 */:
                a86Var.i(((Float) obj).floatValue());
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                a86Var.i(((Float) obj).floatValue());
                break;
            case 13:
                a86Var.i(((Float) obj).floatValue());
                break;
            case 14:
                a86Var.i(((Float) obj).floatValue());
                break;
            default:
                a86Var.i(((Float) obj).floatValue());
                break;
        }
        return dj9Var;
    }
}
