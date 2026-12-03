package defpackage;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class fk1 extends t90 {
    public final zl1 Y;
    public transient ek1 Z;

    public fk1(ek1 ek1Var) {
        this(ek1Var, ek1Var != null ? ek1Var.z() : null);
    }

    @Override // defpackage.t90
    public void r() {
        Unsafe unsafe;
        long j;
        ek1 ek1Var = this.Z;
        if (ek1Var != null && ek1Var != this) {
            xl1 xl1VarK0 = z().k0(t.U0);
            xl1VarK0.getClass();
            q32 q32Var = (q32) ek1Var;
            do {
                unsafe = vt.a;
                j = q32.l0;
            } while (unsafe.getObjectVolatile(q32Var, j) == k75.s);
            Object objectVolatile = unsafe.getObjectVolatile(q32Var, j);
            dt0 dt0Var = objectVolatile instanceof dt0 ? (dt0) objectVolatile : null;
            if (dt0Var != null) {
                dt0Var.l();
            }
        }
        this.Z = gd1.Y;
    }

    @Override // defpackage.ek1
    public zl1 z() {
        zl1 zl1Var = this.Y;
        zl1Var.getClass();
        return zl1Var;
    }

    public fk1(ek1 ek1Var, zl1 zl1Var) {
        super(ek1Var);
        this.Y = zl1Var;
    }
}
