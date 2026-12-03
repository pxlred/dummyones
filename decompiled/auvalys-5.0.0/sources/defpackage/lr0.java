package defpackage;

import android.util.Log;
import android.view.Surface;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lr0 implements AutoCloseable {
    public final Surface X;
    public final int Y;
    public final ky Z;
    public final /* synthetic */ mr0 h0;

    public lr0(mr0 mr0Var, Surface surface) {
        surface.getClass();
        this.h0 = mr0Var;
        this.X = surface;
        my myVar = mr0.d;
        myVar.getClass();
        this.Y = my.b.incrementAndGet(myVar);
        this.Z = rw.t(false);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        Surface surface;
        List<qm9> listS1;
        if (this.Z.a()) {
            mr0 mr0Var = this.h0;
            synchronized (mr0Var.a) {
                surface = this.X;
                Integer num = (Integer) mr0Var.b.get(surface);
                if (num == null) {
                    throw new IllegalStateException(("Surface " + surface + " (" + this + ") has no use count").toString());
                }
                int iIntValue = num.intValue() - 1;
                mr0Var.b.put(surface, Integer.valueOf(iIntValue));
                if (iIntValue == 0) {
                    listS1 = i81.s1(mr0Var.c);
                    mr0Var.b.remove(surface);
                } else {
                    listS1 = null;
                }
            }
            if (listS1 != null) {
                for (qm9 qm9Var : listS1) {
                    qm9Var.getClass();
                    surface.getClass();
                    synchronized (qm9Var.e) {
                        try {
                            oz1 oz1Var = (oz1) qm9Var.g.remove(surface);
                            if (oz1Var != null) {
                                if (o32.P(3, "CXCP")) {
                                    Log.d("CXCP", "SurfaceInactive " + oz1Var + " in " + qm9Var);
                                }
                                qm9Var.c.y(oz1Var);
                                try {
                                    oz1Var.b();
                                } catch (IllegalStateException e) {
                                    if (o32.P(5, "CXCP")) {
                                        Log.w("CXCP", "Error when " + surface + " going to decrease the use count.", e);
                                    }
                                }
                                qm9Var.e();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        }
    }

    public final String toString() {
        return u06.k(this.Y, "SurfaceToken-");
    }
}
