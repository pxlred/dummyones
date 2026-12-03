package defpackage;

import android.util.Log;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ab6 implements bt3 {
    public static final ab6 a = new ab6();
    public static volatile Boolean b;
    public static long c;

    public static v22 b(v22 v22Var) {
        if (!(v22Var instanceof t22)) {
            return v22Var;
        }
        int i = ((t22) v22Var).a;
        if (i <= 48) {
            return v22Var;
        }
        int i2 = (int) (i * 0.7f);
        int i3 = i2 >= 48 ? i2 : 48;
        t22.a(i3);
        return new t22(i3);
    }

    @Override // defpackage.bt3
    public final Object a(r77 r77Var, ek1 ek1Var) {
        long j;
        long j2;
        e86 e86Var = hb6.a;
        boolean z = hb6.a().g;
        if (!tt3.o0(b, Boolean.valueOf(z))) {
            try {
                s77 s77VarC = y58.a(((yk3) r77Var.h0).a).c();
                if (s77VarC != null) {
                    synchronized (this) {
                        try {
                            long j3 = c;
                            if (j3 == 0) {
                                synchronized (s77VarC.c) {
                                    j2 = ((ie0) s77VarC.a.Z).X;
                                }
                                c = j2;
                                j3 = j2;
                            }
                            if (!z) {
                                j3 /= 2;
                            }
                            s77VarC.b(j3);
                            b = Boolean.valueOf(z);
                        } finally {
                        }
                    }
                    synchronized (s77VarC.c) {
                        j = ((ie0) s77VarC.a.Z).X;
                    }
                    Log.i("AuvalysPerf", "picture memory: " + (j / 1048576) + " MB (" + (z ? "normal" : "hemat") + ")");
                }
            } catch (Throwable unused) {
            }
        }
        if (z) {
            return r77Var.h((fk1) ek1Var);
        }
        if (!(((yk3) r77Var.h0).o instanceof ti1)) {
            return r77Var.h((fk1) ek1Var);
        }
        e68 e68Var = (e68) r77Var.j0;
        return r77.e(r77Var, 0, null, new e68(b(e68Var.a), b(e68Var.b)), 3).h((fk1) ek1Var);
    }
}
