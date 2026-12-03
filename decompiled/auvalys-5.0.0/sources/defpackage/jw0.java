package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jw0 extends qt7 {
    public final hg0 k0;
    public final /* synthetic */ AtomicReferenceArray l0;

    public jw0(long j, jw0 jw0Var, hg0 hg0Var, int i) {
        super(j, jw0Var, i);
        this.k0 = hg0Var;
        this.l0 = new AtomicReferenceArray(jg0.b * 2);
    }

    @Override // defpackage.qt7
    public final int g() {
        return jg0.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0048, code lost:
    
        n(r7, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004b, code lost:
    
        if (r1 == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x004d, code lost:
    
        r4.getClass();
        r6 = r4.Y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0052, code lost:
    
        if (r6 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0054, code lost:
    
        defpackage.s22.n(r6, r0, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0057, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
    
        return;
     */
    @Override // defpackage.qt7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, zl1 zl1Var) {
        int i2 = jg0.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        Object obj = this.l0.get(i * 2);
        while (true) {
            Object objL = l(i);
            boolean z2 = objL instanceof jw9;
            hg0 hg0Var = this.k0;
            if (z2 || (objL instanceof kw9)) {
                if (k(objL, z ? jg0.j : jg0.k, i)) {
                    n(i, null);
                    m(i, !z);
                    if (z) {
                        hg0Var.getClass();
                        h13 h13Var = hg0Var.Y;
                        if (h13Var != null) {
                            s22.n(h13Var, obj, zl1Var);
                            return;
                        }
                        return;
                    }
                    return;
                }
            } else {
                if (objL == jg0.j || objL == jg0.k) {
                    break;
                }
                if (objL != jg0.g && objL != jg0.f) {
                    if (objL == jg0.i || objL == jg0.d || objL == jg0.l) {
                        return;
                    }
                    ju1.n("unexpected state: ", objL);
                    return;
                }
            }
        }
    }

    public final boolean k(Object obj, Object obj2, int i) {
        AtomicReferenceArray atomicReferenceArray;
        int i2 = (i * 2) + 1;
        do {
            atomicReferenceArray = this.l0;
            if (atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i2) == obj);
        return false;
    }

    public final Object l(int i) {
        return this.l0.get((i * 2) + 1);
    }

    public final void m(int i, boolean z) {
        if (z) {
            hg0 hg0Var = this.k0;
            hg0Var.getClass();
            hg0Var.P((this.h0 * jg0.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.l0.set(i * 2, obj);
    }

    public final void o(int i, Object obj) {
        this.l0.set((i * 2) + 1, obj);
    }
}
