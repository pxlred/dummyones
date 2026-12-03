package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class bo1 {
    public static final e86 a = n62.N(null);
    public static final e86 b = n62.N(null);

    public static void a(long j) {
        ArrayList arrayList;
        e86 e86Var = a;
        List list = (List) e86Var.getValue();
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (((vo1) obj).a != j) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        e86Var.setValue(arrayList);
    }
}
