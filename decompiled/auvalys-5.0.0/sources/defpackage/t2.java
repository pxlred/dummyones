package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class t2 {
    public transient Collection X;
    public transient Set Y;
    public transient Collection Z;
    public transient Map h0;

    public Map a() {
        Map map = this.h0;
        if (map != null) {
            return map;
        }
        Map mapE = e();
        this.h0 = mapE;
        return mapE;
    }

    public void b() {
        throw new UnsupportedOperationException();
    }

    public final boolean c(Object obj, Object obj2) {
        Collection collection = (Collection) a().get(obj);
        return collection != null && collection.contains(obj2);
    }

    public boolean d(Object obj) {
        Iterator it = a().values().iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    public Map e() {
        throw new AssertionError("should never be called");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t2) {
            return a().equals(((t2) obj).a());
        }
        return false;
    }

    public Collection f() {
        return this instanceof e93 ? new s2(this, (byte) 0) : new r2(this, (byte) 0);
    }

    public Set g() {
        throw new AssertionError("unreachable");
    }

    public Collection h() {
        Collection collection = this.X;
        if (collection != null) {
            return collection;
        }
        Collection collectionF = f();
        this.X = collectionF;
        return collectionF;
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public abstract Iterator i();

    public abstract Collection j(Object obj);

    public Set k() {
        Set set = this.Y;
        if (set != null) {
            return set;
        }
        Set setG = g();
        this.Y = setG;
        return setG;
    }

    public boolean l(Object obj, Object obj2) {
        Collection collection = (Collection) a().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public abstract int m();

    public final String toString() {
        return a().toString();
    }
}
