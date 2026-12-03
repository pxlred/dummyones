package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oy4 implements Iterable, o44 {
    public final long X;
    public final long Y;

    public oy4(long j, long j2) {
        this.X = j;
        if (j < j2) {
            long j3 = j2 % 1;
            long j4 = j % 1;
            long j5 = ((j3 < 0 ? j3 + 1 : j3) - (j4 < 0 ? j4 + 1 : j4)) % 1;
            j2 -= j5 < 0 ? j5 + 1 : j5;
        }
        this.Y = j2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof oy4)) {
            return false;
        }
        if (isEmpty() && ((oy4) obj).isEmpty()) {
            return true;
        }
        oy4 oy4Var = (oy4) obj;
        return this.X == oy4Var.X && this.Y == oy4Var.Y;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return Long.hashCode(this.Y) + (Long.hashCode(this.X) * 31);
    }

    public final boolean isEmpty() {
        return this.X > this.Y;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new ny4(this.X, this.Y);
    }

    public final String toString() {
        return this.X + ".." + this.Y;
    }
}
