package defpackage;

import android.graphics.Path;
import android.os.Handler;
import android.os.Looper;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.lang.annotation.Annotation;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class un1 implements f13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ un1(byte b) {
        this.X = b;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return Float.valueOf(1.0f);
            case 1:
                return dj9Var;
            case 2:
                return Float.valueOf(1.0f);
            case 3:
                return n62.N(Boolean.FALSE);
            case 4:
                Path path = new Path();
                path.moveTo(92.0f, -6.0f);
                path.quadTo(70.0f, -18.0f, 56.0f, -16.0f);
                path.cubicTo(40.0f, -14.0f, 24.0f, -12.0f, 14.0f, -14.0f);
                path.cubicTo(0.0f, -40.0f, -30.0f, -74.0f, -78.0f, -98.0f);
                path.cubicTo(-48.0f, -62.0f, -26.0f, -34.0f, -10.0f, -12.0f);
                path.cubicTo(-30.0f, -8.0f, -52.0f, -10.0f, -70.0f, -22.0f);
                path.lineTo(-112.0f, -34.0f);
                path.cubicTo(-88.0f, -8.0f, -72.0f, 0.0f, -58.0f, 4.0f);
                path.lineTo(-108.0f, 30.0f);
                path.cubicTo(-80.0f, 24.0f, -56.0f, 18.0f, -36.0f, 14.0f);
                path.lineTo(-10.0f, 10.0f);
                path.cubicTo(-26.0f, 34.0f, -52.0f, 66.0f, -86.0f, 86.0f);
                path.cubicTo(-36.0f, 70.0f, -6.0f, 44.0f, 14.0f, 16.0f);
                path.cubicTo(30.0f, 14.0f, 50.0f, 12.0f, 60.0f, 8.0f);
                path.quadTo(74.0f, 4.0f, 92.0f, -6.0f);
                path.close();
                return path;
            case 5:
            case 6:
            case 7:
                return dj9Var;
            case 8:
                return z42.c(new o22((byte) 4), "dock_lyrics");
            case 9:
                gl3 gl3Var = new gl3("dock_lyrics_fill", 28.0f, 28.0f, 512.0f, 512.0f, 0L, 0, false, 224);
                sw8 sw8Var = z42.a;
                nb8 nb8Var = new nb8(-72057594037927936L);
                w86 w86Var = new w86();
                z42.a(w86Var);
                gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 0.0f, 0, 0, 4.0f, 14336);
                return gl3Var.d();
            case DictionaryEntry.BASE_FORM /* 10 */:
                sw8 sw8Var2 = z42.a;
                gl3 gl3Var2 = new gl3("dock_queue", 28.0f, 28.0f, 512.0f, 512.0f, 0L, 0, false, 224);
                z42.d(gl3Var2, new o22((byte) 5));
                z42.b(gl3Var2, new o22((byte) 6));
                return gl3Var2.d();
            case DictionaryEntry.READING /* 11 */:
                sw8 sw8Var3 = z42.a;
                gl3 gl3Var3 = new gl3("dock_share", 28.0f, 28.0f, 512.0f, 512.0f, 0L, 0, false, 224);
                z42.d(gl3Var3, new o22((byte) 3));
                return gl3Var3.d();
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                gl3 gl3Var4 = new gl3("dock_moon", 28.0f, 28.0f, 512.0f, 512.0f, 0L, 0, false, 224);
                sw8 sw8Var4 = z42.a;
                nb8 nb8Var2 = new nb8(-72057594037927936L);
                w86 w86Var2 = new w86();
                z42.e(w86Var2);
                gl3.c(gl3Var4, w86Var2.a, 0, null, nb8Var2, 40.0f, 1, 1, 4.0f, 14336);
                return gl3Var4.d();
            case 13:
                gl3 gl3Var5 = new gl3("dock_moon_fill", 28.0f, 28.0f, 512.0f, 512.0f, 0L, 0, false, 224);
                sw8 sw8Var5 = z42.a;
                nb8 nb8Var3 = new nb8(-72057594037927936L);
                w86 w86Var3 = new w86();
                z42.e(w86Var3);
                gl3.c(gl3Var5, w86Var3.a, 0, nb8Var3, null, 0.0f, 0, 0, 4.0f, 14336);
                return gl3Var5.d();
            case 14:
                return null;
            case 15:
            case 16:
                return dj9Var;
            case 17:
                return ka3.e;
            case 18:
                return f08.e;
            case 19:
                return new Handler(Looper.getMainLooper());
            case 20:
                return new br6();
            case 21:
                hf2[] hf2VarArrValues = hf2.values();
                hf2VarArrValues.getClass();
                return new eg2("com.auvalys.music.feature.poster.enhance.EnhanceLevel", hf2VarArrValues);
            case 22:
                return Boolean.TRUE;
            case 23:
                return new mx5(ng2.INSTANCE, new Annotation[0]);
            case 24:
                return rp2.Companion.serializer();
            case 25:
                return new ht(pg2.a);
            case 26:
                return new ht(h52.a);
            case 27:
                return og2.Companion.serializer();
            case 28:
                return new ht(mh2.a);
            default:
                return new ht(eh2.a);
        }
    }
}
