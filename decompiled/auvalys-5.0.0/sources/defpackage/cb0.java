package defpackage;

import android.os.Build;
import android.os.Trace;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class cb0 {
    public static final rb2 a = new rb2(new v40((byte) 7), (byte) 1);
    public static Boolean b;

    public static final void a(final cp cpVar, final b89 b89Var, final zv2 zv2Var, final List list, final boolean z, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        Executor executor = (Executor) b33Var.k(a);
        if (executor == null || !b(cpVar.Y.length())) {
            b33Var.b0(317137883);
            b33Var.q(false);
            return;
        }
        b33Var.b0(315439796);
        final y64 y64Var = (y64) b33Var.k(jg1.o);
        final r02 r02Var = (r02) b33Var.k(jg1.i);
        try {
            executor.execute(new Runnable() { // from class: ab0
                @Override // java.lang.Runnable
                public final void run() {
                    yq5 yq5VarC;
                    b89 b89Var2 = b89Var;
                    y64 y64Var2 = y64Var;
                    cp cpVar2 = cpVar;
                    r02 r02Var2 = r02Var;
                    zv2 zv2Var2 = zv2Var;
                    boolean z2 = z;
                    Trace.beginSection("BackgroundTextMeasurement");
                    try {
                        z88 z88VarH = g98.h();
                        yq5 yq5Var = z88VarH instanceof yq5 ? (yq5) z88VarH : null;
                        if (yq5Var == null || (yq5VarC = yq5Var.C(null, null)) == null) {
                            throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                        }
                        try {
                            z88 z88VarJ = yq5VarC.j();
                            try {
                                b89 b89VarP = ut8.p(b89Var2, y64Var2);
                                List list2 = list;
                                if (list2 == null) {
                                    list2 = ge2.X;
                                }
                                r81 r81Var = new r81(cpVar2, r02Var2, zv2Var2, b89VarP, list2, z2);
                                r81Var.c();
                                r81Var.b();
                                z88.q(z88VarJ);
                                yq5VarC.w().L();
                                yq5VarC.c();
                                Trace.endSection();
                            } catch (Throwable th) {
                                z88.q(z88VarJ);
                                throw th;
                            }
                        } finally {
                        }
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
        b33Var.q(false);
    }

    public static final boolean b(int i) {
        if (Build.VERSION.SDK_INT >= 28 && i >= 8 && i < 1000) {
            Boolean boolValueOf = b;
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(Runtime.getRuntime().availableProcessors() >= 4);
                b = boolValueOf;
            }
            if (boolValueOf.booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
