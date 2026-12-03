package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vw4 implements Collection, o44 {
    public static final vw4 Z = new vw4(ge2.X);
    public final List X;
    public final int Y;

    public vw4(List list) {
        this.X = list;
        this.Y = list.size();
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof uw4)) {
            return false;
        }
        return this.X.contains((uw4) obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.X.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vw4) {
            return this.X.equals(((vw4) obj).X);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return this.X.hashCode();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.X.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.X.iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.Y;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return l6a.C(this);
    }

    public final String toString() {
        return "LocaleList(localeList=" + this.X + ")";
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return l6a.D(this, objArr);
    }
}
