package defpackage;

import java.util.LinkedHashMap;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class or7 {
    public static final or7 a = new or7();
    public static final LinkedHashMap b = new LinkedHashMap();
    public static final LinkedHashMap c = new LinkedHashMap();

    public final synchronized void a(String str, hh7 hh7Var) {
        try {
            LinkedHashMap linkedHashMap = hh7Var instanceof dh7 ? b : c;
            linkedHashMap.remove(str);
            linkedHashMap.put(str, new nr7(hh7Var, System.currentTimeMillis()));
            int i = hh7Var instanceof dh7 ? 8 : 12;
            while (linkedHashMap.size() > i) {
                Set setKeySet = linkedHashMap.keySet();
                setKeySet.getClass();
                linkedHashMap.remove(i81.I0(setKeySet));
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
