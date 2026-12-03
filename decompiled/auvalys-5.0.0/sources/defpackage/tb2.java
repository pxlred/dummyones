package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class tb2 {
    public static final LinkedHashMap a;
    public static final LinkedHashMap b;

    static {
        sb2 sb2Var;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        a = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        b = linkedHashMap2;
        sb2 sb2Var2 = sb2.d;
        linkedHashMap.put(1L, sb2Var2);
        linkedHashMap2.put(sb2Var2, r55.Y(1L));
        linkedHashMap.put(2L, sb2.e);
        linkedHashMap2.put(linkedHashMap.get(2L), r55.Y(2L));
        sb2 sb2Var3 = sb2.f;
        linkedHashMap.put(4L, sb2Var3);
        linkedHashMap2.put(sb2Var3, r55.Y(4L));
        sb2 sb2Var4 = sb2.g;
        linkedHashMap.put(8L, sb2Var4);
        linkedHashMap2.put(sb2Var4, r55.Y(8L));
        List listZ = r55.Z(64L, 128L, 16L, 32L);
        Iterator it = listZ.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            sb2Var = sb2.h;
            if (!zHasNext) {
                break;
            }
            a.put(Long.valueOf(((Number) it.next()).longValue()), sb2Var);
        }
        b.put(sb2Var, listZ);
        List listZ2 = r55.Z(1024L, 2048L, 256L, 512L);
        Iterator it2 = listZ2.iterator();
        while (true) {
            boolean zHasNext2 = it2.hasNext();
            sb2 sb2Var5 = sb2.i;
            if (!zHasNext2) {
                b.put(sb2Var5, listZ2);
                return;
            } else {
                a.put(Long.valueOf(((Number) it2.next()).longValue()), sb2Var5);
            }
        }
    }

    public static Long a(sb2 sb2Var, DynamicRangeProfiles dynamicRangeProfiles) {
        sb2Var.getClass();
        dynamicRangeProfiles.getClass();
        List list = (List) b.get(sb2Var);
        if (list == null) {
            return null;
        }
        Set supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
        supportedProfiles.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            if (supportedProfiles.contains(Long.valueOf(jLongValue))) {
                return Long.valueOf(jLongValue);
            }
        }
        return null;
    }
}
