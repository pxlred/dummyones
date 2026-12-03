package defpackage;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class v14 extends g24 {
    public final boolean h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v14(t14 t14Var) {
        super(true);
        boolean z = true;
        T(t14Var);
        Unsafe unsafe = vt.a;
        long j = g24.X;
        fy0 fy0Var = (fy0) unsafe.getObjectVolatile(this, j);
        gy0 gy0Var = fy0Var instanceof gy0 ? (gy0) fy0Var : null;
        if (gy0Var == null) {
            z = false;
            break;
        }
        g24 g24VarL = gy0Var.l();
        while (!g24VarL.L()) {
            fy0 fy0Var2 = (fy0) vt.a.getObjectVolatile(g24VarL, j);
            gy0 gy0Var2 = fy0Var2 instanceof gy0 ? (gy0) fy0Var2 : null;
            if (gy0Var2 == null) {
                z = false;
                break;
            }
            g24VarL = gy0Var2.l();
        }
        this.h0 = z;
    }

    @Override // defpackage.g24
    public final boolean L() {
        return this.h0;
    }

    @Override // defpackage.g24
    public final boolean O() {
        return true;
    }
}
