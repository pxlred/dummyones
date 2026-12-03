package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class dh2 implements f13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ dh2(byte b) {
        this.X = b;
    }

    @Override // defpackage.f13
    public final Object a() {
        Class<?> returnType;
        byte b = this.X;
        qs8 qs8Var = qs8.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return new ht(pg2.a);
            case 1:
                np8 np8Var = np8.a;
                return new dk4(np8Var, np8Var);
            case 2:
                return new ht(h52.a);
            case 3:
                return n62.N(Boolean.FALSE);
            case 6:
                p34 p34Var = kh2.a;
                kh2.c(rt.e1(((pg0) i81.J0(ch2.b)).b));
            case 4:
            case 5:
                return dj9Var;
            case 7:
                im2[] im2VarArrValues = im2.values();
                im2VarArrValues.getClass();
                return new eg2("com.auvalys.music.feature.poster.ExportFormat", im2VarArrValues);
            case 8:
                return null;
            case 9:
                return r55.Z(tr.e, yd4.a, k.c, sl2.a, wz0.c, b76.b, hn6.a, b76.e, wd8.a, wf6.a, k.d, ot0.a, fe.b, co3.a, k.f, tr.b, k.b, po1.a, co4.c, fe.c, by9.a, b76.c, wz0.f, d15.a, wz0.b, tr.d, wz0.d, b76.d, co4.b, tr.c, wz0.e);
            case DictionaryEntry.BASE_FORM /* 10 */:
                rp2[] rp2VarArrValues = rp2.values();
                rp2VarArrValues.getClass();
                return new eg2("com.auvalys.music.feature.sound.eq.FilterType", rp2VarArrValues);
            case DictionaryEntry.READING /* 11 */:
                try {
                    Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (Throwable unused) {
                    return null;
                }
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                try {
                    Method method = (Method) bz2.Z.getValue();
                    if (method == null || (returnType = method.getReturnType()) == null) {
                        return null;
                    }
                    Class cls = Integer.TYPE;
                    return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
                } catch (Throwable unused2) {
                    return null;
                }
            case 13:
                b86 b86Var = w05.b;
                b86Var.i(b86Var.h() + 1);
                return dj9Var;
            case 15:
                e86 e86Var = w05.a;
                w05.a.setValue(Boolean.valueOf(!w05.a()));
            case 14:
                return dj9Var;
            case 16:
                return null;
            case 17:
                return w43.b(1.0f);
            case 18:
                return oz.z;
            case 19:
                return o08.Companion.serializer();
            case 20:
                o53[] o53VarArrValues = o53.values();
                o53VarArrValues.getClass();
                return new eg2("com.auvalys.music.feature.poster.Grade", o53VarArrValues);
            case 21:
                sw8 sw8Var = x73.a;
                ArrayList arrayList = new ArrayList();
                ns8 ns8Var = new ns8();
                bp8 bp8Var = rs8.e;
                os8 os8Var = os8.l0;
                bp8 bp8Var2 = rs8.e;
                ns8Var.a(jm8.b(qs8Var, os8Var, bp8Var2));
                arrayList.add(ns8Var);
                ns8 ns8Var2 = new ns8();
                os8 os8Var2 = os8.i0;
                ns8Var2.a(jm8.b(qs8Var, os8Var2, bp8Var2));
                arrayList.add(ns8Var2);
                os8 os8Var3 = os8.s0;
                arrayList.addAll(x73.a(os8Var, os8Var3));
                os8 os8Var4 = os8.o0;
                arrayList.addAll(x73.a(os8Var, os8Var4));
                arrayList.addAll(x73.a(os8Var, os8.n0));
                arrayList.addAll(x73.a(os8Var, os8Var));
                arrayList.addAll(x73.a(os8Var2, os8Var3));
                arrayList.addAll(x73.a(os8Var2, os8Var4));
                arrayList.addAll(x73.a(os8Var2, os8Var));
                os8 os8Var5 = os8.h0;
                os8 os8Var6 = os8.r0;
                arrayList.addAll(x73.a(os8Var5, os8Var6));
                arrayList.addAll(x73.a(os8.k0, os8Var6));
                return arrayList;
            case 22:
                ArrayList arrayList2 = new ArrayList();
                ns8 ns8Var3 = new ns8();
                bp8 bp8Var3 = rs8.e;
                os8 os8Var7 = os8.l0;
                bp8 bp8Var4 = rs8.e;
                ns8Var3.a(jm8.b(qs8Var, os8Var7, bp8Var4));
                ns8Var3.a(jm8.b(qs8Var, os8Var7, bp8Var4));
                ns8 ns8VarG = um2.g(arrayList2, ns8Var3);
                ns8VarG.a(jm8.b(qs8Var, os8Var7, bp8Var4));
                ns8VarG.a(jm8.b(qs8Var, os8.n0, bp8Var4));
                arrayList2.add(ns8VarG);
                ns8 ns8Var4 = new ns8();
                ns8Var4.a(jm8.b(qs8Var, os8Var7, bp8Var4));
                ns8Var4.a(jm8.b(qs8Var, os8.o0, bp8Var4));
                arrayList2.add(ns8Var4);
                ns8 ns8Var5 = new ns8();
                ns8Var5.a(jm8.b(qs8Var, os8Var7, bp8Var4));
                ns8Var5.a(jm8.b(qs8.Y, os8Var7, bp8Var4));
                ns8Var5.a(jm8.b(qs8Var, os8Var7, bp8Var4));
                arrayList2.add(ns8Var5);
                return arrayList2;
            case 23:
                throw new IllegalStateException("CompositionLocal LocalHostDefaultProvider not present");
            case 24:
                px1 px1Var = w32.a;
                return q55.a.j0;
            case 25:
                return (k77) do9.a.getValue();
            case 26:
                return n62.N("");
            case 27:
                bo3.a();
                return dj9Var;
            case 28:
                bo3.a();
                return dj9Var;
            default:
                bo3.a();
                return dj9Var;
        }
    }
}
