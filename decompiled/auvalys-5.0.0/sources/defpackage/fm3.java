package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class fm3 extends zl3 implements List, RandomAccess {
    public static final xt2 Y = new xt2(jd7.i0, 0);

    public static jd7 i(int i, Object[] objArr) {
        return i == 0 ? jd7.i0 : new jd7(i, objArr);
    }

    public static cm3 j() {
        return new cm3(4);
    }

    public static fm3 k(Collection collection) {
        if (!(collection instanceof zl3)) {
            Object[] array = collection.toArray();
            m52.l(array.length, array);
            return i(array.length, array);
        }
        fm3 fm3VarA = ((zl3) collection).a();
        if (!fm3VarA.g()) {
            return fm3VarA;
        }
        Object[] array2 = fm3VarA.toArray(zl3.X);
        return i(array2.length, array2);
    }

    public static jd7 l(Object[] objArr) {
        if (objArr.length == 0) {
            return jd7.i0;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        m52.l(objArr2.length, objArr2);
        return i(objArr2.length, objArr2);
    }

    public static jd7 n(Object obj) {
        Object[] objArr = {obj};
        m52.l(1, objArr);
        return i(1, objArr);
    }

    public static jd7 o(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        m52.l(2, objArr);
        return i(2, objArr);
    }

    public static jd7 p(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        Object[] objArr = {obj, obj2, obj3, obj4, obj5};
        m52.l(5, objArr);
        return i(5, objArr);
    }

    public static jd7 q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object... objArr) {
        w02.z("the total number of elements must fit in an int", objArr.length <= 2147483635);
        int length = objArr.length + 12;
        Object[] objArr2 = new Object[length];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        objArr2[6] = obj7;
        objArr2[7] = obj8;
        objArr2[8] = obj9;
        objArr2[9] = obj10;
        objArr2[10] = obj11;
        objArr2[11] = obj12;
        System.arraycopy(objArr, 0, objArr2, 12, objArr.length);
        m52.l(length, objArr2);
        return i(length, objArr2);
    }

    public static jd7 r(String str, String str2, String str3, String str4, String str5, String str6) {
        Object[] objArr = {str, str2, str3, str4, str5, str6};
        m52.l(6, objArr);
        return i(6, objArr);
    }

    public static jd7 s(Iterable iterable, Comparator comparator) {
        comparator.getClass();
        Object[] array = (iterable instanceof Collection ? (Collection) iterable : x32.G(iterable.iterator())).toArray();
        m52.l(array.length, array);
        Arrays.sort(array, comparator);
        return i(array.length, array);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.zl3
    public int b(int i, Object[] objArr) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // defpackage.zl3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = size();
                if (size == list.size()) {
                    if (!(list instanceof RandomAccess)) {
                        Iterator it = iterator();
                        Iterator it2 = list.iterator();
                        while (it.hasNext()) {
                            if (it2.hasNext() && n62.v(it.next(), it2.next())) {
                            }
                        }
                        return !it2.hasNext();
                    }
                    for (int i = 0; i < size; i++) {
                        if (n62.v(get(i), list.get(i))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.zl3
    /* renamed from: h */
    public final jj9 iterator() {
        return listIterator(0);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~(get(i2).hashCode() + (i * 31)));
        }
        return i;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final xt2 listIterator(int i) {
        w02.H(i, size());
        return isEmpty() ? Y : new xt2(this, i);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public fm3 subList(int i, int i2) {
        w02.I(i, i2, size());
        int i3 = i2 - i;
        return i3 == size() ? this : i3 == 0 ? jd7.i0 : new dm3(this, i, i3);
    }

    @Override // defpackage.zl3
    public final fm3 a() {
        return this;
    }
}
