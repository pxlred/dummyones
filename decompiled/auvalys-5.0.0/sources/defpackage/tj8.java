package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tj8 extends n3 {
    public final AtomicReference a = new AtomicReference(null);

    @Override // defpackage.n3
    public final boolean a(m3 m3Var) {
        AtomicReference atomicReference = this.a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(k75.F);
        return true;
    }

    @Override // defpackage.n3
    public final ek1[] b(m3 m3Var) {
        this.a.set(null);
        return sd0.a;
    }
}
