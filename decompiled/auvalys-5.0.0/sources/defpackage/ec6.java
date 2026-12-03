package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ec6 extends u2 implements Collection, p44 {
    public x2 X;
    public Object[] Y;
    public Object[] Z;
    public int h0;
    public r24 i0 = new r24(12);
    public Object[] j0;
    public Object[] k0;
    public int l0;

    public ec6(x2 x2Var, Object[] objArr, Object[] objArr2, int i) {
        this.X = x2Var;
        this.Y = objArr;
        this.Z = objArr2;
        this.h0 = i;
        this.j0 = objArr;
        this.k0 = objArr2;
        this.l0 = x2Var.a();
    }

    public static void e(Object[] objArr, int i, Iterator it) {
        while (i < 32 && it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
    }

    public final Object[] A(Object[] objArr, int i, int i2, o4 o4Var) {
        int iP = sp8.p(i2, i);
        if (i == 0) {
            Object obj = objArr[iP];
            Object[] objArrL = l(objArr);
            rt.y0(iP, iP + 1, 32, objArr, objArrL);
            objArrL[31] = o4Var.b;
            o4Var.b = obj;
            return objArrL;
        }
        int iP2 = objArr[31] == null ? sp8.p(C() - 1, i) : 31;
        Object[] objArrL2 = l(objArr);
        int i3 = i - 5;
        int i4 = iP + 1;
        if (i4 <= iP2) {
            while (true) {
                Object obj2 = objArrL2[iP2];
                obj2.getClass();
                objArrL2[iP2] = A((Object[]) obj2, i3, 0, o4Var);
                if (iP2 == i4) {
                    break;
                }
                iP2--;
            }
        }
        Object obj3 = objArrL2[iP];
        obj3.getClass();
        objArrL2[iP] = A((Object[]) obj3, i3, i2, o4Var);
        return objArrL2;
    }

    public final Object B(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.l0 - i;
        Object[] objArr2 = this.k0;
        if (i4 == 1) {
            Object obj = objArr2[0];
            r(objArr, i, i2);
            return obj;
        }
        Object obj2 = objArr2[i3];
        Object[] objArrL = l(objArr2);
        rt.y0(i3, i3 + 1, i4, objArr2, objArrL);
        objArrL[i4 - 1] = null;
        this.j0 = objArr;
        this.k0 = objArrL;
        this.l0 = (i + i4) - 1;
        this.h0 = i2;
        return obj2;
    }

    public final int C() {
        int i = this.l0;
        if (i <= 32) {
            return 0;
        }
        return (i - 1) & (-32);
    }

    public final Object[] D(Object[] objArr, int i, int i2, Object obj, o4 o4Var) {
        int iP = sp8.p(i2, i);
        Object[] objArrL = l(objArr);
        if (i != 0) {
            Object obj2 = objArrL[iP];
            obj2.getClass();
            objArrL[iP] = D((Object[]) obj2, i - 5, i2, obj, o4Var);
            return objArrL;
        }
        if (objArrL != objArr) {
            ((AbstractList) this).modCount++;
        }
        o4Var.b = objArrL[iP];
        objArrL[iP] = obj;
        return objArrL;
    }

    public final void E(Collection collection, int i, Object[] objArr, int i2, Object[][] objArr2, int i3, Object[] objArr3) {
        Object[] objArrN;
        if (i3 < 1) {
            qt6.a("requires at least one nullBuffer");
        }
        Object[] objArrL = l(objArr);
        objArr2[0] = objArrL;
        int i4 = i & 31;
        int size = ((collection.size() + i) - 1) & 31;
        int i5 = (i2 - i4) + size;
        if (i5 < 32) {
            rt.y0(size + 1, i4, i2, objArrL, objArr3);
        } else {
            int i6 = i5 - 31;
            if (i3 == 1) {
                objArrN = objArrL;
            } else {
                objArrN = n();
                i3--;
                objArr2[i3] = objArrN;
            }
            int i7 = i2 - i6;
            rt.y0(0, i7, i2, objArrL, objArr3);
            rt.y0(size + 1, i4, i7, objArrL, objArrN);
            objArr3 = objArrN;
        }
        Iterator it = collection.iterator();
        e(objArrL, i4, it);
        for (int i8 = 1; i8 < i3; i8++) {
            Object[] objArrN2 = n();
            e(objArrN2, 0, it);
            objArr2[i8] = objArrN2;
        }
        e(objArr3, 0, it);
    }

    public final int F() {
        int i = this.l0;
        return i <= 32 ? i : i - ((i - 1) & (-32));
    }

    @Override // defpackage.u2
    public final int a() {
        return this.l0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        w22.m(i, a());
        if (i == a()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iC = C();
        if (i >= iC) {
            i(i - iC, obj, this.j0);
            return;
        }
        o4 o4Var = new o4(null, (byte) 3);
        Object[] objArr = this.j0;
        objArr.getClass();
        i(0, o4Var.b, h(objArr, this.h0, i, obj, o4Var));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        Collection collection2;
        Object[] objArrN;
        w22.m(i, this.l0);
        if (i == this.l0) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i2 = (i >> 5) << 5;
        int size = ((collection.size() + (this.l0 - i2)) - 1) / 32;
        if (size == 0) {
            int i3 = i & 31;
            int size2 = ((collection.size() + i) - 1) & 31;
            Object[] objArr = this.k0;
            Object[] objArrL = l(objArr);
            rt.y0(size2 + 1, i3, F(), objArr, objArrL);
            e(objArrL, i3, collection.iterator());
            this.k0 = objArrL;
            this.l0 = collection.size() + this.l0;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iF = F();
        int size3 = collection.size() + this.l0;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i >= C()) {
            objArrN = n();
            collection2 = collection;
            E(collection2, i, this.k0, iF, objArr2, size, objArrN);
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            Object[] objArr3 = this.k0;
            if (size3 > iF) {
                int i4 = size3 - iF;
                Object[] objArrM = m(i4, objArr3);
                g(collection2, i, i4, objArr2, size, objArrM);
                objArr2 = objArr2;
                objArrN = objArrM;
            } else {
                objArrN = n();
                int i5 = iF - size3;
                rt.y0(0, i5, iF, objArr3, objArrN);
                int i6 = 32 - i5;
                Object[] objArrM2 = m(i6, this.k0);
                int i7 = size - 1;
                objArr2[i7] = objArrM2;
                g(collection2, i, i6, objArr2, i7, objArrM2);
                collection2 = collection2;
            }
        }
        this.j0 = t(this.j0, i2, objArr2);
        this.k0 = objArrN;
        this.l0 = collection2.size() + this.l0;
        return true;
    }

    @Override // defpackage.u2
    public final Object b(int i) {
        w22.l(i, a());
        ((AbstractList) this).modCount++;
        int iC = C();
        if (i >= iC) {
            return B(this.j0, iC, this.h0, i - iC);
        }
        o4 o4Var = new o4(this.k0[0], (byte) 3);
        Object[] objArr = this.j0;
        objArr.getClass();
        B(A(objArr, this.h0, i, o4Var), iC, this.h0, 0);
        return o4Var.b;
    }

    public final x2 c() {
        x2 y78Var;
        Object[] objArr = this.j0;
        if (objArr == this.Y && this.k0 == this.Z) {
            y78Var = this.X;
        } else {
            this.i0 = new r24((byte) 12);
            this.Y = objArr;
            Object[] objArr2 = this.k0;
            this.Z = objArr2;
            y78Var = objArr == null ? objArr2.length == 0 ? y78.Y : new y78(Arrays.copyOf(objArr2, this.l0)) : new dc6(objArr, objArr2, this.l0, this.h0);
        }
        this.X = y78Var;
        return y78Var;
    }

    public final int f() {
        return ((AbstractList) this).modCount;
    }

    public final void g(Collection collection, int i, int i2, Object[][] objArr, int i3, Object[] objArr2) {
        if (this.j0 == null) {
            qi0.p("root is null");
            return;
        }
        int i4 = i >> 5;
        y1 y1VarK = k(C() >> 5);
        int i5 = i3;
        Object[] objArrM = objArr2;
        while (y1VarK.X - 1 != i4) {
            Object[] objArr3 = (Object[]) y1VarK.previous();
            rt.y0(0, 32 - i2, 32, objArr3, objArrM);
            objArrM = m(i2, objArr3);
            i5--;
            objArr[i5] = objArrM;
        }
        Object[] objArr4 = (Object[]) y1VarK.previous();
        int iC = i3 - (((C() >> 5) - 1) - i4);
        if (iC < i3) {
            objArr2 = objArr[iC];
            objArr2.getClass();
        }
        E(collection, i, objArr4, 32, objArr, iC, objArr2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object[] objArr;
        w22.l(i, a());
        if (C() <= i) {
            objArr = this.k0;
        } else {
            Object[] objArr2 = this.j0;
            objArr2.getClass();
            for (int i2 = this.h0; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[sp8.p(i, i2)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    public final Object[] h(Object[] objArr, int i, int i2, Object obj, o4 o4Var) {
        Object obj2;
        int iP = sp8.p(i2, i);
        if (i == 0) {
            o4Var.b = objArr[31];
            Object[] objArrL = l(objArr);
            rt.y0(iP + 1, iP, 31, objArr, objArrL);
            objArrL[iP] = obj;
            return objArrL;
        }
        Object[] objArrL2 = l(objArr);
        int i3 = i - 5;
        Object obj3 = objArrL2[iP];
        obj3.getClass();
        objArrL2[iP] = h((Object[]) obj3, i3, i2, obj, o4Var);
        while (true) {
            iP++;
            if (iP >= 32 || (obj2 = objArrL2[iP]) == null) {
                break;
            }
            objArrL2[iP] = h((Object[]) obj2, i3, 0, o4Var.b, o4Var);
        }
        return objArrL2;
    }

    public final void i(int i, Object obj, Object[] objArr) {
        int iF = F();
        Object[] objArrL = l(this.k0);
        Object[] objArr2 = this.k0;
        if (iF >= 32) {
            Object obj2 = objArr2[31];
            rt.y0(i + 1, i, 31, objArr2, objArrL);
            objArrL[i] = obj;
            u(objArr, objArrL, o(obj2));
            return;
        }
        rt.y0(i + 1, i, iF, objArr2, objArrL);
        objArrL[i] = obj;
        this.j0 = objArr;
        this.k0 = objArrL;
        this.l0++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final boolean j(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.i0;
    }

    public final y1 k(int i) {
        Object[] objArr = this.j0;
        if (objArr == null) {
            qi0.p("Invalid root");
            return null;
        }
        int iC = C() >> 5;
        w22.m(i, iC);
        int i2 = this.h0;
        return i2 == 0 ? new wf0(i, objArr) : new tf9(objArr, i, iC, i2 / 5);
    }

    public final Object[] l(Object[] objArr) {
        if (objArr == null) {
            return n();
        }
        if (j(objArr)) {
            return objArr;
        }
        Object[] objArrN = n();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        rt.B0(0, length, 6, objArr, objArrN);
        return objArrN;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        w22.m(i, this.l0);
        return new gc6(this, i);
    }

    public final Object[] m(int i, Object[] objArr) {
        if (j(objArr)) {
            rt.y0(i, 0, 32 - i, objArr, objArr);
            return objArr;
        }
        Object[] objArrN = n();
        rt.y0(i, 0, 32 - i, objArr, objArrN);
        return objArrN;
    }

    public final Object[] n() {
        Object[] objArr = new Object[33];
        objArr[32] = this.i0;
        return objArr;
    }

    public final Object[] o(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.i0;
        return objArr;
    }

    public final Object[] p(Object[] objArr, int i, int i2) {
        if (i2 < 0) {
            qt6.a("shift should be positive");
        }
        if (i2 == 0) {
            return objArr;
        }
        int iP = sp8.p(i, i2);
        Object obj = objArr[iP];
        obj.getClass();
        Object objP = p((Object[]) obj, i, i2 - 5);
        if (iP < 31) {
            int i3 = iP + 1;
            if (objArr[i3] != null) {
                if (j(objArr)) {
                    Arrays.fill(objArr, i3, 32, (Object) null);
                }
                Object[] objArrN = n();
                rt.y0(0, 0, i3, objArr, objArrN);
                objArr = objArrN;
            }
        }
        if (objP == objArr[iP]) {
            return objArr;
        }
        Object[] objArrL = l(objArr);
        objArrL[iP] = objP;
        return objArrL;
    }

    public final Object[] q(Object[] objArr, int i, int i2, o4 o4Var) {
        Object[] objArrQ;
        int iP = sp8.p(i2 - 1, i);
        if (i == 5) {
            o4Var.b = objArr[iP];
            objArrQ = null;
        } else {
            Object obj = objArr[iP];
            obj.getClass();
            objArrQ = q((Object[]) obj, i - 5, i2, o4Var);
        }
        if (objArrQ == null && iP == 0) {
            return null;
        }
        Object[] objArrL = l(objArr);
        objArrL[iP] = objArrQ;
        return objArrL;
    }

    public final void r(Object[] objArr, int i, int i2) {
        if (i2 == 0) {
            this.j0 = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.k0 = objArr;
            this.l0 = i;
            this.h0 = i2;
            return;
        }
        o4 o4Var = new o4(null, (byte) 3);
        objArr.getClass();
        Object[] objArrQ = q(objArr, i2, i, o4Var);
        objArrQ.getClass();
        Object obj = o4Var.b;
        obj.getClass();
        this.k0 = (Object[]) obj;
        this.l0 = i;
        if (objArrQ[1] == null) {
            this.j0 = (Object[]) objArrQ[0];
            this.h0 = i2 - 5;
        } else {
            this.j0 = objArrQ;
            this.h0 = i2;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return z(new w2(collection, (byte) 1));
    }

    public final Object[] s(Object[] objArr, int i, int i2, Iterator it) {
        if (!it.hasNext()) {
            qt6.a("invalid buffersIterator");
        }
        if (!(i2 >= 0)) {
            qt6.a("negative shift");
        }
        if (i2 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrL = l(objArr);
        int iP = sp8.p(i, i2);
        int i3 = i2 - 5;
        objArrL[iP] = s((Object[]) objArrL[iP], i, i3, it);
        while (true) {
            iP++;
            if (iP >= 32 || !it.hasNext()) {
                break;
            }
            objArrL[iP] = s((Object[]) objArrL[iP], 0, i3, it);
        }
        return objArrL;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        w22.l(i, a());
        if (C() > i) {
            o4 o4Var = new o4(null, (byte) 3);
            Object[] objArr = this.j0;
            objArr.getClass();
            this.j0 = D(objArr, this.h0, i, obj, o4Var);
            return o4Var.b;
        }
        Object[] objArrL = l(this.k0);
        if (objArrL != this.k0) {
            ((AbstractList) this).modCount++;
        }
        int i2 = i & 31;
        Object obj2 = objArrL[i2];
        objArrL[i2] = obj;
        this.k0 = objArrL;
        return obj2;
    }

    public final Object[] t(Object[] objArr, int i, Object[][] objArr2) {
        u1 u1Var = new u1(objArr2);
        int i2 = i >> 5;
        int i3 = this.h0;
        Object[] objArrS = i2 < (1 << i3) ? s(objArr, i, i3, u1Var) : l(objArr);
        while (u1Var.hasNext()) {
            this.h0 += 5;
            objArrS = o(objArrS);
            int i4 = this.h0;
            s(objArrS, 1 << i4, i4, u1Var);
        }
        return objArrS;
    }

    public final void u(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.l0;
        int i2 = i >> 5;
        int i3 = this.h0;
        if (i2 > (1 << i3)) {
            this.j0 = v(this.h0 + 5, o(objArr), objArr2);
            this.k0 = objArr3;
            this.h0 += 5;
            this.l0++;
            return;
        }
        if (objArr == null) {
            this.j0 = objArr2;
            this.k0 = objArr3;
            this.l0 = i + 1;
        } else {
            this.j0 = v(i3, objArr, objArr2);
            this.k0 = objArr3;
            this.l0++;
        }
    }

    public final Object[] v(int i, Object[] objArr, Object[] objArr2) {
        int iP = sp8.p(a() - 1, i);
        Object[] objArrL = l(objArr);
        if (i == 5) {
            objArrL[iP] = objArr2;
            return objArrL;
        }
        objArrL[iP] = v(i - 5, (Object[]) objArrL[iP], objArr2);
        return objArrL;
    }

    public final int w(h13 h13Var, Object[] objArr, int i, int i2, o4 o4Var, ArrayList arrayList, ArrayList arrayList2) {
        if (j(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = o4Var.b;
        obj.getClass();
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrN = objArr2;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj2 = objArr[i3];
            if (!((Boolean) h13Var.b(obj2)).booleanValue()) {
                if (i2 == 32) {
                    objArrN = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : n();
                    i2 = 0;
                }
                objArrN[i2] = obj2;
                i2++;
            }
        }
        o4Var.b = objArrN;
        if (objArr2 != objArrN) {
            arrayList2.add(objArr2);
        }
        return i2;
    }

    public final int x(h13 h13Var, Object[] objArr, int i, o4 o4Var) {
        Object[] objArrL = objArr;
        int i2 = i;
        boolean z = false;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (((Boolean) h13Var.b(obj)).booleanValue()) {
                if (!z) {
                    objArrL = l(objArr);
                    z = true;
                    i2 = i3;
                }
            } else if (z) {
                objArrL[i2] = obj;
                i2++;
            }
        }
        o4Var.b = objArrL;
        return i2;
    }

    public final int y(h13 h13Var, int i, o4 o4Var) {
        int iX = x(h13Var, this.k0, i, o4Var);
        Object obj = o4Var.b;
        if (iX == i) {
            return i;
        }
        obj.getClass();
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iX, i, (Object) null);
        this.k0 = objArr;
        this.l0 -= i - iX;
        return iX;
    }

    public final boolean z(h13 h13Var) {
        int i;
        h13 h13Var2 = h13Var;
        int iF = F();
        Object[] objArrP = null;
        o4 o4Var = new o4(null, (byte) 3);
        boolean z = false;
        if (this.j0 != null) {
            y1 y1VarK = k(0);
            int iX = 32;
            while (iX == 32 && y1VarK.hasNext()) {
                iX = x(h13Var2, (Object[]) y1VarK.next(), 32, o4Var);
            }
            if (iX == 32) {
                int iY = y(h13Var2, iF, o4Var);
                if (iY == 0) {
                    r(this.j0, this.l0, this.h0);
                }
                if (iY != iF) {
                }
            } else {
                int i2 = (y1VarK.X - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iW = iX;
                while (y1VarK.hasNext()) {
                    iW = w(h13Var2, (Object[]) y1VarK.next(), 32, iW, o4Var, arrayList2, arrayList);
                    h13Var2 = h13Var;
                }
                int iW2 = w(h13Var, this.k0, iF, iW, o4Var, arrayList2, arrayList);
                Object obj = o4Var.b;
                obj.getClass();
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, iW2, 32, (Object) null);
                boolean zIsEmpty = arrayList.isEmpty();
                Object[] objArrS = this.j0;
                if (zIsEmpty) {
                    objArrS.getClass();
                } else {
                    objArrS = s(objArrS, i2, this.h0, arrayList.iterator());
                }
                int size = i2 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    qt6.a("invalid size");
                }
                if (size == 0) {
                    this.h0 = 0;
                } else {
                    int i3 = size - 1;
                    while (true) {
                        i = this.h0;
                        if ((i3 >> i) != 0) {
                            break;
                        }
                        this.h0 = i - 5;
                        Object[] objArr2 = objArrS[0];
                        objArr2.getClass();
                        objArrS = objArr2;
                    }
                    objArrP = p(objArrS, i3, i);
                }
                this.j0 = objArrP;
                this.k0 = objArr;
                this.l0 = size + iW2;
            }
            z = true;
        } else if (y(h13Var2, iF, o4Var) != iF) {
            z = true;
        }
        if (z) {
            ((AbstractList) this).modCount++;
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iF = F();
        if (iF < 32) {
            Object[] objArrL = l(this.k0);
            objArrL[iF] = obj;
            this.k0 = objArrL;
            this.l0 = a() + 1;
        } else {
            u(this.j0, this.k0, o(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iF = F();
        Iterator it = collection.iterator();
        if (32 - iF >= collection.size()) {
            Object[] objArrL = l(this.k0);
            e(objArrL, iF, it);
            this.k0 = objArrL;
            this.l0 = collection.size() + this.l0;
            return true;
        }
        int size = ((collection.size() + iF) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] objArrL2 = l(this.k0);
        e(objArrL2, iF, it);
        objArr[0] = objArrL2;
        for (int i = 1; i < size; i++) {
            Object[] objArrN = n();
            e(objArrN, 0, it);
            objArr[i] = objArrN;
        }
        this.j0 = t(this.j0, C(), objArr);
        Object[] objArrN2 = n();
        e(objArrN2, 0, it);
        this.k0 = objArrN2;
        this.l0 = collection.size() + this.l0;
        return true;
    }
}
