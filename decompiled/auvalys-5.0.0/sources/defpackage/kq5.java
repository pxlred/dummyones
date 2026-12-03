package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kq5 implements List, p44 {
    public final /* synthetic */ byte X;
    public final List Y;
    public final int Z;
    public int h0;

    public /* synthetic */ kq5(List list, int i, int i2, byte b) {
        this.X = b;
        this.Y = list;
        this.Z = i;
        this.h0 = i2;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        byte b = this.X;
        int i2 = this.Z;
        List list = this.Y;
        switch (b) {
            case 0:
                list.add(i + i2, obj);
                this.h0++;
                break;
            default:
                list.add(i + i2, obj);
                this.h0++;
                break;
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        byte b = this.X;
        int i2 = this.Z;
        List list = this.Y;
        switch (b) {
            case 0:
                collection.getClass();
                list.addAll(i + i2, collection);
                this.h0 = collection.size() + this.h0;
                if (collection.size() > 0) {
                    break;
                }
                break;
            default:
                list.addAll(i + i2, collection);
                int size = collection.size();
                this.h0 += size;
                if (size > 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        byte b = this.X;
        List list = this.Y;
        int i = this.Z;
        switch (b) {
            case 0:
                int i2 = this.h0 - 1;
                if (i <= i2) {
                    while (true) {
                        list.remove(i2);
                        if (i2 != i) {
                            i2--;
                        }
                    }
                }
                this.h0 = i;
                break;
            default:
                int i3 = this.h0 - 1;
                if (i <= i3) {
                    while (true) {
                        list.remove(i3);
                        if (i3 != i) {
                            i3--;
                        }
                    }
                }
                this.h0 = i;
                break;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.X;
        List list = this.Y;
        int i = this.Z;
        switch (b) {
            case 0:
                int i2 = this.h0;
                while (i < i2) {
                    if (tt3.o0(list.get(i), obj)) {
                        break;
                    } else {
                        i++;
                    }
                }
                break;
            default:
                int i3 = this.h0;
                while (i < i3) {
                    if (tt3.o0(list.get(i), obj)) {
                        break;
                    } else {
                        i++;
                    }
                }
                break;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.X) {
            case 0:
                collection.getClass();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!contains(it.next())) {
                        break;
                    }
                }
                break;
            default:
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!contains(it2.next())) {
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
        int i2 = this.Z;
        List list = this.Y;
        switch (b) {
            case 0:
                kx5.a(i, this);
                break;
            default:
                er5.a(i, this);
                break;
        }
        return list.get(i + i2);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        byte b = this.X;
        List list = this.Y;
        int i = this.Z;
        switch (b) {
            case 0:
                int i2 = this.h0;
                for (int i3 = i; i3 < i2; i3++) {
                    if (tt3.o0(list.get(i3), obj)) {
                        return i3 - i;
                    }
                }
                return -1;
            default:
                int i4 = this.h0;
                for (int i5 = i; i5 < i4; i5++) {
                    if (tt3.o0(list.get(i5), obj)) {
                        return i5 - i;
                    }
                }
                return -1;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        switch (this.X) {
            case 0:
                if (this.h0 == this.Z) {
                }
                break;
            default:
                if (this.h0 == this.Z) {
                }
                break;
        }
        return false;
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
        byte b = this.X;
        List list = this.Y;
        int i = this.Z;
        switch (b) {
            case 0:
                int i2 = this.h0 - 1;
                if (i <= i2) {
                    while (!tt3.o0(list.get(i2), obj)) {
                        if (i2 == i) {
                            break;
                        } else {
                            i2--;
                        }
                    }
                    break;
                }
                break;
            default:
                int i3 = this.h0 - 1;
                if (i <= i3) {
                    while (!tt3.o0(list.get(i3), obj)) {
                        if (i3 == i) {
                            break;
                        } else {
                            i3--;
                        }
                    }
                    break;
                }
                break;
        }
        return -1;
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

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        byte b = this.X;
        int i = this.Z;
        List list = this.Y;
        switch (b) {
            case 0:
                int i2 = this.h0;
                while (i < i2) {
                    if (tt3.o0(list.get(i), obj)) {
                        list.remove(i);
                        this.h0--;
                        break;
                    } else {
                        i++;
                    }
                }
                break;
            default:
                int i3 = this.h0;
                while (i < i3) {
                    if (tt3.o0(list.get(i), obj)) {
                        list.remove(i);
                        this.h0--;
                        break;
                    } else {
                        i++;
                    }
                }
                break;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.X) {
            case 0:
                collection.getClass();
                int i = this.h0;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    remove(it.next());
                }
                if (i != this.h0) {
                    break;
                }
                break;
            default:
                int i2 = this.h0;
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    remove(it2.next());
                }
                if (i2 != this.h0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        byte b = this.X;
        int i = this.Z;
        List list = this.Y;
        switch (b) {
            case 0:
                collection.getClass();
                int i2 = this.h0;
                int i3 = i2 - 1;
                if (i <= i3) {
                    while (true) {
                        if (!collection.contains(list.get(i3))) {
                            list.remove(i3);
                            this.h0--;
                        }
                        if (i3 != i) {
                            i3--;
                        }
                    }
                }
                if (i2 != this.h0) {
                    break;
                }
                break;
            default:
                int i4 = this.h0;
                int i5 = i4 - 1;
                if (i <= i5) {
                    while (true) {
                        if (!collection.contains(list.get(i5))) {
                            list.remove(i5);
                            this.h0--;
                        }
                        if (i5 != i) {
                            i5--;
                        }
                    }
                }
                if (i4 != this.h0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        byte b = this.X;
        int i2 = this.Z;
        List list = this.Y;
        switch (b) {
            case 0:
                kx5.a(i, this);
                break;
            default:
                er5.a(i, this);
                break;
        }
        return list.set(i + i2, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        int i;
        int i2;
        switch (this.X) {
            case 0:
                i = this.h0;
                i2 = this.Z;
                break;
            default:
                i = this.h0;
                i2 = this.Z;
                break;
        }
        return i - i2;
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
    public final boolean add(Object obj) {
        byte b = this.X;
        List list = this.Y;
        switch (b) {
            case 0:
                int i = this.h0;
                this.h0 = i + 1;
                list.add(i, obj);
                break;
            default:
                int i2 = this.h0;
                this.h0 = i2 + 1;
                list.add(i2, obj);
                break;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        byte b = this.X;
        List list = this.Y;
        switch (b) {
            case 0:
                collection.getClass();
                list.addAll(this.h0, collection);
                this.h0 = collection.size() + this.h0;
                if (collection.size() > 0) {
                    break;
                }
                break;
            default:
                list.addAll(this.h0, collection);
                int size = collection.size();
                this.h0 += size;
                if (size > 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.List
    public final Object remove(int i) {
        byte b = this.X;
        int i2 = this.Z;
        List list = this.Y;
        switch (b) {
            case 0:
                kx5.a(i, this);
                this.h0--;
                return list.remove(i + i2);
            default:
                er5.a(i, this);
                this.h0--;
                return list.remove(i + i2);
        }
    }
}
