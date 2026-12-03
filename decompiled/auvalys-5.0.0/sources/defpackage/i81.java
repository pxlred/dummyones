package defpackage;

import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class i81 extends n81 {
    public static c75 A0(List list) {
        list.getClass();
        return new c75(list);
    }

    public static double B0(ArrayList arrayList) {
        int size = arrayList.size();
        double dFloatValue = 0.0d;
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            dFloatValue += ((Number) obj).floatValue();
            i++;
            if (i < 0) {
                r55.k0();
                throw null;
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dFloatValue / i;
    }

    public static ArrayList C0(Iterable iterable, int i) {
        iterable.getClass();
        s22.t(i, i);
        if (!(iterable instanceof RandomAccess) || !(iterable instanceof List)) {
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            it.getClass();
            Iterator itH = !it.hasNext() ? fe2.X : m52.H(new m78(i, i, it, null));
            while (itH.hasNext()) {
                arrayList.add((List) itH.next());
            }
            return arrayList;
        }
        List list = (List) iterable;
        int size = list.size();
        ArrayList arrayList2 = new ArrayList((size / i) + (size % i == 0 ? 0 : 1));
        int i2 = 0;
        while (i2 >= 0 && i2 < size) {
            int i3 = size - i2;
            if (i <= i3) {
                i3 = i;
            }
            ArrayList arrayList3 = new ArrayList(i3);
            for (int i4 = 0; i4 < i3; i4++) {
                arrayList3.add(list.get(i4 + i2));
            }
            arrayList2.add(arrayList3);
            i2 += i;
        }
        return arrayList2;
    }

    public static boolean D0(Iterable iterable, Object obj) {
        int iIndexOf;
        iterable.getClass();
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        if (!(iterable instanceof List)) {
            Iterator it = iterable.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    iIndexOf = -1;
                    break;
                }
                Object next = it.next();
                if (i < 0) {
                    r55.l0();
                    throw null;
                }
                if (tt3.o0(obj, next)) {
                    iIndexOf = i;
                    break;
                }
                i++;
            }
        } else {
            iIndexOf = ((List) iterable).indexOf(obj);
        }
        return iIndexOf >= 0;
    }

    public static List E0(Iterable iterable) {
        iterable.getClass();
        return s1(w1(iterable));
    }

    public static List F0(Iterable iterable, int i) {
        ArrayList arrayList;
        Object objR0;
        iterable.getClass();
        if (i < 0) {
            qi0.m(u06.l("Requested element count ", i, " is less than zero."));
            return null;
        }
        if (i == 0) {
            return s1(iterable);
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size() - i;
            if (size <= 0) {
                return ge2.X;
            }
            if (size == 1) {
                if (iterable instanceof List) {
                    objR0 = R0((List) iterable);
                } else {
                    Iterator it = iterable.iterator();
                    if (!it.hasNext()) {
                        w57.n("Collection is empty.");
                        return null;
                    }
                    Object next = it.next();
                    while (it.hasNext()) {
                        next = it.next();
                    }
                    objR0 = next;
                }
                return r55.Y(objR0);
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    List list = (List) iterable;
                    int size2 = list.size();
                    while (i < size2) {
                        arrayList.add(list.get(i));
                        i++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i2 = 0;
        for (Object obj : iterable) {
            if (i2 >= i) {
                arrayList.add(obj);
            } else {
                i2++;
            }
        }
        return r55.d0(arrayList);
    }

    public static List G0(int i, List list) {
        list.getClass();
        if (i < 0) {
            qi0.m(u06.l("Requested element count ", i, " is less than zero."));
            return null;
        }
        int size = list.size() - i;
        if (size < 0) {
            size = 0;
        }
        return m1(list, size);
    }

    public static ArrayList H0(Iterable iterable) {
        iterable.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Object I0(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            return J0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        w57.n("Collection is empty.");
        return null;
    }

    public static Object J0(List list) {
        list.getClass();
        if (!list.isEmpty()) {
            return list.get(0);
        }
        w57.n("List is empty.");
        return null;
    }

    public static Object K0(Iterable iterable) {
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static Object L0(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static Object M0(int i, List list) {
        list.getClass();
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    public static LinkedHashSet N0(Iterable iterable, Iterable iterable2) {
        iterable.getClass();
        iterable2.getClass();
        Collection collectionS1 = iterable2 instanceof Collection ? (Collection) iterable2 : s1(iterable2);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : iterable) {
            if (collectionS1.contains(obj)) {
                linkedHashSet.add(obj);
            }
        }
        return linkedHashSet;
    }

    public static final void O0(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, h13 h13Var) {
        iterable.getClass();
        sb.append(charSequence2);
        int i2 = 0;
        for (Object obj : iterable) {
            i2++;
            if (i2 > 1) {
                sb.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            } else {
                sp8.h(sb, obj, h13Var);
            }
        }
        if (i >= 0 && i2 > i) {
            sb.append(charSequence4);
        }
        sb.append(charSequence3);
    }

    public static /* synthetic */ void P0(Iterable iterable, StringBuilder sb, String str, h13 h13Var, int i) {
        if ((i & 64) != 0) {
            h13Var = null;
        }
        O0(iterable, sb, str, "", "", -1, "...", h13Var);
    }

    public static String Q0(Iterable iterable, CharSequence charSequence, String str, String str2, h13 h13Var, int i) {
        if ((i & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence2 = charSequence;
        String str3 = (i & 2) != 0 ? "" : str;
        String str4 = (i & 4) != 0 ? "" : str2;
        int i2 = (i & 8) != 0 ? -1 : 5;
        if ((i & 32) != 0) {
            h13Var = null;
        }
        iterable.getClass();
        charSequence2.getClass();
        str3.getClass();
        StringBuilder sb = new StringBuilder();
        O0(iterable, sb, charSequence2, str3, str4, i2, "...", h13Var);
        return sb.toString();
    }

    public static Object R0(List list) {
        list.getClass();
        if (!list.isEmpty()) {
            return list.get(list.size() - 1);
        }
        w57.n("List is empty.");
        return null;
    }

    public static Object S0(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static Comparable T0(List list) {
        list.getClass();
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static Comparable U0(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            ju1.p();
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static Object V0(Iterable iterable, Comparator comparator) {
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            if (comparator.compare(next, next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    public static Comparable W0(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static Comparable X0(List list) {
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            ju1.p();
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static Object Y0(Iterable iterable, Comparator comparator) {
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            if (comparator.compare(next, next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    public static ArrayList Z0(List list, Object obj) {
        list.getClass();
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        boolean z = false;
        for (Object obj2 : list) {
            boolean z2 = true;
            if (!z && tt3.o0(obj2, obj)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    public static ArrayList a1(Object obj, Collection collection) {
        collection.getClass();
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static ArrayList b1(Collection collection, Iterable iterable) {
        collection.getClass();
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            n81.v0(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static Object c1(List list, y57 y57Var) {
        list.getClass();
        if (!list.isEmpty()) {
            return list.get(y57Var.e(list.size()));
        }
        w57.n("Collection is empty.");
        return null;
    }

    public static final int d1(int i, List list) {
        if (i >= 0 && i <= list.size() - 1) {
            return (list.size() - 1) - i;
        }
        StringBuilder sbN = um2.n("Element index ", i, " must be in range [");
        sbN.append(new ps3(0, list.size() - 1, 1));
        sbN.append("].");
        throw new IndexOutOfBoundsException(sbN.toString());
    }

    public static final int e1(int i, List list) {
        if (i >= 0 && i <= list.size()) {
            return list.size() - i;
        }
        StringBuilder sbN = um2.n("Position index ", i, " must be in range [");
        sbN.append(new ps3(0, list.size(), 1));
        sbN.append("].");
        throw new IndexOutOfBoundsException(sbN.toString());
    }

    public static List f1(List list) {
        if (list.size() <= 1) {
            return s1(list);
        }
        List listV1 = v1(list);
        Collections.reverse(listV1);
        return listV1;
    }

    public static void g1(List list, y57 y57Var) {
        y57Var.getClass();
        for (int size = list.size() - 1; size > 0; size--) {
            int iE = y57Var.e(size + 1);
            list.set(iE, list.set(size, list.get(iE)));
        }
    }

    public static Object h1(Iterable iterable) {
        if (iterable instanceof List) {
            return i1((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            w57.n("Collection is empty.");
            return null;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        qi0.n("Collection has more than one element.");
        return null;
    }

    public static Object i1(List list) {
        list.getClass();
        int size = list.size();
        if (size == 0) {
            w57.n("List is empty.");
            return null;
        }
        if (size == 1) {
            return list.get(0);
        }
        qi0.n("List has more than one element.");
        return null;
    }

    public static List j1(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            List listV1 = v1(iterable);
            m81.t0(listV1);
            return listV1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return s1(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        comparableArr.getClass();
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        return rt.r0(array);
    }

    public static List k1(Iterable iterable, Comparator comparator) {
        iterable.getClass();
        comparator.getClass();
        if (!(iterable instanceof Collection)) {
            List listV1 = v1(iterable);
            m81.u0(listV1, comparator);
            return listV1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return s1(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        rt.X0(array, comparator);
        List listAsList = Arrays.asList(array);
        listAsList.getClass();
        return listAsList;
    }

    public static float l1(Iterable iterable) {
        iterable.getClass();
        Iterator it = iterable.iterator();
        float fFloatValue = 0.0f;
        while (it.hasNext()) {
            fFloatValue += ((Number) it.next()).floatValue();
        }
        return fFloatValue;
    }

    public static List m1(Iterable iterable, int i) {
        iterable.getClass();
        if (i < 0) {
            qi0.m(u06.l("Requested element count ", i, " is less than zero."));
            return null;
        }
        if (i == 0) {
            return ge2.X;
        }
        if (iterable instanceof Collection) {
            if (i >= ((Collection) iterable).size()) {
                return s1(iterable);
            }
            if (i == 1) {
                return r55.Y(I0(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator it = iterable.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return r55.d0(arrayList);
    }

    public static List n1(int i, List list) {
        list.getClass();
        if (i < 0) {
            qi0.m(u06.l("Requested element count ", i, " is less than zero."));
            return null;
        }
        if (i == 0) {
            return ge2.X;
        }
        int size = list.size();
        if (i >= size) {
            return s1(list);
        }
        if (i == 1) {
            return r55.Y(R0(list));
        }
        ArrayList arrayList = new ArrayList(i);
        if (list instanceof RandomAccess) {
            for (int i2 = size - i; i2 < size; i2++) {
                arrayList.add(list.get(i2));
            }
        } else {
            ListIterator listIterator = list.listIterator(size - i);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static final void o1(Iterable iterable, AbstractCollection abstractCollection) {
        iterable.getClass();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static float[] p1(Collection collection) {
        collection.getClass();
        float[] fArr = new float[collection.size()];
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            fArr[i] = ((Number) it.next()).floatValue();
            i++;
        }
        return fArr;
    }

    public static HashSet q1(Iterable iterable) {
        iterable.getClass();
        HashSet hashSet = new HashSet(r65.g0(j81.r0(iterable, 12)));
        o1(iterable, hashSet);
        return hashSet;
    }

    public static int[] r1(Collection collection) {
        collection.getClass();
        int[] iArr = new int[collection.size()];
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = ((Number) it.next()).intValue();
            i++;
        }
        return iArr;
    }

    public static List s1(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            return r55.d0(v1(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return ge2.X;
        }
        if (size != 1) {
            return new ArrayList(collection);
        }
        return r55.Y(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static long[] t1(AbstractList abstractList) {
        abstractList.getClass();
        long[] jArr = new long[abstractList.size()];
        Iterator it = abstractList.iterator();
        int i = 0;
        while (it.hasNext()) {
            jArr[i] = ((Number) it.next()).longValue();
            i++;
        }
        return jArr;
    }

    public static ArrayList u1(Collection collection) {
        collection.getClass();
        return new ArrayList(collection);
    }

    public static final List v1(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return new ArrayList((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        o1(iterable, arrayList);
        return arrayList;
    }

    public static Set w1(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        o1(iterable, linkedHashSet);
        return linkedHashSet;
    }

    public static Set x1(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size == 1) {
                    return kz7.z0(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(r65.g0(collection.size()));
                o1(iterable, linkedHashSet);
                return linkedHashSet;
            }
        } else {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            o1(iterable, linkedHashSet2);
            int size2 = linkedHashSet2.size();
            if (size2 != 0) {
                return size2 != 1 ? linkedHashSet2 : kz7.z0(linkedHashSet2.iterator().next());
            }
        }
        return le2.X;
    }

    public static yo3 y1(List list) {
        list.getClass();
        return new yo3(new x6(list, (byte) 24), (byte) 0);
    }

    public static ArrayList z1(Iterable iterable, List list) {
        iterable.getClass();
        Iterator it = iterable.iterator();
        Iterator it2 = list.iterator();
        ArrayList arrayList = new ArrayList(Math.min(j81.r0(iterable, 10), j81.r0(list, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(new g76(it.next(), it2.next()));
        }
        return arrayList;
    }
}
