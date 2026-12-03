package defpackage;

import java.util.ListIterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uj8 implements ListIterator, o44 {
    public final r98 X;
    public int Y;
    public int Z = -1;
    public x2 h0;
    public int i0;

    public uj8(r98 r98Var, int i) {
        this.X = r98Var;
        this.Y = i - 1;
        this.h0 = l80.W(r98Var).c;
        this.i0 = l80.Y(r98Var);
    }

    public final void a() {
        if (l80.Y(this.X) == this.i0) {
            return;
        }
        qi0.i();
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i = this.Y + 1;
        r98 r98Var = this.X;
        r98Var.add(i, obj);
        this.Z = -1;
        this.Y++;
        this.h0 = l80.W(r98Var).c;
        this.i0 = l80.Y(r98Var);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.Y < this.h0.a() - 1;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.Y >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        int i = this.Y + 1;
        this.Z = i;
        l80.o0(i, this.h0.a());
        Object obj = this.h0.get(i);
        this.Y = i;
        return obj;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.Y + 1;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        l80.o0(this.Y, this.h0.a());
        int i = this.Y;
        this.Z = i;
        this.Y--;
        return this.h0.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.Y;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i = this.Z;
        r98 r98Var = this.X;
        r98Var.remove(i);
        this.Y--;
        this.Z = -1;
        this.h0 = l80.W(r98Var).c;
        this.i0 = l80.Y(r98Var);
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i = this.Z;
        if (i < 0) {
            qi0.p("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
            return;
        }
        r98 r98Var = this.X;
        r98Var.set(i, obj);
        this.h0 = l80.W(r98Var).c;
        this.i0 = l80.Y(r98Var);
    }
}
