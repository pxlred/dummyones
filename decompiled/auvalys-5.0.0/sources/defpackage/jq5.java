package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jq5 implements List, p44 {
    public final /* synthetic */ byte X;
    public final Object Y;

    public /* synthetic */ jq5(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2;
        byte b = this.X;
        Object obj2 = this.Y;
        switch (b) {
            case 0:
                lq5 lq5Var = (lq5) obj2;
                if (i < 0 || i > (i2 = lq5Var.b)) {
                    lq5Var.p(i);
                    throw null;
                }
                int i3 = i2 + 1;
                Object[] objArr = lq5Var.a;
                if (objArr.length < i3) {
                    lq5Var.n(i3, objArr);
                }
                Object[] objArr2 = lq5Var.a;
                int i4 = lq5Var.b;
                if (i != i4) {
                    rt.y0(i + 1, i, i4, objArr2, objArr2);
                }
                objArr2[i] = obj;
                lq5Var.b++;
                return;
            default:
                ((dr5) obj2).a(i, obj);
                return;
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                collection.getClass();
                lq5 lq5Var = (lq5) obj;
                if (i < 0 || i > lq5Var.b) {
                    lq5Var.p(i);
                    throw null;
                }
                int i2 = 0;
                if (collection.isEmpty()) {
                    return false;
                }
                int size = collection.size() + lq5Var.b;
                Object[] objArr = lq5Var.a;
                if (objArr.length < size) {
                    lq5Var.n(size, objArr);
                }
                Object[] objArr2 = lq5Var.a;
                if (i != lq5Var.b) {
                    rt.y0(collection.size() + i, i, lq5Var.b, objArr2, objArr2);
                }
                for (Object obj2 : collection) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        r55.l0();
                        throw null;
                    }
                    objArr2[i2 + i] = obj2;
                    i2 = i3;
                }
                lq5Var.b = collection.size() + lq5Var.b;
                return true;
            default:
                return ((dr5) obj).e(i, collection);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                ((lq5) obj).d();
                break;
            default:
                ((dr5) obj).g();
                break;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.X;
        Object obj2 = this.Y;
        switch (b) {
            case 0:
                return ((lq5) obj2).e(obj);
            default:
                return ((dr5) obj2).h(obj);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                collection.getClass();
                lq5 lq5Var = (lq5) obj;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!lq5Var.e(it.next())) {
                        break;
                    }
                }
                break;
            default:
                dr5 dr5Var = (dr5) obj;
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!dr5Var.h(it2.next())) {
                        break;
                    }
                }
                break;
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                kx5.a(i, this);
                return ((lq5) obj).g(i);
            default:
                er5.a(i, this);
                return ((dr5) obj).X[i];
        }
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        byte b = this.X;
        Object obj2 = this.Y;
        switch (b) {
            case 0:
                return ((lq5) obj2).h(obj);
            default:
                return ((dr5) obj2).i(obj);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                return ((lq5) obj).i();
            default:
                return ((dr5) obj).Z == 0;
        }
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.X) {
            case 0:
                return new iq5(this, 0, (byte) 0);
            default:
                return new iq5(this, 0, (byte) 1);
        }
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i;
        byte b = this.X;
        Object obj2 = this.Y;
        switch (b) {
            case 0:
                lq5 lq5Var = (lq5) obj2;
                Object[] objArr = lq5Var.a;
                int i2 = lq5Var.b;
                if (obj == null) {
                    i = i2 - 1;
                    while (-1 < i) {
                        if (objArr[i] != null) {
                            i--;
                        }
                    }
                    return -1;
                }
                i = i2 - 1;
                while (-1 < i) {
                    if (!obj.equals(objArr[i])) {
                        i--;
                    }
                }
                return -1;
                return i;
            default:
                dr5 dr5Var = (dr5) obj2;
                Object[] objArr2 = dr5Var.X;
                for (int i3 = dr5Var.Z - 1; i3 >= 0; i3--) {
                    if (tt3.o0(obj, objArr2[i3])) {
                        return i3;
                    }
                }
                return -1;
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        switch (this.X) {
            case 0:
                return new iq5(this, 0, (byte) 0);
            default:
                return new iq5(this, 0, (byte) 1);
        }
    }

    @Override // java.util.List
    public final Object remove(int i) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                kx5.a(i, this);
                return ((lq5) obj).l(i);
            default:
                er5.a(i, this);
                return ((dr5) obj).k(i);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                collection.getClass();
                lq5 lq5Var = (lq5) obj;
                int i = lq5Var.b;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    lq5Var.k(it.next());
                }
                if (i == lq5Var.b) {
                    break;
                }
                break;
            default:
                dr5 dr5Var = (dr5) obj;
                if (!collection.isEmpty()) {
                    int i2 = dr5Var.Z;
                    Iterator it2 = collection.iterator();
                    while (it2.hasNext()) {
                        dr5Var.j(it2.next());
                    }
                    if (i2 != dr5Var.Z) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                collection.getClass();
                lq5 lq5Var = (lq5) obj;
                int i = lq5Var.b;
                Object[] objArr = lq5Var.a;
                for (int i2 = i - 1; -1 < i2; i2--) {
                    if (!collection.contains(objArr[i2])) {
                        lq5Var.l(i2);
                    }
                }
                if (i != lq5Var.b) {
                    break;
                }
                break;
            default:
                dr5 dr5Var = (dr5) obj;
                int i3 = dr5Var.Z;
                for (int i4 = i3 - 1; -1 < i4; i4--) {
                    if (!collection.contains(dr5Var.X[i4])) {
                        dr5Var.k(i4);
                    }
                }
                if (i3 != dr5Var.Z) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        byte b = this.X;
        Object obj2 = this.Y;
        switch (b) {
            case 0:
                kx5.a(i, this);
                lq5 lq5Var = (lq5) obj2;
                if (i < 0 || i >= lq5Var.b) {
                    lq5Var.o(i);
                    throw null;
                }
                Object[] objArr = lq5Var.a;
                Object obj3 = objArr[i];
                objArr[i] = obj;
                return obj3;
            default:
                er5.a(i, this);
                Object[] objArr2 = ((dr5) obj2).X;
                Object obj4 = objArr2[i];
                objArr2[i] = obj;
                return obj4;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                return ((lq5) obj).b;
            default:
                return ((dr5) obj).Z;
        }
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        switch (this.X) {
            case 0:
                kx5.b(i, i2, this);
                return new kq5(this, i, i2, (byte) 0);
            default:
                er5.b(i, i2, this);
                return new kq5(this, i, i2, (byte) 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.X) {
            case 0:
                objArr.getClass();
                break;
        }
        return l6a.D(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        switch (this.X) {
        }
        return l6a.C(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        switch (this.X) {
            case 0:
                return new iq5(this, i, (byte) 0);
            default:
                return new iq5(this, i, (byte) 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        byte b = this.X;
        Object obj2 = this.Y;
        switch (b) {
            case 0:
                return ((lq5) obj2).k(obj);
            default:
                return ((dr5) obj2).j(obj);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        byte b = this.X;
        Object obj2 = this.Y;
        switch (b) {
            case 0:
                ((lq5) obj2).a(obj);
                break;
            default:
                ((dr5) obj2).b(obj);
                break;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                collection.getClass();
                lq5 lq5Var = (lq5) obj;
                int i = lq5Var.b;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    lq5Var.a(it.next());
                }
                return i != lq5Var.b;
            default:
                dr5 dr5Var = (dr5) obj;
                return dr5Var.e(dr5Var.Z, collection);
        }
    }
}
