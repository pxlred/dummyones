package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class px7 implements Iterator, o44 {
    public boolean X = true;
    public final /* synthetic */ String Y;

    public px7(String str) {
        this.Y = str;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.X;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.X) {
            this.X = false;
            return this.Y;
        }
        ju1.p();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
