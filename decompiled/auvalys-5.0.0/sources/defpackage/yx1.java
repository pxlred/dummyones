package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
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
public final class yx1 implements jt8, SurfaceTexture.OnFrameAvailableListener {
    public static final wl o0 = new wl((byte) 2);
    public final x06 X;
    public final HandlerThread Y;
    public final u83 Z;
    public final Handler h0;
    public final AtomicBoolean i0;
    public final float[] j0;
    public final float[] k0;
    public final LinkedHashMap l0;
    public boolean m0;
    public final ArrayList n0;

    public yx1(sb2 sb2Var) {
        Map map = Collections.EMPTY_MAP;
        this.i0 = new AtomicBoolean(false);
        this.j0 = new float[16];
        this.k0 = new float[16];
        this.l0 = new LinkedHashMap();
        this.m0 = false;
        this.n0 = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("CameraX-GL Thread");
        this.Y = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.h0 = handler;
        this.Z = new u83(handler);
        this.X = new x06();
        try {
            h(sb2Var);
        } catch (RuntimeException e) {
            a();
            throw e;
        }
    }

    @Override // defpackage.jt8
    public final void a() {
        if (this.i0.getAndSet(true)) {
            return;
        }
        e(new x0((Object) this, (byte) 20), new kg((byte) 4));
    }

    @Override // defpackage.jt8
    public final void b(nt8 nt8Var) {
        if (this.i0.get()) {
            nt8Var.c();
        } else {
            e(new fb((Object) this, (Object) nt8Var, (byte) 22), new wx1(nt8Var, (byte) 0));
        }
    }

    @Override // defpackage.jt8
    public final void c(it8 it8Var) {
        if (this.i0.get()) {
            it8Var.close();
        } else {
            e(new fb((Object) this, (Object) it8Var, (byte) 21), new x0((Object) it8Var, (byte) 19));
        }
    }

    public final void d() {
        if (this.m0) {
            Map map = (Map) o0.get();
            Objects.requireNonNull(map);
            if (map.isEmpty()) {
                LinkedHashMap linkedHashMap = this.l0;
                Iterator it = linkedHashMap.keySet().iterator();
                while (it.hasNext()) {
                    ((it8) it.next()).close();
                }
                ArrayList arrayList = this.n0;
                if (arrayList.size() > 0) {
                    ((j30) arrayList.get(0)).getClass();
                    new Exception("Failed to snapshot: DefaultSurfaceProcessor is released.");
                    throw null;
                }
                linkedHashMap.clear();
                this.X.h();
                this.Y.quit();
            }
        }
    }

    public final void e(Runnable runnable, Runnable runnable2) {
        try {
            this.Z.execute(new g0((Object) this, (Object) runnable2, (Object) runnable, (byte) 6));
        } catch (RejectedExecutionException e) {
            o32.f0("DefaultSurfaceProcessor", "Unable to executor runnable", e);
            runnable2.run();
        }
    }

