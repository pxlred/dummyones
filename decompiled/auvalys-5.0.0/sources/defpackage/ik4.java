package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ik4 extends u2 implements RandomAccess, Serializable {
    public Object[] X;
    public final int Y;
    public int Z;
    public final ik4 h0;
    public final jk4 i0;

    public ik4(Object[] objArr, int i, int i2, ik4 ik4Var, jk4 jk4Var) {
        objArr.getClass();
        this.X = objArr;
        this.Y = i;
        this.Z = i2;
        this.h0 = ik4Var;
        this.i0 = jk4Var;
        ((AbstractList) this).modCount = ((AbstractList) jk4Var).modCount;
    }

    @Override // defpackage.u2
    public final int a() {
        g();
        return this.Z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        h();
        g();
        int i2 = this.Z;
        if (i < 0 || i > i2) {
            ju1.m(u06.j(i, i2, "index: ", ", size: "));
        } else {
            f(this.Y + i, obj);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        h();
        g();
        int i2 = this.Z;
        if (i < 0 || i > i2) {
            ju1.m(u06.j(i, i2, "index: ", ", size: "));
            return false;
        }
        int size = collection.size();
        e(this.Y + i, collection, size);
        return size > 0;
    }

    @Override // defpackage.u2
    public final Object b(int i) {
        h();
        g();
        int i2 = this.Z;
        if (i >= 0 && i < i2) {
            return i(this.Y + i);
        }
        ju1.m(u06.j(i, i2, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        g();
        j(this.Y, this.Z);
    }

    public final void e(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        jk4 jk4Var = this.i0;
        ik4 ik4Var = this.h0;
        if (ik4Var != null) {
            ik4Var.e(i, collection, i2);
        } else {
            jk4 jk4Var2 = jk4.h0;
            jk4Var.e(i, collection, i2);
        }
        this.X = jk4Var.X;
        this.Z += i2;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        g();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.X;
            int i = this.Z;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (tt3.o0(objArr[this.Y + i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(int i, Object obj) {
        ((AbstractList) this).modCount++;
        jk4 jk4Var = this.i0;
        ik4 ik4Var = this.h0;
        if (ik4Var != null) {
            ik4Var.f(i, obj);
        } else {
            jk4 jk4Var2 = jk4.h0;
            jk4Var.f(i, obj);
        }
        this.X = jk4Var.X;
        this.Z++;
    }

    public final void g() {
        if (((AbstractList) this.i0).modCount == ((AbstractList) this).modCount) {
            return;
        }
        qi0.i();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        g();
        int i2 = this.Z;
        if (i >= 0 && i < i2) {
            return this.X[this.Y + i];
        }
        ju1.m(u06.j(i, i2, "index: ", ", size: "));
        return null;
    }

    public final void h() {
        if (this.i0.Z) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        g();
        Object[] objArr = this.X;
        int i = this.Z;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[this.Y + i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final Object i(int i) {
        Object objI;
        ((AbstractList) this).modCount++;
        ik4 ik4Var = this.h0;
        if (ik4Var != null) {
            objI = ik4Var.i(i);
        } else {
            jk4 jk4Var = jk4.h0;
            objI = this.i0.i(i);
        }
        this.Z--;
        return objI;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        g();
        for (int i = 0; i < this.Z; i++) {
            if (tt3.o0(this.X[this.Y + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        g();
        return this.Z == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        ik4 ik4Var = this.h0;
        if (ik4Var != null) {
            ik4Var.j(i, i2);
        } else {
            jk4 jk4Var = jk4.h0;
            this.i0.j(i, i2);
        }
        this.Z -= i2;
    }

    public final int k(int i, int i2, Collection collection, boolean z) {
        int iK;
        ik4 ik4Var = this.h0;
        if (ik4Var != null) {
            iK = ik4Var.k(i, i2, collection, z);
        } else {
            jk4 jk4Var = jk4.h0;
            iK = this.i0.k(i, i2, collection, z);
        }
        if (iK > 0) {
            ((AbstractList) this).modCount++;
        }
        this.Z -= iK;
        return iK;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        g();
        for (int i = this.Z - 1; i >= 0; i--) {
            if (tt3.o0(this.X[this.Y + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        g();
        int i2 = this.Z;
        if (i >= 0 && i <= i2) {
            return new pb3(this, i);
        }
        ju1.m(u06.j(i, i2, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        h();
        g();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            b(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        h();
        g();
        return k(this.Y, this.Z, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        h();
        g();
        return k(this.Y, this.Z, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        g();
        int i2 = this.Z;
        if (i < 0 || i >= i2) {
            ju1.m(u06.j(i, i2, "index: ", ", size: "));
            return null;
        }
        Object[] objArr = this.X;
        int i3 = this.Y;
        Object obj2 = objArr[i3 + i];
        objArr[i3 + i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        l6a.p(i, i2, this.Z);
        return new ik4(this.X, this.Y + i, i2 - i, this, this.i0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        g();
        int length = objArr.length;
        int i = this.Z;
        Object[] objArr2 = this.X;
        int i2 = this.Y;
        if (length < i) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, i2, i + i2, objArr.getClass());
            objArrCopyOfRange.getClass();
            return objArrCopyOfRange;
        }
        rt.y0(0, i2, i + i2, objArr2, objArr);
        int i3 = this.Z;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        g();
        return s22.r0(this.X, this.Y, this.Z, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        h();
        g();
        f(this.Y + this.Z, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        g();
        Object[] objArr = this.X;
        int i = this.Z;
        int i2 = this.Y;
        return rt.D0(objArr, i2, i + i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        h();
        g();
        int size = collection.size();
        e(this.Y + this.Z, collection, size);
        return size > 0;
    }
}
