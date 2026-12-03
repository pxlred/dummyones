package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class st7 {
    public static final pt7 a = new pt7(new byte[0], 0, 0, false, false);
    public static final int b;
    public static final AtomicReference[] c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        c = atomicReferenceArr;
    }

    public static final void a(pt7 pt7Var) {
        pt7Var.getClass();
        if (pt7Var.f != null || pt7Var.g != null) {
            qi0.n("Failed requirement.");
            return;
        }
        if (pt7Var.d) {
            return;
        }
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (b - 1))];
        pt7 pt7Var2 = a;
        pt7 pt7Var3 = (pt7) atomicReference.getAndSet(pt7Var2);
        if (pt7Var3 == pt7Var2) {
            return;
        }
        int i = pt7Var3 != null ? pt7Var3.c : 0;
        if (i >= 65536) {
            atomicReference.set(pt7Var3);
            return;
        }
        pt7Var.f = pt7Var3;
        pt7Var.b = 0;
        pt7Var.c = i + 8192;
        atomicReference.set(pt7Var);
    }

    public static final pt7 b() {
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (b - 1))];
        pt7 pt7Var = a;
        pt7 pt7Var2 = (pt7) atomicReference.getAndSet(pt7Var);
        if (pt7Var2 == pt7Var) {
            return new pt7();
        }
        if (pt7Var2 == null) {
            atomicReference.set(null);
            return new pt7();
        }
        atomicReference.set(pt7Var2.f);
        pt7Var2.f = null;
        pt7Var2.c = 0;
        return pt7Var2;
    }
}
