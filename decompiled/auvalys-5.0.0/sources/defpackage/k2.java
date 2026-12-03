package defpackage;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class k2 extends AbstractCollection {
    public final Object X;
    public Collection Y;
    public final k2 Z;
    public final Collection h0;
    public final /* synthetic */ o2 i0;

    public k2(o2 o2Var, Object obj, Collection collection, k2 k2Var) {
        this.i0 = o2Var;
        this.X = obj;
        this.Y = collection;
        this.Z = k2Var;
        this.h0 = k2Var == null ? null : k2Var.Y;
    }

    public final void a() {
        k2 k2Var = this.Z;
        if (k2Var != null) {
            k2Var.a();
        } else {
            this.i0.i0.put(this.X, this.Y);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        b();
        boolean zIsEmpty = this.Y.isEmpty();
        boolean zAdd = this.Y.add(obj);
        if (zAdd) {
            this.i0.j0++;
            if (zIsEmpty) {
                a();
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.Y.addAll(collection);
        if (zAddAll) {
            this.i0.j0 += this.Y.size() - size;
            if (size == 0) {
                a();
            }
        }
        return zAddAll;
    }

    public final void b() {
        Collection collection;
        k2 k2Var = this.Z;
        if (k2Var != null) {
            k2Var.b();
            if (k2Var.Y == this.h0) {
                return;
            }
            qi0.i();
            return;
        }
        if (!this.Y.isEmpty() || (collection = (Collection) this.i0.i0.get(this.X)) == null) {
            return;
        }
        this.Y = collection;
    }

    public final void c() {
        k2 k2Var = this.Z;
        if (k2Var != null) {
            k2Var.c();
        } else if (this.Y.isEmpty()) {
            this.i0.i0.remove(this.X);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.Y.clear();
        this.i0.j0 -= size;
        c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        b();
        return this.Y.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        b();
        return this.Y.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        b();
        return this.Y.equals(obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        b();
        return this.Y.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        b();
        return new c2(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        b();
        boolean zRemove = this.Y.remove(obj);
        if (zRemove) {
            o2 o2Var = this.i0;
            o2Var.j0--;
            c();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.Y.removeAll(collection);
        if (zRemoveAll) {
            this.i0.j0 += this.Y.size() - size;
            c();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.Y.retainAll(collection);
        if (zRetainAll) {
            this.i0.j0 += this.Y.size() - size;
            c();
        }
        return zRetainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        b();
        return this.Y.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        b();
        return this.Y.toString();
    }
}
