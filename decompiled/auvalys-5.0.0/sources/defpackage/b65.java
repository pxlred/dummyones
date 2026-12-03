package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b65 extends v2 {
    public final /* synthetic */ byte X;
    public final a65 Y;

    public /* synthetic */ b65(a65 a65Var, byte b) {
        this.X = b;
        this.Y = a65Var;
    }

    @Override // defpackage.v2
    public final int a() {
        byte b = this.X;
        a65 a65Var = this.Y;
        switch (b) {
        }
        return a65Var.m0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.X) {
            case 0:
                ((Map.Entry) obj).getClass();
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        byte b = this.X;
        collection.getClass();
        switch (b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.X;
        a65 a65Var = this.Y;
        switch (b) {
            case 0:
                a65Var.clear();
                break;
            default:
                a65Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.X;
        a65 a65Var = this.Y;
        switch (b) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                int iG = a65Var.g(entry.getKey());
                if (iG < 0) {
                    return false;
                }
                Object[] objArr = a65Var.Y;
                objArr.getClass();
                return tt3.o0(objArr[iG], entry.getValue());
            default:
                return a65Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.X) {
            case 0:
                collection.getClass();
                return this.Y.e(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        byte b = this.X;
        a65 a65Var = this.Y;
        switch (b) {
        }
        return a65Var.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.X;
        a65 a65Var = this.Y;
        switch (b) {
            case 0:
                return new x55(a65Var, (byte) 0);
            default:
                return new x55(a65Var, (byte) 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.X;
        a65 a65Var = this.Y;
        switch (b) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    a65Var.c();
                    int iG = a65Var.g(entry.getKey());
                    if (iG >= 0) {
                        Object[] objArr = a65Var.Y;
                        objArr.getClass();
                        if (tt3.o0(objArr[iG], entry.getValue())) {
                            a65Var.k(iG);
                            break;
                        }
                    }
                }
                break;
            default:
                a65Var.c();
                int iG2 = a65Var.g(obj);
                if (iG2 >= 0) {
                    a65Var.k(iG2);
                    break;
                } else {
                    break;
                }
        }
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        byte b = this.X;
        a65 a65Var = this.Y;
        collection.getClass();
        switch (b) {
            case 0:
                a65Var.c();
                break;
            default:
                a65Var.c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        byte b = this.X;
        a65 a65Var = this.Y;
        collection.getClass();
        switch (b) {
            case 0:
                a65Var.c();
                break;
            default:
                a65Var.c();
                break;
        }
        return super.retainAll(collection);
    }
}
