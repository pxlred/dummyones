package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b88 implements Iterator {
    public int X = -1;
    public boolean Y;
    public Iterator Z;
    public final /* synthetic */ z78 h0;

    public b88(z78 z78Var) {
        this.h0 = z78Var;
    }

    public final Iterator a() {
        Iterator it = this.Z;
        if (it != null) {
            return it;
        }
        Iterator it2 = this.h0.Y.entrySet().iterator();
        this.Z = it2;
        return it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.X + 1;
        z78 z78Var = this.h0;
        return i < z78Var.X.size() || (!z78Var.Y.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.Y = true;
        int i = this.X + 1;
        this.X = i;
        z78 z78Var = this.h0;
        return i < z78Var.X.size() ? (Map.Entry) z78Var.X.get(this.X) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.Y) {
            qi0.p("remove() was called before next()");
            return;
        }
        this.Y = false;
        int i = z78.j0;
        z78 z78Var = this.h0;
        z78Var.b();
        if (this.X >= z78Var.X.size()) {
            a().remove();
            return;
        }
        int i2 = this.X;
        this.X = i2 - 1;
        z78Var.h(i2);
    }
}
