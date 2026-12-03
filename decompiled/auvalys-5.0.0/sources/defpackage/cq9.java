package defpackage;

import android.graphics.Bitmap;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class cq9 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Bitmap b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cq9(Object obj, Bitmap bitmap, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = bitmap;
        this.c = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                dq9 dq9Var = (dq9) this.d;
                Bitmap bitmap = this.b;
                long j = this.c;
                try {
                    if (!(dq9Var.f.a || dq9Var.O != null)) {
                        dq9Var.e(bitmap, j);
                    }
                } catch (CancellationException unused) {
                    if (dq9Var.z.size() < 4) {
                    }
                } catch (Throwable th) {
                    try {
                        if (!dq9Var.f.a) {
                            Log.w("AuvalysCutout", "video cut-out: frame failed", th);
                            dq9Var.O = th;
                        }
                        if (dq9Var.z.size() < 4) {
                        }
                    } finally {
                        if (dq9Var.z.size() < 4) {
                            dq9Var.z.offer(bitmap);
                        } else {
                            bitmap.recycle();
                        }
                    }
                }
                return dj9.a;
            default:
                pr9 pr9Var = (pr9) this.d;
                Bitmap bitmap2 = this.b;
                long j2 = this.c;
                try {
                    if (!pr9Var.r) {
                        pr9Var.f(bitmap2, j2);
                    }
                } catch (Throwable th2) {
                    try {
                        if (!pr9Var.r) {
                            Log.w("AuvalysPoster", "video frames: frame failed", th2);
                            synchronized (pr9Var.k) {
                                pr9Var.n = th2;
                                pr9Var.k.notifyAll();
                            }
                        }
                        if (pr9Var.t.size() < 2) {
                        }
                    } catch (Throwable th3) {
                        if (pr9Var.t.size() < 2) {
                            pr9Var.t.offer(bitmap2);
                        } else {
                            bitmap2.recycle();
                        }
                        throw th3;
                    }
                }
                if (pr9Var.t.size() < 2) {
                    pr9Var.t.offer(bitmap2);
                } else {
                    bitmap2.recycle();
                }
                return dj9.a;
        }
    }
}
