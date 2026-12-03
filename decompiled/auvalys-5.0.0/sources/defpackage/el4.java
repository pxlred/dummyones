package defpackage;

import java.util.AbstractList;
import java.util.ListIterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class el4 extends vd9 implements ListIterator {
    public final /* synthetic */ byte Y;
    public final /* synthetic */ AbstractList Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ el4(AbstractList abstractList, ListIterator listIterator, byte b) {
        super(listIterator);
        this.Y = b;
        this.Z = abstractList;
    }

    @Override // defpackage.vd9
    public final Object a(Object obj) {
        byte b = this.Y;
        AbstractList abstractList = this.Z;
        switch (b) {
            case 0:
                return ((fl4) abstractList).Y.apply(obj);
            default:
                return ((gl4) abstractList).Y.apply(obj);
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.X).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.X).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return a(((ListIterator) this.X).previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.X).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
