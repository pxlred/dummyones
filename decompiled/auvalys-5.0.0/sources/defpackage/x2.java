package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class x2 extends x1 {
    public abstract x2 b(int i, Object obj);

    public abstract x2 c(Object obj);

    @Override // defpackage.u0, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.u0, java.util.Collection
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

    public x2 e(Collection collection) {
        ec6 ec6VarF = f();
        ec6VarF.addAll(collection);
        return ec6VarF.c();
    }

    public abstract ec6 f();

    public abstract x2 g(w2 w2Var);

    public abstract x2 h(int i);

    public abstract x2 i(int i, Object obj);

    @Override // defpackage.x1, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // defpackage.x1, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // defpackage.x1, java.util.List
    public final List subList(int i, int i2) {
        return new em3(this, i, i2);
    }
}
