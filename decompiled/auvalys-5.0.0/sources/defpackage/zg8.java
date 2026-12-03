package defpackage;

import ai.onnxruntime.OrtEnvironment;
import android.util.Log;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zg8 implements f13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ zg8(tc7 tc7Var) {
        this.X = (byte) 15;
    }

    @Override // defpackage.f13
    public final Object a() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        Object tg7Var;
        switch (this.X) {
            case 0:
                synchronized (jh8.a) {
                    jh8.b.clear();
                    jh8.c.clear();
                }
                return dj9.a;
            case 1:
                return n62.N(Boolean.FALSE);
            case 2:
                return n62.N(Boolean.FALSE);
            case 3:
                pf1.b("Unexpected call to default provider");
                throw new id1();
            case 4:
                return Float.valueOf(1.0f);
            case 5:
                return dj9.a;
            case 6:
                return dj9.a;
            case 7:
                return dj9.a;
            case 8:
                return dj9.a;
            case 9:
                return fm8.Companion.serializer();
            case DictionaryEntry.BASE_FORM /* 10 */:
                fm8[] fm8VarArrValues = fm8.values();
                fm8VarArrValues.getClass();
                return new eg2("com.auvalys.music.feature.poster.StickerKind", fm8VarArrValues);
            case DictionaryEntry.READING /* 11 */:
                return dj9.a;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                try {
                    OrtEnvironment.getEnvironment();
                    tg7Var = Boolean.TRUE;
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                Throwable thA = ug7.a(tg7Var);
                if (thA != null) {
                    Log.w("AuvalysPoster", "ONNX Runtime not available for the enhance", thA);
                    tg7Var = Boolean.FALSE;
                }
                return (Boolean) tg7Var;
            case 13:
                return new d72(0.0f);
            case 14:
                return dj9.a;
            case 15:
                String str = "";
                try {
                    Class<?> cls = Class.forName("android.os.SystemProperties");
                    Object objInvoke = cls.getMethod("get", String.class, String.class).invoke(cls, "ro.build.backported_fixes.alias_bitset.long_list", "");
                    objInvoke.getClass();
                    str = (String) objInvoke;
                } catch (Exception unused) {
                }
                jk4 jk4VarI = r55.I();
                Iterator it = rp8.r0(str, new char[]{','}).iterator();
                while (it.hasNext()) {
                    try {
                        jk4VarI.add(Long.valueOf(Long.parseLong((String) it.next())));
                    } catch (NumberFormatException unused2) {
                    }
                }
                BitSet bitSetValueOf = BitSet.valueOf(i81.t1(r55.A(jk4VarI)));
                int size = bitSetValueOf.size();
                if (size == 0) {
                    return le2.X;
                }
                cz7 cz7Var = new cz7(size);
                for (int iNextSetBit = 0; iNextSetBit >= 0; iNextSetBit = bitSetValueOf.nextSetBit(iNextSetBit + 1)) {
                    if (bitSetValueOf.get(iNextSetBit)) {
                        cz7Var.add(Integer.valueOf(iNextSetBit));
                    }
                    if (iNextSetBit == Integer.MAX_VALUE) {
                        return kz7.M(cz7Var);
                    }
                }
                return kz7.M(cz7Var);
            case 16:
                return new ht(fz8.a);
            case 17:
                return new ht(oz8.a);
            case 18:
                return new ht(az8.a);
            case 19:
                return new dk4(np8.a, fs2.a);
            case 20:
                return new ht(np8.a);
            case 21:
                return new ht(f19.a);
            case 22:
                return new ht(q09.a);
            case 23:
                gl3 gl3Var = new gl3("temu_meet", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
                nb8 nb8Var = new nb8(-72057594037927936L);
                w86 w86VarD = yf9.d(4.0f, 12.0f);
                w86VarD.b(3.2f, 3.2f, true, true, 6.4f, 0.0f);
                w86VarD.b(3.2f, 3.2f, true, true, -6.4f, 0.0f);
                w86VarD.j(13.6f, 12.0f);
                w86VarD.b(3.2f, 3.2f, true, true, 6.4f, 0.0f);
                w86VarD.b(3.2f, 3.2f, true, true, -6.4f, 0.0f);
                w86VarD.j(10.4f, 12.0f);
                fo0.x(w86VarD, 11.2f, 12.8f, 12.0f, 13.6f);
                gl3.c(gl3Var, w86VarD.a, 0, null, nb8Var, 1.9f, 1, 1, 4.0f, 14336);
                nb8 nb8Var2 = new nb8(-72057594037927936L);
                ArrayList arrayList = new ArrayList(32);
                arrayList.add(new d96(12.0f, 10.9f));
                arrayList.add(new h96(1.1f, 1.1f, 0.0f, true, true, 0.0f, 2.2f));
                arrayList.add(new h96(1.1f, 1.1f, 0.0f, true, true, 0.0f, -2.2f));
                arrayList.add(z86.c);
                gl3.c(gl3Var, arrayList, 0, nb8Var2, null, 0.0f, 0, 0, 4.0f, 14336);
                return gl3Var.d();
            case 24:
                return Float.valueOf(1.0f);
            case 25:
            case 26:
                return null;
            case 27:
                return a89.Companion.serializer();
            case 28:
                return sh9.a;
            default:
                return new ms3(0L);
        }
    }

    public /* synthetic */ zg8(byte b) {
        this.X = b;
    }
}
