package defpackage;

import android.os.Trace;
import java.util.Arrays;
import java.util.HashSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yv6 {
    public static final yv6 b = new yv6(new lu1((byte) 1));
    public final lu1 a;

    public yv6(lu1 lu1Var) {
        this.a = lu1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(bi4 bi4Var, oq0 oq0Var, jl9... jl9VarArr) {
        boolean z;
        boolean z2;
        bi4Var.getClass();
        lu1 lu1Var = this.a;
        jl9[] jl9VarArr2 = (jl9[]) Arrays.copyOf(jl9VarArr, jl9VarArr.length);
        Trace.beginSection(or8.o("CX:bindToLifecycle"));
        try {
            cs0 cs0Var = (cs0) lu1Var.i0;
            if (cs0Var != null) {
                go0 go0Var = cs0Var.g;
                if (go0Var == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                wn0 wn0Var = (wn0) go0Var.g;
                synchronized (wn0Var.b) {
                    z2 = wn0Var.e;
                }
                z = z2;
            } else {
                z = 0;
            }
            if (z == 2) {
                throw new UnsupportedOperationException("bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first");
            }
            lu1Var.z(1);
            lu1.c(lu1Var, bi4Var, oq0Var, new qc4(rt.J0(jl9VarArr2)));
        } finally {
            Trace.endSection();
        }
    }

    public final boolean b(oq0 oq0Var) {
        boolean z;
        lu1 lu1Var = this.a;
        Trace.beginSection(or8.o("CX:hasCamera"));
        try {
            oq0 oq0VarW = lu1Var.w(oq0Var);
            cs0 cs0Var = (cs0) lu1Var.i0;
            cs0Var.getClass();
            oq0VarW.c(cs0Var.a.c());
            z = true;
        } catch (IllegalArgumentException unused) {
            z = false;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
        Trace.endSection();
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(jl9... jl9VarArr) {
        boolean z;
        boolean z2;
        lu1 lu1Var = this.a;
        jl9[] jl9VarArr2 = (jl9[]) Arrays.copyOf(jl9VarArr, jl9VarArr.length);
        Trace.beginSection(or8.o("CX:unbind"));
        try {
            kl8.h();
            cs0 cs0Var = (cs0) lu1Var.i0;
            if (cs0Var != null) {
                go0 go0Var = cs0Var.g;
                if (go0Var == null) {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
                wn0 wn0Var = (wn0) go0Var.g;
                synchronized (wn0Var.b) {
                    z2 = wn0Var.e;
                }
                z = z2;
            } else {
                z = 0;
            }
            if (z == 2) {
                throw new UnsupportedOperationException("Unbind UseCase is not supported in concurrent camera mode, call unbindAll() first.");
            }
            uh4 uh4Var = (uh4) lu1Var.j0;
            uh4Var.getClass();
            uh4Var.j(new qc4(rt.J0(jl9VarArr2)), (HashSet) lu1Var.l0);
        } finally {
            Trace.endSection();
        }
    }
}
