package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class m2 extends k2 implements List {
    public final /* synthetic */ o2 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(o2 o2Var, Object obj, List list, k2 k2Var) {
        super(o2Var, obj, list, k2Var);
        this.j0 = o2Var;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        b();
        boolean zIsEmpty = this.Y.isEmpty();
        ((List) this.Y).add(i, obj);
        this.j0.j0++;
        if (zIsEmpty) {
            a();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.Y).addAll(i, collection);
        if (zAddAll) {
            this.j0.j0 += this.Y.size() - size;
            if (size == 0) {
                a();
            }
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final Object get(int i) {
        b();
        return ((List) this.Y).get(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        b();
        return ((List) this.Y).indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        b();
        return ((List) this.Y).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        b();
        return new l2(this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        b();
        Object objRemove = ((List) this.Y).remove(i);
        o2 o2Var = this.j0;
        o2Var.j0--;
        c();
        return objRemove;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        b();
        return ((List) this.Y).set(i, obj);
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        b();
        List listSubList = ((List) this.Y).subList(i, i2);
        k2 k2Var = this.Z;
        if (k2Var == null) {
            k2Var = this;
        }
        boolean z = listSubList instanceof RandomAccess;
        o2 o2Var = this.j0;
        Object obj = this.X;
        return z ? new h2(o2Var, obj, listSubList, k2Var) : new m2(o2Var, obj, listSubList, k2Var);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        b();
        return new l2(this, i);
    }
}
