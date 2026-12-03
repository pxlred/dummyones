package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class iw1 extends w02 implements Map {
    public final Map k0;

    public iw1(Map map) {
        super((byte) 5);
        this.k0 = map;
    }

    @Override // defpackage.w02
    public final Object O() {
        return this.k0;
    }

    @Override // java.util.Map
    public final void clear() {
        this.k0.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return obj != null && this.k0.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        n65 n65Var = new n65(entrySet().iterator());
        if (obj == null) {
            while (n65Var.hasNext()) {
                if (n65Var.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (n65Var.hasNext()) {
            if (obj.equals(n65Var.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return w02.S(this.k0.entrySet(), new hw1((byte) 0));
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return obj != null && e32.k(obj, this);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        return (List) this.k0.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return w02.h0(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        Map map = this.k0;
        return map.isEmpty() || (map.size() == 1 && map.containsKey(null));
    }

    @Override // java.util.Map
    public final Set keySet() {
        return w02.S(this.k0.keySet(), new hw1((byte) 1));
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        return this.k0.put(obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        this.k0.putAll(map);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return this.k0.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        Map map = this.k0;
        return map.size() - (map.containsKey(null) ? 1 : 0);
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.k0.values();
    }
}
