package defpackage;

import java.util.ListIterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v1 extends u1 implements ListIterator {
    public final /* synthetic */ x1 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(x1 x1Var, int i) {
        super(x1Var, (byte) 0);
        this.h0 = x1Var;
        int iA = x1Var.a();
        if (i < 0 || i > iA) {
            ju1.m(u06.j(i, iA, "index: ", ", size: "));
            throw null;
        }
        this.Y = i;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.Y > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.Y;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            ju1.p();
            return null;
        }
        int i = this.Y - 1;
        this.Y = i;
        return this.h0.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.Y - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
