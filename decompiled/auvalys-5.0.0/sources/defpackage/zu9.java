package defpackage;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zu9 extends ka0 implements TextureView.SurfaceTextureListener {
    public final Matrix d;
    public wu9 e;

    public zu9(im1 im1Var) {
        super(im1Var);
        this.d = new Matrix();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        wu9 wu9Var = new wu9(surfaceTexture);
        this.e = wu9Var;
        if (!us3.a(0L, 0L)) {
            surfaceTexture.setDefaultBufferSize(0, 0);
        }
        if (this.b != null) {
            this.c = rr5.Y(this.a, null, lm1.h0, new re((Object) this, (Object) wu9Var, (ek1) null, (byte) 3), 1);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        wu9 wu9Var = this.e;
        if (wu9Var == null || wu9Var.c) {
            return false;
        }
        wu9Var.b.c();
        wu9Var.c = true;
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        if (us3.a(0L, 0L)) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(0, 0);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        wu9 wu9Var = this.e;
        if (wu9Var != null) {
            long timestamp = surfaceTexture.getTimestamp();
            synchronized (wu9Var.d) {
                if (wu9Var.d.isEmpty()) {
                    return;
                }
                List listL0 = q65.l0(wu9Var.d);
                int size = listL0.size();
                for (int i = 0; i < size; i++) {
                    g76 g76Var = (g76) listL0.get(i);
                    ((Executor) g76Var.Y).execute(new xx8((ws0) g76Var.X, timestamp));
                }
            }
        }
    }
}
