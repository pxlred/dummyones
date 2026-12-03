package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class wx3 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ aj0 Y;
    public final /* synthetic */ zq5 Z;

    public /* synthetic */ wx3(aj0 aj0Var, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = aj0Var;
        this.Z = zq5Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Z;
        aj0 aj0Var = this.Y;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                f.getClass();
                aj0Var.c1(vw3.f, f);
                zq5Var.setValue(null);
                break;
            case 1:
                Float f2 = (Float) obj;
                f2.getClass();
                aj0Var.c1(vw3.n, f2);
                zq5Var.setValue(null);
                break;
            case 2:
                Float f3 = (Float) obj;
                f3.getClass();
                aj0Var.c1(vw3.c, f3);
                zq5Var.setValue(null);
                break;
            case 3:
                Float f4 = (Float) obj;
                f4.getClass();
                aj0Var.c1(vw3.d, f4);
                zq5Var.setValue(null);
                break;
            case 4:
                Float f5 = (Float) obj;
                f5.getClass();
                aj0Var.c1(vw3.e, f5);
                zq5Var.setValue(null);
                break;
            case 5:
                float fFloatValue = ((Float) obj).floatValue();
                du6 du6Var = vw3.O;
                if (Math.abs(fFloatValue) < 0.04f) {
                    fFloatValue = 0.0f;
                }
                aj0Var.c1(du6Var, Float.valueOf(fFloatValue));
                zq5Var.setValue(null);
                break;
            case 6:
                aj0Var.c1(vw3.P, Float.valueOf(k75.m0(((Float) obj).floatValue())));
                zq5Var.setValue(null);
                break;
            case 7:
                aj0Var.c1(vw3.Q, Float.valueOf(k75.m0(ky3.e(((Float) obj).floatValue()))));
                zq5Var.setValue(null);
                break;
            case 8:
                aj0Var.c1(vw3.K, Float.valueOf(k75.m0(((Float) obj).floatValue())));
                zq5Var.setValue(null);
                break;
            case 9:
                aj0Var.c1(vw3.w, Float.valueOf(k75.m0(((Float) obj).floatValue())));
                zq5Var.setValue(null);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                aj0Var.c1(vw3.r, Float.valueOf(k75.m0(((Float) obj).floatValue())));
                zq5Var.setValue(null);
                break;
            case DictionaryEntry.READING /* 11 */:
                aj0Var.c1(vw3.s, Float.valueOf(k75.m0(((Float) obj).floatValue())));
                zq5Var.setValue(null);
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                aj0Var.c1(vw3.E, Float.valueOf(k75.m0(((Float) obj).floatValue())));
                zq5Var.setValue(null);
                break;
            case 13:
                aj0Var.c1(vw3.A, Float.valueOf(k75.m0(((Float) obj).floatValue())));
                zq5Var.setValue(null);
                break;
            case 14:
                Float f6 = (Float) obj;
                f6.getClass();
                aj0Var.c1(vw3.C, f6);
                zq5Var.setValue(null);
                break;
            case 15:
                aj0Var.c1(vw3.D, Float.valueOf(k75.m0(((Float) obj).floatValue())));
                zq5Var.setValue(null);
                break;
            default:
                x81 x81Var = (x81) obj;
                x81Var.getClass();
                aj0Var.c1(cz4.g, x81Var);
                if (x81Var == x81.Z && ((Number) aj0Var.T0(cz4.h)).intValue() == 0) {
                    zq5Var.setValue(Boolean.TRUE);
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
