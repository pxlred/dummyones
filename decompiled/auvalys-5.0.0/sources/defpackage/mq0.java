package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mq0 implements et3 {
    public final Object a = new Object();
    public final LinkedHashMap b = new LinkedHashMap();
    public final HashSet c = new HashSet();
    public tk4 d;
    public qj0 e;
    public go0 f;

    @Override // defpackage.et3
    public final void a(List list) {
        HashSet hashSet;
        HashMap map = new HashMap();
        synchronized (this.a) {
            hashSet = new HashSet(list);
            hashSet.removeAll(this.b.keySet());
        }
        try {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                map.put(str, this.f.e(str));
            }
            synchronized (this.a) {
                try {
                    HashSet hashSet2 = new HashSet(this.b.keySet());
                    hashSet2.removeAll(list);
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = hashSet2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add((ep0) this.b.get((String) it2.next()));
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    ArrayList arrayList2 = (ArrayList) list;
                    int size = arrayList2.size();
                    int i = 0;
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        String str2 = (String) obj;
                        if (this.b.containsKey(str2)) {
                            linkedHashMap.put(str2, (ep0) this.b.get(str2));
                        } else {
                            linkedHashMap.put(str2, (ep0) map.get(str2));
                        }
                    }
                    this.b.clear();
                    this.b.putAll(linkedHashMap);
                    int size2 = arrayList.size();
                    while (i < size2) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        ep0 ep0Var = (ep0) obj2;
                        if (ep0Var != null) {
                            ep0Var.o();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (nr0 e) {
            throw new or0("Failed to create CameraInternal", e);
        }
    }

    public final ep0 b(String str) {
        ep0 ep0Var;
        synchronized (this.a) {
            try {
                ep0Var = (ep0) this.b.get(str);
                if (ep0Var == null) {
                    throw new IllegalArgumentException("Invalid camera: " + str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ep0Var;
    }

    public final LinkedHashSet c() {
        LinkedHashSet linkedHashSet;
        synchronized (this.a) {
            linkedHashSet = new LinkedHashSet(this.b.values());
        }
        return linkedHashSet;
    }

    public final void d(go0 go0Var) {
        this.f = go0Var;
        synchronized (this.a) {
            try {
                for (String str : go0Var.d()) {
                    o32.z("CameraRepository", "Added camera: " + str);
                    ep0 ep0Var = (ep0) this.b.put(str, go0Var.e(str));
                    if (ep0Var != null) {
                        ep0Var.a();
                    }
                }
            } catch (nr0 e) {
                throw new zp3(e);
            }
        }
    }
}
