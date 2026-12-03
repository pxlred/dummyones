package defpackage;

import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.SurfaceHolder;
import android.view.TextureView;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cb5 implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final /* synthetic */ db5 a;

    public cb5(db5 db5Var) {
        this.a = db5Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        return true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        db5 db5Var = this.a;
        if (db5Var.B == surfaceHolder && db5Var.Q0()) {
            if (db5Var.g1() >= 8) {
                db5Var.a1(new tv1(i2, i3, this));
            }
            db5Var.p1(i2, i3);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        db5 db5Var = this.a;
        if (db5Var.B != surfaceHolder) {
            return;
        }
        db5Var.A = surfaceHolder.getSurface();
        Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
        db5Var.A1(db5Var.A, surfaceFrame.width(), surfaceFrame.height());
        db5Var.p1(surfaceFrame.width(), surfaceFrame.height());
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        db5 db5Var = this.a;
        if (db5Var.B != surfaceHolder) {
            return;
        }
        db5Var.A = null;
        db5Var.A1(null, 0, 0);
        db5Var.p1(0, 0);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
