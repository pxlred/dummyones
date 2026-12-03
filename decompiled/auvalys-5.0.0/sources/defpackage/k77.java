package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k77 {
    public final ap2 a;
    public final n32 b;

    public k77(long j, ap2 ap2Var, v86 v86Var) {
        this.a = ap2Var;
        this.b = new n32(j, ap2Var, v86Var);
    }

    public final void a() {
        n32 n32Var = this.b;
        synchronized (n32Var.l0) {
            try {
                n32Var.p();
                for (k32 k32Var : (k32[]) n32Var.j0.values().toArray(new k32[0])) {
                    n32Var.H(k32Var);
                }
                n32Var.s0 = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
