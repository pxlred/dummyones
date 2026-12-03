package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f14 extends zt2 {
    public final /* synthetic */ Iterable X;
    public final /* synthetic */ tt6 Y;

    public f14(Iterable iterable, tt6 tt6Var) {
        this.X = iterable;
        this.Y = tt6Var;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterator it = this.X.iterator();
        it.getClass();
        return new g14(it, this.Y);
    }
}
