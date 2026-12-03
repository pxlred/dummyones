package defpackage;

import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xh7 implements ListIterator, o44 {
    public final /* synthetic */ byte X = 1;
    public final Object Y;
    public final /* synthetic */ Object Z;

    public xh7(c75 c75Var, int i) {
        this.Z = c75Var;
        this.Y = ((List) c75Var.Y).listIterator(i81.e1(i, c75Var));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.X) {
            case 0:
                ListIterator listIterator = (ListIterator) this.Y;
                listIterator.add(obj);
                listIterator.previous();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            default:
                if (((yc7) obj).X < ((oq8) this.Z).h0 - 1) {
                }
                break;
        }
        return ((ListIterator) obj).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            default:
                if (((yc7) obj).X >= 0) {
                }
                break;
        }
        return ((ListIterator) obj).hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                return ((ListIterator) obj).previous();
            case 1:
                return ((ListIterator) obj).previous();
            default:
                yc7 yc7Var = (yc7) obj;
                int i = yc7Var.X + 1;
                oq8 oq8Var = (oq8) this.Z;
                l80.o0(i, oq8Var.h0);
                yc7Var.X = i;
                return oq8Var.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        int iPreviousIndex;
        int size;
        byte b = this.X;
        Object obj = this.Z;
        Object obj2 = this.Y;
        switch (b) {
            case 0:
                iPreviousIndex = ((ListIterator) obj2).previousIndex();
                size = ((yh7) obj).size();
                break;
            case 1:
                iPreviousIndex = ((ListIterator) obj2).previousIndex();
                size = ((c75) obj).size();
                break;
            default:
                return ((yc7) obj2).X + 1;
        }
        return (size - 1) - iPreviousIndex;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                return ((ListIterator) obj).next();
            case 1:
                return ((ListIterator) obj).next();
            default:
                yc7 yc7Var = (yc7) obj;
                int i = yc7Var.X;
                oq8 oq8Var = (oq8) this.Z;
                l80.o0(i, oq8Var.h0);
                yc7Var.X = i - 1;
                return oq8Var.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int iNextIndex;
        int size;
        byte b = this.X;
        Object obj = this.Z;
        Object obj2 = this.Y;
        switch (b) {
            case 0:
                iNextIndex = ((ListIterator) obj2).nextIndex();
                size = ((yh7) obj).size();
                break;
            case 1:
                iNextIndex = ((ListIterator) obj2).nextIndex();
                size = ((c75) obj).size();
                break;
            default:
                return ((yc7) obj2).X;
        }
        return (size - 1) - iNextIndex;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.X) {
            case 0:
                ((ListIterator) this.Y).remove();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.X) {
            case 0:
                ((ListIterator) this.Y).set(obj);
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    public xh7(yh7 yh7Var, int i) {
        this.Z = yh7Var;
        this.Y = yh7Var.X.listIterator(i81.e1(i, yh7Var));
    }

    public xh7(yc7 yc7Var, oq8 oq8Var) {
        this.Y = yc7Var;
        this.Z = oq8Var;
    }
}
