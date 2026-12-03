package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qr2 implements Iterator, o44 {
    public final Iterator X;
    public Iterator Y;
    public byte Z;
    public final /* synthetic */ rr2 h0;

    public qr2(rr2 rr2Var) {
        this.h0 = rr2Var;
        this.X = rr2Var.a.iterator();
    }

    public final boolean a() {
        Iterator it;
        Iterator it2 = this.Y;
        if (it2 != null && it2.hasNext()) {
            this.Z = (byte) 1;
            return true;
        }
        do {
            Iterator it3 = this.X;
            if (!it3.hasNext()) {
                this.Z = (byte) 2;
                this.Y = null;
                return false;
            }
            Object next = it3.next();
            rr2 rr2Var = this.h0;
            it = (Iterator) rr2Var.c.b(rr2Var.b.b(next));
        } while (!it.hasNext());
        this.Y = it;
        this.Z = (byte) 1;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.Z;
        if (b == 1) {
            return true;
        }
        if (b == 2) {
            return false;
        }
        return a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.Z;
        if (b == 2) {
            ju1.p();
            return null;
        }
        if (b == 0 && !a()) {
            ju1.p();
            return null;
        }
        this.Z = (byte) 0;
        Iterator it = this.Y;
        it.getClass();
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
