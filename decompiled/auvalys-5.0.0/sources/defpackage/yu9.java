package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yu9 extends TextureView {
    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        wu9 wu9Var;
        super.onAttachedToWindow();
        TextureView.SurfaceTextureListener surfaceTextureListener = getSurfaceTextureListener();
        zu9 zu9Var = surfaceTextureListener instanceof zu9 ? (zu9) surfaceTextureListener : null;
        if (zu9Var == null || (wu9Var = zu9Var.e) == null) {
            return;
        }
        SurfaceTexture surfaceTexture = wu9Var.a;
        if (!wu9Var.c) {
            Log.d("VfEmbeddedSurface", "Unable to reattach " + surfaceTexture + " to " + this + ". Still attached.");
            return;
        }
        if (((Surface) wu9Var.b.a()) == null) {
            Log.d("VfEmbeddedSurface", "Unable to reattach " + surfaceTexture + " to " + this + ". Already released.");
            return;
        }
        setSurfaceTexture(surfaceTexture);
        Log.d("VfEmbeddedSurface", "Reattached " + surfaceTexture + " to " + this);
        wu9Var.c = false;
    }
}
