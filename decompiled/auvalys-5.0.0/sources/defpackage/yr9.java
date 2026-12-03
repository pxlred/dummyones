package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.opengl.Matrix;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yr9 {
    public final float[] a;
    public int b;
    public int c;
    public Bitmap d;
    public Bitmap e;
    public Canvas f;
    public volatile int g;
    public volatile int h;
    public final /* synthetic */ xr9 i;
    public final /* synthetic */ as9 j;

    static {
        k75.w();
    }

    public yr9(int i, int i2, xr9 xr9Var, as9 as9Var, int i3) {
        this.i = xr9Var;
        this.j = as9Var;
        float[] fArrW = k75.w();
        Matrix.scaleM(fArrW, 0, 1.0f, -1.0f, 1.0f);
        this.a = fArrW;
        this.b = -1;
    }

    public final Bitmap a(long j) {
        Bitmap bitmap = this.e;
        if (bitmap == null || bitmap.getWidth() != this.g || this.e.getHeight() != this.h) {
            this.e = Bitmap.createBitmap(this.g, this.h, Bitmap.Config.ARGB_8888);
            this.f = new Canvas(this.e);
        }
        Canvas canvas = this.f;
        canvas.getClass();
        long jNanoTime = System.nanoTime();
        this.i.o(canvas, j / 1000.0f);
        as9 as9Var = this.j;
        as9Var.k = (System.nanoTime() - jNanoTime) + as9Var.k;
        this.j.j++;
        this.j.i = j;
        Bitmap bitmap2 = this.e;
        bitmap2.getClass();
        return bitmap2;
    }
}
