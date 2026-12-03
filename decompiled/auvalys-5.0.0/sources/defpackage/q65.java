package defpackage;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class q65 extends r65 {
    public static Object h0(Object obj, Map map) {
        map.getClass();
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static Map i0(g76... g76VarArr) {
        if (g76VarArr.length <= 0) {
            return he2.X;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(r65.g0(g76VarArr.length));
        k0(linkedHashMap, g76VarArr);
        return linkedHashMap;
    }

    public static LinkedHashMap j0(Map map, Map map2) {
        map.getClass();
        map2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static final void k0(AbstractMap abstractMap, g76[] g76VarArr) {
        for (g76 g76Var : g76VarArr) {
            abstractMap.put(g76Var.X, g76Var.Y);
        }
    }

    public static List l0(LinkedHashMap linkedHashMap) {
        linkedHashMap.getClass();
        if (linkedHashMap.size() != 0) {
            Iterator it = linkedHashMap.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!it.hasNext()) {
                    return r55.Y(new g76(entry.getKey(), entry.getValue()));
                }
                ArrayList arrayList = new ArrayList(linkedHashMap.size());
                arrayList.add(new g76(entry.getKey(), entry.getValue()));
                do {
                    Map.Entry entry2 = (Map.Entry) it.next();
                    arrayList.add(new g76(entry2.getKey(), entry2.getValue()));
                } while (it.hasNext());
                return arrayList;
            }
        }
        return ge2.X;
    }

    public static Map m0(List list) {
        list.getClass();
        int size = list.size();
        if (size == 0) {
            return he2.X;
        }
        if (size == 1) {
            g76 g76Var = (g76) list.get(0);
            g76Var.getClass();
            Map mapSingletonMap = Collections.singletonMap(g76Var.X, g76Var.Y);
            mapSingletonMap.getClass();
            return mapSingletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(r65.g0(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g76 g76Var2 = (g76) it.next();
            linkedHashMap.put(g76Var2.X, g76Var2.Y);
        }
        return linkedHashMap;
    }

    public static Map n0(Map map) {
        map.getClass();
        int size = map.size();
        if (size == 0) {
            return he2.X;
        }
        if (size != 1) {
            return new LinkedHashMap(map);
        }
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public static LinkedHashMap o0(Map map) {
        map.getClass();
        return new LinkedHashMap(map);
    }
}
