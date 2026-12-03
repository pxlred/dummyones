package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pi1 implements gx7 {
    public final AtomicReference a;

    public pi1(gx7 gx7Var) {
        this.a = new AtomicReference(gx7Var);
    }

    @Override // defpackage.gx7
    public final Iterator iterator() {
        gx7 gx7Var = (gx7) this.a.getAndSet(null);
        if (gx7Var != null) {
            return gx7Var.iterator();
        }
        qi0.p("This sequence can be consumed only once.");
        return null;
    }
}
