package defpackage;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nt implements Collection {
    public final /* synthetic */ ot X;

    public nt(ot otVar) {
        this.X = otVar;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.X.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.X.a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.X.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new kt(this.X, (byte) 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        ot otVar = this.X;
        int iA = otVar.a(obj);
        if (iA < 0) {
            return false;
        }
        otVar.f(iA);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        ot otVar = this.X;
        int i = otVar.Z;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (collection.contains(otVar.h(i2))) {
                otVar.f(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        ot otVar = this.X;
        int i = otVar.Z;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (!collection.contains(otVar.h(i2))) {
                otVar.f(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.X.Z;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        ot otVar = this.X;
        int i = otVar.Z;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = otVar.h(i2);
        }
        if (objArr.length > i) {
            objArr[i] = null;
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        ot otVar = this.X;
        int i = otVar.Z;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = otVar.h(i2);
        }
        return objArr;
    }
}
