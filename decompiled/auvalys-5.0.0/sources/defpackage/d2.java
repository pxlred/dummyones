package defpackage;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class d2 extends AbstractMap {
    public transient b2 X;
    public transient r2 Y;
    public final transient Map Z;
    public final /* synthetic */ o2 h0;

    public d2(o2 o2Var, Map map) {
        this.h0 = o2Var;
        this.Z = map;
    }

    public final am3 a(Map.Entry entry) {
        Object key = entry.getKey();
        return new am3(key, this.h0.p(key, (Collection) entry.getValue()));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        o2 o2Var = this.h0;
        if (this.Z == o2Var.i0) {
            o2Var.b();
            return;
        }
        c2 c2Var = new c2(this);
        while (c2Var.hasNext()) {
            c2Var.next();
            c2Var.remove();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.Z;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        b2 b2Var = this.X;
        if (b2Var != null) {
            return b2Var;
        }
        b2 b2Var2 = new b2(this, (byte) 0);
        this.X = b2Var2;
        return b2Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.Z.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Map map = this.Z;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        return this.h0.p(obj, collection);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.Z.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        return this.h0.k();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Collection collection = (Collection) this.Z.remove(obj);
        if (collection == null) {
            return null;
        }
        o2 o2Var = this.h0;
        Collection collectionN = o2Var.n();
        collectionN.addAll(collection);
        o2Var.j0 -= collection.size();
        collection.clear();
        return collectionN;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.Z.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.Z.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        r2 r2Var = this.Y;
        if (r2Var != null) {
            return r2Var;
        }
        r2 r2Var2 = new r2(this);
        this.Y = r2Var2;
        return r2Var2;
    }
}
