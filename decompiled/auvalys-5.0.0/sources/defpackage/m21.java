package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m21 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public m21(HashMap map) {
        this.b = map;
        for (Map.Entry entry : map.entrySet()) {
            nh4 nh4Var = (nh4) entry.getValue();
            List arrayList = (List) this.a.get(nh4Var);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.a.put(nh4Var, arrayList);
            }
            arrayList.add((n21) entry.getKey());
        }
    }

    public static void a(List list, bi4 bi4Var, nh4 nh4Var, ai4 ai4Var) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                n21 n21Var = (n21) list.get(size);
                Method method = n21Var.b;
                try {
                    int i = n21Var.a;
                    if (i == 0) {
                        method.invoke(ai4Var, null);
                    } else if (i == 1) {
                        method.invoke(ai4Var, bi4Var);
                    } else if (i == 2) {
                        method.invoke(ai4Var, bi4Var, nh4Var);
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e2) {
                    df5.p("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
