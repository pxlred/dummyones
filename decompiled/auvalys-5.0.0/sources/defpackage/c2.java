package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class c2 implements Iterator {
    public final /* synthetic */ byte X = 0;
    public final Iterator Y;
    public Object Z;
    public final /* synthetic */ Object h0;

    public c2(k2 k2Var) {
        this.h0 = k2Var;
        Collection collection = k2Var.Y;
        this.Z = collection;
        this.Y = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public void a() {
        k2 k2Var = (k2) this.h0;
        k2Var.b();
        if (k2Var.Y == ((Collection) this.Z)) {
            return;
        }
        qi0.i();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.X) {
            case 0:
                break;
            case 1:
                break;
            default:
                a();
                break;
        }
        return this.Y.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.X;
        Iterator it = this.Y;
        switch (b) {
            case 0:
                Map.Entry entry = (Map.Entry) it.next();
                this.Z = (Collection) entry.getValue();
                return ((d2) this.h0).a(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) it.next();
                this.Z = entry2;
                return entry2.getKey();
            default:
                a();
                return it.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        byte b = this.X;
        Object obj = this.h0;
        Iterator it = this.Y;
        switch (b) {
            case 0:
                w02.K("no calls to next() since the last call to remove()", ((Collection) this.Z) != null);
                it.remove();
                ((d2) obj).h0.j0 -= ((Collection) this.Z).size();
                ((Collection) this.Z).clear();
                this.Z = null;
                break;
            case 1:
                w02.K("no calls to next() since the last call to remove()", ((Map.Entry) this.Z) != null);
                Collection collection = (Collection) ((Map.Entry) this.Z).getValue();
                it.remove();
                ((e2) obj).Z.j0 -= collection.size();
                collection.clear();
                this.Z = null;
                break;
            default:
                it.remove();
                k2 k2Var = (k2) obj;
                k2Var.i0.j0--;
                k2Var.c();
                break;
        }
    }

    public c2(k2 k2Var, ListIterator listIterator) {
        this.h0 = k2Var;
        this.Z = k2Var.Y;
        this.Y = listIterator;
    }

    public c2(e2 e2Var, Iterator it) {
        this.Y = it;
        this.h0 = e2Var;
    }

    public c2(d2 d2Var) {
        this.h0 = d2Var;
        this.Y = d2Var.Z.entrySet().iterator();
    }
}
