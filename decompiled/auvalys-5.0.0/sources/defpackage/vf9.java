package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class vf9 implements Iterator, o44 {
    public Object[] X = uf9.e.d;
    public int Y;
    public int Z;

    public final void a(Object[] objArr, int i, int i2) {
        this.X = objArr;
        this.Y = i;
        this.Z = i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.Z < this.Y;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
