package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gq implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ej6 Y;

    public /* synthetic */ gq(s47 s47Var, ej6 ej6Var) {
        this.X = (byte) 18;
        this.Y = ej6Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        ek1 ek1Var = null;
        dj9 dj9Var = dj9.a;
        byte b2 = 1;
        ej6 ej6Var = this.Y;
        switch (b) {
            case 0:
                return Boolean.valueOf(((Number) ej6Var.b.e()).floatValue() > 0.5f);
            case 1:
                return Boolean.valueOf(((Number) ej6Var.b.e()).floatValue() <= 0.001f);
            case 2:
                return Boolean.valueOf(((Number) ej6Var.b.e()).floatValue() > 0.5f);
            case 3:
                return Boolean.valueOf(((Number) ej6Var.b.e()).floatValue() >= 0.999f);
            case 4:
                return Boolean.valueOf(((Number) ej6Var.b.e()).floatValue() >= 0.999f);
            case 5:
                return Boolean.valueOf(((Number) ej6Var.b.e()).floatValue() >= 0.999f);
            case 6:
                im1 im1Var = ej6Var.a;
                ej6Var.c.setValue(Boolean.TRUE);
                float fFloatValue = ((Number) ej6Var.b.e()).floatValue();
                if (fFloatValue <= 0.002f || fFloatValue >= 0.999f) {
                    ej6Var.e();
                }
                yi8 yi8Var = ej6Var.w;
                if (yi8Var != null) {
                    yi8Var.j(null);
                }
                yi8 yi8Var2 = ej6Var.x;
                if (yi8Var2 != null) {
                    yi8Var2.j(null);
                }
                ej6Var.x = rr5.Y(im1Var, null, null, new dj6(ej6Var, ek1Var, b2), 3);
                yi8 yi8Var3 = ej6Var.y;
                if (yi8Var3 != null) {
                    yi8Var3.j(null);
                }
                ej6Var.y = rr5.Y(im1Var, null, null, new dj6(ej6Var, ek1Var, (byte) 2), 3);
                return dj9Var;
            case 7:
                um umVar = ej6Var.b;
                yi8 yi8Var4 = ej6Var.x;
                if (yi8Var4 != null) {
                    yi8Var4.j(null);
                }
                yi8 yi8Var5 = ej6Var.y;
                if (yi8Var5 != null) {
                    yi8Var5.j(null);
                }
                if (((Number) umVar.e()).floatValue() <= 0.001f && !umVar.f()) {
                    ej6Var.c.setValue(Boolean.FALSE);
                    ej6Var.h();
                }
                return dj9Var;
            case 8:
                ej6Var.b();
                return dj9Var;
            case 9:
                return Float.valueOf(ej6Var.c() ? 0.0f : 1.0f);
            case DictionaryEntry.BASE_FORM /* 10 */:
                ej6.a(ej6Var, 1.0f, ej6Var.u, 0.0f, 12);
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                return Float.valueOf(((Number) ej6Var.b.e()).floatValue());
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                um umVar2 = ej6Var.b;
                if (((Number) umVar2.e()).floatValue() >= 0.999f && !umVar2.f()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 13:
                um umVar3 = ej6Var.b;
                if (((Number) umVar3.e()).floatValue() <= 0.001f && !((Boolean) ej6Var.c.getValue()).booleanValue() && !((Boolean) ej6Var.d.getValue()).booleanValue() && ((Number) umVar3.f.getValue()).floatValue() <= 0.0f) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 14:
                return Boolean.valueOf(((Number) ej6Var.b.e()).floatValue() >= 0.999f);
            case 15:
                return Boolean.valueOf(((Number) ej6Var.b.e()).floatValue() > 0.001f);
            case 16:
                if (((Number) ej6Var.b.e()).floatValue() <= ej6Var.d() + 0.001f) {
                    ej6Var.h.setValue(Boolean.TRUE);
                    ej6Var.i.a();
                }
                return dj9Var;
            case 17:
                um umVar4 = ej6Var.b;
                if (((Number) umVar4.e()).floatValue() >= 0.999f && !umVar4.f()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                Boolean bool = Boolean.FALSE;
                Boolean bool2 = (Boolean) ej6Var.t.getValue();
                bool2.booleanValue();
                return new g76(bool, bool2);
        }
    }

    public /* synthetic */ gq(ej6 ej6Var, byte b) {
        this.X = b;
        this.Y = ej6Var;
    }
}
