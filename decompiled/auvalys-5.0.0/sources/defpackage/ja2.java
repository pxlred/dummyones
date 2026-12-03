package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ja2 implements Iterator, o44 {
    public final /* synthetic */ byte X = 1;
    public final Iterator Y;
    public int Z;

    public ja2(zx8 zx8Var) {
        this.Z = zx8Var.b;
        this.Y = zx8Var.a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.X;
        Iterator it = this.Y;
        switch (b) {
            case 0:
                break;
            case 1:
                return it.hasNext();
            default:
                return this.Z > 0 && it.hasNext();
        }
        while (this.Z > 0 && it.hasNext()) {
            it.next();
            this.Z--;
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.X;
        Iterator it = this.Y;
        switch (b) {
            case 0:
                break;
            case 1:
                int i = this.Z;
                this.Z = i + 1;
                if (i >= 0) {
                    return new xo3(i, it.next());
                }
                r55.l0();
                throw null;
            default:
                int i2 = this.Z;
                if (i2 != 0) {
                    this.Z = i2 - 1;
                    return it.next();
                }
                ju1.p();
                return null;
        }
        while (this.Z > 0 && it.hasNext()) {
            it.next();
            this.Z--;
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.X) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public ja2(Iterator it) {
        it.getClass();
        this.Y = it;
    }

    public ja2(ka2 ka2Var) {
        this.Y = ka2Var.a.iterator();
        this.Z = ka2Var.b;
    }
}