    public final void f(Exception exc) {
        ArrayList arrayList = this.n0;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            ((j30) arrayList.get(0)).getClass();
            throw null;
        }
    }

    public final Bitmap g(Size size, float[] fArr, int i) {
        float[] fArr2 = (float[]) fArr.clone();
        q42.Q(fArr2, i);
        q42.R(fArr2);
        Size sizeG = rd9.g(i, size);
        x06 x06Var = this.X;
        x06Var.getClass();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(sizeG.getHeight() * sizeG.getWidth() * 4);
        d6.q("ByteBuffer capacity is not equal to width * height * 4.", byteBufferAllocateDirect.capacity() == (sizeG.getHeight() * sizeG.getWidth()) * 4);
        d6.q("ByteBuffer is not direct.", byteBufferAllocateDirect.isDirect());
        int[] iArr = v23.a;
        int[] iArr2 = new int[1];
        GLES20.glGenTextures(1, iArr2, 0);
        v23.b("glGenTextures");
        int i2 = iArr2[0];
        GLES20.glActiveTexture(33985);
        v23.b("glActiveTexture");
        GLES20.glBindTexture(3553, i2);
        v23.b("glBindTexture");
        GLES20.glTexImage2D(3553, 0, 6407, sizeG.getWidth(), sizeG.getHeight(), 0, 6407, 5121, null);
        v23.b("glTexImage2D");
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int[] iArr3 = new int[1];
        GLES20.glGenFramebuffers(1, iArr3, 0);
        v23.b("glGenFramebuffers");
        int i3 = iArr3[0];
        GLES20.glBindFramebuffer(36160, i3);
        v23.b("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i2, 0);
        v23.b("glFramebufferTexture2D");
        GLES20.glActiveTexture(33984);
        v23.b("glActiveTexture");
        GLES20.glBindTexture(36197, x06Var.m);
        v23.b("glBindTexture");
        x06Var.i = null;
        GLES20.glViewport(0, 0, sizeG.getWidth(), sizeG.getHeight());
        GLES20.glScissor(0, 0, sizeG.getWidth(), sizeG.getHeight());
        t23 t23Var = x06Var.k;
        t23Var.getClass();
        if (t23Var instanceof u23) {
            GLES20.glUniformMatrix4fv(((u23) t23Var).k, 1, false, fArr2, 0);
            v23.b("glUniformMatrix4fv");
        }
        GLES20.glDrawArrays(5, 0, 4);
        v23.b("glDrawArrays");
        GLES20.glReadPixels(0, 0, sizeG.getWidth(), sizeG.getHeight(), 6408, 5121, byteBufferAllocateDirect);
        v23.b("glReadPixels");
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDeleteTextures(1, new int[]{i2}, 0);
        v23.b("glDeleteTextures");
        GLES20.glDeleteFramebuffers(1, new int[]{i3}, 0);
        v23.b("glDeleteFramebuffers");
        int i4 = x06Var.m;
        GLES20.glActiveTexture(33984);
        v23.b("glActiveTexture");
        GLES20.glBindTexture(36197, i4);
        v23.b("glBindTexture");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(sizeG.getWidth(), sizeG.getHeight(), Bitmap.Config.ARGB_8888);
        byteBufferAllocateDirect.rewind();
        ImageProcessingUtil.c(bitmapCreateBitmap, byteBufferAllocateDirect, sizeG.getWidth() * 4);
        return bitmapCreateBitmap;
    }

    public final void h(sb2 sb2Var) {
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

    public final void i(hg9 hg9Var) throws IOException {
        ArrayList arrayList = this.n0;
        if (arrayList.isEmpty()) {
            return;
        }
        if (hg9Var == null) {
            f(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                Iterator it = arrayList.iterator();
                if (!it.hasNext()) {
                    byteArrayOutputStream.close();
                    return;
                }
                ((j30) it.next()).getClass();
                Bitmap bitmapG = g((Size) hg9Var.Y, (float[]) hg9Var.Z, 0);
                byteArrayOutputStream.reset();
                bitmapG.compress(Bitmap.CompressFormat.JPEG, 0, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Surface surface = (Surface) hg9Var.X;
                Objects.requireNonNull(byteArray);
                ImageProcessingUtil.h(byteArray, surface);
                throw null;
            } finally {
            }
        } catch (IOException e) {
            f(e);
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) throws IOException {
        if (this.i0.get()) {
            return;
        }
        try {
            surfaceTexture.updateTexImage();
            float[] fArr = this.j0;
            surfaceTexture.getTransformMatrix(fArr);
            hg9 hg9Var = null;
            for (Map.Entry entry : this.l0.entrySet()) {
                Surface surface = (Surface) entry.getValue();
                it8 it8Var = (it8) entry.getKey();
                float[] fArr2 = it8Var.i0;
                float[] fArr3 = this.k0;
                Matrix.multiplyMM(fArr3, 0, fArr, 0, fArr2, 0);
                int i = it8Var.Z;
                if (i == 34) {
                    try {
                        this.X.k(surfaceTexture.getTimestamp(), fArr3, surface);
                    } catch (RuntimeException e) {
                        o32.E("DefaultSurfaceProcessor", "Failed to render with OpenGL.", e);
                    }
                } else {
                    d6.w("Unsupported format: " + i, i == 256);
                    d6.w("Only one JPEG output is supported.", hg9Var == null);
                    hg9Var = new hg9(surface, it8Var.h0, (float[]) fArr3.clone());
                }
            }
            try {
                i(hg9Var);
            } catch (RuntimeException e2) {
                f(e2);
            }
        } catch (RuntimeException e3) {
            o32.e0("DefaultSurfaceProcessor", "Failed to updateTexImage: " + e3);
        }
    }
}
