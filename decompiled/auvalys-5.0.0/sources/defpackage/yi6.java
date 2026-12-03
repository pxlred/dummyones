package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class yi6 implements f13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ yi6(it6 it6Var) {
        this.X = (byte) 19;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        ArrayList arrayList = null;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                rf8 rf8Var = rf8.a;
                Boolean bool = (Boolean) rf8.c.getValue();
                bool.booleanValue();
                return bool;
            case 1:
            case 2:
                return dj9Var;
            case 3:
                return new ht(c99.a);
            case 5:
                nl6 nl6Var = nl6.a;
                nl6.c.setValue(null);
            case 4:
                return dj9Var;
            case 6:
                nl6 nl6Var2 = nl6.a;
                nl6.c.setValue(null);
                return dj9Var;
            case 7:
                nl6 nl6Var3 = nl6.a;
                nl6.a();
                return dj9Var;
            case 8:
                return new dk4(np8.a, bm6.a);
            case 9:
                return or6.Companion.serializer();
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new ht(rr6.a);
            case DictionaryEntry.READING /* 11 */:
                return new ht(tu0.a);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return bt.Companion.serializer();
            case 13:
                return j80.Companion.serializer();
            case 14:
                return new ht(bm8.a);
            case 15:
                return new ht(u69.a);
            case 16:
                return im2.Companion.serializer();
            case 17:
                or6[] or6VarArrValues = or6.values();
                or6VarArrValues.getClass();
                return new eg2("com.auvalys.music.feature.poster.PosterShape", or6VarArrValues);
            case 18:
                vr6[] vr6VarArrValues = vr6.values();
                vr6VarArrValues.getClass();
                return new eg2("com.auvalys.music.feature.poster.PosterSound", vr6VarArrValues);
            case 19:
                return null;
            case 20:
                return new ht(np8.a);
            case 21:
                return new ht(qx6.a);
            case 22:
                return new ht(tw6.a);
            case 23:
                return dj9Var;
            case 24:
                return new b17(new um(Float.valueOf(0.0f), mj7.n, arrayList, 12));
            case 25:
                return dj9Var;
            case 26:
                return new oq6((byte) 10);
            case 28:
                List listK1 = i81.k1((List) dy7.a.getValue(), new sg5((byte) 19));
                arrayList = new ArrayList();
                int size = listK1.size();
                for (int i = 0; i < size; i++) {
                    ((wy5) listK1.get(i)).getClass();
                    arrayList.add(new g76(new uu5(new ou5((byte) 3)), dd7.a(el9.class)));
                }
            case 27:
                return arrayList;
            default:
                List listK12 = i81.k1((List) dy7.b.getValue(), new sg5((byte) 20));
                ArrayList arrayList2 = new ArrayList();
                if (listK12.size() <= 0) {
                    return arrayList2;
                }
                listK12.get(0).getClass();
                df5.b();
                return null;
        }
    }

    public /* synthetic */ yi6(byte b) {
        this.X = b;
    }
}
