package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r98 implements Parcelable, yj8, List, RandomAccess, p44 {
    public static final Parcelable.Creator<r98> CREATOR = new q98();
    public vj8 X;

    public r98(x2 x2Var) {
        z88 z88VarH = g98.h();
        vj8 vj8Var = new vj8(z88VarH.g(), x2Var);
        if (!(z88VarH instanceof h53)) {
            vj8Var.b = new vj8(1L, x2Var);
        }
        this.X = vj8Var;
    }

    @Override // defpackage.yj8
    public final bk8 a() {
        return this.X;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i;
        x2 x2Var;
        z88 z88VarH;
        boolean zV;
        do {
            synchronized (l80.u) {
                vj8 vj8Var = this.X;
                vj8Var.getClass();
                vj8 vj8Var2 = (vj8) g98.g(vj8Var, this);
                i = vj8Var2.d;
                x2Var = vj8Var2.c;
            }
            x2Var.getClass();
            x2 x2VarC = x2Var.c(obj);
            if (x2VarC.equals(x2Var)) {
                return false;
            }
            vj8 vj8Var3 = this.X;
            vj8Var3.getClass();
            synchronized (g98.c) {
                z88VarH = g98.h();
                zV = l80.v((vj8) g98.w(vj8Var3, this, z88VarH), i, x2VarC, true);
            }
            g98.l(z88VarH, this);
        } while (!zV);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i;
        x2 x2Var;
        z88 z88VarH;
        boolean zV;
        do {
            synchronized (l80.u) {
                vj8 vj8Var = this.X;
                vj8Var.getClass();
                vj8 vj8Var2 = (vj8) g98.g(vj8Var, this);
                i = vj8Var2.d;
                x2Var = vj8Var2.c;
            }
            x2Var.getClass();
            x2 x2VarE = x2Var.e(collection);
            if (tt3.o0(x2VarE, x2Var)) {
                return false;
            }
            vj8 vj8Var3 = this.X;
            vj8Var3.getClass();
            synchronized (g98.c) {
                z88VarH = g98.h();
                zV = l80.v((vj8) g98.w(vj8Var3, this, z88VarH), i, x2VarE, true);
            }
            g98.l(z88VarH, this);
        } while (!zV);
        return true;
    }

    public final void c(int i, int i2) {
        int i3;
        x2 x2Var;
        z88 z88VarH;
        boolean zV;
        do {
            synchronized (l80.u) {
                vj8 vj8Var = this.X;
                vj8Var.getClass();
                vj8 vj8Var2 = (vj8) g98.g(vj8Var, this);
                i3 = vj8Var2.d;
                x2Var = vj8Var2.c;
            }
            x2Var.getClass();
            ec6 ec6VarF = x2Var.f();
            ec6VarF.subList(i, i2).clear();
            x2 x2VarC = ec6VarF.c();
            if (tt3.o0(x2VarC, x2Var)) {
                return;
            }
            vj8 vj8Var3 = this.X;
            vj8Var3.getClass();
            synchronized (g98.c) {
                z88VarH = g98.h();
                zV = l80.v((vj8) g98.w(vj8Var3, this, z88VarH), i3, x2VarC, true);
            }
            g98.l(z88VarH, this);
        } while (!zV);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        z88 z88VarH;
        vj8 vj8Var = this.X;
        vj8Var.getClass();
        synchronized (g98.c) {
            z88VarH = g98.h();
            vj8 vj8Var2 = (vj8) g98.w(vj8Var, this, z88VarH);
            synchronized (l80.u) {
                vj8Var2.c = y78.Y;
                vj8Var2.d++;
                vj8Var2.e++;
            }
        }
        g98.l(z88VarH, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return l80.W(this).c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return l80.W(this).c.containsAll(collection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.yj8
    public final void e(bk8 bk8Var) {
        bk8Var.b = this.X;
        this.X = (vj8) bk8Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return l80.W(this).c.get(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return l80.W(this).c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return l80.W(this).c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return l80.W(this).c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new uj8(this, 0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i;
        x2 x2Var;
        z88 z88VarH;
        boolean zV;
        do {
            synchronized (l80.u) {
                vj8 vj8Var = this.X;
                vj8Var.getClass();
                vj8 vj8Var2 = (vj8) g98.g(vj8Var, this);
                i = vj8Var2.d;
                x2Var = vj8Var2.c;
            }
            x2Var.getClass();
            int iIndexOf = x2Var.indexOf(obj);
            x2 x2VarH = iIndexOf != -1 ? x2Var.h(iIndexOf) : x2Var;
            if (x2VarH.equals(x2Var)) {
                return false;
            }
            vj8 vj8Var3 = this.X;
            vj8Var3.getClass();
            synchronized (g98.c) {
                z88VarH = g98.h();
                zV = l80.v((vj8) g98.w(vj8Var3, this, z88VarH), i, x2VarH, true);
            }
            g98.l(z88VarH, this);
        } while (!zV);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i;
        x2 x2Var;
        z88 z88VarH;
        boolean zV;
        do {
            synchronized (l80.u) {
                vj8 vj8Var = this.X;
                vj8Var.getClass();
                vj8 vj8Var2 = (vj8) g98.g(vj8Var, this);
                i = vj8Var2.d;
                x2Var = vj8Var2.c;
            }
            x2Var.getClass();
            x2 x2VarG = x2Var.g(new w2(collection, (byte) 0));
            if (tt3.o0(x2VarG, x2Var)) {
                return false;
            }
            vj8 vj8Var3 = this.X;
            vj8Var3.getClass();
            synchronized (g98.c) {
                z88VarH = g98.h();
                zV = l80.v((vj8) g98.w(vj8Var3, this, z88VarH), i, x2VarG, true);
            }
            g98.l(z88VarH, this);
        } while (!zV);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return l80.g0(this, new w2(collection, (byte) 2));
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        int i2;
        x2 x2Var;
        z88 z88VarH;
        boolean zV;
        Object obj2 = get(i);
        do {
            synchronized (l80.u) {
                vj8 vj8Var = this.X;
                vj8Var.getClass();
                vj8 vj8Var2 = (vj8) g98.g(vj8Var, this);
                i2 = vj8Var2.d;
                x2Var = vj8Var2.c;
            }
            x2Var.getClass();
            x2 x2VarI = x2Var.i(i, obj);
            if (x2VarI.equals(x2Var)) {
                break;
            }
            vj8 vj8Var3 = this.X;
            vj8Var3.getClass();
            synchronized (g98.c) {
                z88VarH = g98.h();
                zV = l80.v((vj8) g98.w(vj8Var3, this, z88VarH), i2, x2VarI, false);
            }
            g98.l(z88VarH, this);
        } while (!zV);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return l80.W(this).c.a();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (!(i >= 0 && i <= i2 && i2 <= size())) {
            qt6.a("fromIndex or toIndex are out of bounds");
        }
        return new oq8(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return l6a.C(this);
    }

    public final String toString() {
        vj8 vj8Var = this.X;
        vj8Var.getClass();
        return "SnapshotStateList(value=" + ((vj8) g98.g(vj8Var, this)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        x2 x2Var = l80.W(this).c;
        int iA = x2Var.a();
        parcel.writeInt(iA);
        for (int i2 = 0; i2 < iA; i2++) {
            parcel.writeValue(x2Var.get(i2));
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return l6a.D(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new uj8(this, i);
    }

    public r98() {
        this(y78.Y);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2;
        x2 x2Var;
        z88 z88VarH;
        boolean zV;
        do {
            synchronized (l80.u) {
                vj8 vj8Var = this.X;
                vj8Var.getClass();
                vj8 vj8Var2 = (vj8) g98.g(vj8Var, this);
                i2 = vj8Var2.d;
                x2Var = vj8Var2.c;
            }
            x2Var.getClass();
            x2 x2VarB = x2Var.b(i, obj);
            if (x2VarB.equals(x2Var)) {
                return;
            }
            vj8 vj8Var3 = this.X;
            vj8Var3.getClass();
            synchronized (g98.c) {
                z88VarH = g98.h();
                zV = l80.v((vj8) g98.w(vj8Var3, this, z88VarH), i2, x2VarB, true);
            }
            g98.l(z88VarH, this);
        } while (!zV);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return l80.g0(this, new oc(i, (Object) collection, (byte) 11));
    }

    @Override // java.util.List
    public final Object remove(int i) {
        int i2;
        x2 x2Var;
        z88 z88VarH;
        boolean zV;
        Object obj = get(i);
        do {
            synchronized (l80.u) {
                vj8 vj8Var = this.X;
                vj8Var.getClass();
                vj8 vj8Var2 = (vj8) g98.g(vj8Var, this);
                i2 = vj8Var2.d;
                x2Var = vj8Var2.c;
            }
            x2Var.getClass();
            x2 x2VarH = x2Var.h(i);
            if (x2VarH.equals(x2Var)) {
                break;
            }
            vj8 vj8Var3 = this.X;
            vj8Var3.getClass();
            synchronized (g98.c) {
                z88VarH = g98.h();
                zV = l80.v((vj8) g98.w(vj8Var3, this, z88VarH), i2, x2VarH, true);
            }
            g98.l(z88VarH, this);
        } while (!zV);
        return obj;
    }
}
