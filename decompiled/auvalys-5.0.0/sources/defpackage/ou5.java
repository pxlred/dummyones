package defpackage;

import ai.onnxruntime.OrtEnvironment;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.PathMeasure;
import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Random;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ou5 implements f13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ ou5(byte b) {
        this.X = b;
    }

    @Override // defpackage.f13
    public final Object a() throws Exception {
        Object tg7Var;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return pu5.b;
            case 1:
                return ui0.a;
            case 2:
                return xi9.a;
            case 3:
                return new ij0(new sy5(new ry5()));
            case 4:
                return Float.valueOf(0.0f);
            case 5:
                return new g46();
            case 6:
                e86 e86Var = di3.a;
                return di3.c("forward", "24,24,0;B1,rr|M1.9 5.96L11.09 12L1.9 18.04Z;B1,rr|M12.5 5.96L21.69 12L12.5 18.04Z", null, false);
            case 7:
                e86 e86Var2 = di3.a;
                return di3.c("backward", "24,24,0;B1,rr|M22.1 5.96L12.91 12L22.1 18.04Z;B1,rr|M11.5 5.96L2.31 12L11.5 18.04Z", null, false);
            case 8:
                return Float.valueOf(1.0f);
            case 9:
                Random random = new Random(24301L);
                int[] iArr = new int[9216];
                for (int i = 0; i < 9216; i++) {
                    float fNextFloat = (random.nextFloat() + random.nextFloat()) - 1.0f;
                    int iB = v62.B(k75.m0(Math.abs(fNextFloat) * 18.0f), 0, 255) << 24;
                    if (fNextFloat >= 0.0f) {
                        iB |= 16777215;
                    }
                    iArr[i] = iB;
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, 96, 96, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.getClass();
                return new of0(new BitmapShader(tt3.p0(new ti(bitmapCreateBitmap)), s38.b1(1), s38.b1(1)));
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new uj(new PathMeasure());
            case DictionaryEntry.READING /* 11 */:
                try {
                    OrtEnvironment.getEnvironment();
                    tg7Var = Boolean.TRUE;
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                Throwable thA = ug7.a(tg7Var);
                if (thA != null) {
                    Log.w("AuvalysCutout", "ONNX Runtime not available", thA);
                    tg7Var = Boolean.FALSE;
                }
                return (Boolean) tg7Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return pi4.Companion.serializer();
            case 13:
                return hf2.Companion.serializer();
            case 14:
                return null;
            case 15:
                px1 px1Var = w32.a;
                return mw1.Z;
            case 16:
                return null;
            case 17:
                rf6 rf6Var = rf6.a;
                rf6.b(null);
                return dj9Var;
            case 18:
                rf6 rf6Var2 = rf6.a;
                rf6.b(null);
                return dj9Var;
            case 19:
                rf6 rf6Var3 = rf6.a;
                rf6.b(null);
                return dj9Var;
            case 20:
            case 21:
                return dj9Var;
            case 22:
                sw8 sw8Var = zf6.a;
                gl3 gl3Var = new gl3("sleep", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
                zf6.a(gl3Var, new r46((byte) 26));
                return gl3Var.d();
            case 23:
                sw8 sw8Var2 = zf6.a;
                gl3 gl3Var2 = new gl3("equalizer", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
                zf6.a(gl3Var2, new r46((byte) 23));
                return gl3Var2.d();
            case 24:
                sw8 sw8Var3 = zf6.a;
                gl3 gl3Var3 = new gl3("style", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
                zf6.a(gl3Var3, new r46((byte) 28));
                return gl3Var3.d();
            case 25:
                sw8 sw8Var4 = zf6.a;
                r46 r46Var = new r46((byte) 24);
                gl3 gl3Var4 = new gl3("tempo", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
                r46Var.b(gl3Var4);
                return gl3Var4.d();
            case 26:
                sw8 sw8Var5 = zf6.a;
                gl3 gl3Var5 = new gl3("system_eq", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
                zf6.a(gl3Var5, new r46((byte) 25));
                return gl3Var5.d();
            case 27:
                return eo2.b();
            case 28:
                return tq1.t;
            default:
                return n62.N(Boolean.FALSE);
        }
    }
}
