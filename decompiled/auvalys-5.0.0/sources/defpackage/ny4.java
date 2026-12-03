package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ny4 implements Iterator, o44 {
    public final long X;
    public boolean Y;
    public long Z;

    public ny4(long j, long j2) {
        this.X = j2;
        boolean z = j <= j2;
        this.Y = z;
        this.Z = z ? j : j2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.Y;
    }

    @Override // java.util.Iterator
    public final Object next() {
        long j = this.Z;
        if (j != this.X) {
            this.Z = 1 + j;
        } else {
            if (!this.Y) {
                ju1.p();
                return null;
            }
            this.Y = false;
        }
        return Long.valueOf(j);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
