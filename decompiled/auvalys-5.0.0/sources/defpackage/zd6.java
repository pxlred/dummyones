package defpackage;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zd6 extends Surface {
    public static int h0;
    public static boolean i0;
    public final boolean X;
    public final yd6 Y;
    public boolean Z;

    public zd6(yd6 yd6Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.Y = yd6Var;
        this.X = z;
    }

    public static synchronized boolean a() {
        try {
            if (!i0) {
                try {
                } catch (k43 e) {
                    r55.M("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e.getMessage());
                }
                int i = k75.W("EGL_EXT_protected_content") ? k75.W("EGL_KHR_surfaceless_context") ? 1 : 2 : 0;
                h0 = i;
                i0 = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return h0 != 0;
    }

    public static zd6 b(boolean z) {
        boolean z2 = false;
        w02.L(!z || a());
        yd6 yd6Var = new yd6("ExoPlayer:PlaceholderSurface");
        int i = z ? h0 : 0;
        yd6Var.start();
        Handler handler = new Handler(yd6Var.getLooper(), yd6Var);
        yd6Var.Y = handler;
        yd6Var.X = new cc2(handler);
        synchronized (yd6Var) {
            yd6Var.Y.obtainMessage(1, i, 0).sendToTarget();
            while (yd6Var.i0 == null && yd6Var.h0 == null && yd6Var.Z == null) {
                try {
                    yd6Var.wait();
                } catch (InterruptedException unused) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = yd6Var.h0;
        if (runtimeException != null) {
            throw runtimeException;
        }
        Error error = yd6Var.Z;
        if (error != null) {
            throw error;
        }
        zd6 zd6Var = yd6Var.i0;
        zd6Var.getClass();
        return zd6Var;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.Y) {
            try {
                if (!this.Z) {
                    yd6 yd6Var = this.Y;
                    yd6Var.Y.getClass();
                    yd6Var.Y.sendEmptyMessage(2);
                    this.Z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
