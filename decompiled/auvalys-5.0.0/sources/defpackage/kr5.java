package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kr5 {
    public final AtomicReference a = new AtomicReference(null);
    public final or5 b = new or5();

    public final void a(ir5 ir5Var) {
        while (true) {
            AtomicReference atomicReference = this.a;
            ir5 ir5Var2 = (ir5) atomicReference.get();
            if (ir5Var2 != null && ir5Var.a.compareTo(ir5Var2.a) < 0) {
                throw new CancellationException("Current mutation had a higher priority");
            }
            while (!atomicReference.compareAndSet(ir5Var2, ir5Var)) {
                if (atomicReference.get() != ir5Var2) {
                    break;
                }
            }
            if (ir5Var2 != null) {
                ir5Var2.b.j(new wr2("Mutation interrupted", (byte) 0));
                return;
            }
            return;
        }
    }
}
