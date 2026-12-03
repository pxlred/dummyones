package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class cj3 implements Runnable {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;

    public /* synthetic */ cj3(dj3 dj3Var, nk3 nk3Var, Matrix matrix, nk3 nk3Var2, Rect rect, vi3 vi3Var, qj0 qj0Var) {
        this.Y = dj3Var;
        this.Z = nk3Var;
        this.i0 = matrix;
        this.h0 = nk3Var2;
        this.j0 = rect;
        this.k0 = vi3Var;
        this.l0 = qj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object tg7Var;
        Object tg7Var2;
        oq0 oq0Var = null;
        switch (this.X) {
            case 0:
                dj3 dj3Var = (dj3) this.Y;
                nk3 nk3Var = (nk3) this.Z;
                Matrix matrix = (Matrix) this.i0;
                nk3 nk3Var2 = (nk3) this.h0;
                Rect rect = (Rect) this.j0;
                vi3 vi3Var = (vi3) this.k0;
                qj0 qj0Var = (qj0) this.l0;
                if (!dj3Var.y0) {
                    if (nk3Var2 != nk3Var) {
                        nk3Var2.close();
                    }
                    qj0Var.c(new id1("ImageAnalysis is detached"));
                    return;
                }
                lk3 lk3Var = new lk3(nk3Var2, null, new s30(nk3Var.Y().d(), nk3Var.Y().g(), dj3Var.i0 ? 0 : dj3Var.Y, matrix, nk3Var.Y().f()));
                if (!rect.isEmpty()) {
                    Rect rect2 = new Rect(rect);
                    if (!rect2.intersect(0, 0, lk3Var.i0, lk3Var.j0)) {
                        rect2.setEmpty();
                    }
                    synchronized (lk3Var.k0) {
                    }
                }
                try {
                    vi3Var.k(lk3Var);
                    qj0Var.a(null);
                    return;
                } catch (Exception e) {
                    if (nk3Var2 != nk3Var) {
                        nk3Var2.close();
                    }
                    qj0Var.c(e);
                    return;
                }
            default:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.Y;
                nv0 nv0Var = (nv0) this.Z;
                ad7 ad7Var = (ad7) this.h0;
                bi4 bi4Var = (bi4) this.i0;
                lv6 lv6Var = (lv6) this.j0;
                aj3 aj3Var = (aj3) this.k0;
                zq5 zq5Var = (zq5) this.l0;
                if (atomicBoolean.get()) {
                    return;
                }
                try {
                    yv6 yv6Var = (yv6) nv0Var.get();
                    ad7Var.X = yv6Var;
                    try {
                        oq0 oq0Var2 = oq0.e;
                        oq0Var2.getClass();
                        tg7Var = Boolean.valueOf(yv6Var.b(oq0Var2));
                    } catch (Throwable th) {
                        tg7Var = new tg7(th);
                    }
                    Object obj = Boolean.FALSE;
                    if (tg7Var instanceof tg7) {
                        tg7Var = obj;
                    }
                    if (((Boolean) tg7Var).booleanValue()) {
                        oq0Var = oq0.e;
                    } else {
                        try {
                            oq0 oq0Var3 = oq0.d;
                            oq0Var3.getClass();
                            tg7Var2 = Boolean.valueOf(yv6Var.b(oq0Var3));
                        } catch (Throwable th2) {
                            tg7Var2 = new tg7(th2);
                        }
                        Object obj2 = Boolean.FALSE;
                        if (tg7Var2 instanceof tg7) {
                            tg7Var2 = obj2;
                        }
                        if (((Boolean) tg7Var2).booleanValue()) {
                            oq0Var = oq0.d;
                        }
                    }
                    if (oq0Var == null) {
                        ((f13) zq5Var.getValue()).a();
                        return;
                    } else {
                        yv6Var.a(bi4Var, oq0Var, lv6Var, aj3Var);
                        return;
                    }
                } catch (Exception e2) {
                    Log.w("AuvalysSync", "camera failed: ".concat(e2.getClass().getSimpleName()));
                    ((f13) zq5Var.getValue()).a();
                    return;
                }
        }
    }

    public /* synthetic */ cj3(AtomicBoolean atomicBoolean, nv0 nv0Var, ad7 ad7Var, k42 k42Var, bi4 bi4Var, lv6 lv6Var, aj3 aj3Var, zq5 zq5Var) {
        this.Y = atomicBoolean;
        this.Z = nv0Var;
        this.h0 = ad7Var;
        this.i0 = bi4Var;
        this.j0 = lv6Var;
        this.k0 = aj3Var;
        this.l0 = zq5Var;
    }
}
