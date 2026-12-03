package defpackage;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class et extends u2 {
    public static final Object[] h0 = new Object[0];
    public int X;
    public Object[] Y;
    public int Z;

    public et(int i) {
        Object[] objArr;
        if (i == 0) {
            objArr = h0;
        } else {
            if (i <= 0) {
                qi0.n(u06.k(i, "Illegal Capacity: "));
                throw null;
            }
            objArr = new Object[i];
        }
        this.Y = objArr;
    }

    @Override // defpackage.u2
    public final int a() {
        return this.Z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int length;
        int i2 = this.Z;
        if (i < 0 || i > i2) {
            ju1.m(u06.j(i, i2, "index: ", ", size: "));
            return;
        }
        if (i == i2) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        l();
        e(this.Z + 1);
        int iK = k(this.X + i);
        int i3 = this.Z;
        if (i < ((i3 + 1) >> 1)) {
            if (iK == 0) {
                Object[] objArr = this.Y;
                objArr.getClass();
                length = objArr.length - 1;
            } else {
                length = iK - 1;
            }
            int length2 = this.X;
            if (length2 == 0) {
                Object[] objArr2 = this.Y;
                objArr2.getClass();
                length2 = objArr2.length;
            }
            int i4 = length2 - 1;
            int i5 = this.X;
            Object[] objArr3 = this.Y;
            if (length >= i5) {
                objArr3[i4] = objArr3[i5];
                rt.y0(i5, i5 + 1, length + 1, objArr3, objArr3);
            } else {
                rt.y0(i5 - 1, i5, objArr3.length, objArr3, objArr3);
                Object[] objArr4 = this.Y;
                objArr4[objArr4.length - 1] = objArr4[0];
                rt.y0(0, 1, length + 1, objArr4, objArr4);
            }
            this.Y[length] = obj;
            this.X = i4;
        } else {
            int iK2 = k(i3 + this.X);
            Object[] objArr5 = this.Y;
            if (iK < iK2) {
                rt.y0(iK + 1, iK, iK2, objArr5, objArr5);
            } else {
                rt.y0(1, 0, iK2, objArr5, objArr5);
                Object[] objArr6 = this.Y;
                objArr6[0] = objArr6[objArr6.length - 1];
                rt.y0(iK + 1, iK, objArr6.length - 1, objArr6, objArr6);
            }
            this.Y[iK] = obj;
        }
        this.Z++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        int i2 = this.Z;
        if (i < 0 || i > i2) {
            ju1.m(u06.j(i, i2, "index: ", ", size: "));
            return false;
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i == this.Z) {
            return addAll(collection);
        }
        l();
        e(collection.size() + this.Z);
        int iK = k(this.Z + this.X);
        int iK2 = k(this.X + i);
        int size = collection.size();
        if (i >= ((this.Z + 1) >> 1)) {
            int i3 = iK2 + size;
            Object[] objArr = this.Y;
            if (iK2 < iK) {
                int i4 = size + iK;
                if (i4 <= objArr.length) {
                    rt.y0(i3, iK2, iK, objArr, objArr);
                } else if (i3 >= objArr.length) {
                    rt.y0(i3 - objArr.length, iK2, iK, objArr, objArr);
                } else {
                    int length = iK - (i4 - objArr.length);
                    rt.y0(0, length, iK, objArr, objArr);
                    Object[] objArr2 = this.Y;
                    rt.y0(i3, iK2, length, objArr2, objArr2);
                }
            } else {
                rt.y0(size, 0, iK, objArr, objArr);
                Object[] objArr3 = this.Y;
                if (i3 >= objArr3.length) {
                    rt.y0(i3 - objArr3.length, iK2, objArr3.length, objArr3, objArr3);
                } else {
                    rt.y0(0, objArr3.length - size, objArr3.length, objArr3, objArr3);
                    Object[] objArr4 = this.Y;
                    rt.y0(i3, iK2, objArr4.length - size, objArr4, objArr4);
                }
            }
            c(iK2, collection);
            return true;
        }
        int i5 = this.X;
        int length2 = i5 - size;
        Object[] objArr5 = this.Y;
        if (iK2 < i5) {
            rt.y0(length2, i5, objArr5.length, objArr5, objArr5);
            Object[] objArr6 = this.Y;
            if (size >= iK2) {
                rt.y0(objArr6.length - size, 0, iK2, objArr6, objArr6);
            } else {
                rt.y0(objArr6.length - size, 0, size, objArr6, objArr6);
                Object[] objArr7 = this.Y;
                rt.y0(0, size, iK2, objArr7, objArr7);
            }
        } else if (length2 >= 0) {
            rt.y0(length2, i5, iK2, objArr5, objArr5);
        } else {
            length2 += objArr5.length;
            int i6 = iK2 - i5;
            int length3 = objArr5.length - length2;
            if (length3 >= i6) {
                rt.y0(length2, i5, iK2, objArr5, objArr5);
            } else {
                rt.y0(length2, i5, i5 + length3, objArr5, objArr5);
                Object[] objArr8 = this.Y;
                rt.y0(0, this.X + length3, iK2, objArr8, objArr8);
            }
        }
        this.X = length2;
        c(i(iK2 - size), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        l();
        e(this.Z + 1);
        int length = this.X;
        if (length == 0) {
            Object[] objArr = this.Y;
            objArr.getClass();
            length = objArr.length;
        }
        int i = length - 1;
        this.X = i;
        this.Y[i] = obj;
        this.Z++;
    }

    public final void addLast(Object obj) {
        l();
        e(a() + 1);
        this.Y[k(a() + this.X)] = obj;
        this.Z = a() + 1;
    }

    @Override // defpackage.u2
    public final Object b(int i) {
        int i2 = this.Z;
        if (i < 0 || i >= i2) {
            ju1.m(u06.j(i, i2, "index: ", ", size: "));
            return null;
        }
        if (i == a() - 1) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        l();
        int iK = k(this.X + i);
        Object[] objArr = this.Y;
        Object obj = objArr[iK];
        int i3 = this.Z >> 1;
        int i4 = this.X;
        if (i < i3) {
            if (iK >= i4) {
                rt.y0(i4 + 1, i4, iK, objArr, objArr);
            } else {
                rt.y0(1, 0, iK, objArr, objArr);
                Object[] objArr2 = this.Y;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i5 = this.X;
                rt.y0(i5 + 1, i5, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.Y;
            int i6 = this.X;
            objArr3[i6] = null;
            this.X = g(i6);
        } else {
            int iK2 = k((a() - 1) + i4);
            Object[] objArr4 = this.Y;
            if (iK <= iK2) {
                rt.y0(iK, iK + 1, iK2 + 1, objArr4, objArr4);
            } else {
                rt.y0(iK, iK + 1, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.Y;
                objArr5[objArr5.length - 1] = objArr5[0];
                rt.y0(0, 1, iK2 + 1, objArr5, objArr5);
            }
            this.Y[iK2] = null;
        }
        this.Z--;
        return obj;
    }

    public final void c(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.Y.length;
        while (i < length && it.hasNext()) {
            this.Y[i] = it.next();
            i++;
        }
        int i2 = this.X;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.Y[i3] = it.next();
        }
        this.Z = collection.size() + this.Z;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            l();
            j(this.X, k(a() + this.X));
        }
        this.X = 0;
        this.Z = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(int i) {
        if (i < 0) {
            qi0.p("Deque is too big.");
            return;
        }
        Object[] objArr = this.Y;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == h0) {
            if (i < 10) {
                i = 10;
            }
            this.Y = new Object[i];
            return;
        }
        int length = objArr.length;
        int i2 = length + (length >> 1);
        if (i2 - i < 0) {
            i2 = i;
        }
        if (i2 - 2147483639 > 0) {
            i2 = i > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i2];
        rt.y0(0, this.X, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.Y;
        int length2 = objArr3.length;
        int i3 = this.X;
        rt.y0(length2 - i3, 0, i3, objArr3, objArr2);
        this.X = 0;
        this.Y = objArr2;
    }

    public final Object f() {
        if (isEmpty()) {
            return null;
        }
        return this.Y[this.X];
    }

    public final Object first() {
        if (!isEmpty()) {
            return this.Y[this.X];
        }
        w57.n("ArrayDeque is empty.");
        return null;
    }

    public final int g(int i) {
        this.Y.getClass();
        if (i == r0.length - 1) {
            return 0;
        }
        return i + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int iA = a();
        if (i >= 0 && i < iA) {
            return this.Y[k(this.X + i)];
        }
        ju1.m(u06.j(i, iA, "index: ", ", size: "));
        return null;
    }

    public final Object h() {
        if (isEmpty()) {
            return null;
        }
        return this.Y[k((size() - 1) + this.X)];
    }

    public final int i(int i) {
        return i < 0 ? i + this.Y.length : i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int iK = k(a() + this.X);
        int length = this.X;
        if (length < iK) {
            while (length < iK) {
                if (tt3.o0(obj, this.Y[length])) {
                    i = this.X;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (isEmpty() || (length = this.X) < iK) {
            return -1;
        }
        int length2 = this.Y.length;
        while (true) {
            if (length >= length2) {
                for (int i2 = 0; i2 < iK; i2++) {
                    if (tt3.o0(obj, this.Y[i2])) {
                        length = i2 + this.Y.length;
                        i = this.X;
                    }
                }
                return -1;
            }
            if (tt3.o0(obj, this.Y[length])) {
                i = this.X;
                break;
            }
            length++;
        }
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return a() == 0;
    }

    public final void j(int i, int i2) {
        Object[] objArr = this.Y;
        if (i < i2) {
            rt.F0(i, i2, null, objArr);
        } else {
            rt.F0(i, objArr.length, null, objArr);
            rt.F0(0, i2, null, this.Y);
        }
    }

    public final int k(int i) {
        Object[] objArr = this.Y;
        return i >= objArr.length ? i - objArr.length : i;
    }

    public final void l() {
        ((AbstractList) this).modCount++;
    }

    public final Object last() {
        if (isEmpty()) {
            w57.n("ArrayDeque is empty.");
            return null;
        }
        return this.Y[k((size() - 1) + this.X)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i;
        int iK = k(this.Z + this.X);
        int i2 = this.X;
        if (i2 < iK) {
            length = iK - 1;
            if (i2 <= length) {
                while (!tt3.o0(obj, this.Y[length])) {
                    if (length != i2) {
                        length--;
                    }
                }
                i = this.X;
                return length - i;
            }
            return -1;
        }
        if (!isEmpty() && this.X >= iK) {
            while (true) {
                iK--;
                Object[] objArr = this.Y;
                if (-1 >= iK) {
                    objArr.getClass();
                    length = objArr.length - 1;
                    int i3 = this.X;
                    if (i3 <= length) {
                        while (!tt3.o0(obj, this.Y[length])) {
                            if (length != i3) {
                                length--;
                            }
                        }
                        i = this.X;
                    }
                } else if (tt3.o0(obj, objArr[iK])) {
                    length = iK + this.Y.length;
                    i = this.X;
                    break;
                }
            }
            return length - i;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        b(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iK;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.Y.length != 0) {
            int iK2 = k(a() + this.X);
            int i = this.X;
            if (i < iK2) {
                iK = i;
                while (true) {
                    objArr = this.Y;
                    if (i >= iK2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.Y[iK] = obj;
                        iK++;
                    }
                    i++;
                }
                rt.F0(iK, iK2, null, objArr);
            } else {
                int length = this.Y.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.Y;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.Y[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                iK = k(i2);
                for (int i3 = 0; i3 < iK2; i3++) {
                    Object[] objArr3 = this.Y;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.Y[iK] = obj3;
                        iK = g(iK);
                    }
                }
                z = z2;
            }
            if (z) {
                l();
                this.Z = i(iK - this.X);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            w57.n("ArrayDeque is empty.");
            return null;
        }
        l();
        Object[] objArr = this.Y;
        int i = this.X;
        Object obj = objArr[i];
        objArr[i] = null;
        this.X = g(i);
        this.Z = a() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            w57.n("ArrayDeque is empty.");
            return null;
        }
        l();
        int iK = k((size() - 1) + this.X);
        Object[] objArr = this.Y;
        Object obj = objArr[iK];
        objArr[iK] = null;
        this.Z = a() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        l6a.p(i, i2, this.Z);
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == this.Z) {
            clear();
            return;
        }
        if (i3 == 1) {
            b(i);
            return;
        }
        l();
        int i4 = this.Z - i2;
        int i5 = this.X;
        if (i < i4) {
            int iK = k((i - 1) + i5);
            int iK2 = k(this.X + (i2 - 1));
            while (i > 0) {
                int i6 = iK + 1;
                int iMin = Math.min(i, Math.min(i6, iK2 + 1));
                Object[] objArr = this.Y;
                int i7 = iK2 - iMin;
                int i8 = iK - iMin;
                rt.y0(i7 + 1, i8 + 1, i6, objArr, objArr);
                iK = i(i8);
                iK2 = i(i7);
                i -= iMin;
            }
            int iK3 = k(this.X + i3);
            j(this.X, iK3);
            this.X = iK3;
        } else {
            int iK4 = k(i5 + i2);
            int iK5 = k(this.X + i);
            int i9 = this.Z;
            while (true) {
                i9 -= i2;
                if (i9 <= 0) {
                    break;
                }
                Object[] objArr2 = this.Y;
                i2 = Math.min(i9, Math.min(objArr2.length - iK4, objArr2.length - iK5));
                Object[] objArr3 = this.Y;
                int i10 = iK4 + i2;
                rt.y0(iK5, iK4, i10, objArr3, objArr3);
                iK4 = k(i10);
                iK5 = k(iK5 + i2);
            }
            int iK6 = k(this.Z + this.X);
            j(i(iK6 - i3), iK6);
        }
        this.Z -= i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iK;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.Y.length != 0) {
            int iK2 = k(a() + this.X);
            int i = this.X;
            if (i < iK2) {
                iK = i;
                while (true) {
                    objArr = this.Y;
                    if (i >= iK2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        this.Y[iK] = obj;
                        iK++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                rt.F0(iK, iK2, null, objArr);
            } else {
                int length = this.Y.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.Y;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        this.Y[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iK = k(i2);
                for (int i3 = 0; i3 < iK2; i3++) {
                    Object[] objArr3 = this.Y;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        this.Y[iK] = obj3;
                        iK = g(iK);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                l();
                this.Z = i(iK - this.X);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int iA = a();
        if (i < 0 || i >= iA) {
            ju1.m(u06.j(i, iA, "index: ", ", size: "));
            return null;
        }
        int iK = k(this.X + i);
        Object[] objArr = this.Y;
        Object obj2 = objArr[iK];
        objArr[iK] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) throws NegativeArraySizeException {
        objArr.getClass();
        int length = objArr.length;
        int i = this.Z;
        if (length < i) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i);
            objNewInstance.getClass();
            objArr = (Object[]) objNewInstance;
        }
        int iK = k(this.Z + this.X);
        int i2 = this.X;
        if (i2 < iK) {
            rt.B0(i2, iK, 2, this.Y, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.Y;
            rt.y0(0, this.X, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.Y;
            rt.y0(objArr3.length - this.X, 0, iK, objArr3, objArr);
        }
        int i3 = this.Z;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    public et() {
        this.Y = h0;
    }

    public et(ArrayList arrayList) {
        Object[] array = arrayList.toArray(new Object[0]);
        this.Y = array;
        this.Z = array.length;
        if (array.length == 0) {
            this.Y = h0;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        l();
        e(collection.size() + a());
        c(k(a() + this.X), collection);
        return true;
    }
}
