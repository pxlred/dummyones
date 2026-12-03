package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oq8 implements List, p44 {
    public final r98 X;
    public final int Y;
    public int Z;
    public int h0;

    public oq8(r98 r98Var, int i, int i2) {
        this.X = r98Var;
        this.Y = i;
        this.Z = l80.Y(r98Var);
        this.h0 = i2 - i;
    }

    public final void a() {
        if (l80.Y(this.X) == this.Z) {
            return;
        }
        qi0.i();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        a();
        int i = this.Y + this.h0;
        r98 r98Var = this.X;
        r98Var.add(i, obj);
        this.h0++;
        this.Z = l80.Y(r98Var);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        a();
        int i2 = i + this.Y;
        r98 r98Var = this.X;
        boolean zAddAll = r98Var.addAll(i2, collection);
        if (zAddAll) {
            this.h0 = collection.size() + this.h0;
            this.Z = l80.Y(r98Var);
        }
        return zAddAll;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        if (this.h0 > 0) {
            a();
            int i = this.h0;
            int i2 = this.Y;
            r98 r98Var = this.X;
            r98Var.c(i2, i + i2);
            this.h0 = 0;
            this.Z = l80.Y(r98Var);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        a();
        l80.o0(i, this.h0);
        return this.X.get(this.Y + i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int iNextInt;
        a();
        int i = this.h0;
        int i2 = this.Y;
        Iterator it = v62.n0(i2, i + i2).iterator();
        do {
            os3 os3Var = (os3) it;
            if (!os3Var.Z) {
                return -1;
            }
            iNextInt = os3Var.nextInt();
        } while (!tt3.o0(obj, this.X.get(iNextInt)));
        return iNextInt - i2;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.h0 == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        a();
        int i = this.h0;
        int i2 = this.Y;
        for (int i3 = (i + i2) - 1; i3 >= i2; i3--) {
            if (tt3.o0(obj, this.X.get(i3))) {
                return i3 - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        a();
        yc7 yc7Var = new yc7();
        yc7Var.X = i - 1;
        return new xh7(yc7Var, this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        a();
        int i2 = this.Y + i;
        r98 r98Var = this.X;
        Object objRemove = r98Var.remove(i2);
        this.h0--;
        this.Z = l80.Y(r98Var);
        return objRemove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i;
        x2 x2Var;
        z88 z88VarH;
        boolean zV;
        a();
        r98 r98Var = this.X;
        int i2 = this.Y;
        int i3 = this.h0 + i2;
        int size = r98Var.size();
        do {
            synchronized (l80.u) {
                vj8 vj8Var = r98Var.X;
                vj8Var.getClass();
                vj8 vj8Var2 = (vj8) g98.g(vj8Var, r98Var);
                i = vj8Var2.d;
                x2Var = vj8Var2.c;
            }
            x2Var.getClass();
            ec6 ec6VarF = x2Var.f();
            ec6VarF.subList(i2, i3).retainAll(collection);
            x2 x2VarC = ec6VarF.c();
            if (tt3.o0(x2VarC, x2Var)) {
                break;
            }
            vj8 vj8Var3 = r98Var.X;
            vj8Var3.getClass();
            synchronized (g98.c) {
                z88VarH = g98.h();
                zV = l80.v((vj8) g98.w(vj8Var3, r98Var, z88VarH), i, x2VarC, true);
            }
            g98.l(z88VarH, r98Var);
        } while (!zV);
        int size2 = size - r98Var.size();
        if (size2 > 0) {
            this.Z = l80.Y(this.X);
            this.h0 -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        l80.o0(i, this.h0);
        a();
        int i2 = i + this.Y;
        r98 r98Var = this.X;
        Object obj2 = r98Var.set(i2, obj);
        this.Z = l80.Y(r98Var);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.h0;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (i < 0 || i > i2 || i2 > this.h0) {
            qt6.a("fromIndex or toIndex are out of bounds");
        }
        a();
        int i3 = this.Y;
        return new oq8(this.X, i + i3, i2 + i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return l6a.C(this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return l6a.D(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        a();
        int i2 = this.Y + i;
        r98 r98Var = this.X;
        r98Var.add(i2, obj);
        this.h0++;
        this.Z = l80.Y(r98Var);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.h0, collection);
    }
}
