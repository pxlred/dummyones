package defpackage;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z78 extends AbstractMap {
    public static final /* synthetic */ int j0 = 0;
    public List X;
    public Map Y;
    public boolean Z;
    public volatile jt h0;
    public Map i0;

    public static z78 f() {
        z78 z78Var = new z78();
        z78Var.X = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        z78Var.Y = map;
        z78Var.i0 = map;
        return z78Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(Comparable comparable) {
        int i;
        int i2;
        int size = this.X.size();
        int i3 = size - 1;
        if (i3 < 0) {
            i = 0;
            while (i <= i3) {
                int i4 = (i + i3) / 2;
                int iCompareTo = comparable.compareTo(((a88) this.X.get(i4)).X);
                if (iCompareTo < 0) {
                    i3 = i4 - 1;
                } else {
                    if (iCompareTo <= 0) {
                        return i4;
                    }
                    i = i4 + 1;
                }
            }
            i2 = i + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((a88) this.X.get(i3)).X);
            if (iCompareTo2 > 0) {
                i2 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i3;
                }
                i = 0;
                while (i <= i3) {
                }
                i2 = i + 1;
            }
        }
        return -i2;
    }

    public final void b() {
        if (this.Z) {
            throw new UnsupportedOperationException();
        }
    }

    public final Map.Entry c(int i) {
        return (Map.Entry) this.X.get(i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.X.isEmpty()) {
            this.X.clear();
        }
        if (this.Y.isEmpty()) {
            return;
        }
        this.Y.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.Y.containsKey(comparable);
    }

    public final Set d() {
        return this.Y.isEmpty() ? Collections.EMPTY_SET : this.Y.entrySet();
    }

    public final SortedMap e() {
        b();
        if (this.Y.isEmpty() && !(this.Y instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.Y = treeMap;
            this.i0 = treeMap.descendingMap();
        }
        return (SortedMap) this.Y;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.h0 == null) {
            this.h0 = new jt(this, (byte) 1);
        }
        return this.h0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z78)) {
            return super.equals(obj);
        }
        z78 z78Var = (z78) obj;
        int size = size();
        if (size == z78Var.size()) {
            int size2 = this.X.size();
            if (size2 != z78Var.X.size()) {
                return ((AbstractSet) entrySet()).equals(z78Var.entrySet());
            }
            for (int i = 0; i < size2; i++) {
                if (c(i).equals(z78Var.c(i))) {
                }
            }
            if (size2 != size) {
                return this.Y.equals(z78Var.Y);
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int iA = a(comparable);
        if (iA >= 0) {
            return ((a88) this.X.get(iA)).setValue(obj);
        }
        b();
        if (this.X.isEmpty() && !(this.X instanceof ArrayList)) {
            this.X = new ArrayList(16);
        }
        int i = -(iA + 1);
        if (i >= 16) {
            return e().put(comparable, obj);
        }
        if (this.X.size() == 16) {
            a88 a88Var = (a88) this.X.remove(15);
            e().put(a88Var.X, a88Var.Y);
        }
        this.X.add(i, new a88(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? ((a88) this.X.get(iA)).Y : this.Y.get(comparable);
    }

    public final Object h(int i) {
        b();
        Object obj = ((a88) this.X.remove(i)).Y;
        if (!this.Y.isEmpty()) {
            Iterator it = e().entrySet().iterator();
            List list = this.X;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new a88(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.X.size();
        int iHashCode = 0;
        for (int i = 0; i < size; i++) {
            iHashCode += ((a88) this.X.get(i)).hashCode();
        }
        return this.Y.size() > 0 ? this.Y.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return h(iA);
        }
        if (this.Y.isEmpty()) {
            return null;
        }
        return this.Y.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.Y.size() + this.X.size();
    }
}
