package defpackage;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c65 extends AbstractCollection implements Collection, p44 {
    public final /* synthetic */ byte X;
    public final Object Y;

    public /* synthetic */ c65(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.X) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        switch (this.X) {
            case 0:
                collection.getClass();
                throw new UnsupportedOperationException();
            default:
                return super.addAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                ((a65) obj).clear();
                break;
            default:
                ((vb6) obj).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.X;
        Object obj2 = this.Y;
        switch (b) {
            case 0:
                return ((a65) obj2).containsValue(obj);
            default:
                return ((vb6) obj2).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.X) {
            case 0:
                return ((a65) this.Y).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                return new x55((a65) obj, (byte) 2);
            default:
                vb6 vb6Var = (vb6) obj;
                vf9[] vf9VarArr = new vf9[8];
                for (int i = 0; i < 8; i++) {
                    vf9VarArr[i] = new wf9((byte) 2);
                }
                return new zb6(vb6Var, vf9VarArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.X) {
            case 0:
                a65 a65Var = (a65) this.Y;
                a65Var.c();
                int iH = a65Var.h(obj);
                if (iH < 0) {
                    return false;
                }
                a65Var.k(iH);
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.X) {
            case 0:
                collection.getClass();
                ((a65) this.Y).c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.X) {
            case 0:
                collection.getClass();
                ((a65) this.Y).c();
                break;
        }
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                return ((a65) obj).m0;
            default:
                return ((vb6) obj).j0;
        }
    }
}
