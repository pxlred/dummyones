package defpackage;

import android.os.Trace;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tp0 {
    public final rr1 a;
    public final int b;
    public final Object c;
    public boolean d;

    public tp0(rr1 rr1Var) {
        this.a = rr1Var;
        my myVar = vp0.a;
        myVar.getClass();
        this.b = my.b.incrementAndGet(myVar);
        this.c = new Object();
    }

    public final mr0 a() {
        mr0 mr0Var;
        synchronized (this.c) {
            if (this.d) {
                throw new IllegalStateException("Check failed.");
            }
            mr0Var = (mr0) this.a.A.get();
        }
        return mr0Var;
    }

    public final zn0 b() {
        zn0 zn0Var;
        synchronized (this.c) {
            if (this.d) {
                throw new IllegalStateException("Check failed.");
            }
            zn0Var = (zn0) this.a.y.get();
        }
        return zn0Var;
    }

    public final qo0 c(jo0 jo0Var, oo0 oo0Var) {
        try {
            Trace.beginSection("CXCP#CameraGraph-".concat(vo0.b(jo0Var.a)));
            return (qo0) new pr1(this.a.c, new yq3(jo0Var, oo0Var, (byte) 10)).v.get();
        } finally {
            Trace.endSection();
        }
    }

    public final String toString() {
        return u06.k(this.b, "CameraPipe-");
    }
}
