package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yh0 implements Iterator {
    public int X = 0;
    public final int Y;
    public final /* synthetic */ bi0 Z;

    public yh0(bi0 bi0Var) {
        this.Z = bi0Var;
        this.Y = bi0Var.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.X < this.Y;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.X;
        if (i < this.Y) {
            this.X = i + 1;
            return Byte.valueOf(this.Z.g(i));
        }
        ju1.p();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
