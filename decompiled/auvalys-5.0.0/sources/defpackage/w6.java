package defpackage;

import android.os.Looper;
import android.view.Choreographer;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class w6 implements f13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ w6(byte b) {
        this.X = b;
    }

    @Override // defpackage.f13
    public final Object a() {
        Choreographer choreographer;
        byte b = this.X;
        q51 q51Var = q51.a;
        ek1 ek1Var = null;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                u6 u6Var = u6.a;
                u6.d(null);
                return dj9Var;
            case 1:
                return Integer.valueOf(y57.Y.e(2147418112) + 65536);
            case 2:
                return UUID.randomUUID().toString();
            case 3:
                return new ht(op5.a);
            case 4:
            case 5:
                return dj9Var;
            case 6:
                return new ht(dv.a);
            case 7:
                return new ht(c99.a);
            case 8:
                return Float.valueOf(0.0f);
            case 9:
                return Boolean.TRUE;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ch.a("LocalConfiguration");
                throw null;
            case DictionaryEntry.READING /* 11 */:
                return UUID.randomUUID();
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return UUID.randomUUID();
            case 13:
                return "DEFAULT_TEST_TAG";
            case 14:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    px1 px1Var = w32.a;
                    choreographer = (Choreographer) y06.f0(q55.a, new vl(2, ek1Var, (byte) 0));
                }
                yl ylVar = new yl(choreographer, f72.z(Looper.getMainLooper()));
                return bi1.I(ylVar, ylVar.p0);
            case 18:
                b14.c(null);
            case 15:
            case 16:
            case 17:
                return dj9Var;
            case 19:
                bt[] btVarArrValues = bt.values();
                btVarArrValues.getClass();
                return new eg2("com.auvalys.music.feature.poster.Arrangement", btVarArrValues);
            case 20:
                return new ht(c99.a);
            case 21:
                return new ht(k38.a);
            case 22:
                v10.a();
                return dj9Var;
            case 23:
                v10.a();
                return dj9Var;
            case 24:
                v10.a();
                return dj9Var;
            case 25:
                v10.a();
                return dj9Var;
            case 26:
                return dj9Var;
            case 27:
                return new nb8(5620469498617266176L);
            case 28:
                x51 x51Var = x51.a;
                yi8 yi8Var = x51.d;
                if (yi8Var != null) {
                    yi8Var.j(null);
                }
                if (x51.f() instanceof o51) {
                    x51.i(q51Var);
                }
                return dj9Var;
            default:
                x51 x51Var2 = x51.a;
                yi8 yi8Var2 = x51.d;
                if (yi8Var2 != null) {
                    yi8Var2.j(null);
                }
                if (x51.f() instanceof o51) {
                    x51.i(q51Var);
                }
                return dj9Var;
        }
    }
}
