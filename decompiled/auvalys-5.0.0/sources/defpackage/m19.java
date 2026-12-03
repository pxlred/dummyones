package defpackage;

import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class m19 {
    public static final ZoneId a;

    static {
        ZoneId zoneIdOf = ZoneId.of("Asia/Jakarta");
        zoneIdOf.getClass();
        a = zoneIdOf;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        if ((r1 != null ? r1.intValue() : 0) >= 3) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean a(ArrayList arrayList, HashSet hashSet, HashMap map, j19 j19Var, qz8 qz8Var, List list) {
        String str = j19Var.a;
        if (arrayList.size() < 50 && !hashSet.contains(str)) {
            String str2 = (String) i81.L0(list);
            if (str2 != null) {
                Integer num = (Integer) map.get(str2);
            }
            hashSet.add(str);
            if (str2 != null) {
                Integer num2 = (Integer) map.get(str2);
                map.put(str2, Integer.valueOf((num2 != null ? num2.intValue() : 0) + 1));
            }
            arrayList.add(new g76(j19Var, qz8Var));
            return true;
        }
        return false;
    }
}
