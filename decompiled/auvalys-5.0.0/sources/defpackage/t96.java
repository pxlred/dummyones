package defpackage;

import android.os.Trace;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t96 {
    public final fg1 a;
    public final ag1 b;
    public final b33 c;
    public final v13 d;
    public final boolean e;
    public final pi9 f;
    public final Object g;
    public final AtomicReference h = new AtomicReference(v96.Z);
    public long i = jl8.d();
    public uq5 j;
    public final fe7 k;
    public final ic7 l;

    public t96(fg1 fg1Var, ag1 ag1Var, b33 b33Var, wq5 wq5Var, v13 v13Var, boolean z, pi9 pi9Var, Object obj) {
        this.a = fg1Var;
        this.b = ag1Var;
        this.c = b33Var;
        this.d = v13Var;
        this.e = z;
        this.f = pi9Var;
        this.g = obj;
        uq5 uq5Var = lp7.a;
        uq5Var.getClass();
        this.j = uq5Var;
        fe7 fe7Var = new fe7();
        fe7Var.g(wq5Var, b33Var.C());
        this.k = fe7Var;
        this.l = new ic7(pi9Var.Z);
    }

    public final void a() throws Exception {
        AtomicReference atomicReference = this.h;
        try {
            switch (((v96) atomicReference.get()).ordinal()) {
                case 0:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                case 1:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 2:
                case 3:
                case 4:
                    throw new IllegalStateException("The paused composition has not completed yet");
                case 5:
                    b();
                    v96 v96Var = v96.j0;
                    v96 v96Var2 = v96.k0;
                    while (!atomicReference.compareAndSet(v96Var, v96Var2)) {
                        if (atomicReference.get() != v96Var) {
                            qt6.b("Unexpected state change from: " + v96Var + " to: " + v96Var2 + ".");
                            return;
                        }
                    }
                    return;
                case 6:
                    throw new IllegalStateException("The paused composition has already been applied");
                default:
                    throw new id1();
            }
        } catch (Exception e) {
            atomicReference.set(v96.X);
            throw e;
        }
    }

    public final void b() {
        Trace.beginSection("PausedComposition:applyChanges");
        try {
            synchronized (this.g) {
                try {
                    this.l.b(this.f, this.k);
                    this.k.c();
                    this.k.d();
                } finally {
                    this.k.b();
                    this.a.u0 = null;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    public final boolean c() {
        return ((v96) this.h.get()).compareTo(v96.j0) >= 0;
    }

    public final void d() {
        AtomicReference atomicReference;
        v96 v96Var;
        v96 v96Var2;
        do {
            atomicReference = this.h;
            v96Var = v96.h0;
            v96Var2 = v96.j0;
            if (atomicReference.compareAndSet(v96Var, v96Var2)) {
                return;
            }
        } while (atomicReference.get() == v96Var);
        qt6.b("Unexpected state change from: " + v96Var + " to: " + v96Var2 + ".");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final boolean e(t38 t38Var) throws Exception {
        v96 v96Var = v96.i0;
        AtomicReference atomicReference = this.h;
        try {
            int iOrdinal = ((v96) atomicReference.get()).ordinal();
            v96 v96Var2 = v96.h0;
            fg1 fg1Var = this.a;
            ag1 ag1Var = this.b;
            switch (iOrdinal) {
                case 0:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                case 1:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 2:
                    b33 b33Var = this.c;
                    boolean z = this.e;
                    if (z) {
                        b33Var.z = 0;
                        b33Var.y = true;
                    }
                    this.j = ag1Var.b(fg1Var, t38Var, this.d);
                    if (z) {
                        if (b33Var.G || b33Var.z != 0) {
                            qt6.a("Cannot disable reuse from root if it was caused by other groups");
                        }
                        b33Var.z = -1;
                        b33Var.y = false;
                    }
                    v96 v96Var3 = v96.Z;
                    while (true) {
                        if (!atomicReference.compareAndSet(v96Var3, v96Var2)) {
                            if (atomicReference.get() != v96Var3) {
                                qt6.b("Unexpected state change from: " + v96Var3 + " to: " + v96Var2 + ".");
                            }
                        }
                    }
                    if (this.j.g()) {
                        d();
                    }
                    return c();
                case 3:
                    while (true) {
                        if (!atomicReference.compareAndSet(v96Var2, v96Var)) {
                            if (atomicReference.get() != v96Var2) {
                                qt6.b("Unexpected state change from: " + v96Var2 + " to: " + v96Var + ".");
                            }
                        }
                    }
                    long j = this.i;
                    try {
                        this.i = jl8.d();
                        this.j = ag1Var.n(fg1Var, t38Var, this.j);
                        this.i = j;
                        while (true) {
                            if (!atomicReference.compareAndSet(v96Var, v96Var2)) {
                                if (atomicReference.get() != v96Var) {
                                    qt6.b("Unexpected state change from: " + v96Var + " to: " + v96Var2 + ".");
                                }
                            }
                        }
                        if (this.j.g()) {
                            d();
                        }
                        return c();
                    } catch (Throwable th) {
                        this.i = j;
                        while (true) {
                            if (!atomicReference.compareAndSet(v96Var, v96Var2)) {
                                if (atomicReference.get() != v96Var) {
                                    qt6.b("Unexpected state change from: " + v96Var + " to: " + v96Var2 + ".");
                                }
                            }
                        }
                        throw th;
                    }
                case 4:
                    pf1.b("Recursive call to resume()");
                    throw new id1();
                case 5:
                    throw new IllegalStateException("Pausable composition is complete and apply() should be applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been applied");
                default:
                    throw new id1();
            }
        } catch (Exception e) {
            atomicReference.set(v96.X);
            throw e;
        }
    }
}
