package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hk0 implements ol9 {
    public final ik0 X;
    public final rm9 Y;
    public final gb1 Z;
    public ul9 h0;

    public hk0(ik0 ik0Var, rm9 rm9Var, gb1 gb1Var) {
        this.X = ik0Var;
        this.Y = rm9Var;
        this.Z = gb1Var;
    }

    @Override // defpackage.ol9
    public final void b(ul9 ul9Var) {
        this.h0 = ul9Var;
        if (ul9Var != null) {
            gb1 gb1Var = this.Z;
            ik0 ik0Var = this.X;
            gb1Var.b(ik0Var);
            gb1Var.a(ik0Var, this.Y.d);
            ik0Var.a(ul9Var, false);
        }
    }

    @Override // defpackage.ol9
    public final void reset() {
        ik0 ik0Var = this.X;
        synchronized (ik0Var.Y) {
            try {
                o48 o48Var = ik0Var.i0;
                if (o48Var != null) {
                    ik0Var.i0 = null;
                    o48Var.b.q0(new m00("The camera control has became inactive."));
                }
                o48 o48Var2 = ik0Var.j0;
                if (o48Var2 != null) {
                    ik0Var.j0 = null;
                    o48Var2.b.q0(new m00("The camera control has became inactive."));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.Z.b(this.X);
    }
}
