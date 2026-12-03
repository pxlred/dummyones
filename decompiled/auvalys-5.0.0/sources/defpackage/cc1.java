package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class cc1 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ um Y;

    public /* synthetic */ cc1(um umVar, byte b) {
        this.X = b;
        this.Y = umVar;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        um umVar = this.Y;
        switch (b) {
            case 0:
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                z63Var.s(((Number) umVar.e()).floatValue());
                return dj9Var;
            case 1:
                z63 z63Var2 = (z63) obj;
                z63Var2.getClass();
                z63Var2.m(((Number) umVar.e()).floatValue());
                return dj9Var;
            case 2:
                z63 z63Var3 = (z63) obj;
                z63Var3.getClass();
                z63Var3.q(((Number) umVar.e()).floatValue());
                z63Var3.i(((Number) umVar.e()).floatValue());
                return dj9Var;
            case 3:
                z63 z63Var4 = (z63) obj;
                z63Var4.getClass();
                z63Var4.q(((Number) umVar.e()).floatValue());
                z63Var4.i(((Number) umVar.e()).floatValue());
                return dj9Var;
            case 4:
                z63 z63Var5 = (z63) obj;
                z63Var5.getClass();
                z63Var5.q(((Number) umVar.e()).floatValue());
                z63Var5.i(((Number) umVar.e()).floatValue());
                return dj9Var;
            case 5:
                z63 z63Var6 = (z63) obj;
                z63Var6.getClass();
                z63Var6.s(((Number) umVar.e()).floatValue());
                return dj9Var;
            case 6:
                z63 z63Var7 = (z63) obj;
                z63Var7.getClass();
                float fFloatValue = ((Number) umVar.e()).floatValue();
                z63Var7.m(v62.A(fFloatValue, 0.0f, 1.0f));
                z63Var7.f(z63Var7.a() * 22.0f * (1.0f - fFloatValue));
                return dj9Var;
            case 7:
                z63 z63Var8 = (z63) obj;
                z63Var8.getClass();
                z63Var8.q(((Number) umVar.e()).floatValue());
                z63Var8.i(((Number) umVar.e()).floatValue());
                return dj9Var;
            case 8:
                z63 z63Var9 = (z63) obj;
                z63Var9.getClass();
                float fFloatValue2 = ((Number) umVar.e()).floatValue();
                z63Var9.q(fFloatValue2);
                z63Var9.i(fFloatValue2);
                return dj9Var;
            case 9:
                z63 z63Var10 = (z63) obj;
                z63Var10.getClass();
                float fFloatValue3 = (((Number) umVar.e()).floatValue() * 0.014f) + 1.0f;
                z63Var10.q(fFloatValue3);
                z63Var10.i(fFloatValue3);
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                z63 z63Var11 = (z63) obj;
                z63Var11.getClass();
                float fFloatValue4 = (((Number) umVar.e()).floatValue() * 0.2f) + 1.0f;
                z63Var11.q(fFloatValue4);
                z63Var11.i(fFloatValue4);
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                z63 z63Var12 = (z63) obj;
                z63Var12.getClass();
                z63Var12.m(v62.A(((Number) umVar.e()).floatValue(), 0.0f, 1.0f));
                z63Var12.f(z63Var12.a() * 22.0f * (1.0f - ((Number) umVar.e()).floatValue()));
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                z63 z63Var13 = (z63) obj;
                z63Var13.getClass();
                z63Var13.q(((Number) umVar.e()).floatValue());
                z63Var13.i(((Number) umVar.e()).floatValue());
                return dj9Var;
            case 13:
                z63 z63Var14 = (z63) obj;
                z63Var14.getClass();
                z63Var14.m(((Number) umVar.e()).floatValue());
                z63Var14.f(z63Var14.a() * 14.0f * (1.0f - ((Number) umVar.e()).floatValue()));
                return dj9Var;
            case 14:
                z63 z63Var15 = (z63) obj;
                z63Var15.getClass();
                z63Var15.m(((Number) umVar.e()).floatValue());
                return dj9Var;
            case 15:
                r74 r74Var = (r74) obj;
                r74Var.getClass();
                lt0 lt0Var = r74Var.X;
                float fFloatValue5 = ((Number) umVar.e()).floatValue();
                if (fFloatValue5 >= 1.0f) {
                    r74Var.d();
                } else {
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (lt0Var.b() & 4294967295L)) * fFloatValue5;
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lt0Var.b() >> 32));
                    eq eqVar = lt0Var.Y;
                    long jF = eqVar.F();
                    eqVar.z().i();
                    try {
                        ((n85) eqVar.Y).x(0.0f, 0.0f, fIntBitsToFloat2, fIntBitsToFloat, 1);
                        r74Var.d();
                    } finally {
                        wl1.t(eqVar, jF);
                    }
                }
                return dj9Var;
            case 16:
                ((r02) obj).getClass();
                return new ms3(k75.m0(((Number) umVar.e()).floatValue()) << 32);
            case 17:
                z63 z63Var16 = (z63) obj;
                z63Var16.getClass();
                z63Var16.q(((Number) umVar.e()).floatValue());
                z63Var16.i(((Number) umVar.e()).floatValue());
                return dj9Var;
            case 18:
                z63 z63Var17 = (z63) obj;
                z63Var17.getClass();
                float fFloatValue6 = ((Number) umVar.e()).floatValue();
                z63Var17.q(fFloatValue6);
                z63Var17.i(fFloatValue6);
                return dj9Var;
            case 19:
                z63 z63Var18 = (z63) obj;
                z63Var18.getClass();
                float fFloatValue7 = ((Number) umVar.e()).floatValue();
                z63Var18.m(1.0f - fFloatValue7);
                float f = (fFloatValue7 * 0.035f) + 1.0f;
                z63Var18.q(f);
                z63Var18.i(f);
                return dj9Var;
            case 20:
                z63 z63Var19 = (z63) obj;
                z63Var19.getClass();
                z63Var19.q(((Number) umVar.e()).floatValue());
                z63Var19.i(((Number) umVar.e()).floatValue());
                return dj9Var;
            case 21:
                z63 z63Var20 = (z63) obj;
                z63Var20.getClass();
                z63Var20.q(((Number) umVar.e()).floatValue());
                z63Var20.i(((Number) umVar.e()).floatValue());
                return dj9Var;
            case 22:
                z63 z63Var21 = (z63) obj;
                z63Var21.getClass();
                z63Var21.m(((Number) umVar.e()).floatValue());
                return dj9Var;
            case 23:
                z63 z63Var22 = (z63) obj;
                z63Var22.getClass();
                z63Var22.m(((Number) umVar.e()).floatValue());
                return dj9Var;
            default:
                z63 z63Var23 = (z63) obj;
                z63Var23.getClass();
                z63Var23.m(((Number) umVar.e()).floatValue());
                z63Var23.f(z63Var23.a() * 24.0f * (1.0f - ((Number) umVar.e()).floatValue()));
                return dj9Var;
        }
    }
}
