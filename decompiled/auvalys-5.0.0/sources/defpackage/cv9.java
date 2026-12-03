package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.SurfaceHolder;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cv9 extends ka0 implements SurfaceHolder.Callback {
    public int d;
    public int e;
    public bv9 f;
    public av9 g;

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.d = i2;
        this.e = i3;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        us8 ts8Var;
        Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
        this.d = surfaceFrame.width();
        this.e = surfaceFrame.height();
        bv9 bv9Var = this.f;
        ek1 ek1Var = null;
        if (bv9Var == null) {
            tt3.N0("surfaceView");
            throw null;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            SurfaceControl surfaceControl = bv9Var.getSurfaceControl();
            surfaceControl.getClass();
            ts8Var = new ts8(surfaceControl);
        } else {
            ts8Var = s57.L0;
        }
        av9 av9Var = this.g;
        if (av9Var != null) {
            cd7 cd7Var = av9Var.b;
            if (!av9Var.c) {
                qi0.p("tryAttach() can only be called when detached");
                return;
            }
            Surface surface = (Surface) cd7Var.a();
            if (surface != null) {
                if (av9Var.a.g(ts8Var)) {
                    Log.d("VfExternalSurface", "Reattached " + surface + " to " + ts8Var);
                    av9Var.c = false;
                    return;
                }
                Log.d("VfExternalSurface", "Unable to attach " + surface + " to " + ts8Var);
                cd7Var.c();
            }
        }
        av9 av9Var2 = new av9(surfaceHolder.getSurface(), this.d, this.e, ts8Var);
        this.g = av9Var2;
        if (this.b != null) {
            this.c = rr5.Y(this.a, null, lm1.h0, new re((Object) this, (Object) av9Var2, ek1Var, (byte) 3), 1);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        av9 av9Var = this.g;
        if (av9Var == null || av9Var.c) {
            return;
        }
        av9Var.a.b();
        av9Var.b.c();
        av9Var.c = true;
    }
}
