package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n73 implements Iterator, o44 {
    public final o78 X;
    public final int Y;
    public int Z;
    public final int h0;

    public n73(o78 o78Var, int i, int i2) {
        this.X = o78Var;
        this.Y = i2;
        this.Z = i;
        this.h0 = o78Var.l0;
        if (o78Var.k0) {
            q78.e();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.Z < this.Y;
    }

    @Override // java.util.Iterator
    public final Object next() {
        o78 o78Var = this.X;
        int i = o78Var.l0;
        int i2 = this.h0;
        if (i != i2) {
            q78.e();
        }
        int i3 = this.Z;
        this.Z = o78Var.X[(i3 * 5) + 3] + i3;
        return new p78(o78Var, i3, i2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
