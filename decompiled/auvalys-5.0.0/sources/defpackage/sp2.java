package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sp2 implements Iterator, o44 {
    public final Iterator X;
    public int Y = -1;
    public Object Z;
    public final /* synthetic */ tp2 h0;

    public sp2(tp2 tp2Var) {
        this.h0 = tp2Var;
        this.X = tp2Var.a.iterator();
    }

    public final void a() {
        Object next;
        tp2 tp2Var;
        do {
            Iterator it = this.X;
            if (!it.hasNext()) {
                this.Y = 0;
                return;
            } else {
                next = it.next();
                tp2Var = this.h0;
            }
        } while (((Boolean) tp2Var.c.b(next)).booleanValue() != tp2Var.b);
        this.Z = next;
        this.Y = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.Y == -1) {
            a();
        }
        return this.Y == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.Y == -1) {
            a();
        }
        if (this.Y == 0) {
            ju1.p();
            return null;
        }
        Object obj = this.Z;
        this.Z = null;
        this.Y = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
