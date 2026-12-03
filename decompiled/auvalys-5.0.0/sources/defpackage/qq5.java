package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qq5 {
    public final LinkedHashMap a;
    public final n85 b;

    public qq5(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new n85(z);
    }

    public final Map a() {
        g76 g76Var;
        Set<Map.Entry> setEntrySet = this.a.entrySet();
        int iG0 = r65.g0(j81.r0(setEntrySet, 10));
        if (iG0 < 16) {
            iG0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                g76Var = new g76(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                g76Var = new g76(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(g76Var.X, g76Var.Y);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        mapUnmodifiableMap.getClass();
        return mapUnmodifiableMap;
    }

    public final void b() {
        if (((AtomicBoolean) this.b.Y).get()) {
            qi0.p("Do mutate preferences once returned to DataStore.");
        }
    }

    public final Object c(gu6 gu6Var) {
        gu6Var.getClass();
        Object obj = this.a.get(gu6Var);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public final void d(gu6 gu6Var, Object obj) {
        b();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            b();
            linkedHashMap.remove(gu6Var);
        } else if (obj instanceof Set) {
            Set setUnmodifiableSet = Collections.unmodifiableSet(i81.x1((Set) obj));
            setUnmodifiableSet.getClass();
            linkedHashMap.put(gu6Var, setUnmodifiableSet);
        } else if (!(obj instanceof byte[])) {
            linkedHashMap.put(gu6Var, obj);
        } else {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(gu6Var, Arrays.copyOf(bArr, bArr.length));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (obj instanceof qq5) {
            LinkedHashMap linkedHashMap = ((qq5) obj).a;
            LinkedHashMap linkedHashMap2 = this.a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    if (!linkedHashMap.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                boolean zO0 = value instanceof byte[] ? (obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2) : tt3.o0(value, obj2);
                                if (!zO0) {
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Iterator it = this.a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        return i81.Q0(this.a.entrySet(), ",\n", "{\n", "\n}", new lj5((byte) 9), 24);
    }

    public /* synthetic */ qq5(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
