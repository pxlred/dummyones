package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a2 implements Iterator {
    public final Iterator X;
    public Object Y = null;
    public Collection Z = null;
    public Iterator h0 = k14.X;
    public final /* synthetic */ o2 i0;
    public final /* synthetic */ byte j0;

    public a2(o2 o2Var, byte b) {
        this.j0 = b;
        this.i0 = o2Var;
        this.X = o2Var.i0.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.X.hasNext() || this.h0.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.h0.hasNext()) {
            Map.Entry entry = (Map.Entry) this.X.next();
            this.Y = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.Z = collection;
            this.h0 = collection.iterator();
        }
        Object obj = this.Y;
        Object next = this.h0.next();
        switch (this.j0) {
            case 0:
                return next;
            default:
                return new am3(obj, next);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.h0.remove();
        Collection collection = this.Z;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.X.remove();
        }
        o2 o2Var = this.i0;
        o2Var.j0--;
    }
}
