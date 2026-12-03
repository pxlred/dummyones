package defpackage;

import java.util.Iterator;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lm3 extends jj9 {
    public int X;
    public Object Y;
    public final /* synthetic */ Iterator Z;

    public lm3(jj9 jj9Var) {
        this.Z = jj9Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.X > 0 || this.Z.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int iA = this.X;
        if (iA <= 0) {
            hx5 hx5Var = (hx5) this.Z.next();
            this.Y = hx5Var.a;
            iA = hx5Var.a();
            this.X = iA;
        }
        this.X = iA - 1;
        Object obj = this.Y;
        Objects.requireNonNull(obj);
        return obj;
    }
}
