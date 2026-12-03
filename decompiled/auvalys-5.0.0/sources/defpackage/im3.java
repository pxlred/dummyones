package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class im3 implements Map, Serializable {
    public transient qm3 X;
    public transient qm3 Y;
    public transient zl3 Z;

    public static im3 a(Map map) {
        if ((map instanceof im3) && !(map instanceof SortedMap)) {
            im3 im3Var = (im3) map;
            if (!im3Var.f()) {
                return im3Var;
            }
        }
        Set setEntrySet = map.entrySet();
        yy2 yy2Var = new yy2(setEntrySet instanceof Collection ? setEntrySet.size() : 4);
        yy2Var.w(setEntrySet);
        return yy2Var.f(true);
    }

    public abstract qm3 b();

    public abstract qm3 c();

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public zl3 d() {
        throw new AssertionError("should never be called");
    }

    @Override // java.util.Map
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public qm3 entrySet() {
        qm3 qm3Var = this.X;
        if (qm3Var != null) {
            return qm3Var;
        }
        qm3 qm3VarB = b();
        this.X = qm3VarB;
        return qm3VarB;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return e32.k(obj, this);
    }

    public boolean f() {
        return false;
    }

    @Override // java.util.Map
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public qm3 keySet() {
        qm3 qm3Var = this.Y;
        if (qm3Var != null) {
            return qm3Var;
        }
        qm3 qm3VarC = c();
        this.Y = qm3VarC;
        return qm3VarC;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public zl3 values() {
        zl3 zl3Var = this.Z;
        if (zl3Var != null) {
            return zl3Var;
        }
        zl3 zl3VarD = d();
        this.Z = zl3VarD;
        return zl3VarD;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return w02.h0(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        dt1.J(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(size * 8, 1073741824L));
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }
}
