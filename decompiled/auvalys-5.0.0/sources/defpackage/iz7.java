package defpackage;

import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class iz7 extends hz7 implements SortedSet {
    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) this.X).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        Iterator it = this.X.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (this.Y.apply(next)) {
                return next;
            }
        }
        ju1.p();
        return null;
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new iz7(((SortedSet) this.X).headSet(obj), this.Y);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet sortedSetHeadSet = (SortedSet) this.X;
        while (true) {
            Object objLast = sortedSetHeadSet.last();
            if (this.Y.apply(objLast)) {
                return objLast;
            }
            sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
        }
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new iz7(((SortedSet) this.X).subSet(obj, obj2), this.Y);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new iz7(((SortedSet) this.X).tailSet(obj), this.Y);
    }
}
