package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dx7 extends qt7 {
    public final /* synthetic */ AtomicReferenceArray k0;

    public dx7(long j, dx7 dx7Var, int i) {
        super(j, dx7Var, i);
        this.k0 = new AtomicReferenceArray(cx7.f);
    }

    @Override // defpackage.qt7
    public final int g() {
        return cx7.f;
    }

    @Override // defpackage.qt7
    public final void h(int i, zl1 zl1Var) {
        this.k0.set(i, cx7.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.h0 + ", hashCode=" + hashCode() + ']';
    }
}
