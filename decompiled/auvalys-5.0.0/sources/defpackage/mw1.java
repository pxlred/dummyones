package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mw1 extends mj2 implements Executor {
    public static final mw1 Z = new mw1();
    public static final bm1 h0;

    static {
        ij9 ij9Var = ij9.Z;
        int i = gx8.a;
        if (64 >= i) {
            i = 64;
        }
        h0 = ij9Var.F0(nl8.G(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // defpackage.bm1
    public final void D0(zl1 zl1Var, Runnable runnable) throws p32 {
        h0.D0(zl1Var, runnable);
    }

    @Override // defpackage.bm1
    public final bm1 F0(int i) {
        return ij9.Z.F0(i);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        C0(de2.X, runnable);
    }

    @Override // defpackage.bm1
    public final String toString() {
        return "Dispatchers.IO";
    }
}
