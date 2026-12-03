package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class r1 implements Iterator, o44 {
    public byte X;
    public Object Y;

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.X;
        if (b == 0) {
            this.X = (byte) 3;
            a();
            return this.X == 1;
        }
        if (b == 1) {
            return true;
        }
        if (b == 2) {
            return false;
        }
        qi0.n("hasNext called when the iterator is in the FAILED state.");
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.X;
        if (b == 1) {
            this.X = (byte) 0;
            return this.Y;
        }
        if (b != 2) {
            this.X = (byte) 3;
            a();
            if (this.X == 1) {
                this.X = (byte) 0;
                return this.Y;
            }
        }
        ju1.p();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
