package defpackage;

import android.icu.text.Transliterator;
import android.os.Build;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gs0 implements f13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ gs0(byte b) {
        this.X = b;
    }

    @Override // defpackage.f13
    public final Object a() {
        Object tg7Var;
        boolean z = true;
        switch (this.X) {
            case 0:
                return dj9.a;
            case 1:
                ao aoVar = ot0.b;
                if (aoVar != null) {
                    synchronized (aoVar) {
                        ((HashMap) aoVar.j).clear();
                        ((HashMap) aoVar.i).clear();
                    }
                }
                return dj9.a;
            case 2:
                gl3 gl3Var = new gl3("live_chat_send", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
                nb8 nb8Var = new nb8(-72057594037927936L);
                ArrayList arrayList = new ArrayList(32);
                arrayList.add(new d96(12.0f, 19.0f));
                arrayList.add(new c96(12.0f, 5.5f));
                arrayList.add(new d96(6.5f, 11.0f));
                arrayList.add(new c96(12.0f, 5.5f));
                arrayList.add(new c96(17.5f, 11.0f));
                gl3.c(gl3Var, arrayList, 0, null, nb8Var, 2.6f, 1, 1, 4.0f, 14336);
                return gl3Var.d();
            case 3:
                gl3 gl3Var2 = new gl3("live_chat_save", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
                nb8 nb8Var2 = new nb8(-72057594037927936L);
                ArrayList arrayList2 = new ArrayList(32);
                arrayList2.add(new d96(5.5f, 12.5f));
                arrayList2.add(new c96(10.0f, 17.0f));
                arrayList2.add(new c96(18.5f, 7.5f));
                gl3.c(gl3Var2, arrayList2, 0, null, nb8Var2, 2.6f, 1, 1, 4.0f, 14336);
                return gl3Var2.d();
            case 4:
                gl3 gl3Var3 = new gl3("live_chat_reply", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
                nb8 nb8Var3 = new nb8(-72057594037927936L);
                ArrayList arrayList3 = new ArrayList(32);
                arrayList3.add(new d96(9.5f, 6.0f));
                arrayList3.add(new c96(4.0f, 11.5f));
                arrayList3.add(new c96(9.5f, 17.0f));
                arrayList3.add(new d96(4.0f, 11.5f));
                arrayList3.add(new c96(14.0f, 11.5f));
                arrayList3.add(new a96(17.3f, 11.5f, 20.0f, 14.2f, 20.0f, 17.5f));
                arrayList3.add(new c96(20.0f, 19.0f));
                gl3.c(gl3Var3, arrayList3, 0, null, nb8Var3, 2.0f, 1, 1, 4.0f, 14336);
                return gl3Var3.d();
            case 5:
                if (Build.VERSION.SDK_INT < 29) {
                    return null;
                }
                try {
                    tg7Var = Transliterator.getInstance("Han-Latin; Latin-ASCII; Lower");
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                return jt0.i(tg7Var instanceof tg7 ? null : tg7Var);
            case 6:
                return new ht(qy4.a);
            case 7:
                return new ht(ss3.a);
            case 8:
                return new ht(qy4.a);
            case 9:
                return new ht(qy4.a);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new ht(np8.a);
            case DictionaryEntry.READING /* 11 */:
                return Executors.newFixedThreadPool(mz0.a, new pg1(new AtomicInteger(), (byte) 3));
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return a01.b(new qg0((byte) 28), "chord_guitar_bulat");
            case 13:
                return a01.b(new qg0((byte) 27), "chord_guitar_garis");
            case 14:
                return a01.b(new qg0((byte) 26), "chord_guitar_ios");
            case 15:
                return dj9.a;
            case 16:
                return new ht(i11.a);
            case 17:
                vz0 vz0Var = vz0.a;
                return Long.valueOf(vz0.d);
            case 18:
                return mf0.a("ua.chrome140");
            case 19:
                return mf0.a("ua.chrome140");
            case 20:
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new qz0((byte) 1));
                executorServiceNewSingleThreadExecutor.getClass();
                return new nj2(executorServiceNewSingleThreadExecutor);
            case 21:
                x51 x51Var = x51.a;
                return x51.f();
            case 22:
                x51 x51Var2 = x51.a;
                if (!((Boolean) x51.c.getValue()).booleanValue() && tt3.o0(x51.f(), q51.a)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 23:
                return dj9.a;
            case 24:
                return dj9.a;
            case 25:
                return new p74(2);
            case 26:
                return null;
            case 27:
                jg1.b("LocalOwner");
                throw null;
            case 28:
                rb2 rb2Var = jg1.a;
                return pv5.a;
            default:
                pf1.b("Unexpected call to default provider");
                throw new id1();
        }
    }
}
