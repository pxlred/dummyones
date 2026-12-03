package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class nz2 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ u15 Y;

    public /* synthetic */ nz2(u15 u15Var, byte b) {
        this.X = b;
        this.Y = u15Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        boolean zA;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        u15 u15Var = this.Y;
        switch (b) {
            case 0:
                if (!u15Var.a() && ((Number) u15Var.b.e()).floatValue() <= 0.0f) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                if (u15Var.a() && ((Number) u15Var.b.e()).floatValue() >= 1.0f) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                zA = u15Var.a();
                break;
            case 3:
                zA = !u15Var.a();
                break;
            case 4:
                if (u15Var.a() && ((Number) u15Var.b.e()).floatValue() >= 1.0f) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 5:
                if (u15Var.a() && ((Number) u15Var.b.e()).floatValue() >= 1.0f) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 6:
                u15Var.d();
                return dj9Var;
            case 7:
                if (u15Var.a() && ((Number) u15Var.b.e()).floatValue() >= 1.0f) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 8:
                u15Var.d();
                return dj9Var;
            case 9:
                u15Var.d();
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                return Boolean.valueOf(((Number) u15Var.b.e()).floatValue() < 0.5f);
            case DictionaryEntry.READING /* 11 */:
                return Boolean.valueOf(u15Var.a() || ((Number) u15Var.b.e()).floatValue() > 0.0f);
            default:
                if (u15Var.a() && ((Number) u15Var.b.e()).floatValue() >= 1.0f) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
        return Boolean.valueOf(zA);
    }
}
