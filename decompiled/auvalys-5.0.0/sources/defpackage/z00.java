package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class z00 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ HashMap Y;

    public /* synthetic */ z00(HashMap map, byte b) {
        this.X = b;
        this.Y = map;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        Integer numO;
        Long lQ;
        Object tg7Var;
        byte b = this.X;
        ArrayList arrayList = null;
        dj9 dj9Var = dj9.a;
        List list = ge2.X;
        HashMap map = this.Y;
        String str = (String) obj;
        switch (b) {
            case 0:
                str.getClass();
                List list2 = (List) map.get(str);
                if (list2 != null) {
                    break;
                }
                break;
            case 1:
                str.getClass();
                List list3 = (List) map.get(str);
                if (list3 != null) {
                    break;
                }
                break;
            case 2:
                if (str != null) {
                    ya yaVar = (ya) map.get(str);
                    if (yaVar == null) {
                        ya.Y.getClass();
                        break;
                    }
                }
                break;
            case 3:
                str.getClass();
                int iB0 = rp8.b0(str, '\t', 0, 6);
                if (iB0 > 0 && (numO = zp8.O(10, rp8.w0(str.substring(iB0 + 1), '\t'))) != null) {
                    map.put(str.substring(0, iB0), Float.valueOf(v62.B(numO.intValue(), 0, 1000) / 1000.0f));
                    break;
                }
                break;
            default:
                str.getClass();
                List listR0 = rp8.r0(str, new char[]{'\t'});
                if (listR0.size() >= 3 && (lQ = zp8.Q((String) listR0.get(1))) != null) {
                    long jLongValue = lQ.longValue();
                    try {
                        tg7Var = r26.valueOf((String) listR0.get(2));
                    } catch (Throwable th) {
                        tg7Var = new tg7(th);
                    }
                    if (tg7Var instanceof tg7) {
                        tg7Var = r26.i0;
                    }
                    r26 r26Var = (r26) tg7Var;
                    Object obj2 = listR0.get(0);
                    String str2 = (String) i81.M0(3, listR0);
                    if (str2 != null) {
                        List listR02 = rp8.r0(str2, new char[]{'|'});
                        arrayList = new ArrayList();
                        for (Object obj3 : listR02) {
                            if (!rp8.e0((String) obj3)) {
                                arrayList.add(obj3);
                            }
                        }
                    }
                    if (arrayList != null) {
                        list = arrayList;
                    }
                    map.put(obj2, new o87(jLongValue, r26Var, list));
                    break;
                }
                break;
        }
        return dj9Var;
    }
}
