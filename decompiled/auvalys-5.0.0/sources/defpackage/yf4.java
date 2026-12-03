package defpackage;

import android.os.MessageQueue;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yf4 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ yf4(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = obj2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.Y;
        Object obj3 = this.Z;
        switch (b) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                return ((o84) obj3).l(Integer.valueOf(iIntValue), ((List) obj2).get(iIntValue));
            case 1:
                return ((ff4) obj3).b(((List) obj2).get(((Number) obj).intValue()));
            case 2:
                return ((ff4) obj3).b(((List) obj2).get(((Number) obj).intValue()));
            case 3:
                return ((ff4) obj3).b(((List) obj2).get(((Number) obj).intValue()));
            case 4:
                return ((ff4) obj3).b(((List) obj2).get(((Number) obj).intValue()));
            case 5:
                ((ff4) obj3).b(((List) obj2).get(((Number) obj).intValue()));
                return 0;
            case 6:
                return ((ff4) obj3).b(((List) obj2).get(((Number) obj).intValue()));
            case 7:
                return ((ff4) obj3).b(((List) obj2).get(((Number) obj).intValue()));
            case 8:
                int iIntValue2 = ((Number) obj).intValue();
                return ((o84) obj3).l(Integer.valueOf(iIntValue2), ((List) obj2).get(iIntValue2));
            case 9:
                return ((wr4) obj3).b(((List) obj2).get(((Number) obj).intValue()));
            case DictionaryEntry.BASE_FORM /* 10 */:
                return ((wr4) obj3).b(((List) obj2).get(((Number) obj).intValue()));
            case DictionaryEntry.READING /* 11 */:
                int iIntValue3 = ((Number) obj).intValue();
                return ((o84) obj3).l(Integer.valueOf(iIntValue3), ((List) obj2).get(iIntValue3));
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                int iIntValue4 = ((Number) obj).intValue();
                return ((o84) obj3).l(Integer.valueOf(iIntValue4), ((List) obj2).get(iIntValue4));
            case 13:
                return ((wr4) obj3).b(((List) obj2).get(((Number) obj).intValue()));
            case 14:
                return ((wr4) obj3).b(((List) obj2).get(((Number) obj).intValue()));
            case 15:
                uz4 uz4Var = (uz4) obj2;
                if (((ed1) obj3) == uz4Var.n0) {
                    uz4Var.n0 = null;
                }
                return dj9Var;
            case 16:
                ((MessageQueue) obj3).removeIdleHandler((k25) obj2);
                return dj9Var;
            case 17:
                return ((n15) obj3).b(((List) obj2).get(((Number) obj).intValue()));
            case 18:
                int iIntValue5 = ((Number) obj).intValue();
                return ((o84) obj3).l(Integer.valueOf(iIntValue5), ((List) obj2).get(iIntValue5));
            case 19:
                int iIntValue6 = ((Number) obj).intValue();
                return ((gk5) obj3).l(Integer.valueOf(iIntValue6), ((List) obj2).get(iIntValue6));
            case 20:
                int iIntValue7 = ((Number) obj).intValue();
                return ((o84) obj3).l(Integer.valueOf(iIntValue7), ((List) obj2).get(iIntValue7));
            case 21:
                ((MessageQueue) obj3).removeIdleHandler((k25) obj2);
                return dj9Var;
            case 22:
                int iIntValue8 = ((Number) obj).intValue();
                return ((o84) obj3).l(Integer.valueOf(iIntValue8), ((List) obj2).get(iIntValue8));
            case 23:
                int iIntValue9 = ((Number) obj).intValue();
                return ((o84) obj3).l(Integer.valueOf(iIntValue9), ((List) obj2).get(iIntValue9));
            case 24:
                return ((vq6) obj3).b(((List) obj2).get(((Number) obj).intValue()));
            case 25:
                int iIntValue10 = ((Number) obj).intValue();
                return ((i07) obj3).l(Integer.valueOf(iIntValue10), ((List) obj2).get(iIntValue10));
            case 26:
                int iIntValue11 = ((Number) obj).intValue();
                return ((i07) obj3).l(Integer.valueOf(iIntValue11), ((List) obj2).get(iIntValue11));
            case 27:
                int iIntValue12 = ((Number) obj).intValue();
                return ((i07) obj3).l(Integer.valueOf(iIntValue12), ((List) obj2).get(iIntValue12));
            case 28:
                ((MessageQueue) obj3).removeIdleHandler((k25) obj2);
                return dj9Var;
            default:
                return ((n07) obj3).b(((List) obj2).get(((Number) obj).intValue()));
        }
    }
}
