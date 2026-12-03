package defpackage;

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u42 extends r1 {
    public final Iterator Z;
    public final h13 h0;
    public final HashSet i0;

    public u42(Iterator it, h13 h13Var) {
        it.getClass();
        this.Z = it;
        this.h0 = h13Var;
        this.i0 = new HashSet();
    }

    @Override // defpackage.r1
    public final void a() {
        Object next;
        do {
            Iterator it = this.Z;
            if (!it.hasNext()) {
                this.X = (byte) 2;
                return;
            } else {
                next = it.next();
            }
        } while (!this.i0.add(this.h0.b(next)));
        this.Y = next;
        this.X = (byte) 1;
    }
}
