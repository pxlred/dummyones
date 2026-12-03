package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yb6 implements Iterator, o44 {
    public final /* synthetic */ byte X = 1;
    public final Iterator Y;

    public yb6(vb6 vb6Var) {
        vf9[] vf9VarArr = new vf9[8];
        for (int i = 0; i < 8; i++) {
            vf9VarArr[i] = new xf9(this);
        }
        this.Y = new wb6(vb6Var, vf9VarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.X) {
            case 0:
                return ((wb6) this.Y).Z;
            default:
                return this.Y.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.X) {
            case 0:
                return (Map.Entry) ((wb6) this.Y).next();
            default:
                return (ro9) this.Y.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.X) {
            case 0:
                ((wb6) this.Y).remove();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public yb6(qo9 qo9Var) {
        this.Y = qo9Var.n0.iterator();
    }
}
