package defpackage;

import java.util.ArrayDeque;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j14 implements Iterator {
    public Iterator X;
    public Iterator Y;
    public Iterator Z;
    public ArrayDeque h0;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it;
        while (true) {
            Iterator it2 = this.Y;
            it2.getClass();
            if (it2.hasNext()) {
                return true;
            }
            while (true) {
                Iterator it3 = this.Z;
                if (it3 != null && it3.hasNext()) {
                    it = this.Z;
                    break;
                }
                ArrayDeque arrayDeque = this.h0;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    break;
                }
                this.Z = (Iterator) this.h0.removeFirst();
            }
            it = null;
            this.Z = it;
            if (it == null) {
                return false;
            }
            Iterator it4 = (Iterator) it.next();
            this.Y = it4;
            if (it4 instanceof j14) {
                j14 j14Var = (j14) it4;
                this.Y = j14Var.Y;
                ArrayDeque arrayDeque2 = this.h0;
                if (arrayDeque2 == null) {
                    arrayDeque2 = new ArrayDeque();
                    this.h0 = arrayDeque2;
                }
                arrayDeque2.addFirst(this.Z);
                if (j14Var.h0 != null) {
                    while (!j14Var.h0.isEmpty()) {
                        this.h0.addFirst((Iterator) j14Var.h0.removeLast());
                    }
                }
                this.Z = j14Var.Z;
            }
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            ju1.p();
            return null;
        }
        Iterator it = this.Y;
        this.X = it;
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        Iterator it = this.X;
        if (it == null) {
            qi0.p("no calls to next() since the last call to remove()");
        } else {
            it.remove();
            this.X = null;
        }
    }
}
