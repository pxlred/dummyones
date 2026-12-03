package defpackage;

import java.util.AbstractList;
import java.util.ListIterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pb3 implements ListIterator, o44 {
    public final /* synthetic */ byte X;
    public int Y;
    public int Z;
    public int h0;
    public final Object i0;

    public pb3(jk4 jk4Var, int i) {
        this.X = (byte) 2;
        this.i0 = jk4Var;
        this.Y = i;
        this.Z = -1;
        this.h0 = ((AbstractList) jk4Var).modCount;
    }

    public void a() {
        if (((AbstractList) ((ik4) this.i0).i0).modCount == this.h0) {
            return;
        }
        qi0.i();
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        byte b = this.X;
        Object obj2 = this.i0;
        switch (b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                a();
                ik4 ik4Var = (ik4) obj2;
                int i = this.Y;
                this.Y = i + 1;
                ik4Var.add(i, obj);
                this.Z = -1;
                this.h0 = ((AbstractList) ik4Var).modCount;
                return;
            default:
                b();
                jk4 jk4Var = (jk4) obj2;
                int i2 = this.Y;
                this.Y = i2 + 1;
                jk4Var.add(i2, obj);
                this.Z = -1;
                this.h0 = ((AbstractList) jk4Var).modCount;
                return;
        }
    }

    public void b() {
        if (((AbstractList) ((jk4) this.i0)).modCount == this.h0) {
            return;
        }
        qi0.i();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        byte b = this.X;
        Object obj = this.i0;
        switch (b) {
            case 0:
                if (this.Y < this.h0) {
                    break;
                }
                break;
            case 1:
                if (this.Y < ((ik4) obj).Z) {
                    break;
                }
                break;
            default:
                if (this.Y < ((jk4) obj).Y) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.X) {
            case 0:
                if (this.Y > this.Z) {
                }
                break;
            case 1:
                if (this.Y > 0) {
                }
                break;
            default:
                if (this.Y > 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.X;
        Object obj = this.i0;
        switch (b) {
            case 0:
                lq5 lq5Var = ((rb3) obj).X;
                int i = this.Y;
                this.Y = i + 1;
                Object objG = lq5Var.g(i);
                objG.getClass();
                break;
            case 1:
                a();
                int i2 = this.Y;
                ik4 ik4Var = (ik4) obj;
                if (i2 >= ik4Var.Z) {
                    ju1.p();
                    break;
                } else {
                    this.Y = i2 + 1;
                    this.Z = i2;
                    break;
                }
            default:
                b();
                int i3 = this.Y;
                jk4 jk4Var = (jk4) obj;
                if (i3 >= jk4Var.Y) {
                    ju1.p();
                    break;
                } else {
                    this.Y = i3 + 1;
                    this.Z = i3;
                    break;
                }
        }
        return null;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.X) {
        }
        return this.Y;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.X;
        Object obj = this.i0;
        switch (b) {
            case 0:
                lq5 lq5Var = ((rb3) obj).X;
                int i = this.Y - 1;
                this.Y = i;
                Object objG = lq5Var.g(i);
                objG.getClass();
                break;
            case 1:
                a();
                int i2 = this.Y;
                if (i2 <= 0) {
                    ju1.p();
                    break;
                } else {
                    int i3 = i2 - 1;
                    this.Y = i3;
                    this.Z = i3;
                    ik4 ik4Var = (ik4) obj;
                    break;
                }
            default:
                b();
                int i4 = this.Y;
                if (i4 <= 0) {
                    ju1.p();
                    break;
                } else {
                    int i5 = i4 - 1;
                    this.Y = i5;
                    this.Z = i5;
                    break;
                }
        }
        return null;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i;
        switch (this.X) {
            case 0:
                return (this.Y - this.Z) - 1;
            case 1:
                i = this.Y;
                break;
            default:
                i = this.Y;
                break;
        }
        return i - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        byte b = this.X;
        Object obj = this.i0;
        switch (b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                ik4 ik4Var = (ik4) obj;
                a();
                int i = this.Z;
                if (i == -1) {
                    qi0.p("Call next() or previous() before removing element from the iterator.");
                    return;
                }
                ik4Var.b(i);
                this.Y = this.Z;
                this.Z = -1;
                this.h0 = ((AbstractList) ik4Var).modCount;
                return;
            default:
                jk4 jk4Var = (jk4) obj;
                b();
                int i2 = this.Z;
                if (i2 == -1) {
                    qi0.p("Call next() or previous() before removing element from the iterator.");
                    return;
                }
                jk4Var.b(i2);
                this.Y = this.Z;
                this.Z = -1;
                this.h0 = ((AbstractList) jk4Var).modCount;
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        byte b = this.X;
        Object obj2 = this.i0;
        switch (b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                a();
                int i = this.Z;
                if (i != -1) {
                    ((ik4) obj2).set(i, obj);
                    return;
                } else {
                    qi0.p("Call next() or previous() before replacing element from the iterator.");
                    return;
                }
            default:
                b();
                int i2 = this.Z;
                if (i2 != -1) {
                    ((jk4) obj2).set(i2, obj);
                    return;
                } else {
                    qi0.p("Call next() or previous() before replacing element from the iterator.");
                    return;
                }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public pb3(rb3 rb3Var, int i, int i2) {
        this(rb3Var, (i2 & 1) != 0 ? 0 : i, 0, rb3Var.X.b);
        this.X = (byte) 0;
    }

    public pb3(rb3 rb3Var, int i, int i2, int i3) {
        this.X = (byte) 0;
        this.i0 = rb3Var;
        this.Y = i;
        this.Z = i2;
        this.h0 = i3;
    }

    public pb3(ik4 ik4Var, int i) {
        this.X = (byte) 1;
        this.i0 = ik4Var;
        this.Y = i;
        this.Z = -1;
        this.h0 = ((AbstractList) ik4Var).modCount;
    }
}
