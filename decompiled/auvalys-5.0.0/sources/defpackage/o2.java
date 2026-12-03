package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class o2 extends t2 implements Serializable {
    public final transient Map i0;
    public transient int j0;

    public o2(Map map) {
        w02.A(map.isEmpty());
        this.i0 = map;
    }

    @Override // defpackage.t2
    public final void b() {
        Map map = this.i0;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.j0 = 0;
    }

    @Override // defpackage.t2
    public Map e() {
        return new d2(this, this.i0);
    }

    @Override // defpackage.t2
    public Set g() {
        return new e2(this, this.i0);
    }

    @Override // defpackage.t2
    public Collection h() {
        return super.h();
    }

    @Override // defpackage.t2
    public final Iterator i() {
        return new a2(this, (byte) 1);
    }

    @Override // defpackage.t2
    public Collection j(Object obj) {
        Collection collectionN = (Collection) this.i0.get(obj);
        if (collectionN == null) {
            collectionN = n();
        }
        return p(obj, collectionN);
    }

    @Override // defpackage.t2
    public final int m() {
        return this.j0;
    }

    public abstract Collection n();

    public boolean o(Object obj, Object obj2) {
        Map map = this.i0;
        Collection collection = (Collection) map.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.j0++;
            return true;
        }
        Collection collectionN = n();
        if (!collectionN.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.j0++;
        map.put(obj, collectionN);
        return true;
    }

    public Collection p(Object obj, Collection collection) {
        List list = (List) collection;
        return list instanceof RandomAccess ? new h2(this, obj, list, null) : new m2(this, obj, list, null);
    }
}
