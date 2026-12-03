package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ot extends z48 implements Map {
    public jt h0;
    public lt i0;
    public nt j0;

    @Override // java.util.Map
    public final Set entrySet() {
        jt jtVar = this.h0;
        if (jtVar != null) {
            return jtVar;
        }
        jt jtVar2 = new jt(this, (byte) 0);
        this.h0 = jtVar2;
        return jtVar2;
    }

    public final boolean i(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean j(Collection collection) {
        int i = this.Z;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.Z;
    }

    @Override // java.util.Map
    public final Set keySet() {
        lt ltVar = this.i0;
        if (ltVar != null) {
            return ltVar;
        }
        lt ltVar2 = new lt(this);
        this.i0 = ltVar2;
        return ltVar2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.Z;
        int i = this.Z;
        int[] iArr = this.X;
        if (iArr.length < size) {
            this.X = Arrays.copyOf(iArr, size);
            this.Y = Arrays.copyOf(this.Y, size * 2);
        }
        if (this.Z != i) {
            qi0.i();
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        nt ntVar = this.j0;
        if (ntVar != null) {
            return ntVar;
        }
        nt ntVar2 = new nt(this);
        this.j0 = ntVar2;
        return ntVar2;
    }
}
