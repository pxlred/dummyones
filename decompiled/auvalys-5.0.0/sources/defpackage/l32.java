package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l32 implements AutoCloseable {
    public final k32 X;
    public boolean Y;
    public final /* synthetic */ n32 Z;

    public l32(n32 n32Var, k32 k32Var) {
        this.Z = n32Var;
        this.X = k32Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.Y) {
            return;
        }
        this.Y = true;
        n32 n32Var = this.Z;
        synchronized (n32Var.l0) {
            k32 k32Var = this.X;
            int i = k32Var.h - 1;
            k32Var.h = i;
            if (i == 0 && k32Var.f) {
                n32Var.H(k32Var);
            }
        }
    }
}
