package defpackage;

import android.os.Build;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class do3 implements f13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ do3(byte b) {
        this.X = b;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return n62.N(null);
            case 1:
                rb2 rb2Var = bp3.a;
                return ev1.a;
            case 2:
                return null;
            case 3:
                return new d72(48.0f);
            case 4:
            case 5:
                return dj9Var;
            case 6:
                gl3 gl3Var = new gl3("chevron_up_down", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
                nb8 nb8Var = new nb8(-72057594037927936L);
                ArrayList arrayList = new ArrayList(32);
                arrayList.add(new d96(8.0f, 9.5f));
                arrayList.add(new c96(12.0f, 5.5f));
                arrayList.add(new c96(16.0f, 9.5f));
                arrayList.add(new d96(8.0f, 14.5f));
                arrayList.add(new c96(12.0f, 18.5f));
                arrayList.add(new c96(16.0f, 14.5f));
                gl3.c(gl3Var, arrayList, 0, null, nb8Var, 2.2f, 1, 1, 4.0f, 14336);
                return gl3Var.d();
            case 7:
                return ph5.X;
            case 8:
            case 9:
                return null;
            case DictionaryEntry.BASE_FORM /* 10 */:
            case DictionaryEntry.READING /* 11 */:
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return e44.b;
            case 13:
                return v34.b;
            case 14:
                return s34.b;
            case 15:
                return a44.b;
            case 16:
                return z24.b;
            case 17:
                return Boolean.valueOf(Build.BRAND.equals("google"));
            case 18:
                return new p74(3);
            case 19:
                return new k94(0, 0);
            case 20:
                return cd4.g;
            case 21:
                return cd4.p;
            case 22:
                return cd4.a;
            case 23:
                return cd4.o;
            case 24:
                return cd4.z;
            case 25:
                return cd4.t;
            case 26:
                return cd4.h;
            case 27:
                return cd4.k;
            case 28:
                return cd4.u;
            default:
                return cd4.f;
        }
    }
}
