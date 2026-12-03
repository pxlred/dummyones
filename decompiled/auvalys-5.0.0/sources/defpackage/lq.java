package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Build;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class lq implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ pj8 Y;

    public /* synthetic */ lq(pj8 pj8Var, byte b) {
        this.X = b;
        this.Y = pj8Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        z = false;
        boolean z = false;
        dj9 dj9Var = dj9.a;
        pj8 pj8Var = this.Y;
        switch (b) {
            case 0:
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                z63Var.m(((Boolean) pj8Var.getValue()).booleanValue() ? 0.0f : 1.0f);
                break;
            case 1:
                z63 z63Var2 = (z63) obj;
                z63Var2.getClass();
                z63Var2.m(((Number) pj8Var.getValue()).floatValue());
                break;
            case 2:
                z63 z63Var3 = (z63) obj;
                z63Var3.getClass();
                z63Var3.m(((Number) pj8Var.getValue()).floatValue());
                break;
            case 3:
                z63 z63Var4 = (z63) obj;
                z63Var4.getClass();
                z63Var4.m(((Number) pj8Var.getValue()).floatValue());
                break;
            case 4:
                z63 z63Var5 = (z63) obj;
                z63Var5.getClass();
                z63Var5.e(((Number) pj8Var.getValue()).floatValue());
                break;
            case 5:
                ((z63) obj).m(((Number) pj8Var.getValue()).floatValue());
                break;
            case 6:
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                g76[] g76VarArr = new g76[8];
                for (int i = 0; i < 8; i++) {
                    float f = i / 7.0f;
                    float f2 = 1.0f - f;
                    g76VarArr[i] = new g76(Float.valueOf(f), new p81(p81.c(-72057594037927936L, f2 * ((float) Math.sqrt(f2)) * ((Number) pj8Var.getValue()).floatValue())));
                }
                n92.T0(n92Var, n69.G((g76[]) Arrays.copyOf(g76VarArr, 8), 0.0f, 0.0f, 14), 0L, 0L, 0.0f, null, 0, 126);
                break;
            case 7:
                ni0 ni0Var = (ni0) obj;
                ni0Var.getClass();
                p81 p81Var = (p81) pj8Var.getValue();
                break;
            case 8:
                z63 z63Var6 = (z63) obj;
                z63Var6.getClass();
                z63Var6.m(((Boolean) pj8Var.getValue()).booleanValue() ? 0.5f : 1.0f);
                break;
            case 9:
                n92 n92Var2 = (n92) obj;
                n92Var2.getClass();
                n92.I0(n92Var2, ((p81) pj8Var.getValue()).a, 0L, 0L, 0.0f, null, 0, 126);
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                n92 n92Var3 = (n92) obj;
                n92Var3.getClass();
                n92.I0(n92Var3, ((p81) pj8Var.getValue()).a, 0L, 0L, 0.0f, null, 0, 126);
                break;
            case DictionaryEntry.READING /* 11 */:
                z63 z63Var7 = (z63) obj;
                z63Var7.getClass();
                z63Var7.e(((Number) pj8Var.getValue()).floatValue());
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                z63 z63Var8 = (z63) obj;
                z63Var8.getClass();
                z63Var8.m((((float) Math.sin(((Number) pj8Var.getValue()).floatValue() * 3.1415927f)) * 0.4f) + 0.45f);
                break;
            case 13:
                z63 z63Var9 = (z63) obj;
                z63Var9.getClass();
                z63Var9.f(((Number) pj8Var.getValue()).floatValue() * (-(z63Var9.a() * 4.0f)));
                break;
            case 14:
                z63 z63Var10 = (z63) obj;
                z63Var10.getClass();
                z63Var10.q(((Number) pj8Var.getValue()).floatValue());
                z63Var10.i(((Number) pj8Var.getValue()).floatValue());
                break;
            case 15:
                z63 z63Var11 = (z63) obj;
                z63Var11.getClass();
                float fFloatValue = ((Number) pj8Var.getValue()).floatValue();
                le7 pkVar = null;
                if (fFloatValue > 0.0f && fFloatValue < 1.0f) {
                    float fA = (1.0f - fFloatValue) * z63Var11.a() * 10.0f * 4.0f * fFloatValue;
                    if (Build.VERSION.SDK_INT >= 31) {
                        float fFloor = (float) Math.floor(fA);
                        if (fFloor >= 1.0f) {
                            Shader.TileMode unused = Shader.TileMode.DECAL;
                            RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(fFloor, fFloor, Shader.TileMode.DECAL);
                            renderEffectCreateBlurEffect.getClass();
                            RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(new ColorMatrix(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 10.0f, -1275.0f})), renderEffectCreateBlurEffect);
                            renderEffectCreateColorFilterEffect.getClass();
                            pkVar = new pk(renderEffectCreateColorFilterEffect);
                        }
                    }
                }
                z63Var11.g(pkVar);
                break;
            case 16:
                xb8 xb8Var = (xb8) obj;
                xb8Var.getClass();
                if (((Boolean) pj8Var.getValue()).booleanValue() && xb8Var.i) {
                    z = true;
                }
                break;
            case 17:
                z63 z63Var12 = (z63) obj;
                z63Var12.getClass();
                z63Var12.q(((Number) pj8Var.getValue()).floatValue());
                z63Var12.i(((Number) pj8Var.getValue()).floatValue());
                break;
            case 18:
                z63 z63Var13 = (z63) obj;
                z63Var13.getClass();
                z63Var13.q(((Number) pj8Var.getValue()).floatValue());
                z63Var13.i(((Number) pj8Var.getValue()).floatValue());
                break;
            case 19:
                n92 n92Var4 = (n92) obj;
                n92Var4.getClass();
                n92.I0(n92Var4, ((p81) pj8Var.getValue()).a, 0L, 0L, 0.0f, null, 0, 126);
                break;
            case 20:
                n92 n92Var5 = (n92) obj;
                n92Var5.getClass();
                n92.I0(n92Var5, ((p81) pj8Var.getValue()).a, 0L, 0L, 0.0f, null, 0, 126);
                break;
            case 21:
                z63 z63Var14 = (z63) obj;
                z63Var14.getClass();
                z63Var14.q(((Number) pj8Var.getValue()).floatValue());
                z63Var14.i(((Number) pj8Var.getValue()).floatValue());
                break;
            case 22:
                z63 z63Var15 = (z63) obj;
                z63Var15.getClass();
                z63Var15.m(((Number) pj8Var.getValue()).floatValue());
                break;
            default:
                z63 z63Var16 = (z63) obj;
                z63Var16.getClass();
                z63Var16.e(((Number) pj8Var.getValue()).floatValue());
                break;
        }
        return dj9Var;
    }
}
