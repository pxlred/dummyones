package defpackage;

import java.io.Closeable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ij0 {
    public final sy5 a;

    public /* synthetic */ ij0(sy5 sy5Var) {
        this.a = sy5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(sy5 sy5Var, av5 av5Var, v13 v13Var, fk1 fk1Var) {
        hj0 hj0Var;
        v13 v13Var2;
        Closeable closeable;
        Throwable th;
        Closeable closeable2;
        if (fk1Var instanceof hj0) {
            hj0Var = (hj0) fk1Var;
            int i = hj0Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                hj0Var.k0 = i - Integer.MIN_VALUE;
            } else {
                hj0Var = new hj0(fk1Var);
            }
        }
        Object objR0 = hj0Var.j0;
        int i2 = hj0Var.k0;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objR0);
            hj0Var.h0 = v13Var;
            hj0Var.i0 = sy5Var;
            hj0Var.k0 = 1;
            objR0 = sd0.r0(av5Var, hj0Var);
            if (objR0 != jm1Var) {
            }
            return jm1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                closeable2 = (Closeable) hj0Var.i0;
                try {
                    x32.R(objR0);
                    s38.w0(closeable2, null);
                    return objR0;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        s38.w0(closeable2, th);
                        throw th3;
                    }
                }
            }
            v13Var2 = hj0Var.h0;
            x32.R(objR0);
            closeable = (Closeable) objR0;
            try {
                bv5 bv5VarQ0 = sd0.q0((kg7) closeable);
                hj0Var.h0 = null;
                hj0Var.i0 = closeable;
                hj0Var.k0 = 3;
                objR0 = v13Var2.l(bv5VarQ0, hj0Var);
                if (objR0 != jm1Var) {
                    closeable2 = closeable;
                    s38.w0(closeable2, null);
                    return objR0;
                }
                return jm1Var;
            } catch (Throwable th4) {
                th = th4;
                closeable2 = closeable;
                throw th;
            }
        }
        sy5Var = (sy5) hj0Var.i0;
        v13Var = hj0Var.h0;
        x32.R(objR0);
        e77 e77VarB = sy5Var.b((df7) objR0);
        hj0Var.h0 = v13Var;
        hj0Var.i0 = null;
        hj0Var.k0 = 2;
        dt0 dt0Var = new dt0(1, a52.N(hj0Var));
        dt0Var.q();
        byte b = 0;
        dt0Var.s(new vj0(e77VarB, b));
        e77VarB.d(new xj0(dt0Var, b));
        objR0 = dt0Var.o();
        if (objR0 != jm1Var) {
            v13Var2 = v13Var;
            closeable = (Closeable) objR0;
            bv5 bv5VarQ02 = sd0.q0((kg7) closeable);
            hj0Var.h0 = null;
            hj0Var.i0 = closeable;
            hj0Var.k0 = 3;
            objR0 = v13Var2.l(bv5VarQ02, hj0Var);
            if (objR0 != jm1Var) {
            }
        }
        return jm1Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ij0) {
            return tt3.o0(this.a, ((ij0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CallFactoryNetworkClient(callFactory=" + this.a + ")";
    }
}
