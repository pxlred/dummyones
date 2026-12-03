package defpackage;

import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l2 extends c2 implements ListIterator {
    public final /* synthetic */ m2 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(m2 m2Var, int i) {
        super(m2Var, ((List) m2Var.Y).listIterator(i));
        this.i0 = m2Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        m2 m2Var = this.i0;
        boolean zIsEmpty = m2Var.isEmpty();
        b().add(obj);
        m2Var.j0.j0++;
        if (zIsEmpty) {
            m2Var.a();
        }
    }

    public final ListIterator b() {
        a();
        return (ListIterator) this.Y;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return b().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return b().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return b().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return b().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        b().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(m2 m2Var) {
        super(m2Var);
        this.i0 = m2Var;
    }
}
