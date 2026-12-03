package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gz7 extends jz7 {
    public final /* synthetic */ byte Y;
    public final /* synthetic */ Set Z;
    public final /* synthetic */ Set h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gz7(Set set, Set set2, byte b) {
        super((byte) 1);
        this.Y = b;
        this.Z = set;
        this.h0 = set2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.Y;
        Set set = this.h0;
        Set set2 = this.Z;
        switch (b) {
            case 0:
                if (set2.contains(obj) && set.contains(obj)) {
                    break;
                }
                break;
            default:
                if (set2.contains(obj) && !((b68) set).h0.equals(obj)) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.Y) {
            case 0:
                return this.Z.containsAll(collection) && this.h0.containsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        byte b = this.Y;
        Set set = this.Z;
        Set set2 = this.h0;
        switch (b) {
            case 0:
                return Collections.disjoint(set2, set);
            default:
                return ((b68) set2).containsAll(set);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.Y) {
            case 0:
                return new g14(this);
            default:
                return new g14(this, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.Y;
        Set set = this.h0;
        Set set2 = this.Z;
        int i = 0;
        switch (b) {
            case 0:
                Iterator it = set2.iterator();
                while (it.hasNext()) {
                    if (set.contains(it.next())) {
                        i++;
                    }
                }
                break;
            default:
                Iterator it2 = set2.iterator();
                while (it2.hasNext()) {
                    if (!((b68) set).h0.equals(it2.next())) {
                        i++;
                    }
                }
                break;
        }
        return i;
    }
}
