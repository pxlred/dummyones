package defpackage;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pa2 implements jt8, SurfaceTexture.OnFrameAvailableListener {
    public static final wl n0 = new wl((byte) 3);
    public final na2 X;
    public final HandlerThread Y;
    public final u83 Z;
    public final Handler h0;
    public boolean i0;
    public final AtomicBoolean j0;
    public final LinkedHashMap k0;
    public SurfaceTexture l0;
    public SurfaceTexture m0;

    public pa2(sb2 sb2Var, xd5 xd5Var, xd5 xd5Var2) {
        Map map = Collections.EMPTY_MAP;
        this.i0 = false;
        this.j0 = new AtomicBoolean(false);
        this.k0 = new LinkedHashMap();
        HandlerThread handlerThread = new HandlerThread("CameraX-GL Thread");
        this.Y = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.h0 = handler;
        this.Z = new u83(handler);
        this.X = new na2(xd5Var, xd5Var2);
        try {
            f(sb2Var);
        } catch (RuntimeException e) {
            a();
            throw e;
        }
    }

    @Override // defpackage.jt8
    public final void a() {
        if (this.j0.getAndSet(true)) {
            return;
        }
        e(new x0((Object) this, (byte) 25), new kg((byte) 4));
    }

    @Override // defpackage.jt8
    public final void b(nt8 nt8Var) {
        if (this.j0.get()) {
            nt8Var.c();
        } else {
            e(new fb((Object) this, (Object) nt8Var, (byte) 26), new wx1(nt8Var, (byte) 0));
        }
    }

    @Override // defpackage.jt8
    public final void c(it8 it8Var) {
        if (this.j0.get()) {
            it8Var.close();
        } else {
            e(new fb((Object) this, (Object) it8Var, (byte) 27), new x0((Object) it8Var, (byte) 19));
        }
    }

    public final void d() {
        if (this.i0) {
            Map map = (Map) n0.get();
            Objects.requireNonNull(map);
            if (map.isEmpty()) {
                LinkedHashMap linkedHashMap = this.k0;
                Iterator it = linkedHashMap.keySet().iterator();
                while (it.hasNext()) {
                    ((it8) it.next()).close();
                }
                linkedHashMap.clear();
                this.X.h();
                this.Y.quit();
            }
        }
    }

    public final void e(Runnable runnable, Runnable runnable2) {
        try {
            this.Z.execute(new g0((Object) this, (Object) runnable2, (Object) runnable, (byte) 11));
        } catch (RejectedExecutionException e) {
            o32.f0("DualSurfaceProcessor", "Unable to executor runnable", e);
            runnable2.run();
        }
    }

    public final void f(sb2 sb2Var) {
        Map map = Collections.EMPTY_MAP;
        qj0 qj0Var = new qj0();
        qj0Var.c = new zf7();
        tj0 tj0Var = new tj0(qj0Var);
        qj0Var.b = tj0Var;
        qj0Var.a = wl1.class;
        try {
            e(new g0(this, sb2Var, qj0Var), new kg((byte) 4));
            qj0Var.a = "Init GlRenderer";
        } catch (Exception e) {
            tj0Var.b(e);
        }
        try {
            tj0Var.get();
        } catch (InterruptedException | ExecutionException e2) {
            e = e2;
            if (e instanceof ExecutionException) {
                e = e.getCause();
            }
            if (!(e instanceof RuntimeException)) {
                throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
            }
            throw ((RuntimeException) e);
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2;
        boolean z;
        if (this.j0.get() || (surfaceTexture2 = this.l0) == null || this.m0 == null) {
            return;
        }
        boolean z2 = true;
        try {
            surfaceTexture2.updateTexImage();
            z = false;
        } catch (RuntimeException e) {
            o32.e0("DualSurfaceProcessor", "Failed to updateTexImage for primary SurfaceTexture: " + e);
            z = true;
        }
        try {
            this.m0.updateTexImage();
            z2 = z;
        } catch (RuntimeException e2) {
            o32.e0("DualSurfaceProcessor", "Failed to updateTexImage for secondary SurfaceTexture: " + e2);
        }
        if (z2) {
            return;
        }
        for (Map.Entry entry : this.k0.entrySet()) {
            Surface surface = (Surface) entry.getValue();
            it8 it8Var = (it8) entry.getKey();
            if (it8Var.Z == 34) {
                try {
                    this.X.m(surfaceTexture.getTimestamp(), surface, it8Var, this.l0, this.m0);
                } catch (RuntimeException e3) {
                    o32.E("DualSurfaceProcessor", "Failed to render with OpenGL.", e3);
                }
            }
        }
    }
}
